package cn.ever.cloud.network.entity;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes49.dex */
public class NResponse {

    @SerializedName("code")
    public int code;

    @SerializedName("message")
    public String message;

    @SerializedName("timestamp")
    public long timestamp;

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer("NResponse{detailMessage='");
        stringBuffer.append(this.message);
        stringBuffer.append("', code=");
        stringBuffer.append(this.code);
        stringBuffer.append(", timestamp=");
        stringBuffer.append(this.timestamp);
        stringBuffer.append('}');
        return stringBuffer.toString();
    }
}
