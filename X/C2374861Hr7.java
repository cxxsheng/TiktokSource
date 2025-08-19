package X;

import bytedance.jvm.time.DateTimeException;
import bytedance.jvm.time.format.SignStyle;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;

/* renamed from: X.1Hr7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public class C2374861Hr7 implements InterfaceC2374831Hr4 {
    public static final long[] f = {0, 10, 100, 1000, ImSdkSlowDbOpCostLimitSettings.DEFAULT, 100000, 1000000, 10000000, 100000000, 1000000000, 10000000000L};
    public final InterfaceC2375211Hrg a;
    public final int b;
    public final int c;
    public final SignStyle d;
    public final int e;

    public C2374861Hr7 LIZIZ() {
        if (this.e == -1) {
            return this;
        }
        return new C2374861Hr7(this.a, this.b, this.c, this.d, -1);
    }

    public String toString() {
        int i = this.b;
        if (i == 1 && this.c == 19 && this.d == SignStyle.NORMAL) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Value(");
            sb.append(this.a);
            sb.append(")");
            return StringBuilderCache.release(sb);
        }
        if (i == this.c && this.d == SignStyle.NOT_NEGATIVE) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Value(");
            sb2.append(this.a);
            sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            sb2.append(this.b);
            sb2.append(")");
            return StringBuilderCache.release(sb2);
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("Value(");
        sb3.append(this.a);
        sb3.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb3.append(this.b);
        sb3.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb3.append(this.c);
        sb3.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb3.append(this.d);
        sb3.append(")");
        return StringBuilderCache.release(sb3);
    }

    public boolean LIZ(C2374881Hr9 c2374881Hr9) {
        int i = this.e;
        if (i != -1) {
            if (i > 0 && this.b == this.c && this.d == SignStyle.NOT_NEGATIVE) {
                return true;
            }
            return false;
        }
        return true;
    }

    public C2374861Hr7 LIZJ(int i) {
        return new C2374861Hr7(this.a, this.b, this.c, this.d, this.e + i);
    }

    @Override // X.InterfaceC2374831Hr4
    public boolean format(C2375041HrP c2375041HrP, StringBuilder sb) {
        String string;
        Long lLIZ = c2375041HrP.LIZ(this.a);
        if (lLIZ == null) {
            return false;
        }
        long jLongValue = lLIZ.longValue();
        C2372511HnK c2372511HnK = c2375041HrP.LIZIZ.LIZJ;
        if (jLongValue == Long.MIN_VALUE) {
            string = "9223372036854775808";
        } else {
            string = Long.toString(Math.abs(jLongValue));
        }
        if (string.length() <= this.c) {
            String strLIZ = c2372511HnK.LIZ(string);
            if (jLongValue >= 0) {
                int i = C2374871Hr8.LIZ[this.d.ordinal()];
                if (i != 1) {
                    if (i == 2) {
                        sb.append(c2372511HnK.LIZIZ);
                    }
                } else {
                    int i2 = this.b;
                    if (i2 < 19 && jLongValue >= f[i2]) {
                        sb.append(c2372511HnK.LIZIZ);
                    }
                }
            } else {
                int i3 = C2374871Hr8.LIZ[this.d.ordinal()];
                if (i3 != 1 && i3 != 2 && i3 != 3) {
                    if (i3 == 4) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("Field ");
                        sb2.append(this.a);
                        sb2.append(" cannot be printed as the value ");
                        sb2.append(jLongValue);
                        sb2.append(" cannot be negative according to the SignStyle");
                        throw new DateTimeException(StringBuilderCache.release(sb2));
                    }
                } else {
                    sb.append(c2372511HnK.LIZJ);
                }
            }
            for (int i4 = 0; i4 < this.b - strLIZ.length(); i4++) {
                sb.append(c2372511HnK.LIZ);
            }
            sb.append(strLIZ);
            return true;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("Field ");
        sb3.append(this.a);
        sb3.append(" cannot be printed as the value ");
        sb3.append(jLongValue);
        sb3.append(" exceeds the maximum print width of ");
        sb3.append(this.c);
        throw new DateTimeException(StringBuilderCache.release(sb3));
    }

    /* JADX WARN: Code restructure failed: missing block: B:92:0x011a, code lost:
    
        if (r4 <= r20.b) goto L78;
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0129  */
    @Override // X.InterfaceC2374831Hr4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int parse(X.C2374881Hr9 r21, java.lang.CharSequence r22, int r23) {
        /*
            Method dump skipped, instructions count: 341
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2374861Hr7.parse(X.1Hr9, java.lang.CharSequence, int):int");
    }

    public C2374861Hr7(InterfaceC2375211Hrg interfaceC2375211Hrg, int i, int i2, SignStyle signStyle) {
        this.a = interfaceC2375211Hrg;
        this.b = i;
        this.c = i2;
        this.d = signStyle;
    }

    public C2374861Hr7(InterfaceC2375211Hrg interfaceC2375211Hrg, int i, int i2, SignStyle signStyle, int i3) {
        this.a = interfaceC2375211Hrg;
        this.b = i;
        this.c = i2;
        this.d = signStyle;
        this.e = i3;
    }
}
