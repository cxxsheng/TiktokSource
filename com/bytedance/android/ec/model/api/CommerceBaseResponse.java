package com.bytedance.android.ec.model.api;

import X.C0D4V;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes53.dex */
public class CommerceBaseResponse implements Serializable {
    public static final C0D4V Companion = new Object() { // from class: X.0D4V
    };
    public Long ecNetRequestEnd;

    @SerializedName("status_code")
    public int statusCode;
    public Object ttNetExtraInfo;

    @SerializedName("message")
    public String message = "";

    @SerializedName("status_msg")
    public String statusMsg = "";

    public final Long getEcNetRequestEnd() {
        return this.ecNetRequestEnd;
    }

    public final String getMessage() {
        return this.message;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public final String getStatusMsg() {
        return this.statusMsg;
    }

    public final Object getTtNetExtraInfo() {
        return this.ttNetExtraInfo;
    }

    public final void setEcNetRequestEnd(Long l) {
        this.ecNetRequestEnd = l;
    }

    public final void setMessage(String str) {
        this.message = str;
    }

    public final void setStatusCode(int i) {
        this.statusCode = i;
    }

    public final void setStatusMsg(String str) {
        this.statusMsg = str;
    }

    public final void setTtNetExtraInfo(Object obj) {
        this.ttNetExtraInfo = obj;
    }
}
