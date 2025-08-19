package X;

import androidx.core.view.MotionEventCompat;
import bytedance.jvm.time.DateTimeException;
import bytedance.jvm.time.temporal.ChronoField;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;

/* renamed from: X.1Hr5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2374841Hr5 implements InterfaceC2374831Hr4 {
    public static final String[] d = {"+HH", "+HHmm", "+HH:mm", "+HHMM", "+HH:MM", "+HHMMss", "+HH:MM:ss", "+HHMMSS", "+HH:MM:SS", "+HHmmss", "+HH:mm:ss", "+H", "+Hmm", "+H:mm", "+HMM", "+H:MM", "+HMMss", "+H:MM:ss", "+HMMSS", "+H:MM:SS", "+Hmmss", "+H:mm:ss"};
    public static final C2374841Hr5 e = new C2374841Hr5("+HH:MM:ss", "Z");
    public static final C2374841Hr5 f = new C2374841Hr5("+HH:MM:ss", "0");
    public final String a;
    public final int b;
    public final int c;

    public final String toString() {
        String strReplace = this.a.replace("'", "''");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Offset(");
        sb.append(d[this.b]);
        sb.append(",'");
        sb.append(strReplace);
        sb.append("')");
        return StringBuilderCache.release(sb);
    }

    public C2374841Hr5(String str, String str2) {
        int i = 0;
        while (true) {
            String[] strArr = d;
            if (i < strArr.length) {
                if (strArr[i].equals(str)) {
                    this.b = i;
                    this.c = i % 11;
                    this.a = str2;
                    return;
                }
                i++;
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Invalid zone offset pattern: ");
                sb.append(str);
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x007b  */
    @Override // X.InterfaceC2374831Hr4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean format(X.C2375041HrP r10, java.lang.StringBuilder r11) {
        /*
            r9 = this;
            bytedance.jvm.time.temporal.ChronoField r0 = bytedance.jvm.time.temporal.ChronoField.OFFSET_SECONDS
            java.lang.Long r0 = r10.LIZ(r0)
            r6 = 0
            if (r0 != 0) goto La
            return r6
        La:
            long r2 = r0.longValue()
            int r7 = (int) r2
            long r0 = (long) r7
            int r4 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r4 != 0) goto L90
            r5 = 1
            if (r7 != 0) goto L1d
            java.lang.String r0 = r9.a
            r11.append(r0)
        L1c:
            return r5
        L1d:
            int r0 = r7 / 3600
            int r0 = r0 % 100
            int r4 = java.lang.Math.abs(r0)
            int r0 = r7 / 60
            int r0 = r0 % 60
            int r8 = java.lang.Math.abs(r0)
            int r0 = r7 % 60
            int r3 = java.lang.Math.abs(r0)
            int r2 = r11.length()
            if (r7 >= 0) goto L8d
            java.lang.String r0 = "-"
        L3b:
            r11.append(r0)
            int r1 = r9.b
            r0 = 11
            if (r1 < r0) goto L89
            r0 = 10
            if (r4 >= r0) goto L89
            int r0 = r4 + 48
            char r0 = (char) r0
            r11.append(r0)
        L4e:
            int r1 = r9.c
            r0 = 3
            r7 = 8
            if (r1 < r0) goto L86
            if (r1 <= r7) goto L5b
            if (r3 > 0) goto L5b
        L59:
            if (r8 <= 0) goto L79
        L5b:
            int r0 = r1 % 2
            if (r0 != 0) goto L84
            r0 = 1
        L60:
            LIZ(r0, r8, r11)
            int r4 = r4 + r8
            int r1 = r9.c
            r0 = 7
            if (r1 == r0) goto L70
            if (r1 == r7) goto L70
            r0 = 5
            if (r1 < r0) goto L79
            if (r3 <= 0) goto L79
        L70:
            int r0 = r1 % 2
            if (r0 != 0) goto L75
            r6 = 1
        L75:
            LIZ(r6, r3, r11)
            int r4 = r4 + r3
        L79:
            if (r4 != 0) goto L1c
            r11.setLength(r2)
            java.lang.String r0 = r9.a
            r11.append(r0)
            return r5
        L84:
            r0 = 0
            goto L60
        L86:
            if (r1 < r5) goto L79
            goto L59
        L89:
            LIZ(r6, r4, r11)
            goto L4e
        L8d:
            java.lang.String r0 = "+"
            goto L3b
        L90:
            java.lang.ArithmeticException r0 = new java.lang.ArithmeticException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2374841Hr5.format(X.1HrP, java.lang.StringBuilder):boolean");
    }

    public static void LIZ(boolean z, int i, StringBuilder sb) {
        String str;
        if (z) {
            str = Constants.COLON_SEPARATOR;
        } else {
            str = "";
        }
        sb.append(str);
        sb.append((char) ((i / 10) + 48));
        sb.append((char) ((i % 10) + 48));
    }

    public static void LIZJ(CharSequence charSequence, boolean z, int[] iArr) {
        if (z) {
            if (!LIZIZ(charSequence, false, 1, iArr)) {
                iArr[0] = ~iArr[0];
                return;
            }
            return;
        }
        LJ(charSequence, 1, 2, iArr);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // X.InterfaceC2374831Hr4
    public final int parse(C2374881Hr9 c2374881Hr9, CharSequence charSequence, int i) {
        int i2;
        boolean z;
        boolean z2;
        char c;
        int i3;
        int i4;
        int i5;
        int i6;
        int length = charSequence.length();
        int length2 = this.a.length();
        if (length2 == 0) {
            if (i == length) {
                return c2374881Hr9.LJFF(ChronoField.OFFSET_SECONDS, 0L, i, i);
            }
        } else {
            if (i == length) {
                return ~i;
            }
            if (c2374881Hr9.LJI(charSequence, i, this.a, 0, length2)) {
                return c2374881Hr9.LJFF(ChronoField.OFFSET_SECONDS, 0L, i, i + length2);
            }
        }
        char cCharAt = charSequence.charAt(i);
        if (cCharAt == '+' || cCharAt == '-') {
            if (cCharAt == '-') {
                i2 = -1;
            } else {
                i2 = 1;
            }
            int i7 = this.c;
            if (i7 > 0 && i7 % 2 == 0) {
                z = true;
            } else {
                z = false;
            }
            int i8 = this.b;
            if (i8 < 11) {
                z2 = true;
            } else {
                z2 = false;
            }
            int[] iArr = new int[4];
            iArr[0] = i + 1;
            if (!c2374881Hr9.LIZJ) {
                if (z2) {
                    if (z || (i8 == 0 && length > (i6 = i + 3) && charSequence.charAt(i6) == ':')) {
                        i8 = 10;
                        z = true;
                    } else {
                        i8 = 9;
                    }
                } else if (z || (i8 == 11 && length > (i5 = i + 3) && (charSequence.charAt(i + 2) == ':' || charSequence.charAt(i5) == ':'))) {
                    i8 = 21;
                    z = true;
                } else {
                    i8 = 20;
                }
            }
            switch (i8) {
                case 0:
                case 11:
                    c = 0;
                    LIZJ(charSequence, z2, iArr);
                    break;
                case 1:
                case 2:
                case 13:
                    LIZJ(charSequence, z2, iArr);
                    c = 0;
                    LIZLLL(charSequence, z, false, iArr);
                    break;
                case 3:
                case 4:
                case 15:
                    LIZJ(charSequence, z2, iArr);
                    LIZLLL(charSequence, z, true, iArr);
                    c = 0;
                    break;
                case 5:
                case 6:
                case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                    LIZJ(charSequence, z2, iArr);
                    LIZLLL(charSequence, z, true, iArr);
                    LIZIZ(charSequence, z, 3, iArr);
                    c = 0;
                    break;
                case 7:
                case 8:
                case 19:
                    LIZJ(charSequence, z2, iArr);
                    LIZLLL(charSequence, z, true, iArr);
                    if (!LIZIZ(charSequence, z, 3, iArr)) {
                        iArr[0] = ~iArr[0];
                    }
                    c = 0;
                    break;
                case 9:
                case 10:
                case 21:
                    LIZJ(charSequence, z2, iArr);
                    if (LIZIZ(charSequence, z, 2, iArr)) {
                        LIZIZ(charSequence, z, 3, iArr);
                    }
                    c = 0;
                    break;
                case 12:
                    LJ(charSequence, 1, 4, iArr);
                    c = 0;
                    break;
                case 14:
                    LJ(charSequence, 3, 4, iArr);
                    c = 0;
                    break;
                case 16:
                    LJ(charSequence, 3, 6, iArr);
                    c = 0;
                    break;
                case 18:
                    LJ(charSequence, 5, 6, iArr);
                    c = 0;
                    break;
                case 20:
                    LJ(charSequence, 1, 6, iArr);
                    c = 0;
                    break;
                default:
                    c = 0;
                    break;
            }
            int i9 = iArr[c];
            if (i9 > 0) {
                int i10 = iArr[1];
                if (i10 <= 23 && (i3 = iArr[2]) <= 59 && (i4 = iArr[3]) <= 59) {
                    return c2374881Hr9.LJFF(ChronoField.OFFSET_SECONDS, i2 * ((i10 * 3600) + (i3 * 60) + i4), i, i9);
                }
                throw new DateTimeException("Value out of range: Hour[0-23], Minute[0-59], Second[0-59]");
            }
        }
        if (length2 == 0) {
            return c2374881Hr9.LJFF(ChronoField.OFFSET_SECONDS, 0L, i, i);
        }
        return ~i;
    }

    public static void LIZLLL(CharSequence charSequence, boolean z, boolean z2, int[] iArr) {
        if (!LIZIZ(charSequence, z, 2, iArr) && z2) {
            iArr[0] = ~iArr[0];
        }
    }

    public static boolean LIZIZ(CharSequence charSequence, boolean z, int i, int[] iArr) {
        int i2;
        int i3 = iArr[0];
        if (i3 < 0) {
            return true;
        }
        if (z && i != 1) {
            int i4 = i3 + 1;
            if (i4 > charSequence.length() || charSequence.charAt(i3) != ':') {
                return false;
            }
            i3 = i4;
        }
        if (i3 + 2 > charSequence.length()) {
            return false;
        }
        int i5 = i3 + 1;
        char cCharAt = charSequence.charAt(i3);
        int i6 = i5 + 1;
        char cCharAt2 = charSequence.charAt(i5);
        if (cCharAt < '0' || cCharAt > '9' || cCharAt2 < '0' || cCharAt2 > '9' || (i2 = ((cCharAt - '0') * 10) + (cCharAt2 - '0')) < 0 || i2 > 59) {
            return false;
        }
        iArr[i] = i2;
        iArr[0] = i6;
        return true;
    }

    public static void LJ(CharSequence charSequence, int i, int i2, int[] iArr) {
        int i3;
        int i4 = iArr[0];
        char[] cArr = new char[i2];
        int i5 = 0;
        int i6 = 0;
        while (i5 < i2 && (i3 = i4 + 1) <= charSequence.length()) {
            char cCharAt = charSequence.charAt(i4);
            if (cCharAt >= '0' && cCharAt <= '9') {
                cArr[i5] = cCharAt;
                i6++;
                i5++;
                i4 = i3;
            } else {
                i4 = i3 - 1;
                break;
            }
        }
        if (i6 < i) {
            iArr[0] = ~iArr[0];
            return;
        }
        switch (i6) {
            case 1:
                iArr[1] = cArr[0] - '0';
                break;
            case 2:
                iArr[1] = ((cArr[0] - '0') * 10) + (cArr[1] - '0');
                break;
            case 3:
                iArr[1] = cArr[0] - '0';
                iArr[2] = ((cArr[1] - '0') * 10) + (cArr[2] - '0');
                break;
            case 4:
                iArr[1] = ((cArr[0] - '0') * 10) + (cArr[1] - '0');
                iArr[2] = ((cArr[2] - '0') * 10) + (cArr[3] - '0');
                break;
            case 5:
                iArr[1] = cArr[0] - '0';
                iArr[2] = ((cArr[1] - '0') * 10) + (cArr[2] - '0');
                iArr[3] = ((cArr[3] - '0') * 10) + (cArr[4] - '0');
                break;
            case 6:
                iArr[1] = ((cArr[0] - '0') * 10) + (cArr[1] - '0');
                iArr[2] = ((cArr[2] - '0') * 10) + (cArr[3] - '0');
                iArr[3] = ((cArr[4] - '0') * 10) + (cArr[5] - '0');
                break;
        }
        iArr[0] = i4;
    }
}
