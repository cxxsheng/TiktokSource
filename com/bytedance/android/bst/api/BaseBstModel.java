package com.bytedance.android.bst.api;

import com.bytedance.android.bst.api.paramscheck.IParamsCheckLogger;
import java.util.HashMap;

/* loaded from: classes47.dex */
public abstract class BaseBstModel {
    public final String biz;
    public final transient HashMap<String, Object> extraInfo = new HashMap<>();
    public final String key;

    public abstract boolean checkValid(IParamsCheckLogger iParamsCheckLogger);

    public abstract BaseBstModel copy();

    public abstract String getTag();

    public final String getBiz() {
        return this.biz;
    }

    public final HashMap<String, Object> getExtraInfo() {
        return this.extraInfo;
    }

    public final String getKey() {
        return this.key;
    }

    public final BaseBstModel deepCopy$api_cnRelease() {
        BaseBstModel baseBstModelCopy = copy();
        baseBstModelCopy.extraInfo.putAll(this.extraInfo);
        return baseBstModelCopy;
    }

    public BaseBstModel(String str, String str2) {
        this.biz = str;
        this.key = str2;
    }
}
