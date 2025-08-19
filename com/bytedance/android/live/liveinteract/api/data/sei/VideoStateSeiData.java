package com.bytedance.android.live.liveinteract.api.data.sei;

import X.C0CKK;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes52.dex */
public class VideoStateSeiData implements C0CKK {

    @SerializedName("link_id")
    public String LIZ;

    @SerializedName("mode")
    public int LIZIZ;

    @SerializedName("sing_mode")
    public int LIZJ;

    @SerializedName("song_type")
    public int LIZLLL;

    @SerializedName("camera_open")
    public int LJ;

    @SerializedName("timestamp")
    public long LJFF;

    public final boolean LIZJ() {
        if (this.LIZJ == 1) {
            return true;
        }
        return false;
    }

    public final int LIZIZ() {
        if (this.LIZLLL == 0) {
            return this.LIZIZ;
        }
        return this.LIZJ;
    }

    public final JSONObject LJ() {
        String str = this.LIZ;
        return LIZ(this.LIZJ, this.LJ, this.LIZLLL, this.LJFF, str);
    }

    public final boolean LIZLLL() {
        if (this.LIZLLL == 0) {
            int i = this.LIZIZ;
            if (i != 1 && i != 2) {
                return false;
            }
            return true;
        }
        int i2 = this.LIZJ;
        if (i2 != 1 && i2 != 2) {
            return false;
        }
        return true;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoStateSei{linkId='");
        sb.append(this.LIZ);
        sb.append('\'');
        sb.append(", singMode=");
        sb.append(this.LIZJ);
        sb.append(", mode=");
        sb.append(this.LIZIZ);
        sb.append(", cameraOpen=");
        sb.append(this.LJ);
        sb.append(", timestamp=");
        sb.append(this.LJFF);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public static VideoStateSeiData createFromSeiString(String str, String str2, JSONObject jSONObject) {
        VideoStateSeiData videoStateSeiData = new VideoStateSeiData();
        new JSONObject();
        if (jSONObject == null) {
            jSONObject = new JSONObject(str);
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(str2);
        videoStateSeiData.LIZ = jSONObjectOptJSONObject.optString("link_id");
        videoStateSeiData.LJFF = jSONObjectOptJSONObject.optLong("timestamp");
        videoStateSeiData.LIZJ = jSONObjectOptJSONObject.optInt("sing_mode");
        videoStateSeiData.LIZIZ = jSONObjectOptJSONObject.optInt("mode");
        videoStateSeiData.LIZLLL = jSONObjectOptJSONObject.optInt("song_type");
        if (jSONObjectOptJSONObject.get("camera_open") instanceof Boolean) {
            videoStateSeiData.LJ = jSONObjectOptJSONObject.optBoolean("camera_open") ? 1 : 0;
            return videoStateSeiData;
        }
        videoStateSeiData.LJ = jSONObjectOptJSONObject.optInt("camera_open");
        return videoStateSeiData;
    }

    public static JSONObject LIZ(int i, int i2, int i3, long j, String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("link_id", str);
        if (i3 == 2) {
            jSONObject.put("mode", 1);
        } else {
            jSONObject.put("mode", i);
        }
        jSONObject.put("sing_mode", i);
        jSONObject.put("camera_open", i2);
        jSONObject.put("timestamp", j);
        jSONObject.put("song_type", i3);
        return jSONObject;
    }
}
