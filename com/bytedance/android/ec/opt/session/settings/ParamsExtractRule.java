package com.bytedance.android.ec.opt.session.settings;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes.dex */
public final class ParamsExtractRule implements Serializable {

    @SerializedName("add_common_params")
    public final Integer addCommonParams;

    @SerializedName("key_path")
    public final String keyPath;

    @SerializedName("redirect_name")
    public final String redirectName;

    @SerializedName("strategy")
    public final String strategy;

    public final Integer getAddCommonParams() {
        return this.addCommonParams;
    }

    public final String getKeyPath() {
        return this.keyPath;
    }

    public final String getRedirectName() {
        return this.redirectName;
    }

    public final String getStrategy() {
        return this.strategy;
    }

    public ParamsExtractRule() {
        this(null, null, "default", 0);
    }

    public ParamsExtractRule(String str, String str2, String str3, Integer num) {
        this.keyPath = str;
        this.redirectName = str2;
        this.strategy = str3;
        this.addCommonParams = num;
    }
}
