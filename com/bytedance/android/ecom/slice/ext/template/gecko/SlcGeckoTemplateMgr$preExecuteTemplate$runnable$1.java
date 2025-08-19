package com.bytedance.android.ecom.slice.ext.template.gecko;

import com.bytedance.android.ecom.arch.slice.expr.SlcExprCacheManager;
import com.bytedance.android.ecom.arch.slice.render.SlcElement;
import com.bytedance.android.ecom.arch.slice.render.preload.SlcExprPreloaderKt;
import com.bytedance.android.ecom.slice.ext.template.gecko.loader.SlcTemplateLoadContext;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.ALambdaS921S0100000_37;

/* loaded from: classes32.dex */
public final class SlcGeckoTemplateMgr$preExecuteTemplate$runnable$1 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ SlcElement a;
    public final /* synthetic */ SlcExprCacheManager b;
    public final /* synthetic */ SlcTemplateLoadContext c;

    public SlcGeckoTemplateMgr$preExecuteTemplate$runnable$1(SlcElement slcElement, SlcExprCacheManager slcExprCacheManager, SlcTemplateLoadContext slcTemplateLoadContext) {
        this.a = slcElement;
        this.b = slcExprCacheManager;
        this.c = slcTemplateLoadContext;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SlcExprPreloaderKt.LIZIZ(SlcGeckoTemplateMgr.INSTANCE.getExprContext(), this.a, this.b, new ALambdaS921S0100000_37(this, 24));
    }
}
