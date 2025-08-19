package com.bytedance.android.ec.common.impl.sku.model;

import java.io.Serializable;

/* loaded from: classes53.dex */
public final class SkuLimit implements Serializable {
    public final long count;
    public final String toast;

    public final long getCount() {
        return this.count;
    }

    public final String getToast() {
        return this.toast;
    }

    public SkuLimit(long j, String str) {
        this.count = j;
        this.toast = str;
    }
}
