package com.bytedance.android.ec.model;

import android.content.Context;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class BuyNowMonitorContext {
    public final WeakReference<Context> LIZ;
    public final String LIZIZ;
    public final Long LIZJ;

    public BuyNowMonitorContext() {
    }

    public final Long getClickBtnTime() {
        return this.LIZJ;
    }

    public final WeakReference<Context> getContext() {
        return this.LIZ;
    }

    public final String getExtra() {
        return this.LIZIZ;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BuyNowMonitorContext(Context context, String extra, long j) {
        this();
        Intrinsics.checkNotNullParameter(extra, "extra");
        this.LIZ = new WeakReference<>(context);
        this.LIZIZ = extra;
        this.LIZJ = Long.valueOf(j);
    }
}
