package com.bytedance.android.live.base.model.message;

/* loaded from: classes51.dex */
public enum SummaryShowState {
    SummaryShowStateUnDefined(0),
    SummaryShowStateShow(1),
    SummaryShowStateHide(2);

    public final int value;

    public final int getValue() {
        return this.value;
    }

    SummaryShowState(int i) {
        this.value = i;
    }
}
