package com.bytedance.android.bst.api.lynx;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public final class JsBridgeExposureData {
    public final String biz;
    public final String btm;
    public final String cardId;
    public final JSONObject data;
    public String eventName;
    public boolean exposureRepeatedly;
    public final String model;
    public final int uniqueId;

    private Object[] getObjects() {
        return new Object[]{this.btm, Integer.valueOf(this.uniqueId), this.cardId, this.biz, this.model, Boolean.valueOf(this.exposureRepeatedly), this.eventName, this.data};
    }

    public final JsBridgeExposureData copy(String str, int i, String str2, String str3, String str4, boolean z, String str5, JSONObject jSONObject) {
        return new JsBridgeExposureData(str, i, str2, str3, str4, z, str5, jSONObject);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof JsBridgeExposureData) {
            return CheckNpe.checkEqual(((JsBridgeExposureData) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("JsBridgeExposureData:%s,%s,%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final String getBiz() {
        return this.biz;
    }

    public final String getBtm() {
        return this.btm;
    }

    public final String getCardId() {
        return this.cardId;
    }

    public final JSONObject getData() {
        return this.data;
    }

    public final String getEventName() {
        return this.eventName;
    }

    public final boolean getExposureRepeatedly() {
        return this.exposureRepeatedly;
    }

    public final String getModel() {
        return this.model;
    }

    public final int getUniqueId() {
        return this.uniqueId;
    }

    public final void setEventName(String str) {
        this.eventName = str;
    }

    public final void setExposureRepeatedly(boolean z) {
        this.exposureRepeatedly = z;
    }

    public JsBridgeExposureData(String str, int i, String str2, String str3, String str4, boolean z, String str5, JSONObject jSONObject) {
        this.btm = str;
        this.uniqueId = i;
        this.cardId = str2;
        this.biz = str3;
        this.model = str4;
        this.exposureRepeatedly = z;
        this.eventName = str5;
        this.data = jSONObject;
    }
}
