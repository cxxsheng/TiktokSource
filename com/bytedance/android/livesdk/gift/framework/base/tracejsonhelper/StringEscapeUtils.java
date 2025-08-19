package com.bytedance.android.livesdk.gift.framework.base.tracejsonhelper;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.IOException;
import java.io.Serializable;
import java.io.Writer;

/* loaded from: classes21.dex */
public final class StringEscapeUtils {

    public static class StringBuilderWriter extends Writer implements Serializable {
        public static final long serialVersionUID = -146927496096066153L;
        public final StringBuilder builder;

        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() {
        }

        public StringBuilder getBuilder() {
            return this.builder;
        }

        public String toString() {
            return this.builder.toString();
        }

        public StringBuilderWriter() {
            this.builder = new StringBuilder();
        }

        @Override // java.io.Writer, java.lang.Appendable
        public /* bridge */ /* synthetic */ Appendable append(char c) {
            append(c);
            return this;
        }

        @Override // java.io.Writer, java.lang.Appendable
        public /* bridge */ /* synthetic */ Appendable append(CharSequence charSequence) {
            append(charSequence);
            return this;
        }

        @Override // java.io.Writer
        public void write(String str) {
            if (str != null) {
                this.builder.append(str);
            }
        }

        public StringBuilderWriter(int i) {
            this.builder = new StringBuilder(i);
        }

        public StringBuilderWriter(StringBuilder sb) {
            this.builder = sb == null ? new StringBuilder() : sb;
        }

        @Override // java.io.Writer, java.lang.Appendable
        public Writer append(CharSequence charSequence) {
            this.builder.append(charSequence);
            return this;
        }

        @Override // java.io.Writer, java.lang.Appendable
        public Writer append(char c) {
            this.builder.append(c);
            return this;
        }

        @Override // java.io.Writer
        public void write(char[] cArr, int i, int i2) {
            if (cArr != null) {
                this.builder.append(cArr, i, i2);
            }
        }

        @Override // java.io.Writer, java.lang.Appendable
        public /* bridge */ /* synthetic */ Appendable append(CharSequence charSequence, int i, int i2) {
            append(charSequence, i, i2);
            return this;
        }

        @Override // java.io.Writer, java.lang.Appendable
        public Writer append(CharSequence charSequence, int i, int i2) {
            this.builder.append(charSequence, i, i2);
            return this;
        }
    }

    public static String LIZIZ(String str) {
        if (str == null) {
            return null;
        }
        try {
            StringBuilderWriter stringBuilderWriter = new StringBuilderWriter(str.length());
            LIZ(stringBuilderWriter, str);
            return stringBuilderWriter.toString();
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.gi.fra1.ba.tracejsonhelper.str17", "uneja", "java/io/IOException", ProfileManager.VERSION);
            throw new RuntimeException(e);
        }
    }

    public static void LIZ(Writer writer, String str) throws IOException {
        if (str != null) {
            int length = str.length();
            StringBuilder sb = new StringBuilder(4);
            boolean z = false;
            boolean z2 = false;
            for (int i = 0; i < length; i++) {
                char cCharAt = str.charAt(i);
                if (z2) {
                    sb.append(cCharAt);
                    if (sb.length() == 4) {
                        try {
                            writer.write((char) Integer.parseInt(sb.toString(), 16));
                            sb.setLength(0);
                            z = false;
                            z2 = false;
                        } catch (NumberFormatException e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.li.gi.fra1.ba.tracejsonhelper.str17", "uneja", "java/lang/NumberFormatException", ProfileManager.VERSION);
                            throw new RuntimeException("Unable to parse unicode value: " + ((Object) sb), e);
                        }
                    } else {
                        continue;
                    }
                } else if (z) {
                    if (cCharAt != '\"') {
                        if (cCharAt != '\'') {
                            if (cCharAt != '\\') {
                                if (cCharAt != 'b') {
                                    if (cCharAt != 'f') {
                                        if (cCharAt != 'n') {
                                            if (cCharAt != 'r') {
                                                if (cCharAt != 't') {
                                                    if (cCharAt != 'u') {
                                                        writer.write(cCharAt);
                                                    } else {
                                                        z = false;
                                                        z2 = true;
                                                    }
                                                } else {
                                                    writer.write(9);
                                                }
                                            } else {
                                                writer.write(13);
                                            }
                                        } else {
                                            writer.write(10);
                                        }
                                    } else {
                                        writer.write(12);
                                    }
                                } else {
                                    writer.write(8);
                                }
                            } else {
                                writer.write(92);
                            }
                        } else {
                            writer.write(39);
                        }
                    } else {
                        writer.write(34);
                    }
                    z = false;
                } else if (cCharAt == '\\') {
                    z = true;
                } else {
                    writer.write(cCharAt);
                }
            }
            if (z) {
                writer.write(92);
            }
        }
    }
}
