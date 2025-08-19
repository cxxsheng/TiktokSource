package com.bytedance.android.btm.api;

import android.view.View;

/* loaded from: classes26.dex */
public final class SDKInnerApi {
    public static final SDKInnerApi INSTANCE = new SDKInnerApi();

    public final boolean fixSourceTokenError() {
        return BtmSDK.INSTANCE.getService().fixSourceTokenError();
    }

    public final boolean isHybridContainer(View view) {
        return BtmSDK.INSTANCE.getService().isHybridContainer(view);
    }
}
