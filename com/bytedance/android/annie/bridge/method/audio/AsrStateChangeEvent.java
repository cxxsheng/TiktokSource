package com.bytedance.android.annie.bridge.method.audio;

import com.bytedance.android.annie.bridge.method.abs.IResultCode;
import com.google.gson.annotations.SerializedName;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes46.dex */
public final class AsrStateChangeEvent {

    @SerializedName("type")
    public Type LIZ;

    @SerializedName("textMsg")
    public String LIZIZ;

    @SerializedName("isConnected")
    public Boolean LIZJ;

    public enum Type implements IResultCode {
        Started(100),
        GetResulted(101),
        Finished(102),
        Failed(103),
        WebSocketStateChanged(104),
        GetPartialResulted(105),
        GetAudioFile(106);

        public final int value;

        @Override // com.bytedance.android.annie.bridge.method.abs.IResultCode
        public int getCode() {
            return this.value;
        }

        public final int getValue() {
            return this.value;
        }

        Type(int i) {
            this.value = i;
        }
    }

    public final JSONObject LIZLLL() throws JSONException {
        Integer numValueOf;
        JSONObject jSONObject = new JSONObject();
        Type type = this.LIZ;
        if (type != null) {
            numValueOf = Integer.valueOf(type.getCode());
        } else {
            numValueOf = null;
        }
        jSONObject.put("type", numValueOf);
        jSONObject.put("textMsg", this.LIZIZ);
        jSONObject.put("isConnected", this.LIZJ);
        return jSONObject;
    }

    public final void LIZ(Boolean bool) {
        this.LIZJ = bool;
    }

    public final void LIZIZ(String str) {
        this.LIZIZ = str;
    }

    public final void LIZJ(Type type) {
        this.LIZ = type;
    }
}
