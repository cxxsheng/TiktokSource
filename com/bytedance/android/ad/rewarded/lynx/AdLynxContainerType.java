package com.bytedance.android.ad.rewarded.lynx;

/* loaded from: classes37.dex */
public enum AdLynxContainerType {
    AD_ITEM_CONTAINER("ad_item_container"),
    DRAW_EXTRA_CONTAINER("draw_extra_container");

    public final String desc;

    public final String getDesc() {
        return this.desc;
    }

    AdLynxContainerType(String str) {
        this.desc = str;
    }
}
