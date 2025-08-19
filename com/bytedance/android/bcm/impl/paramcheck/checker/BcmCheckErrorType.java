package com.bytedance.android.bcm.impl.paramcheck.checker;

/* loaded from: classes47.dex */
public enum BcmCheckErrorType {
    UNNEEDED_PARAM("unneeded_param", "多传"),
    MISS_PARAM("miss_param", "少传"),
    TYPE_ERROR("illegal_type", "类型错误"),
    VALUE_ERROR("illegal_value", "值错误");

    public final String errorTip;
    public final String value;

    public final String getErrorTip() {
        return this.errorTip;
    }

    public final String getValue() {
        return this.value;
    }

    BcmCheckErrorType(String str, String str2) {
        this.value = str;
        this.errorTip = str2;
    }
}
