package X;

import android.text.SpannableStringBuilder;
import androidx.core.view.MotionEventCompat;

/* renamed from: X.1CN9, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1CN9 {
    public static final C1CN7 LIZLLL;
    public static final String LJ;
    public static final String LJFF;
    public static final C1CN9 LJI;
    public static final C1CN9 LJII;
    public final boolean LIZ;
    public final int LIZIZ;
    public final C1CA7 LIZJ;

    static {
        C1CN7 c1cn7 = C1CN8.LIZJ;
        LIZLLL = c1cn7;
        LJ = Character.toString((char) 8206);
        LJFF = Character.toString((char) 8207);
        LJI = new C1CN9(false, 2, c1cn7);
        LJII = new C1CN9(true, 2, c1cn7);
    }

    public final String LIZLLL(String str) {
        C1CA7 c1ca7 = this.LIZJ;
        if (str == null) {
            return null;
        }
        return ((SpannableStringBuilder) LIZJ(str, c1ca7)).toString();
    }

    public static int LIZIZ(CharSequence charSequence) {
        C1CNA c1cna = new C1CNA(charSequence);
        c1cna.LIZJ = c1cna.LIZIZ;
        int i = 0;
        while (true) {
            int i2 = i;
            while (c1cna.LIZJ > 0) {
                byte bLIZ = c1cna.LIZ();
                if (bLIZ != 0) {
                    if (bLIZ != 1 && bLIZ != 2) {
                        if (bLIZ != 9) {
                            switch (bLIZ) {
                                case 14:
                                case 15:
                                    if (i == i2) {
                                        return -1;
                                    }
                                    i2--;
                                    break;
                                case 16:
                                case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                                    if (i == i2) {
                                        break;
                                    }
                                    i2--;
                                    break;
                                case 18:
                                    i2++;
                                    break;
                                default:
                                    if (i != 0) {
                                        break;
                                    } else {
                                        break;
                                    }
                            }
                        } else {
                            continue;
                        }
                    } else if (i2 != 0) {
                        if (i == 0) {
                            break;
                        }
                    }
                } else if (i2 != 0) {
                    if (i == 0) {
                        break;
                    }
                } else {
                    return -1;
                }
            }
            return 0;
            i = i2;
        }
        return 1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0072, code lost:
    
        if (r8 == 0) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0074, code lost:
    
        return r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0077, code lost:
    
        if (r4.LIZJ <= 0) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x007d, code lost:
    
        switch(r4.LIZ()) {
            case 14: goto L65;
            case 15: goto L65;
            case 16: goto L66;
            case 17: goto L66;
            case 18: goto L64;
            default: goto L70;
        };
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0081, code lost:
    
        r2 = r2 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0084, code lost:
    
        if (r3 != r2) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0088, code lost:
    
        if (r3 != r2) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x008a, code lost:
    
        return 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x008c, code lost:
    
        r2 = r2 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:?, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:?, code lost:
    
        return -1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int LIZ(java.lang.CharSequence r8) {
        /*
            X.1CNA r4 = new X.1CNA
            r4.<init>(r8)
            r5 = 0
            r4.LIZJ = r5
            r3 = 0
            r8 = 0
            r2 = 0
        Lb:
            int r1 = r4.LIZJ
            int r0 = r4.LIZIZ
            r7 = 1
            if (r1 >= r0) goto L6f
            if (r3 != 0) goto L72
            java.lang.CharSequence r0 = r4.LIZ
            char r0 = r0.charAt(r1)
            r4.LIZLLL = r0
            boolean r0 = java.lang.Character.isHighSurrogate(r0)
            if (r0 == 0) goto L59
            java.lang.CharSequence r1 = r4.LIZ
            int r0 = r4.LIZJ
            int r6 = java.lang.Character.codePointAt(r1, r0)
            int r1 = r4.LIZJ
            int r0 = java.lang.Character.charCount(r6)
            int r1 = r1 + r0
            r4.LIZJ = r1
            byte r1 = java.lang.Character.getDirectionality(r6)
        L37:
            if (r1 == 0) goto L56
            if (r1 == r7) goto L53
            r0 = 2
            if (r1 == r0) goto L53
            r0 = 9
            if (r1 == r0) goto Lb
            switch(r1) {
                case 14: goto L4f;
                case 15: goto L4f;
                case 16: goto L4b;
                case 17: goto L4b;
                case 18: goto L47;
                default: goto L45;
            }
        L45:
            r3 = r2
            goto Lb
        L47:
            int r2 = r2 + (-1)
            r8 = 0
            goto Lb
        L4b:
            int r2 = r2 + 1
            r8 = 1
            goto Lb
        L4f:
            int r2 = r2 + 1
            r8 = -1
            goto Lb
        L53:
            if (r2 != 0) goto L45
            goto L8a
        L56:
            if (r2 != 0) goto L45
            goto L86
        L59:
            int r0 = r4.LIZJ
            int r0 = r0 + 1
            r4.LIZJ = r0
            char r1 = r4.LIZLLL
            r0 = 1792(0x700, float:2.511E-42)
            if (r1 >= r0) goto L6a
            byte[] r0 = X.C1CNA.LJ
            r1 = r0[r1]
            goto L37
        L6a:
            byte r1 = java.lang.Character.getDirectionality(r1)
            goto L37
        L6f:
            if (r3 != 0) goto L72
            return r5
        L72:
            if (r8 == 0) goto L75
            return r8
        L75:
            int r0 = r4.LIZJ
            if (r0 <= 0) goto L8b
            byte r0 = r4.LIZ()
            switch(r0) {
                case 14: goto L84;
                case 15: goto L84;
                case 16: goto L88;
                case 17: goto L88;
                case 18: goto L81;
                default: goto L80;
            }
        L80:
            goto L75
        L81:
            int r2 = r2 + 1
            goto L75
        L84:
            if (r3 != r2) goto L8c
        L86:
            r5 = -1
            return r5
        L88:
            if (r3 != r2) goto L8c
        L8a:
            r5 = 1
        L8b:
            return r5
        L8c:
            int r2 = r2 + (-1)
            goto L75
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1CN9.LIZ(java.lang.CharSequence):int");
    }

    public final CharSequence LIZJ(CharSequence charSequence, C1CA7 c1ca7) {
        boolean z;
        C1CN7 c1cn7;
        char c;
        C1CN7 c1cn72;
        String str;
        if (charSequence == null) {
            return null;
        }
        boolean zLIZIZ = ((C1CN6) c1ca7).LIZIZ(charSequence.length(), charSequence);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if ((this.LIZIZ & 2) != 0) {
            z = true;
        } else {
            z = false;
        }
        String str2 = "";
        if (z) {
            if (zLIZIZ) {
                c1cn72 = C1CN8.LIZIZ;
            } else {
                c1cn72 = C1CN8.LIZ;
            }
            boolean zLIZIZ2 = c1cn72.LIZIZ(charSequence.length(), charSequence);
            if (!this.LIZ && (zLIZIZ2 || LIZ(charSequence) == 1)) {
                str = LJ;
            } else if (!this.LIZ || (zLIZIZ2 && LIZ(charSequence) != -1)) {
                str = "";
            } else {
                str = LJFF;
            }
            spannableStringBuilder.append((CharSequence) str);
        }
        if (zLIZIZ != this.LIZ) {
            if (zLIZIZ) {
                c = 8235;
            } else {
                c = 8234;
            }
            spannableStringBuilder.append(c);
            spannableStringBuilder.append(charSequence);
            spannableStringBuilder.append((char) 8236);
        } else {
            spannableStringBuilder.append(charSequence);
        }
        if (zLIZIZ) {
            c1cn7 = C1CN8.LIZIZ;
        } else {
            c1cn7 = C1CN8.LIZ;
        }
        boolean zLIZIZ3 = c1cn7.LIZIZ(charSequence.length(), charSequence);
        if (!this.LIZ && (zLIZIZ3 || LIZIZ(charSequence) == 1)) {
            str2 = LJ;
        } else if (this.LIZ && (!zLIZIZ3 || LIZIZ(charSequence) == -1)) {
            str2 = LJFF;
        }
        spannableStringBuilder.append((CharSequence) str2);
        return spannableStringBuilder;
    }

    public C1CN9(boolean z, int i, C1CN7 c1cn7) {
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = c1cn7;
    }
}
