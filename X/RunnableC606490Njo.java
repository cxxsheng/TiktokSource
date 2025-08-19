package X;

import android.R;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import androidx.lifecycle.Lifecycle;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.web.AnnieXWebKit;
import com.bytedance.android.ec.host.api.hybrid.IECAnnieXComponent;
import com.bytedance.android.ec.host.api.hybrid.IECAnnieXHostService;
import com.bytedance.android.ec.host.api.service.IECHostService;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import com.bytedance.ies.bullet.service.base.web.IWebKitService;
import com.bytedance.ies.bullet.service.base.web.IWebViewDelegate;
import com.bytedance.ies.bullet.service.base.web.WebViewDelegateConfig;
import com.bytedance.ies.bullet.service.webkit.WebKitService;
import com.bytedance.ies.bullet.service.webkit.WebViewDelegate;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0Njo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class RunnableC606490Njo implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C606480Njn a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;

    public RunnableC606490Njo(C606480Njn c606480Njn, String str, String str2) {
        this.a = c606480Njn;
        this.b = str;
        this.c = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        IECAnnieXHostService eCAnnieXHostService;
        View implView;
        int height = this.a.getView().getHeight();
        Map mapLIZIZ = C606130NjE.LIZIZ(this.a.T(), null, null);
        String str = this.b;
        if (str != null) {
            mapLIZIZ = MapsKt__MapsKt.plus(mapLIZIZ, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("init_data", str)));
        }
        this.a.getClass();
        Map<String, ? extends Object> mapPlus = MapsKt__MapsKt.plus(mapLIZIZ, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("open_time", Long.valueOf(System.currentTimeMillis()))));
        IECHostService iECHostService = (IECHostService) ECSdk.INSTANCE.getService(IECHostService.class);
        if (iECHostService != null && (eCAnnieXHostService = iECHostService.getECAnnieXHostService()) != null) {
            C606480Njn c606480Njn = this.a;
            String str2 = this.c;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ecom_window_");
            sb.append(System.currentTimeMillis());
            String strRelease = StringBuilderCache.release(sb);
            AnnieXWebKit annieXWebKit = new AnnieXWebKit(new WebKitService() { // from class: X.0hqO
                @Override // com.bytedance.ies.bullet.service.webkit.WebKitService, com.bytedance.ies.bullet.service.base.web.IWebKitService
                public final IWebViewDelegate createWebDelegate(final WebViewDelegateConfig config) {
                    Intrinsics.checkNotNullParameter(config, "config");
                    return new WebViewDelegate(this, config) { // from class: X.0phI
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(this, config);
                            Intrinsics.checkNotNullParameter(this, "webKitService");
                            Intrinsics.checkNotNullParameter(config, "config");
                        }

                        @Override // com.bytedance.ies.bullet.service.webkit.WebViewDelegate, com.bytedance.ies.bullet.service.base.web.IWebViewDelegate
                        public final IWebViewDelegate createWebView(Context context, String str3) throws JSONException {
                            Intrinsics.checkNotNullParameter(context, "context");
                            setWebView(new C1EUC(context, null, R.attr.webViewStyle));
                            return this;
                        }

                        @Override // com.bytedance.ies.bullet.service.webkit.WebViewDelegate, com.bytedance.ies.bullet.service.base.web.IWebViewDelegate
                        public final WebView provideWebView(Context context, String str3) throws JSONException {
                            Intrinsics.checkNotNullParameter(context, "context");
                            IWebKitService iWebKitService = (IWebKitService) ServiceCenter.Companion.instance().get("webcast", IWebKitService.class);
                            if (iWebKitService != null) {
                                IWebKitService.DefaultImpls.init$default(iWebKitService, context, null, 2, null);
                            }
                            C1EUC c1euc = new C1EUC(context, null, R.attr.webViewStyle);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_bullet_lancet_SSWebViewLancet_setNoNullWebViewClient_com_bytedance_ies_security_lancet_web_WebViewCSRFLancet_setWebViewClient(c1euc, this.LIZJ);
                            c1euc.setWebChromeClient(this.LIZLLL);
                            return c1euc;
                        }
                    };
                }
            }, "webcast");
            c606480Njn.i = annieXWebKit;
            eCAnnieXHostService.LIZLLL(strRelease, annieXWebKit);
            Context context = c606480Njn.getView().getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            IECAnnieXComponent iECAnnieXComponentCreateAnnieXWebComponent = eCAnnieXHostService.createAnnieXWebComponent(context, str2, mapPlus, null, c606480Njn.h, strRelease, null);
            if (c606480Njn.d.getLifecycle().getCurrentState().compareTo(Lifecycle.State.RESUMED) >= 0) {
                annieXWebKit.onShow();
            }
            if (iECAnnieXComponentCreateAnnieXWebComponent != null && (implView = iECAnnieXComponentCreateAnnieXWebComponent.getImplView()) != null) {
                C606480Njn c606480Njn2 = this.a;
                implView.setLayerType(1, null);
                View view = c606480Njn2.getView();
                Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
                ((ViewGroup) view).addView(implView, -1, height);
                implView.setVisibility(0);
            }
        }
    }
}
