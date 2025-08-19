package com.bytedance.android.bcm.impl.model;

/* loaded from: classes47.dex */
public enum ValueType {
    UNDEFINED(0),
    INT(1),
    STRING(2);

    public final int value;

    public final int getValue() {
        return this.value;
    }

    ValueType(int i) {
        this.value = i;
    }
}
