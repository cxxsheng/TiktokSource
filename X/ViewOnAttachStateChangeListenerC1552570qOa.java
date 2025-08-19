package X;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.rewarded.web.IWebView;
import com.bytedance.android.ad.rewarded.web.IWebViewClient;
import com.bytedance.android.ad.rewarded.web.OverScrollByChangeListener;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.kit.web.SSWebView;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.bytedance.ies.bullet.service.base.web.IWebKitViewService;
import com.bytedance.ies.bullet.service.base.web.IWebResourceRequest;
import com.bytedance.ies.bullet.service.webkit.WebKitService;
import com.bytedance.ies.web.jsbridge.JsMsg;
import com.ss.android.excitingvideo.jsbridge.IJsBridge;
import com.ss.android.excitingvideo.jsbridge.IJsBridgeMethod;
import com.ss.android.excitingvideo.model.VideoAd;
import com.ss.android.ugc.aweme.SifAdSdkServiceImpl;
import com.ss.android.ugc.aweme.rewarded_ad.RewardedAdDependParams;
import com.ss.android.ugc.aweme.rewarded_ad.api.IMiniAppProcessDepend;
import com.ss.android.ugc.aweme.rewarded_ad.model.AdInfo;
import com.ss.android.ugc.aweme.rewarded_ad.utils.RewardedAdUtilsKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.ALambdaS915S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0qOa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class ViewOnAttachStateChangeListenerC1552570qOa implements IWebView, View.OnAttachStateChangeListener {
    public final Activity a;
    public final String b;
    public final String c;
    public final List<IJsBridgeMethod> d;
    public C1552670qOk e;
    public AdInfo f;
    public IWebViewClient g;
    public final FrameLayout h;
    public final InterfaceC1552550qOY i;
    public IKitViewService j;

    @Override // com.bytedance.android.ad.rewarded.web.IWebView
    public final void onAdClickSend() {
    }

    @Override // com.bytedance.android.ad.rewarded.web.IWebView
    public final void setUserVisible(boolean z, JSONObject jSONObject) {
    }

    @Override // com.bytedance.android.ad.rewarded.web.IWebView
    public final String getCurUrl() {
        return this.c;
    }

    @Override // com.bytedance.android.ad.rewarded.web.IWebView
    public final View getView() {
        return this.h;
    }

    @Override // com.bytedance.android.ad.rewarded.web.IWebView
    public final String getWebViewType() {
        return this.b;
    }

    @Override // com.bytedance.android.ad.rewarded.web.IWebView
    public final void reload() {
        InterfaceC1552550qOY interfaceC1552550qOY = this.i;
        if (interfaceC1552550qOY != null) {
            interfaceC1552550qOY.reload();
        }
    }

    @Override // com.bytedance.android.ad.rewarded.web.IWebView
    public final boolean canGoBack() {
        SSWebView sSWebViewLIZ = LIZ();
        if (sSWebViewLIZ != null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_canGoBack_com_bytedance_ies_security_lancet_web_SecLinkLancet_canGoBack(sSWebViewLIZ);
        }
        return false;
    }

    @Override // com.bytedance.android.ad.rewarded.web.IWebView
    public final void pauseWebView() throws JSONException {
        C1552670qOk c1552670qOk = this.e;
        if (c1552670qOk != null) {
            c1552670qOk.onPause();
        }
        InterfaceC1552550qOY interfaceC1552550qOY = this.i;
        if (interfaceC1552550qOY != null) {
            interfaceC1552550qOY.onViewDismiss();
        }
    }

    @Override // com.bytedance.android.ad.rewarded.web.IWebView
    public final void resumeWebView() throws JSONException {
        C1552670qOk c1552670qOk = this.e;
        if (c1552670qOk != null) {
            c1552670qOk.onResume();
        }
        InterfaceC1552550qOY interfaceC1552550qOY = this.i;
        if (interfaceC1552550qOY != null) {
            interfaceC1552550qOY.onViewShow();
        }
    }

    public final SSWebView LIZ() {
        IKitViewService iKitViewService = this.j;
        View viewRealView = null;
        if (!(iKitViewService instanceof WebKitService)) {
            return null;
        }
        if (iKitViewService != null) {
            viewRealView = iKitViewService.realView();
        }
        Intrinsics.checkNotNull(viewRealView, "null cannot be cast to non-null type com.bytedance.ies.bullet.kit.web.SSWebView");
        return (SSWebView) viewRealView;
    }

    @Override // com.bytedance.android.ad.rewarded.web.IWebView
    public final boolean goBack() {
        SSWebView sSWebViewLIZ;
        if (canGoBack() && (sSWebViewLIZ = LIZ()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_goBack_com_bytedance_ies_security_lancet_web_SecLinkLancet_goBack(sSWebViewLIZ);
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.ad.rewarded.web.IWebView
    public final void release() throws JSONException {
        InterfaceC1552550qOY interfaceC1552550qOY = this.i;
        if (interfaceC1552550qOY != null) {
            interfaceC1552550qOY.onViewDismiss();
        }
        InterfaceC1552550qOY interfaceC1552550qOY2 = this.i;
        if (interfaceC1552550qOY2 != null) {
            interfaceC1552550qOY2.release();
        }
        C1552670qOk c1552670qOk = this.e;
        if (c1552670qOk != null) {
            c1552670qOk.onDestroy();
        }
        this.e = null;
        this.f = null;
    }

    @Override // com.bytedance.android.ad.rewarded.web.IWebView
    public final void setWebViewClient(IWebViewClient iWebViewClient) {
        this.g = iWebViewClient;
    }

    @Override // com.bytedance.android.ad.rewarded.web.IWebView
    public final void loadUrl(String str) {
        InterfaceC1552550qOY interfaceC1552550qOY;
        if (str != null && str.length() != 0 && (interfaceC1552550qOY = this.i) != null) {
            interfaceC1552550qOY.loadNewUrl(str);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View v) {
        IMiniAppProcessDepend miniAppProcessDepend;
        Intrinsics.checkNotNullParameter(v, "v");
        if (this.f != null) {
            C1552580qOb.LIZJ(hashCode());
        }
        RewardedAdDependParams rewardedAdDependParams = C1552630qOg.LIZ;
        if (rewardedAdDependParams != null && (miniAppProcessDepend = rewardedAdDependParams.getMiniAppProcessDepend()) != null) {
            miniAppProcessDepend.enableMobClickCombinerIpc(false);
        }
    }

    @Override // com.bytedance.android.ad.rewarded.web.IWebView
    public final void setMute(boolean z) {
        C1552670qOk c1552670qOk;
        if (Intrinsics.areEqual(this.b, "playable") && (c1552670qOk = this.e) != null) {
            c1552670qOk.d.setIsMute(z);
        }
    }

    @Override // com.bytedance.android.ad.rewarded.web.IWebView
    public final void setOnOverScrollChangeListener(final OverScrollByChangeListener overScrollByChangeListener) {
        SSWebView sSWebViewLIZ;
        if (overScrollByChangeListener != null && (sSWebViewLIZ = LIZ()) != null) {
            sSWebViewLIZ.setWebOverScrollByListener(new SSWebView.WebOverScrollByListener() { // from class: X.0qOe
                @Override // com.bytedance.ies.bullet.kit.web.SSWebView.WebOverScrollByListener
                public final void overScrollBy(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z) {
                    overScrollByChangeListener.overScrollBy(i, i2, i3, i4, i5, i6, i7, i8, z);
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v) {
        IMiniAppProcessDepend miniAppProcessDepend;
        Intrinsics.checkNotNullParameter(v, "v");
        AdInfo adInfo = this.f;
        if (adInfo != null) {
            int iHashCode = hashCode();
            C1556190qUQ c1556190qUQ = new C1556190qUQ();
            c1556190qUQ.LIZ(new ALambdaS915S0100000_31(adInfo, 198));
            C1552580qOb.LIZIZ(iHashCode, (C1556550qV0) c1556190qUQ.LIZ);
        }
        RewardedAdDependParams rewardedAdDependParams = C1552630qOg.LIZ;
        if (rewardedAdDependParams != null && (miniAppProcessDepend = rewardedAdDependParams.getMiniAppProcessDepend()) != null) {
            miniAppProcessDepend.enableMobClickCombinerIpc(true);
        }
    }

    @Override // com.bytedance.android.ad.rewarded.web.IWebView
    public final void sendJsEvent(String str, JSONObject jSONObject) {
        InterfaceC1552550qOY interfaceC1552550qOY;
        if (str != null && (interfaceC1552550qOY = this.i) != null) {
            interfaceC1552550qOY.onEvent(str, jSONObject);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [X.0qCs] */
    /* JADX WARN: Type inference failed for: r1v1, types: [X.0qD0] */
    public ViewOnAttachStateChangeListenerC1552570qOa(Activity activity, String type, String webUrl, VideoAd ad, List list) throws JSONException {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(webUrl, "webUrl");
        Intrinsics.checkNotNullParameter(ad, "ad");
        this.a = activity;
        this.b = type;
        this.c = webUrl;
        this.d = list;
        this.h = new FrameLayout(activity);
        this.f = RewardedAdUtilsKt.toAdInfo(ad);
        if (Intrinsics.areEqual(type, "playable")) {
            ?? r1 = new InterfaceC1552620qOf() { // from class: X.0qD0
                @Override // X.InterfaceC1552620qOf
                public final View getContainerView() {
                    return this.LIZ.h;
                }

                @Override // X.InterfaceC1552620qOf
                public final void LIZ(String event, JSONObject jSONObject) {
                    Intrinsics.checkNotNullParameter(event, "event");
                    InterfaceC1552550qOY interfaceC1552550qOY = this.LIZ.i;
                    if (interfaceC1552550qOY != null) {
                        interfaceC1552550qOY.onEvent(event, jSONObject);
                    }
                }
            };
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
            C1552670qOk c1552670qOk = new C1552670qOk(activity, r1, (LifecycleOwner) activity);
            c1552670qOk.d.setViewForScreenSize(c1552670qOk.b.getContainerView());
            c1552670qOk.d.setViewable(false);
            c1552670qOk.c.getLifecycle().addObserver(c1552670qOk);
            this.e = c1552670qOk;
        }
        C1543440q9r c1543440q9r = new C1543440q9r(activity);
        c1543440q9r.LIZIZ = webUrl;
        c1543440q9r.LJIIJ = new C1007880cE3() { // from class: X.0cE4
            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onKitViewCreate(Uri uri, IKitViewService iKitViewService) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                this.a.j = iKitViewService;
            }
        };
        c1543440q9r.LJIIJJI = new InterfaceC1544640qBn() { // from class: X.0qOc
            @Override // X.InterfaceC1544640qBn
            public final void LIZ(IWebKitViewService iWebKitViewService) {
            }

            @Override // X.InterfaceC1544640qBn
            public final void onPageFinished(WebView webView, String str) {
                IWebViewClient iWebViewClient = this.LIZ.g;
                if (iWebViewClient != null) {
                    iWebViewClient.onPageFinished(webView, str);
                }
            }

            @Override // X.InterfaceC1544640qBn
            public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
                IWebViewClient iWebViewClient = this.LIZ.g;
                if (iWebViewClient != null) {
                    iWebViewClient.onPageStarted(webView, str, bitmap);
                }
            }

            @Override // X.InterfaceC1544640qBn
            public final void LIZIZ(WebView webView, IWebResourceRequest iWebResourceRequest, WebResourceResponse webResourceResponse) {
                IWebViewClient iWebViewClient;
                String string;
                int statusCode = 0;
                if (iWebResourceRequest != null && iWebResourceRequest.isForMainFrame() && (iWebViewClient = this.LIZ.g) != null) {
                    Uri url = iWebResourceRequest.getUrl();
                    String reasonPhrase = null;
                    if (url != null) {
                        string = url.toString();
                    } else {
                        string = null;
                    }
                    if (webResourceResponse != null) {
                        statusCode = webResourceResponse.getStatusCode();
                        reasonPhrase = webResourceResponse.getReasonPhrase();
                    }
                    iWebViewClient.onReceivedHttpError(webView, string, statusCode, reasonPhrase);
                }
            }

            @Override // X.InterfaceC1544640qBn
            public final void onReceivedError(WebView webView, int i, String str, String str2) {
                IWebViewClient iWebViewClient = this.LIZ.g;
                if (iWebViewClient != null) {
                    iWebViewClient.onReceivedError(webView, str2, i, str);
                }
            }
        };
        c1543440q9r.LJFF = new InterfaceC1512600pM7() { // from class: X.0pQe
            @Override // X.InterfaceC1512600pM7
            public final List<IBridgeMethod> createBridges(ContextProviderFactory providerFactory) {
                ArrayList arrayList;
                Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
                ViewOnAttachStateChangeListenerC1552570qOa viewOnAttachStateChangeListenerC1552570qOa = this.LIZ;
                viewOnAttachStateChangeListenerC1552570qOa.getClass();
                ArrayList arrayList2 = new ArrayList();
                List<IJsBridgeMethod> list2 = viewOnAttachStateChangeListenerC1552570qOa.d;
                if (list2 != null) {
                    ArrayList arrayList3 = new ArrayList();
                    for (IJsBridgeMethod iJsBridgeMethod : list2) {
                        if (iJsBridgeMethod != null) {
                            arrayList3.add(new AbstractC1506330pC0(providerFactory, viewOnAttachStateChangeListenerC1552570qOa) { // from class: X.0pOe
                                public final String a;
                                public IBridgeMethod.Access b;
                                public boolean c;
                                public final /* synthetic */ ViewOnAttachStateChangeListenerC1552570qOa e;

                                @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
                                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                                    super.onStateChanged(lifecycleOwner, event);
                                }

                                @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod, com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
                                public final IBridgeMethod.Access getAccess() {
                                    return this.b;
                                }

                                @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
                                public final String getName() {
                                    return this.a;
                                }

                                @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod, com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
                                public final boolean getNeedCallback() {
                                    return this.c;
                                }

                                @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod
                                public final void setNeedCallback(boolean z) {
                                    this.c = z;
                                }

                                @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod
                                public final void setAccess(IBridgeMethod.Access access) {
                                    Intrinsics.checkNotNullParameter(access, "<set-?>");
                                    this.b = access;
                                }

                                /* JADX WARN: Multi-variable type inference failed */
                                @Override // X.AbstractC1506330pC0
                                public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
                                    Intrinsics.checkNotNullParameter(params, "params");
                                    Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                                    final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                                    JSONObject jSONObjectOptJSONObject = params.optJSONObject("res");
                                    T jSONObject = jSONObjectOptJSONObject;
                                    if (jSONObjectOptJSONObject == null) {
                                        jSONObject = new JSONObject();
                                    }
                                    objectRef.element = jSONObject;
                                    JsMsg webJsMsg = getWebJsMsg(params);
                                    IJsBridgeMethod iJsBridgeMethod2 = this.d;
                                    final ViewOnAttachStateChangeListenerC1552570qOa viewOnAttachStateChangeListenerC1552570qOa2 = this.e;
                                    iJsBridgeMethod2.handle(params, new IJsBridge() { // from class: X.0pOf
                                        @Override // com.ss.android.excitingvideo.jsbridge.IJsBridge
                                        public final Context getContext() {
                                            return viewOnAttachStateChangeListenerC1552570qOa2.a;
                                        }

                                        /* JADX WARN: Multi-variable type inference failed */
                                        @Override // com.ss.android.excitingvideo.jsbridge.IJsBridge
                                        public final void invokeJsCallback(JSONObject jSONObject2) {
                                            if (jSONObject2 != 0) {
                                                objectRef.element = jSONObject2;
                                            }
                                        }

                                        @Override // com.ss.android.excitingvideo.jsbridge.IJsBridge
                                        public final void sendJsEvent(String str, JSONObject jSONObject2) {
                                            InterfaceC1552550qOY interfaceC1552550qOY;
                                            if (str != null && str.length() != 0 && (interfaceC1552550qOY = viewOnAttachStateChangeListenerC1552570qOa2.i) != null) {
                                                interfaceC1552550qOY.onEvent(str, jSONObject2);
                                            }
                                        }
                                    });
                                    this.c = webJsMsg.needCallback;
                                    iReturn.onRawSuccess((JSONObject) objectRef.element);
                                }

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(providerFactory);
                                    this.e = viewOnAttachStateChangeListenerC1552570qOa;
                                    this.a = this.d.getName();
                                    this.b = IBridgeMethod.Access.PRIVATE;
                                    this.c = true;
                                }
                            });
                        }
                    }
                    arrayList2.addAll(arrayList3);
                }
                C1552670qOk c1552670qOk2 = viewOnAttachStateChangeListenerC1552570qOa.e;
                if (c1552670qOk2 != null) {
                    arrayList = new ArrayList();
                    for (String str : c1552670qOk2.d.getJsbFunctions()) {
                        Intrinsics.checkNotNullExpressionValue(str, "next(...)");
                        String str2 = str;
                        if (!C1515400pQd.LIZ.contains(str2)) {
                            arrayList.add(new C1515420pQf(str2, c1552670qOk2));
                        }
                    }
                } else {
                    arrayList = null;
                }
                C0LWL.LIZ(arrayList2, arrayList);
                return arrayList2;
            }
        };
        c1543440q9r.LIZJ = C1556560qV1.LIZ(this.f);
        this.i = SifAdSdkServiceImpl.LJIIJJI().LJ(c1543440q9r, new AbstractC1545270qCo() { // from class: X.0qCs
            @Override // X.AbstractC1545270qCo
            public final ViewGroup LIZ() {
                return this.LIZ.h;
            }
        });
    }
}
