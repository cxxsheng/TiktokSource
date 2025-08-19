package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public abstract class GiftUIAction extends GiftAction {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GiftUIAction(boolean z, String tag) {
        super(z, tag, System.currentTimeMillis());
        Intrinsics.checkNotNullParameter(tag, "tag");
    }
}
