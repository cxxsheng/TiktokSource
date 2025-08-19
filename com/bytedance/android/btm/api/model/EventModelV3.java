package com.bytedance.android.btm.api.model;

import com.bytedance.android.btm.api.BtmSDK;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import org.json.JSONObject;

/* loaded from: classes46.dex */
public final class EventModelV3 {
    public String event;
    public JSONObject params;

    private Object[] getObjects() {
        return new Object[]{this.event, this.params};
    }

    public final EventModelV3 copy(String str, JSONObject jSONObject) {
        return new EventModelV3(str, jSONObject);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof EventModelV3) {
            return CheckNpe.checkEqual(((EventModelV3) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("EventModelV3:%s,%s", getObjects());
    }

    public final String getEvent() {
        return this.event;
    }

    public final JSONObject getParams() {
        return this.params;
    }

    public final void send() {
        BtmSDK.INSTANCE.getService().getAppLog().onEventV3(this);
    }

    public final void setEvent(String str) {
        this.event = str;
    }

    public final void setParams(JSONObject jSONObject) {
        this.params = jSONObject;
    }

    public EventModelV3(String str, JSONObject jSONObject) {
        this.event = str;
        this.params = jSONObject;
    }
}
