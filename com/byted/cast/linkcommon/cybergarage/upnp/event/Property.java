package com.byted.cast.linkcommon.cybergarage.upnp.event;

/* loaded from: classes43.dex */
public class Property {
    public String name = "";
    public String value = "";

    public String getName() {
        return this.name;
    }

    public String getValue() {
        return this.value;
    }

    public void setName(String str) {
        if (str == null) {
            str = "";
        }
        this.name = str;
    }

    public void setValue(String str) {
        if (str == null) {
            str = "";
        }
        this.value = str;
    }
}
