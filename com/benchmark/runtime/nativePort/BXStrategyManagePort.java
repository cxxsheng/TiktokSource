package com.benchmark.runtime.nativePort;

import X.C1787380wVJ;

/* loaded from: classes30.dex */
public class BXStrategyManagePort {
    private native void native_createBenchStrategy(int i);

    private native void native_releaseByteBenchStrategy(int i);

    public final void LIZ(int i) {
        if (!C1787380wVJ.LIZJ) {
            return;
        }
        native_createBenchStrategy(i);
    }
}
