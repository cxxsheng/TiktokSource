package com.bytedance.android.ecom.arch.slice.expr;

import X.C1896150zKk;

/* loaded from: classes32.dex */
public final class SlcExprCacheManager {
    public final C1896150zKk cacheManager;

    public final C1896150zKk getCacheManager$slice_render_release() {
        return this.cacheManager;
    }

    public SlcExprCacheManager() {
        this(1000);
    }

    public SlcExprCacheManager(int i) {
        this.cacheManager = new C1896150zKk(i);
    }
}
