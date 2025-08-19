package com.byted.cast.common.bean;

/* loaded from: classes42.dex */
public enum BytecastBrowseType {
    ALL("all"),
    SELECTED("selected");

    public String value;

    public String getValue() {
        return this.value;
    }

    BytecastBrowseType(String str) {
        this.value = str;
    }
}
