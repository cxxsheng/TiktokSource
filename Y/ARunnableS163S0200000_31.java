package Y;

import X.AbstractC1518490pVc;
import X.C1033090csi;
import X.C1519850pXo;
import X.C1520250pYS;
import X.C1543580qA5;
import X.C1548490qI0;
import X.C1561650qdE;
import X.C1569460qpp;
import X.C1569520qpv;
import X.C196Y;
import X.C19818012Zb;
import X.C19VV;
import X.C2264041Dcl;
import X.InterfaceC1520470pYo;
import X.InterfaceC1542170q7o;
import android.os.Bundle;
import android.text.TextUtils;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.data.base.model.extra.CommonExtraParamsBundle;
import com.bytedance.android.ad.preload.session.AdPreloadSession;
import com.bytedance.android.sif.geckox.GeckoXResourceLoadStrategy;
import com.bytedance.android.sif.handler.SifPassBackWebInfoHandler;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.base.runtime.thread.ThreadUtils;
import com.bytedance.ies.web.jsbridge2.JsBridge2;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.download.api.config.IHttpCallback;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.bottomsheet.dialogfragment.AbsBottomSheetDialogFragment;
import com.ss.android.ugc.aweme.commercialize.bottomsheet.BottomSheetWebPageServiceImpl;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdUtilsKt;
import com.ss.android.ugc.aweme.detail.ui.DetailFragment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.launcher.config.jsbridge2.JsBridge2PermissionConfigurator;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.io.UnsupportedEncodingException;
import java.lang.ref.WeakReference;
import java.net.URLEncoder;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public class ARunnableS163S0200000_31 implements Runnable {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
            case 3:
                run$3(this);
                break;
            case 4:
                run$4(this);
                break;
            case 5:
                run$5(this);
                break;
            case 6:
                run$6(this);
                break;
            case 7:
                run$7(this);
                break;
            case 8:
                run$8(this);
                break;
            case 9:
                run$9(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$3(ARunnableS163S0200000_31 aRunnableS163S0200000_31) {
        C1569460qpp c1569460qpp = (C1569460qpp) aRunnableS163S0200000_31.l0;
        Aweme aweme = (Aweme) aRunnableS163S0200000_31.l1;
        c1569460qpp.getClass();
        if (!CommonAdUtilsKt.LJIILIIL(aweme)) {
            c1569460qpp.LIZIZ("ProfilePageDelegateAd#initRifleContainerHandler", true);
        }
    }

    public static final void run$4(ARunnableS163S0200000_31 aRunnableS163S0200000_31) {
        C1569520qpv c1569520qpv = (C1569520qpv) aRunnableS163S0200000_31.l0;
        Aweme aweme = (Aweme) aRunnableS163S0200000_31.l1;
        c1569520qpv.getClass();
        C2264041Dcl.LIZIZ.LJFF(aweme);
    }

    public static final void run$6(ARunnableS163S0200000_31 aRunnableS163S0200000_31) {
        GeckoXResourceLoadStrategy resourceLoadStrategy;
        InterfaceC1542170q7o interfaceC1542170q7o = (InterfaceC1542170q7o) aRunnableS163S0200000_31.l0;
        List<String> channels = (List) aRunnableS163S0200000_31.l1;
        Intrinsics.checkNotNullParameter(channels, "$channels");
        if (interfaceC1542170q7o != null && (resourceLoadStrategy = interfaceC1542170q7o.getResourceLoadStrategy()) != null) {
            resourceLoadStrategy.LIZ(interfaceC1542170q7o.getGeckoAccessKey(), channels);
        }
    }

    public static final void run$7(ARunnableS163S0200000_31 aRunnableS163S0200000_31) {
        LifecycleOwner lifecycleOwner = (LifecycleOwner) aRunnableS163S0200000_31.l0;
        C1543580qA5 this$0 = (C1543580qA5) aRunnableS163S0200000_31.l1;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "$lifecycleOwner");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        lifecycleOwner.getLifecycle().addObserver(this$0.LJII);
    }

    public static final void run$9(ARunnableS163S0200000_31 aRunnableS163S0200000_31) {
        String strLJ;
        C1561650qdE request = (C1561650qdE) aRunnableS163S0200000_31.l0;
        IHttpCallback iHttpCallback = (IHttpCallback) aRunnableS163S0200000_31.l1;
        Intrinsics.checkNotNullParameter(request, "$request");
        AbstractC1518490pVc abstractC1518490pVcLIZIZ = request.LIZIZ();
        if (iHttpCallback != null) {
            if (abstractC1518490pVcLIZIZ != null) {
                strLJ = abstractC1518490pVcLIZIZ.LJ();
            } else {
                strLJ = null;
            }
            iHttpCallback.onResponse(strLJ);
        }
    }

    public static final void run$0(ARunnableS163S0200000_31 aRunnableS163S0200000_31) {
        Runnable releaseRunnable = (Runnable) aRunnableS163S0200000_31.l0;
        AdPreloadSession this$0 = (AdPreloadSession) aRunnableS163S0200000_31.l1;
        Intrinsics.checkNotNullParameter(releaseRunnable, "$releaseRunnable");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        releaseRunnable.run();
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = this$0.l;
        if (pthreadHandlerThreadV2 != null) {
            pthreadHandlerThreadV2.quitSafely();
        }
        this$0.l = null;
        this$0.f5255m = null;
    }

    public static final void run$5(ARunnableS163S0200000_31 aRunnableS163S0200000_31) {
        C1569460qpp c1569460qpp = (C1569460qpp) aRunnableS163S0200000_31.l0;
        Aweme aweme = (Aweme) aRunnableS163S0200000_31.l1;
        c1569460qpp.getClass();
        C1033090csi.LIZ.LIZ().LJIILLIIL(c1569460qpp.LIZJ(), aweme.getAid(), c1569460qpp.LJFF());
    }

    public static final void run$1(ARunnableS163S0200000_31 aRunnableS163S0200000_31) {
        C1520250pYS c1520250pYS = (C1520250pYS) aRunnableS163S0200000_31.l0;
        InterfaceC1520470pYo interfaceC1520470pYo = (InterfaceC1520470pYo) aRunnableS163S0200000_31.l1;
        c1520250pYS.getClass();
        C1519850pXo c1519850pXo = new C1519850pXo();
        c1519850pXo.LIZJ(Boolean.FALSE, "fetch_permission_config");
        c1519850pXo.LIZ("label_enable_permission_check", JsBridge2.LJIIIZ);
        c1520250pYS.LIZJ.getClass();
        String string = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("jsbridge2-permission", 1).getString("com.bytedance.ies.web.jsbridge2.PermissionConfigRepository.permission_config_response", "");
        if (TextUtils.isEmpty(string)) {
            string = ((JsBridge2PermissionConfigurator) c1520250pYS.LIZJ).LIZIZ();
            C1520250pYS.LJ(string, "from_injection", null);
        } else {
            C1520250pYS.LJ(string, "from_storage", null);
        }
        c1520250pYS.LIZLLL(true, string, interfaceC1520470pYo);
    }

    public static final void run$8(ARunnableS163S0200000_31 aRunnableS163S0200000_31) {
        WeakReference webViewRef = (WeakReference) aRunnableS163S0200000_31.l0;
        CommonExtraParamsBundle commonExtraParamsBundle = (CommonExtraParamsBundle) aRunnableS163S0200000_31.l1;
        Intrinsics.checkNotNullParameter(webViewRef, "$webViewRef");
        WebView webView = (WebView) webViewRef.get();
        if (webView != null) {
            final String url = webView.getUrl();
            if (TextUtils.isEmpty(url)) {
                SifPassBackWebInfoHandler.LIZ.getClass();
                if (commonExtraParamsBundle instanceof C1548490qI0) {
                    ThreadUtils.LIZIZ().execute(new ARunnableS367S0100000_31(commonExtraParamsBundle, 7));
                    return;
                }
                return;
            }
            webView.evaluateJavascript("encodeURIComponent(document.documentElement.outerHTML)", new ValueCallback() { // from class: X.0pNu
                @Override // android.webkit.ValueCallback
                public final void onReceiveValue(Object obj) throws UnsupportedEncodingException {
                    String str = url;
                    String str2 = (String) obj;
                    SifPassBackWebInfoHandler.LIZ.getClass();
                    String strEncode = URLEncoder.encode(str, "UTF-8");
                    Intrinsics.checkNotNullExpressionValue(strEncode, "encode(str, \"UTF-8\")");
                    if (str2 != null) {
                        ((Map) SifPassBackWebInfoHandler.LIZLLL.getValue()).put(strEncode, StringsKt__StringsKt.removeSurrounding(str2, (CharSequence) "\""));
                    }
                }
            });
        }
    }

    public static final void run$2(ARunnableS163S0200000_31 aRunnableS163S0200000_31) {
        Bundle bundleLJIILL;
        C19VV c19vv = (C19VV) aRunnableS163S0200000_31.l0;
        Aweme aweme = (Aweme) aRunnableS163S0200000_31.l1;
        DetailFragment detailFragment = c19vv.a;
        detailFragment.getClass();
        if (aweme != null && AwemeRawAdExtensions.LIZIZ(aweme) != null && detailFragment.y && detailFragment.x) {
            boolean z = false;
            detailFragment.x = false;
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            int adStyleType = awemeRawAdLIZIZ.getAdStyleType();
            String webUrl = awemeRawAdLIZIZ.getWebUrl();
            String string = detailFragment.getArguments().getString("search_params");
            if (!TextUtils.isEmpty(string)) {
                try {
                    if (JSONObjectProtectorUtils.getString(new JSONObject(string), "column_type").equals("dual")) {
                        if (awemeRawAdLIZIZ.isSearchInOpenLandingDetail()) {
                            z = true;
                        }
                    }
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.de.ui.det9", "opligwepagfocom16", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
            if (!TextUtils.isEmpty(webUrl) && detailFragment.getActivity() != null) {
                if (adStyleType == 25 || z) {
                    int screenHeight = (int) (ScreenUtils.getScreenHeight(detailFragment.getActivity()) * 0.26836581709145424d);
                    C196Y c196y = C196Y.LIZIZ;
                    if (c196y.LJIILL(detailFragment.getContext(), aweme) == null) {
                        bundleLJIILL = new Bundle();
                    } else {
                        bundleLJIILL = c196y.LJIILL(detailFragment.getContext(), aweme);
                    }
                    AbsBottomSheetDialogFragment absBottomSheetDialogFragmentLIZIZ = BottomSheetWebPageServiceImpl.LIZLLL().LIZIZ(screenHeight, bundleLJIILL, webUrl);
                    if (absBottomSheetDialogFragmentLIZIZ != null) {
                        absBottomSheetDialogFragmentLIZIZ.show(detailFragment.getActivity().getSupportFragmentManager(), "");
                        C19818012Zb.LIZ(awemeRawAdLIZIZ, "result_ad", "open_url_h5").LJIIIZ();
                    }
                }
            }
        }
    }

    public ARunnableS163S0200000_31(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
