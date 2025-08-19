package com.bytedance.android.ec.window.base.common.param;

import java.io.Serializable;

/* loaded from: classes7.dex */
public final class WindowAccountParam implements Serializable {
    public String secUserId;
    public String userId;

    public final String getSecUserId() {
        return this.secUserId;
    }

    public final String getUserId() {
        return this.userId;
    }

    public final void setSecUserId(String str) {
        this.secUserId = str;
    }

    public final void setUserId(String str) {
        this.userId = str;
    }
}
