package com.bytedance.android.ec.adapter.api.model.msg;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public abstract class AbsECLiveMessage {
    public final int LIZ = 1;

    public abstract String getActionType();

    public Function1<JSONObject, Unit> getCallback() {
        return null;
    }

    public abstract JSONObject getExtra();

    public final int getBusinessType() {
        return this.LIZ;
    }
}
