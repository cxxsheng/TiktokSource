package X;

import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02ZB, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02ZB {
    public static final Pair<Integer, Integer> LIZIZ(int i, int i2) {
        if (i < i2) {
            return TuplesKt.to(Integer.valueOf(i), Integer.valueOf(i2));
        }
        return TuplesKt.to(Integer.valueOf(i2), Integer.valueOf(i));
    }

    public static final void LIZ(int i, int i2, List list, Function2 getMoveInfo, Function2 applyMoveInfo) {
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(getMoveInfo, "getMoveInfo");
        Intrinsics.checkNotNullParameter(applyMoveInfo, "applyMoveInfo");
        Pair<Integer, Integer> pairLIZIZ = LIZIZ(i, i2);
        int iIntValue = pairLIZIZ.getFirst().intValue();
        int iIntValue2 = pairLIZIZ.getSecond().intValue();
        ArrayList arrayList = new ArrayList();
        if (iIntValue <= iIntValue2) {
            int i3 = iIntValue;
            while (true) {
                arrayList.add(getMoveInfo.invoke(list.get(i3), Integer.valueOf(i3)));
                if (i3 == iIntValue2) {
                    break;
                } else {
                    i3++;
                }
            }
        }
        arrayList.add(i2 - iIntValue, arrayList.remove(i - iIntValue));
        if (iIntValue <= iIntValue2) {
            int i4 = iIntValue;
            while (true) {
                applyMoveInfo.invoke(list.get(i4), arrayList.get(i4 - iIntValue));
                if (i4 != iIntValue2) {
                    i4++;
                } else {
                    return;
                }
            }
        }
    }
}
