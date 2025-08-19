package com.bytedance.android.gamecp.host_api.model.intruducecard2;

import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes13.dex */
public final class IntroduceDispatchStrategyV2Kt {
    public static final Pair<Integer, Integer> getDelayAndRetry(IntroduceDispatchStrategyV2 introduceDispatchStrategyV2) {
        int iIntValue;
        int iIntValue2;
        Intrinsics.checkNotNullParameter(introduceDispatchStrategyV2, "<this>");
        Integer numLIZJ = introduceDispatchStrategyV2.LIZJ();
        int iIntValue3 = 0;
        if (numLIZJ != null) {
            iIntValue = numLIZJ.intValue();
        } else {
            iIntValue = 0;
        }
        Integer numLIZ = introduceDispatchStrategyV2.LIZ();
        if (numLIZ != null) {
            iIntValue2 = numLIZ.intValue();
        } else {
            iIntValue2 = 0;
        }
        Integer numLIZIZ = introduceDispatchStrategyV2.LIZIZ();
        if (numLIZIZ != null) {
            iIntValue3 = numLIZIZ.intValue();
        }
        Integer numLIZLLL = introduceDispatchStrategyV2.LIZLLL();
        int type = DispatchStrategyType.NORMAL.getType();
        if (numLIZLLL != null && numLIZLLL.intValue() == type) {
            return new Pair<>(0, 0);
        }
        int type2 = DispatchStrategyType.RANDOM.getType();
        if (numLIZLLL != null && numLIZLLL.intValue() == type2) {
            return new Pair<>(Integer.valueOf(RangesKt___RangesKt.random(new IntRange(iIntValue, iIntValue2), Random.Default)), Integer.valueOf(iIntValue3));
        }
        return new Pair<>(0, 0);
    }
}
