package X;

import android.app.Activity;
import android.content.Context;
import com.bytedance.android.ec.core.slice.ectag.ECTagViewWrapper;
import com.bytedance.android.ecom.arch.slice.action.utils.DecorViewHelper;
import com.bytedance.android.ecom.arch.slice.debug.SlcDebug;
import com.bytedance.android.ecom.arch.slice.expr.SlcExprCacheManager;
import com.bytedance.android.ecom.arch.slice.expr.SlcExprContext;
import com.bytedance.android.ecom.arch.slice.render.context.SlcDisplayMetrics;
import com.bytedance.android.ecom.arch.slice.render.context.SlcRenderContext;
import com.bytedance.android.ecom.arch.slice.render.util.SlcOsUtils;
import com.bytedance.android.ecom.slice.ext.template.gecko.ISlcTemplateLoader;
import com.bytedance.android.ecom.slice.ext.template.gecko.SlcDefaultTemplateProvider;
import com.bytedance.android.ecom.slice.ext.template.gecko.SlcGeckoChannelPreloadInfo;
import com.bytedance.android.ecom.slice.ext.template.gecko.SlcGeckoTemplateMgr;
import com.ss.android.ugc.aweme.R;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zLT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1896600zLT {
    public static SlcRenderContext LIZ(Context context, SlcDisplayMetrics slcDisplayMetrics) {
        Intrinsics.checkNotNullParameter(context, "context");
        Activity activity = SlcOsUtils.getActivity(context);
        if (activity == null) {
            SlcDebug.assertNotPossible(null, AFLambdaS335S0000000_37.get$arr$(19));
            return null;
        }
        DecorViewHelper decorViewHelper = DecorViewHelper.INSTANCE;
        Object tag = decorViewHelper.decorView(activity).getTag(R.id.ryl);
        if (!(tag instanceof SlcRenderContext)) {
            tag = null;
        }
        SlcRenderContext slcRenderContext = (SlcRenderContext) tag;
        if (slcRenderContext == null) {
            if (!ECTagViewWrapper.f) {
                SlcGeckoTemplateMgr.initBiz$default(SlcGeckoTemplateMgr.INSTANCE, "native_ectag_template_loader_id", "ecom_pdp_card_template", C599240NVn.LIZIZ(context), new ALambdaS868S0100000_37(new SlcGeckoChannelPreloadInfo(CollectionsKt__CollectionsJVMKt.listOf(ECTagViewWrapper.d.getValue()), null, false), 5), null, 16, null);
                ECTagViewWrapper.f = true;
            }
            ISlcTemplateLoader pageLoader = SlcGeckoTemplateMgr.INSTANCE.getPageLoader("native_ectag_template_loader_id", "native_ectag_template_loader_id");
            SlcExprCacheManager exprCache = pageLoader.getExprCache();
            if (exprCache == null) {
                exprCache = new SlcExprCacheManager(1000);
            }
            slcRenderContext = new SlcRenderContext(context, "native_ectag", new SlcExprContext(exprCache));
            if (slcDisplayMetrics != null) {
                slcRenderContext.setDisplayMetrics(slcDisplayMetrics);
            }
            slcRenderContext.setTemplateProvider(new SlcDefaultTemplateProvider(pageLoader));
            slcRenderContext.setEnableLynxTypeface(true);
            decorViewHelper.setTag(activity, R.id.ryl, slcRenderContext);
        }
        return slcRenderContext;
    }
}
