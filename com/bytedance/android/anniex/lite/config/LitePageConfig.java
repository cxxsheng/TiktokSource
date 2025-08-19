package com.bytedance.android.anniex.lite.config;

import android.net.Uri;
import com.bytedance.ies.bullet.service.base.api.UIShowConfig;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS159S1200000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class LitePageConfig {
    public final Lazy LIZ;

    public LitePageConfig(String bid, Uri uri, UIShowConfig uiShowConfig) {
        Intrinsics.checkNotNullParameter(bid, "bid");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(uiShowConfig, "uiShowConfig");
        this.LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS159S1200000_31(bid, uri, uiShowConfig, 0));
    }
}
