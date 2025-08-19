package com.bytedance.android.livesdk.gift.platform.business.effect.assets;

import X.C07VH;
import X.C1651220sxh;
import X.C21126817fD;
import X.InterfaceC1610706Cg;
import X.InterfaceC21097617aV;
import Y.AComparatorS812S0100000_32;
import java.io.File;
import java.util.PriorityQueue;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS445S0000000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class AssetsCleanService implements InterfaceC1610706Cg, C07VH {
    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    public static PriorityQueue LIZ(File[] fileArr, long j) {
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        PriorityQueue priorityQueue = new PriorityQueue(20, new AComparatorS812S0100000_32((Function2) AFLambdaS445S0000000_32.get$arr$(13), 3));
        for (File file : fileArr) {
            if (file.exists()) {
                String name = file.getName();
                if (!name.equals("zip")) {
                    InterfaceC21097617aV interfaceC21097617aV = C21126817fD.LIZ;
                    Intrinsics.checkNotNull(name);
                    long jLIZJ = jCurrentTimeMillis - C21126817fD.LIZJ(name);
                    if (jLIZJ > j) {
                        String path = file.getPath();
                        Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
                        priorityQueue.add(new C1651220sxh(0L, name, null, path, jLIZJ, 11));
                    }
                }
            }
        }
        return priorityQueue;
    }
}
