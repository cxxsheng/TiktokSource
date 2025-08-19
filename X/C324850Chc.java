package X;

import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.ecom.arch.slice.DefaultSlcTemplateStore;
import com.bytedance.android.ecom.arch.slice.SlcContext;
import com.bytedance.android.ecom.arch.slice.action.ActionContext;
import com.bytedance.android.ecom.arch.slice.adapter.SlcAdapterHelper;
import com.bytedance.android.ecom.arch.slice.expr.SlcExprCacheManager;
import com.bytedance.android.ecom.arch.slice.expr.SlcExprContext;
import com.bytedance.android.ecom.slice.ext.template.gecko.ISlcTemplateLoader;
import com.bytedance.android.ecom.slice.ext.template.gecko.SlcGeckoTemplateMgr;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Chc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C324850Chc {
    public final AnchorV4VM LIZ;
    public final SlcContext LIZIZ;
    public final ISlcTemplateLoader LIZJ;

    public C324850Chc(FragmentActivity activity, AnchorV4VM viewModel, ActionContext actionContext) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.LIZ = viewModel;
        ISlcTemplateLoader pageLoader = SlcGeckoTemplateMgr.INSTANCE.getPageLoader(activity, "pdp");
        this.LIZJ = pageLoader;
        SlcAdapterHelper slcAdapterHelper = new SlcAdapterHelper(1000);
        SlcExprContext slcExprContext = new SlcExprContext(new SlcExprCacheManager(1000));
        FragmentManager supportFragmentManager = activity.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        ActionContext actionContext2 = new ActionContext(activity, supportFragmentManager, new C331300Cs1(activity, viewModel));
        ActionContext.Companion.setActionContext(activity, actionContext2);
        if (actionContext != null) {
            actionContext2.LIZ.putAll(actionContext.LIZ);
        }
        actionContext2.registerCustomActionHandler("PDPSliceUpdate", new ALambdaS838S0100000_7(this, 465));
        actionContext2.registerCustomActionHandler("PdpGallerySelectItem", new ALambdaS838S0100000_7(this, 466));
        SlcContext slcContext = new SlcContext(activity, null, actionContext2, slcAdapterHelper, "pdp", slcExprContext, new DefaultSlcTemplateStore(), null, 128, null);
        slcContext.setFrescoFadeDuration(0);
        if (pageLoader != null) {
            slcContext.setSlicePreloaded(pageLoader);
        } else {
            slcContext.setEnableGeckoPreload(true);
        }
        this.LIZIZ = slcContext;
    }
}
