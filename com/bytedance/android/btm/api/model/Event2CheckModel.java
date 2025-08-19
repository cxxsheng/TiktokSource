package com.bytedance.android.btm.api.model;

import org.json.JSONObject;

/* loaded from: classes47.dex */
public final class Event2CheckModel {
    public final String event;
    public final JSONObject ext_json;

    public final String getEvent() {
        return this.event;
    }

    public final JSONObject getExt_json() {
        return this.ext_json;
    }

    public Event2CheckModel(EventModelV1 eventModelV1) {
        String event = eventModelV1.getEvent();
        this.event = event == null ? "null" : event;
        this.ext_json = eventModelV1.getExt_json();
    }
}
