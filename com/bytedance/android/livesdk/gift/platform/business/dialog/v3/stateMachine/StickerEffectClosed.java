package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class StickerEffectClosed extends GiftUIAction {
    public final String noticeText;

    public final String getNoticeText() {
        return this.noticeText;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StickerEffectClosed(String noticeText) {
        super(true, "StickerEffectClosed");
        Intrinsics.checkNotNullParameter(noticeText, "noticeText");
        this.noticeText = noticeText;
    }
}
