package com.bytedance.android.live.liveinteract.api.utils;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.IOException;
import java.io.Serializable;
import java.io.Writer;
import java.util.Locale;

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
        public Writer append(char c) {
            this.builder.append(c);
            return this;
        }

        @Override // java.io.Writer, java.lang.Appendable
        public Writer append(CharSequence charSequence) {
            this.builder.append(charSequence);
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

    public static String LIZJ(char c) {
        return Integer.toHexString(c).toUpperCase(Locale.ENGLISH);
    }

    public static String LIZ(String str) {
        if (str == null) {
            return null;
        }
        try {
            StringBuilderWriter stringBuilderWriter = new StringBuilderWriter(str.length() * 2);
            LIZIZ(stringBuilderWriter, str);
            return stringBuilderWriter.toString();
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.api.ut.str17", "escjastystr", "java/io/IOException", ProfileManager.VERSION);
            throw new RuntimeException(e);
        }
    }

    public static void LIZIZ(Writer writer, String str) throws IOException {
        if (str != null) {
            int length = str.length();
            for (int i = 0; i < length; i++) {
                char cCharAt = str.charAt(i);
                if (cCharAt > 4095) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("\\u");
                    sb.append(LIZJ(cCharAt));
                    writer.write(StringBuilderCache.release(sb));
                } else if (cCharAt > 255) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("\\u0");
                    sb2.append(LIZJ(cCharAt));
                    writer.write(StringBuilderCache.release(sb2));
                } else if (cCharAt > 127) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("\\u00");
                    sb3.append(LIZJ(cCharAt));
                    writer.write(StringBuilderCache.release(sb3));
                } else if (cCharAt < ' ') {
                    switch (cCharAt) {
                        case '\b':
                            writer.write(92);
                            writer.write(98);
                            continue;
                        case '\t':
                            writer.write(92);
                            writer.write(116);
                            continue;
                        case '\n':
                            writer.write(92);
                            writer.write(110);
                            continue;
                        case 11:
                            break;
                        case '\f':
                            writer.write(92);
                            writer.write(102);
                            continue;
                        case '\r':
                            writer.write(92);
                            writer.write(114);
                            break;
                        default:
                            if (cCharAt > 15) {
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("\\u00");
                                sb4.append(LIZJ(cCharAt));
                                writer.write(StringBuilderCache.release(sb4));
                                break;
                            }
                            break;
                    }
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("\\u000");
                    sb5.append(LIZJ(cCharAt));
                    writer.write(StringBuilderCache.release(sb5));
                } else if (cCharAt != '\"') {
                    if (cCharAt != '\'') {
                        if (cCharAt != '/') {
                            if (cCharAt != '\\') {
                                writer.write(cCharAt);
                            } else {
                                writer.write(92);
                                writer.write(92);
                            }
                        } else {
                            writer.write(47);
                        }
                    } else {
                        writer.write(39);
                    }
                } else {
                    writer.write(92);
                    writer.write(34);
                }
            }
        }
    }
}
