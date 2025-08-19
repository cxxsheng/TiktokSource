package com.byted.cast.linkcommon.cybergarage.xml;

/* loaded from: classes43.dex */
public enum ParserType {
    DEVICE("device"),
    SERVICE("service");

    public final String typeName;

    public String getTypeName() {
        return this.typeName;
    }

    ParserType(String str) {
        this.typeName = str;
    }
}
