package com.bytedance.android.bcm.impl.model;

/* loaded from: classes47.dex */
public enum ParamType {
    UNDEFINED(0),
    ENUM(1),
    ID(2),
    NAME(3);

    public final int value;

    public final int getValue() {
        return this.value;
    }

    ParamType(int i) {
        this.value = i;
    }
}
