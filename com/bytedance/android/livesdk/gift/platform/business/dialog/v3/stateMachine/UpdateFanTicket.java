package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

import com.bytedance.android.livesdk.gift.framework.base.TraceExclude;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

@TraceExclude
/* loaded from: classes27.dex */
public final class UpdateFanTicket extends GiftRepoAction {
    public final JSONObject data;

    public final JSONObject getData() {
        return this.data;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UpdateFanTicket(JSONObject data) {
        super("UpdateFanTicket");
        Intrinsics.checkNotNullParameter(data, "data");
        this.data = data;
    }
}
