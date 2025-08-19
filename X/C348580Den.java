package X;

import android.net.Uri;
import android.view.Choreographer;
import com.bytedance.android.ec.adapter.api.IAdapterService;
import com.bytedance.android.ec.adapter.api.browser.IExternalHybridServiceAdapter;
import com.bytedance.android.ec.base.service.ECServiceManager;
import com.bytedance.android.ec.common.impl.sku.SkuViewModel;
import com.bytedance.android.ec.common.impl.sku.model.SkuInfoVO;
import com.bytedance.android.ec.model.sku.OrderComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0Den, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C348580Den {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZJ(SkuViewModel viewModel) {
        String h5Url;
        OrderComponent orderComponent;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        SkuInfoVO value = viewModel.a.getValue();
        if ((value == null || (orderComponent = value.getOrderComponent()) == null || (h5Url = orderComponent.getOrderUrl()) == null) && (h5Url = viewModel.b.getH5Url()) == null) {
            h5Url = "";
        }
        if (!StringsKt__StringsKt.contains$default((CharSequence) h5Url, (CharSequence) "webcast_webview", false, 2, (Object) null)) {
            return null;
        }
        return h5Url;
    }

    public static void LIZ(SkuViewModel skuViewModel, QContext qContext) {
        try {
            String strLIZJ = LIZJ(skuViewModel);
            if (strLIZJ != null && strLIZJ.length() != 0) {
                IExternalHybridServiceAdapter iExternaHybridService = ((IAdapterService) ECServiceManager.INSTANCE.getService(IAdapterService.class)).getIExternaHybridService();
                String strLIZIZ = LIZIZ(1, strLIZJ, skuViewModel.b.isLiveSkuCheck());
                if (iExternaHybridService != null) {
                    iExternaHybridService.prerenderAnnieWithSchema(qContext.context(), strLIZIZ, "webcast", 600, "onidle", null);
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.com.im.sk.ut.sku13", "doinbuynowh5pre1ren", "java/lang/Throwable", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(th);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.0Dfa] */
    public static void LIZLLL(final SkuViewModel viewModel, final QContext qContext) {
        String queryParameter;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(qContext, "qContext");
        try {
            queryParameter = Uri.parse(LIZJ(viewModel)).getQueryParameter("prerender_type");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.com.im.sk.ut.sku13", "gh5buynowpre1renty", "java/lang/Throwable", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(th);
            queryParameter = "0";
        }
        if (queryParameter == null) {
            return;
        }
        switch (queryParameter.hashCode()) {
            case 49:
                if (queryParameter.equals(ProfileManager.VERSION)) {
                    LIZ(viewModel, qContext);
                    break;
                }
                break;
            case 50:
                if (queryParameter.equals("2")) {
                    Choreographer.getInstance().postFrameCallback(new ChoreographerFrameCallbackC349050DfY(new C349120Dff(new Runnable() { // from class: X.0Dfa
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C348580Den.LIZ(viewModel, qContext);
                        }
                    })));
                    break;
                }
                break;
            case 51:
                if (queryParameter.equals("3")) {
                    Runnable runnable = new Runnable() { // from class: X.0Dfb
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C348580Den.LIZ(viewModel, qContext);
                        }
                    };
                    viewModel.getClass();
                    viewModel.R4.add(runnable);
                    break;
                }
                break;
        }
    }

    public static String LIZIZ(int i, String url, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(url, "url");
        if (z) {
            str = "buy_now_yata_pre_render_live";
        } else {
            str = "buy_now_yata_pre_render_pdp";
        }
        return C028Z.LIZIZ(C028Z.LIZIZ(url, "prerender_cache_key", str), "is_pre_render", String.valueOf(i));
    }
}
