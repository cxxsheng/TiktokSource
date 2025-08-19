package com.benchmark.port.nativePort;

import X.C1787380wVJ;

/* loaded from: classes30.dex */
public class LogcatInvoker {
    public static native void nativeSetLogLevel(byte b);

    static {
        C1787380wVJ.LIZ();
        if (!C1787380wVJ.LIZJ) {
            C1787380wVJ.LIZ();
        }
    }

    public static void LIZ(byte b) {
        if (C1787380wVJ.LIZJ) {
            nativeSetLogLevel(b);
        }
    }
}
