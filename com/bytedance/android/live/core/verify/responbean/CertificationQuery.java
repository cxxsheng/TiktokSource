package com.bytedance.android.live.core.verify.responbean;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes25.dex */
public class CertificationQuery {

    @SerializedName("children_cert_token")
    public String childrenCertToken;

    @SerializedName("failed_reason")
    public String failedReason;

    @SerializedName("msg")
    public String message;

    @SerializedName("is_verified")
    public boolean passed;

    @SerializedName("prompts_type")
    public int promptsType;

    @SerializedName("sdk_verified")
    public boolean sdkVerified;

    @SerializedName("status_code")
    public int statusCode;

    @SerializedName("use_manual_verify")
    public boolean useManualVerify;

    public String getChildrenCertToken() {
        return this.childrenCertToken;
    }

    public String getFailedReason() {
        return this.failedReason;
    }

    public String getMessage() {
        return this.message;
    }

    public boolean getPassed() {
        return this.passed;
    }

    public int getPromptsType() {
        return this.promptsType;
    }

    public boolean getSdkVerified() {
        return this.sdkVerified;
    }

    public int getStatusCode() {
        return this.statusCode;
    }

    public boolean isUseManualVerify() {
        return this.useManualVerify;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CertificationQuery{statusCode=");
        sb.append(this.statusCode);
        sb.append(", message='");
        sb.append(this.message);
        sb.append('\'');
        sb.append(", passed=");
        sb.append(this.passed);
        sb.append(", failedReason='");
        sb.append(this.failedReason);
        sb.append('\'');
        sb.append(", useManualVerify=");
        sb.append(this.useManualVerify);
        sb.append(", promptsType=");
        sb.append(this.promptsType);
        sb.append(", sdkVerified=");
        sb.append(this.sdkVerified);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
