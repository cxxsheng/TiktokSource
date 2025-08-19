package com.bytedance.android.ecom.arch.slice.render.cache;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes53.dex */
public final class DefaultViewManagerPool$putCacheViewManager$1 extends Lambda implements Function0<String> {
    public static final DefaultViewManagerPool$putCacheViewManager$1 INSTANCE = new DefaultViewManagerPool$putCacheViewManager$1();

    public DefaultViewManagerPool$putCacheViewManager$1() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ String invoke() {
        return "already in the pool!";
    }
}
