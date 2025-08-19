package com.bytedance.android.ec.model.response;

import X.C623610ORg;
import X.C623700ORp;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Map;

/* loaded from: classes7.dex */
public final class ExtendInfoContent implements Serializable {
    public static final C623700ORp Companion = new Object() { // from class: X.0ORp
    };

    @SerializedName("duration")
    public final long duration = 5000;

    @SerializedName("event_param")
    public Map<String, String> eventParam;

    @SerializedName("table")
    public final ExtendInfoTable table;

    @SerializedName("track")
    public final C623610ORg trackInfo;

    @SerializedName("type")
    public final int type;

    public final long getDuration() {
        return this.duration;
    }

    public final Map<String, String> getEventParam() {
        return this.eventParam;
    }

    public final ExtendInfoTable getTable() {
        return this.table;
    }

    public final C623610ORg getTrackInfo() {
        return this.trackInfo;
    }

    public final int getType() {
        return this.type;
    }

    public final void setEventParam(Map<String, String> map) {
        this.eventParam = map;
    }
}
