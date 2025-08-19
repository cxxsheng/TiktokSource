package com.bytedance.android.livesdk.asr;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class ASRResult implements Serializable {

    @SerializedName("err_code")
    public int errorCode;

    @SerializedName("result")
    public List<Result> result;

    @SerializedName("message")
    public String message = "";

    @SerializedName("code")
    public String code = "";

    @SerializedName("reqid")
    public String reqId = "";

    public static final class Result implements Serializable {

        @SerializedName("text")
        public String text = "";

        public final String getText() {
            return this.text;
        }

        public final void setText(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.text = str;
        }
    }

    public final String getCode() {
        return this.code;
    }

    public final int getErrorCode() {
        return this.errorCode;
    }

    public final String getMessage() {
        return this.message;
    }

    public final String getReqId() {
        return this.reqId;
    }

    public final List<Result> getResult() {
        return this.result;
    }

    public final void setErrorCode(int i) {
        this.errorCode = i;
    }

    public final void setResult(List<Result> list) {
        this.result = list;
    }

    public final void setCode(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.code = str;
    }

    public final void setMessage(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.message = str;
    }

    public final void setReqId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.reqId = str;
    }
}
