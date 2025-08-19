package com.bytedance.android.ec.core.kmp;

import com.bytedance.kmp.shopping.host.router.IECRouterService;

/* loaded from: classes12.dex */
public final class RouterImpl implements IECRouterService {
    public static volatile RouterImpl LIZ;

    public static RouterImpl LJJLIIJ() {
        if (LIZ == null) {
            synchronized (RouterImpl.class) {
                if (LIZ == null) {
                    LIZ = new RouterImpl();
                }
            }
        }
        return LIZ;
    }
}
