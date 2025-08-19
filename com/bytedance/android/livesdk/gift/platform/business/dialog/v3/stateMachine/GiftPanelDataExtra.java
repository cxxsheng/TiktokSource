package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class GiftPanelDataExtra {
    public final String logId;
    public final long pageDataForRoomId;
    public final int pageDataFrom;
    public final long pageDataUpdateTime;

    public final String getLogId() {
        return this.logId;
    }

    public final long getPageDataForRoomId() {
        return this.pageDataForRoomId;
    }

    public final int getPageDataFrom() {
        return this.pageDataFrom;
    }

    public final long getPageDataUpdateTime() {
        return this.pageDataUpdateTime;
    }

    public GiftPanelDataExtra() {
        this(0, 0L, -1L, "");
    }

    public GiftPanelDataExtra(int i, long j, long j2, String logId) {
        Intrinsics.checkNotNullParameter(logId, "logId");
        this.pageDataFrom = i;
        this.pageDataUpdateTime = j;
        this.pageDataForRoomId = j2;
        this.logId = logId;
    }
}
