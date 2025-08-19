package com.byted.cast.linkcommon.cybergarage.xml;

/* loaded from: classes43.dex */
public class Attribute {
    public String name;
    public String value;

    public String getName() {
        return this.name;
    }

    public String getValue() {
        return this.value;
    }

    public Attribute() {
        this.name = "";
        this.value = "";
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setValue(String str) {
        this.value = str;
    }

    public Attribute(Attribute attribute) {
        this();
        set(attribute);
    }

    public void set(Attribute attribute) {
        setName(attribute.getName());
        setValue(attribute.getValue());
    }

    public Attribute(String str, String str2) {
        this();
        setName(str);
        setValue(str2);
    }
}
