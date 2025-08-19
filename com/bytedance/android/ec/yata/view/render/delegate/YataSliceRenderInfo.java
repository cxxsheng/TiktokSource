package com.bytedance.android.ec.yata.view.render.delegate;

import android.content.Context;
import com.bytedance.android.ecom.arch.slice.expr.SlcExprCacheManager;
import com.bytedance.android.ecom.arch.slice.expr.SlcExprContext;
import com.bytedance.android.ecom.arch.slice.render.context.SlcRenderContext;
import com.bytedance.android.ecom.slice.ext.template.gecko.ISlcTemplateLoader;
import com.bytedance.android.ecom.slice.ext.template.gecko.SlcDefaultTemplateProvider;
import com.bytedance.android.ecom.slice.ext.template.gecko.SlcGeckoTemplateMgr;
import kotlin.jvm.JvmStatic;

/* loaded from: classes53.dex */
public final class YataSliceRenderInfo {
    public static final Companion Companion = new Companion();
    public boolean LIZ = true;
    public boolean LIZIZ = true;
    public final ISlcTemplateLoader LIZJ;
    public final SlcRenderContext LIZLLL;

    public final SlcRenderContext getSlcRenderContext() {
        return this.LIZLLL;
    }

    public final ISlcTemplateLoader getSlicePreloader() {
        return this.LIZJ;
    }

    public final void release() {
        this.LIZJ.release();
        this.LIZLLL.destroy();
    }

    public final void setAutoPreCreateTemplateViewOnYataInit(boolean z) {
        this.LIZIZ = z;
    }

    public final void setAutoReleaseWithYataInstance(boolean z) {
        this.LIZ = z;
    }

    public static final class Companion {
        @JvmStatic
        public final YataSliceRenderInfo create(Context context, String str) {
            return LIZ(context, context, str);
        }

        @JvmStatic
        public static YataSliceRenderInfo LIZ(Context context, Object obj, String str) {
            ISlcTemplateLoader pageLoader = SlcGeckoTemplateMgr.INSTANCE.getPageLoader(obj, str);
            SlcExprCacheManager exprCache = pageLoader.getExprCache();
            if (exprCache == null) {
                exprCache = new SlcExprCacheManager(1000);
            }
            SlcRenderContext slcRenderContext = new SlcRenderContext(context, str, new SlcExprContext(exprCache));
            slcRenderContext.setTemplateProvider(new SlcDefaultTemplateProvider(pageLoader));
            return new YataSliceRenderInfo(pageLoader, slcRenderContext);
        }
    }

    public YataSliceRenderInfo(ISlcTemplateLoader iSlcTemplateLoader, SlcRenderContext slcRenderContext) {
        this.LIZJ = iSlcTemplateLoader;
        this.LIZLLL = slcRenderContext;
    }
}
