package com.bytedance.android.ec.core.imagex;

import X.C345040DXv;
import X.InterfaceC317420CPp;
import com.optimize.statistics.FrescoMonitor;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ImageMonitorHookRegistry {
    public static final ImageMonitorHookRegistry INSTANCE = new ImageMonitorHookRegistry();

    public final void injectMonitorHook() {
        registerMonitorHook(new C345040DXv(new InterfaceC317420CPp() { // from class: X.0CPK
            @Override // X.InterfaceC317420CPp
            public final boolean match(Object obj) {
                return obj instanceof C1886380z4z;
            }
        }));
    }

    public final void registerMonitorHook(ImageMonitorHook monitorHook) {
        Intrinsics.checkNotNullParameter(monitorHook, "monitorHook");
        FrescoMonitor.addMonitorHookV2(monitorHook);
    }

    public final void unregisterMonitorHook(ImageMonitorHook monitorHook) {
        Intrinsics.checkNotNullParameter(monitorHook, "monitorHook");
        FrescoMonitor.removeMonitorHookV2(monitorHook);
    }
}
