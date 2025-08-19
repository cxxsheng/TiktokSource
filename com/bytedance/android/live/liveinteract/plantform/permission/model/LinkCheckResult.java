package com.bytedance.android.live.liveinteract.plantform.permission.model;

import com.bytedance.android.livesdk.chatroom.model.interact.IUpdateLinkTypeResponse;

/* loaded from: classes52.dex */
public final class LinkCheckResult {
    public final IUpdateLinkTypeResponse LIZ;

    public final IUpdateLinkTypeResponse getUpdateLinkResponse() {
        return this.LIZ;
    }

    public LinkCheckResult(IUpdateLinkTypeResponse iUpdateLinkTypeResponse) {
        this.LIZ = iUpdateLinkTypeResponse;
    }
}
