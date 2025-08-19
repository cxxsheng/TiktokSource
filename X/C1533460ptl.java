package X;

import Y.AObjectS510S0100000_31;
import android.content.Context;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.base.container.IContainer;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.ies.bullet.service.base.IErrorView;
import com.bytedance.ies.bullet.service.base.ILoadingView;
import com.bytedance.ies.bullet.service.base.IViewService;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.ies.bullet.service.sdk.param.StringParam;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ptl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1533460ptl {
    public static View LIZ(IContainer container) {
        String bid;
        Context systemContext;
        IErrorView iErrorViewCreateErrorView;
        View view;
        Intrinsics.checkNotNullParameter(container, "container");
        ISchemaData currentSchema = container.getCurrentSchema();
        if (currentSchema != null) {
            if (Intrinsics.areEqual(new StringParam(currentSchema, "error_page_style", null).getValue(), "host")) {
                HybridLogger.INSTANCE.getClass();
                HybridLogger.LIZIZ("CustomViewUtil", "use host theme to create error view", null, null);
                bid = "default_bid";
            } else {
                HybridLogger.INSTANCE.getClass();
                HybridLogger.LIZIZ("CustomViewUtil", "use custom theme to create error view", null, null);
                bid = container.getBid();
            }
            String viewType = container.getViewType();
            IViewService iViewService = (IViewService) ServiceCenter.Companion.instance().get(bid, IViewService.class);
            if (iViewService != null && (systemContext = container.getSystemContext()) != null && (iErrorViewCreateErrorView = iViewService.createErrorView(systemContext, viewType)) != null && (view = iErrorViewCreateErrorView.getView(new AObjectS510S0100000_31(container, 0), new AObjectS510S0100000_31(container, 1))) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, iViewService.getErrorViewLayoutParams(viewType));
                return view;
            }
        }
        return null;
    }

    public static View LIZIZ(IContainer container) {
        String bid;
        Context systemContext;
        ILoadingView iLoadingViewCreateLoadingView;
        View view;
        Intrinsics.checkNotNullParameter(container, "container");
        ISchemaData currentSchema = container.getCurrentSchema();
        if (currentSchema != null) {
            if (Intrinsics.areEqual(new StringParam(currentSchema, "loading_style", null).getValue(), "host")) {
                HybridLogger.INSTANCE.getClass();
                HybridLogger.LIZIZ("CustomViewUtil", "use host theme to create loading view", null, null);
                bid = "default_bid";
            } else {
                HybridLogger.INSTANCE.getClass();
                HybridLogger.LIZIZ("CustomViewUtil", "use custom theme to create loading view", null, null);
                bid = container.getBid();
            }
            String viewType = container.getViewType();
            IViewService iViewService = (IViewService) ServiceCenter.Companion.instance().get(bid, IViewService.class);
            if (iViewService != null && (systemContext = container.getSystemContext()) != null && (iLoadingViewCreateLoadingView = iViewService.createLoadingView(systemContext, viewType)) != null && (view = iLoadingViewCreateLoadingView.getView()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, iViewService.getLoadingViewLayoutParams(viewType));
                return view;
            }
        }
        return null;
    }
}
