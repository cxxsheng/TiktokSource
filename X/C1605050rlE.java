package X;

import X.InterfaceC1605390rlm;
import kotlin.Pair;

/* renamed from: X.0rlE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1605050rlE<T extends InterfaceC1605390rlm> {
    public final Pair<Integer, T>[] LIZ = new Pair[99];

    public final int LIZ(int i, Integer num) {
        int iIntValue;
        int i2 = 0;
        do {
            Pair<Integer, T> pair = this.LIZ[i2];
            if (pair != null) {
                int iIntValue2 = pair.getFirst().intValue();
                int i3 = i * 10;
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = 0;
                }
                if (iIntValue2 == i3 + iIntValue) {
                    return i2;
                }
            }
            i2++;
        } while (i2 < 99);
        return -1;
    }
}
