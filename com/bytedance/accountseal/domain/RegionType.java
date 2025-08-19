package com.bytedance.accountseal.domain;

/* loaded from: classes14.dex */
public enum RegionType {
    REGION_CN("cn"),
    REGION_SINGAPOER("sg"),
    REGION_USA_EAST("va"),
    REGION_BOE("boe");

    public final String region;

    public final String getRegion() {
        return this.region;
    }

    RegionType(String str) {
        this.region = str;
    }
}
