package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class ShowHonorWebView implements GiftPanelEffect {
    public final String honorLevelUrl;

    public final String getHonorLevelUrl() {
        return this.honorLevelUrl;
    }

    public ShowHonorWebView(String honorLevelUrl) {
        Intrinsics.checkNotNullParameter(honorLevelUrl, "honorLevelUrl");
        this.honorLevelUrl = honorLevelUrl;
    }
}
