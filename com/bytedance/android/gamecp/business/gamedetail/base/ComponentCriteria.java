package com.bytedance.android.gamecp.business.gamedetail.base;

import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class ComponentCriteria implements Serializable {

    @SerializedName("required_nodes")
    public List<String> tabList;

    @SerializedName("component_id")
    public String id = "";

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String extra = "";

    @SerializedName("offset")
    public Integer offset = 0;

    @SerializedName("size")
    public Integer size = 0;

    public String toString() {
        String json = GsonProtectorUtils.toJson(new Gson(), this);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }
}
