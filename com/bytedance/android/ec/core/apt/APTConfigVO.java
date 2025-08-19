package com.bytedance.android.ec.core.apt;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes45.dex */
public final class APTConfigVO implements Serializable {

    @SerializedName("apt_event_keys")
    public List<String> eventKeys = CollectionsKt__CollectionsKt.emptyList();

    @SerializedName("apt_max_store_count")
    public Integer maxCount = 10;

    @SerializedName("ecom_apt_testcase")
    public final String ecomAptTestcase = "https://lf-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/10996/gecko/resource/ecom_apt_testcase/apt_checker.js";

    @SerializedName("switcher")
    public final Integer switcher = 0;

    public final String getEcomAptTestcase() {
        return this.ecomAptTestcase;
    }

    public final List<String> getEventKeys() {
        return this.eventKeys;
    }

    public final Integer getMaxCount() {
        return this.maxCount;
    }

    public final Integer getSwitcher() {
        return this.switcher;
    }

    public final void setEventKeys(List<String> list) {
        this.eventKeys = list;
    }

    public final void setMaxCount(Integer num) {
        this.maxCount = num;
    }
}
