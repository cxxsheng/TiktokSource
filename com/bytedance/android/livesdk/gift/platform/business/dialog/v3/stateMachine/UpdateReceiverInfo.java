package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

import com.bytedance.android.livesdk.gift.framework.base.TraceExclude;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

@TraceExclude
/* loaded from: classes39.dex */
public final class UpdateReceiverInfo implements GiftPanelEffect {
    public final JSONObject data;

    public final JSONObject getData() {
        return this.data;
    }

    public UpdateReceiverInfo(JSONObject data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.data = data;
    }
}
