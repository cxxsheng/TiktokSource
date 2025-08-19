package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class OpenGiftBuffGroupConfirmDialog implements GiftPanelEffect {
    public final long giftId;
    public final int groupCount;
    public final String hintText;
    public final int position;
    public final FirstSendType sendCheck;
    public final long totalDiamond;

    public final long getGiftId() {
        return this.giftId;
    }

    public final int getGroupCount() {
        return this.groupCount;
    }

    public final String getHintText() {
        return this.hintText;
    }

    public final int getPosition() {
        return this.position;
    }

    public final FirstSendType getSendCheck() {
        return this.sendCheck;
    }

    public final long getTotalDiamond() {
        return this.totalDiamond;
    }

    public OpenGiftBuffGroupConfirmDialog(long j, int i, long j2, int i2, String str, FirstSendType sendCheck) {
        Intrinsics.checkNotNullParameter(sendCheck, "sendCheck");
        this.totalDiamond = j;
        this.groupCount = i;
        this.giftId = j2;
        this.position = i2;
        this.hintText = str;
        this.sendCheck = sendCheck;
    }
}
