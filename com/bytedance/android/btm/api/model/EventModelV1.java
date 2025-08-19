package com.bytedance.android.btm.api.model;

import android.content.Context;
import com.bytedance.android.btm.api.BtmSDK;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes46.dex */
public final class EventModelV1 {
    public String category;
    public Context context;
    public JSONObject ext_json;
    public long ext_value;
    public boolean from_lancet;
    public boolean instant_only;
    public String label;
    public String tag;
    public long value;

    private Object[] getObjects() {
        return new Object[]{this.context, this.category, this.tag, this.label, Long.valueOf(this.value), Long.valueOf(this.ext_value), Boolean.valueOf(this.instant_only), this.ext_json, Boolean.valueOf(this.from_lancet)};
    }

    public final EventModelV1 copy(Context context, String str, String str2, String str3, long j, long j2, boolean z, JSONObject jSONObject, boolean z2) {
        return new EventModelV1(context, str, str2, str3, j, j2, z, jSONObject, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof EventModelV1) {
            return CheckNpe.checkEqual(((EventModelV1) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("EventModelV1:%s,%s,%s,%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final String getCategory() {
        return this.category;
    }

    public final Context getContext() {
        return this.context;
    }

    public final JSONObject getExt_json() {
        return this.ext_json;
    }

    public final long getExt_value() {
        return this.ext_value;
    }

    public final boolean getFrom_lancet() {
        return this.from_lancet;
    }

    public final boolean getInstant_only() {
        return this.instant_only;
    }

    public final String getLabel() {
        return this.label;
    }

    public final String getTag() {
        return this.tag;
    }

    public final long getValue() {
        return this.value;
    }

    public final String getEvent() {
        if (Intrinsics.areEqual(this.category, "event_v3")) {
            return this.tag;
        }
        return this.label;
    }

    public final void send() {
        BtmSDK.INSTANCE.getService().getAppLog().onEventV1(this);
    }

    public final void setCategory(String str) {
        this.category = str;
    }

    public final void setContext(Context context) {
        this.context = context;
    }

    public final void setExt_json(JSONObject jSONObject) {
        this.ext_json = jSONObject;
    }

    public final void setExt_value(long j) {
        this.ext_value = j;
    }

    public final void setFrom_lancet(boolean z) {
        this.from_lancet = z;
    }

    public final void setInstant_only(boolean z) {
        this.instant_only = z;
    }

    public final void setLabel(String str) {
        this.label = str;
    }

    public final void setTag(String str) {
        this.tag = str;
    }

    public final void setValue(long j) {
        this.value = j;
    }

    public EventModelV1(Context context, String str, String str2, String str3, long j, long j2, boolean z, JSONObject jSONObject, boolean z2) {
        this.context = context;
        this.category = str;
        this.tag = str2;
        this.label = str3;
        this.value = j;
        this.ext_value = j2;
        this.instant_only = z;
        this.ext_json = jSONObject;
        this.from_lancet = z2;
    }
}
