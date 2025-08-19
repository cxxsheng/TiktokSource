package com.bytedance.android.ecom.slice.ext.template.gecko;

import com.bytedance.android.ecom.arch.slice.expr.SlcExprCacheManager;
import com.bytedance.android.ecom.arch.slice.render.SlcCreateViewInfo;
import com.bytedance.android.ecom.arch.slice.render.SlcTemplateViewInfo;
import com.bytedance.android.ecom.arch.slice.render.context.SlcRenderContext;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes53.dex */
public interface ISlcTemplateLoader {
    void LIZ(SlcCreateViewInfo slcCreateViewInfo, Map<String, ? extends Object> map, Function2<? super SlcTemplateLoadResult, ? super SlcTemplateViewInfo, Unit> function2);

    void cancelPreRender();

    SlcExprCacheManager getExprCache();

    void preCreateTemplateView(SlcRenderContext slcRenderContext);

    void release();
}
