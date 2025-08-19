package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.EOFException;
import okio.Buffer;

/* renamed from: X.0jcJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1292000jcJ {
    public static final char[] LIZ = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    public static String LIZIZ(String str, String str2, boolean z, boolean z2) {
        return LIZ(str, 0, str.length(), str2, false, z, z2);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZJ(java.lang.String r9, int r10, int r11, boolean r12) {
        /*
            r6 = r10
        L1:
            if (r6 >= r11) goto L5f
            char r0 = r9.charAt(r6)
            r5 = 43
            r4 = 37
            if (r0 == r4) goto L11
            if (r0 != r5) goto L57
            if (r12 == 0) goto L57
        L11:
            okio.Buffer r3 = new okio.Buffer
            r3.<init>()
            r3.writeUtf8(r9, r10, r6)
        L19:
            if (r6 >= r11) goto L5a
            int r7 = r9.codePointAt(r6)
            if (r7 != r4) goto L49
            int r8 = r6 + 2
            if (r8 >= r11) goto L53
            int r0 = r6 + 1
            char r0 = r9.charAt(r0)
            int r2 = okhttp3.internal.Util.decodeHexDigit(r0)
            char r0 = r9.charAt(r8)
            int r1 = okhttp3.internal.Util.decodeHexDigit(r0)
            r0 = -1
            if (r2 == r0) goto L53
            if (r1 == r0) goto L53
            int r0 = r2 << 4
            int r0 = r0 + r1
            r3.writeByte(r0)
            r6 = r8
        L43:
            int r0 = java.lang.Character.charCount(r7)
            int r6 = r6 + r0
            goto L19
        L49:
            if (r7 != r5) goto L53
            if (r12 == 0) goto L53
            r0 = 32
            r3.writeByte(r0)
            goto L43
        L53:
            r3.writeUtf8CodePoint(r7)
            goto L43
        L57:
            int r6 = r6 + 1
            goto L1
        L5a:
            java.lang.String r0 = r3.readUtf8()
            return r0
        L5f:
            java.lang.String r0 = r9.substring(r10, r11)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1292000jcJ.LIZJ(java.lang.String, int, int, boolean):java.lang.String");
    }

    public static String LIZ(String str, int i, int i2, String str2, boolean z, boolean z2, boolean z3) {
        String str3;
        int iCharCount = i;
        while (iCharCount < i2) {
            int iCodePointAt = str.codePointAt(iCharCount);
            if (iCodePointAt < 32 || iCodePointAt == 127 || ((iCodePointAt >= 128 && z3) || str2.indexOf(iCodePointAt) != -1 || ((iCodePointAt == 37 && !z) || (iCodePointAt == 43 && z2)))) {
                Buffer buffer = new Buffer();
                buffer.writeUtf8(str, i, iCharCount);
                Buffer buffer2 = null;
                while (iCharCount < i2) {
                    int iCodePointAt2 = str.codePointAt(iCharCount);
                    if (!z || (iCodePointAt2 != 9 && iCodePointAt2 != 10 && iCodePointAt2 != 12 && iCodePointAt2 != 13)) {
                        if (iCodePointAt2 == 43 && z2) {
                            if (z) {
                                str3 = "+";
                            } else {
                                str3 = "%2B";
                            }
                            buffer.writeUtf8(str3);
                        } else if (iCodePointAt2 >= 32 && iCodePointAt2 != 127 && ((iCodePointAt2 < 128 || !z3) && str2.indexOf(iCodePointAt2) == -1 && (iCodePointAt2 != 37 || z))) {
                            buffer.writeUtf8CodePoint(iCodePointAt2);
                        } else {
                            if (buffer2 == null) {
                                buffer2 = new Buffer();
                            }
                            buffer2.writeUtf8CodePoint(iCodePointAt2);
                            while (!buffer2.exhausted()) {
                                try {
                                    int i3 = buffer2.readByte() & 255;
                                    buffer.writeByte(37);
                                    char[] cArr = LIZ;
                                    buffer.writeByte((int) cArr[(i3 >> 4) & 15]);
                                    buffer.writeByte((int) cArr[i3 & 15]);
                                } catch (EOFException e) {
                                    CatcherTrace.reportThrowable(e, "c.b.fr.bas.netx.par7.mutable.EncodeUtil", "canonicalize", "java/io/EOFException", ProfileManager.VERSION);
                                    throw new RuntimeException(e);
                                }
                            }
                        }
                    }
                    iCharCount += Character.charCount(iCodePointAt2);
                }
                return buffer.readUtf8();
            }
            iCharCount += Character.charCount(iCodePointAt);
        }
        return str.substring(i, i2);
    }
}
