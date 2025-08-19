package com.benchmark.port.nativePort;

import X.C1787380wVJ;

/* loaded from: classes30.dex */
public class BSModuleInvoker {
    public static native void nativeSetJsWorker(long j);

    static {
        C1787380wVJ.LIZ();
        if (!C1787380wVJ.LIZJ) {
            C1787380wVJ.LIZ();
        }
    }

    public static void LIZ(long j) {
        if (C1787380wVJ.LIZJ) {
            nativeSetJsWorker(j);
        }
    }
}
