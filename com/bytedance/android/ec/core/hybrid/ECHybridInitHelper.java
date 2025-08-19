package com.bytedance.android.ec.core.hybrid;

import com.bytedance.android.ec.base.router.ECRouterManager;
import com.bytedance.android.ec.core.routerinterceptor.ECLynxRouterInterceptor;

/* loaded from: classes7.dex */
public final class ECHybridInitHelper {
    public static final ECHybridInitHelper INSTANCE = new ECHybridInitHelper();

    public final void init() {
        ECRouterManager.INSTANCE.addRouterInterceptor(new ECLynxRouterInterceptor());
    }
}
