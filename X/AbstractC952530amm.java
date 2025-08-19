package X;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0amm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public abstract class AbstractC952530amm {
    public int LIZ = -1;
    public int LIZIZ = -1;
    public int LIZJ = 1;
    public Function1<? super Integer, Unit> LIZLLL;

    public abstract void LIZIZ(int i);

    public final int LIZ() {
        int i = this.LIZ;
        int i2 = this.LIZIZ;
        int i3 = i - i2;
        int i4 = 1;
        if (this.LIZJ <= 0) {
            this.LIZJ = 1;
        }
        int i5 = this.LIZJ;
        int i6 = i3 / i5;
        if (i3 % i5 != 0) {
            if (i3 <= 0) {
                i4 = -1;
            }
            i6 += i4;
        }
        this.LIZJ = i5 - 1;
        int i7 = i2 + i6;
        this.LIZIZ = i7;
        return i7;
    }
}
