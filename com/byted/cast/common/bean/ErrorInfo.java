package com.byted.cast.common.bean;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* loaded from: classes40.dex */
public class ErrorInfo {

    @SerializedName("code")
    public int code;

    @SerializedName(MiPushMessage.KEY_MESSAGE_ID)
    public String messageId;

    @SerializedName("msg")
    public String msg;

    @SerializedName("type")
    public String type;

    public int getCode() {
        return this.code;
    }

    public String getMessageId() {
        return this.messageId;
    }

    public String getMsg() {
        return this.msg;
    }

    public String getType() {
        return this.type;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ErrorInfo{type=");
        sb.append(this.type);
        sb.append(", code=");
        sb.append(this.code);
        sb.append(", msg=");
        sb.append(this.msg);
        sb.append(", messageId=");
        sb.append(this.messageId);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void setCode(int i) {
        this.code = i;
    }

    public void setMessageId(String str) {
        this.messageId = str;
    }

    public void setMsg(String str) {
        this.msg = str;
    }

    public void setType(String str) {
        this.type = str;
    }
}
