package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public abstract class GiftRepoAction extends GiftAction {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GiftRepoAction(String tag) {
        super(true, tag, System.currentTimeMillis());
        Intrinsics.checkNotNullParameter(tag, "tag");
    }
}
