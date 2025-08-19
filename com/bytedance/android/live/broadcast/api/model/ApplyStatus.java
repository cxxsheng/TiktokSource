package com.bytedance.android.live.broadcast.api.model;

/* loaded from: classes25.dex */
public enum ApplyStatus {
    Unknow(0),
    CanNotApply(1),
    CanApply(2),
    Submitted(3),
    AlreadyHasPermission(99);

    public int code;

    ApplyStatus(int i) {
        this.code = i;
    }
}
