package X;

import java.util.Iterator;
import kotlin.collections.IntIterator;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0iZS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public abstract class AbstractC1251790iZS {
    public int LIZ = -1;
    public int LIZIZ = -1;

    public abstract int LIZ();

    public abstract void LIZJ(float f, int i, int i2);

    public abstract void LIZLLL(int i);

    public final void LIZIZ(float f, int i) {
        float f2 = i + f;
        float fLIZ = LIZ() - 1;
        if (f2 == fLIZ) {
            f2 = fLIZ - 1.0E-4f;
        }
        int i2 = (int) f2;
        int i3 = i2 + 1;
        if (i3 <= fLIZ && i2 > -1) {
            LIZJ(f2 % 1, i2, i3);
            int i4 = this.LIZ;
            if (i4 > -1) {
                if (i2 > i4) {
                    Iterator<Integer> it = RangesKt___RangesKt.until(i4, i2).iterator();
                    while (it.hasNext()) {
                        LIZLLL(((IntIterator) it).nextInt());
                    }
                }
                int i5 = this.LIZIZ;
                if (i3 < i5 && i5 <= fLIZ) {
                    LIZLLL(i5);
                    Iterator<Integer> it2 = new IntRange(i3 + 1, this.LIZIZ).iterator();
                    while (it2.hasNext()) {
                        LIZLLL(((IntIterator) it2).nextInt());
                    }
                }
            }
            this.LIZ = i2;
            this.LIZIZ = i3;
        }
    }
}
