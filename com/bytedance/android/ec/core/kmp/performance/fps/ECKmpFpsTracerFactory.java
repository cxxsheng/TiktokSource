package com.bytedance.android.ec.core.kmp.performance.fps;

import com.bytedance.kmp.shopping.host.performance.fps.IECFpsTracerFactory;

/* loaded from: classes12.dex */
public final class ECKmpFpsTracerFactory implements IECFpsTracerFactory {
    public static volatile ECKmpFpsTracerFactory LIZ;

    public static ECKmpFpsTracerFactory LJJLIIJ() {
        if (LIZ == null) {
            synchronized (ECKmpFpsTracerFactory.class) {
                if (LIZ == null) {
                    LIZ = new ECKmpFpsTracerFactory();
                }
            }
        }
        return LIZ;
    }
}
