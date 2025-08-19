package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.asve.editor.nlepro.util.StringBuilderWriter;
import java.io.IOException;

/* renamed from: X.0iyc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1267390iyc {
    public static String LIZ(String str) {
        if (str == null) {
            return null;
        }
        try {
            StringBuilderWriter stringBuilderWriter = new StringBuilderWriter(str.length());
            LIZIZ(stringBuilderWriter, str);
            return stringBuilderWriter.toString();
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.as.ed.nle1.uti.str17", "uneja", "java/io/IOException", ProfileManager.VERSION);
            throw new RuntimeException(e);
        }
    }

    public static void LIZIZ(StringBuilderWriter stringBuilderWriter, String str) throws IOException {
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
                            stringBuilderWriter.write((char) Integer.parseInt(sb.toString(), 16));
                            sb.setLength(0);
                            z = false;
                            z2 = false;
                        } catch (NumberFormatException e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.as.ed.nle1.uti.str17", "uneja", "java/lang/NumberFormatException", ProfileManager.VERSION);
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
                                                        stringBuilderWriter.write(cCharAt);
                                                    } else {
                                                        z = false;
                                                        z2 = true;
                                                    }
                                                } else {
                                                    stringBuilderWriter.write(9);
                                                }
                                            } else {
                                                stringBuilderWriter.write(13);
                                            }
                                        } else {
                                            stringBuilderWriter.write(10);
                                        }
                                    } else {
                                        stringBuilderWriter.write(12);
                                    }
                                } else {
                                    stringBuilderWriter.write(8);
                                }
                            } else {
                                stringBuilderWriter.write(92);
                            }
                        } else {
                            stringBuilderWriter.write(39);
                        }
                    } else {
                        stringBuilderWriter.write(34);
                    }
                    z = false;
                } else if (cCharAt == '\\') {
                    z = true;
                } else {
                    stringBuilderWriter.write(cCharAt);
                }
            }
            if (z) {
                stringBuilderWriter.write(92);
            }
        }
    }
}
