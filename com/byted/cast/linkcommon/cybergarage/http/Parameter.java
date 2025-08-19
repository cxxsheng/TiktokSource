package com.byted.cast.linkcommon.cybergarage.http;

/* loaded from: classes43.dex */
public class Parameter {
    public String name = "";
    public String value = "";

    public String getName() {
        return this.name;
    }

    public String getValue() {
        return this.value;
    }

    public Parameter() {
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setValue(String str) {
        this.value = str;
    }

    public Parameter(String str, String str2) {
        setName(str);
        setValue(str2);
    }
}
