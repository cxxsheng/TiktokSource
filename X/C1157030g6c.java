package X;

import O.O;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.CookieManager;
import android.webkit.WebView;
import android.widget.ProgressBar;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.bytedance.sdk.bridge.js.JsBridgeManager;
import com.bytedance.sdk.bridge.js.webview.IWebView;
import com.bytedance.ug.sdk.luckycat.impl.browser.webview.PageInfo;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import com.bytedance.ug.sdk.luckycat.impl.model.ContainerType;
import com.bytedance.ug.sdk.luckycat.impl.model.PageLoadReason;
import com.bytedance.ug.sdk.luckycat.impl.utils.LuckyCatUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;
import java.lang.ref.WeakReference;
import java.util.Set;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import t.TimonTransmit;

/* renamed from: X.0g6c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public class C1157030g6c extends Fragment implements InterfaceC1151850fyG, SceneInterface {
    public WebView c;
    public ProgressBar d;
    public C1525720phH e;
    public boolean f;
    public String g;
    public PageLoadReason h;
    public C1157040g6d j;
    public InterfaceC1156830g6I k;
    public ViewGroup l;

    /* renamed from: m, reason: collision with root package name */
    public C1157070g6g f2965m;
    public final C1157710g7i n;
    public Uri o;

    public String getSceneFullName() {
        return "com/bytedance/ug/sdk/luckycat/impl/browser/LuckyCatBrowserFragment";
    }

    public String getSceneSimpleName() {
        return "LuckyCatBrowserFragment";
    }

    public boolean ja() {
        return false;
    }

    @Override // X.InterfaceC1151850fyG
    public final void n6() {
        C1157040g6d c1157040g6d = this.j;
        if (c1157040g6d != null) {
            c1157040g6d.LJIIJJI = true;
        }
        C1157710g7i c1157710g7i = this.n;
        if (c1157710g7i != null) {
            c1157710g7i.LJIIJ();
        }
    }

    public C1157030g6c() {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "UUID.randomUUID().toString()");
        this.n = new C1157710g7i(string);
    }

    public final void onPageInvisible() throws JSONException {
        C1160410gC4.LIZJ("LuckyCatBrowserFragment", "onPageInVisible");
        C1157070g6g c1157070g6g = this.f2965m;
        if (c1157070g6g != null && c1157070g6g.LIZLLL != null) {
            c1157070g6g.LIZLLL.LIZIZ(c1157070g6g.LIZ);
        }
        C1157710g7i c1157710g7i = this.n;
        if (c1157710g7i != null) {
            c1157710g7i.LJIIL();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() throws JSONException, NoSuchMethodException, SecurityException {
        super.onResume();
        try {
            this.c.onResume();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.bro1.LuckyCatBrowserFragment", "ores3", "java/lang/Throwable", ProfileManager.VERSION);
            th.getMessage();
        }
        if (!this.f) {
            onPageVisible();
        }
    }

    @Override // X.InterfaceC1151850fyG
    public final void Qq() {
        C1157040g6d c1157040g6d = this.j;
        if (c1157040g6d != null && c1157040g6d.LJIIJJI) {
            if (LuckyCatConfigManager.getInstance().isEnableWebViewTimeOut()) {
                c1157040g6d.LIZLLL();
            }
            if (!LuckyCatUtils.LIZLLL(c1157040g6d.LJI)) {
                c1157040g6d.LIZ("on_page_finished");
            }
            c1157040g6d.LJIIJJI = false;
        }
        C1157710g7i c1157710g7i = this.n;
        if (c1157710g7i != null) {
            c1157710g7i.LJIIIZ();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() throws JSONException, NoSuchMethodException, SecurityException {
        C1151490fxg c1151490fxg;
        C1151800fyB c1151800fyB;
        super.onPause();
        if (this.c != null) {
            if (!LuckyCatUtils.LJFF(this.g)) {
                this.c.onPause();
            } else {
                C1157070g6g c1157070g6g = this.f2965m;
                if (c1157070g6g != null && (c1151490fxg = c1157070g6g.LIZLLL) != null && (c1151800fyB = c1151490fxg.LIZIZ) != null && c1151800fyB.LIZIZ) {
                    this.c.onPause();
                }
            }
        }
        if (!this.f) {
            onPageInvisible();
        }
    }

    public final void uV() {
        Bundle arguments = getArguments();
        if (arguments == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(hashCode());
        sb.append("");
        arguments.putString("task_tab_fragment_hashcode", StringBuilderCache.release(sb));
    }

    public final void onPageVisible() throws JSONException {
        PageInfo pageInfo;
        InterfaceC1151850fyG interfaceC1151850fyG;
        C1160410gC4.LIZJ("LuckyCatBrowserFragment", "onPageVisible");
        C1157070g6g c1157070g6g = this.f2965m;
        if (c1157070g6g != null && c1157070g6g.LIZLLL != null) {
            C0WDG.LIZ.LJ = new WeakReference<>(c1157070g6g.LIZ);
            c1157070g6g.LIZLLL.LIZJ(c1157070g6g.LIZ);
        }
        C1157040g6d c1157040g6d = this.j;
        if (c1157040g6d != null && c1157040g6d.LIZLLL && c1157040g6d.LJFF && (interfaceC1151850fyG = c1157040g6d.LJIIIIZZ) != null && !c1157040g6d.LJ) {
            interfaceC1151850fyG.aa(c1157040g6d.LJI, PageLoadReason.KEEP_LIVE_RETRY);
        }
        C1157710g7i c1157710g7i = this.n;
        if (c1157710g7i != null && (pageInfo = c1157710g7i.c) != null) {
            pageInfo.LJII = true;
        }
    }

    @Override // X.InterfaceC1151850fyG
    public final void resetWebView() {
        try {
            WebView webView = this.c;
            if (webView != null) {
                ViewParent parent = webView.getParent();
                ViewGroup viewGroup = this.l;
                if (parent == viewGroup) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, this.c);
                }
            }
            try {
                this.c.destroy();
                this.c = null;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.bro1.LuckyCatBrowserFragment", "resetWebView", "java/lang/Throwable", ProfileManager.VERSION);
                th.getMessage();
            }
            wV(this.l);
            initViewData();
            aa(this.g, PageLoadReason.RENDER_PROCESS_GONE);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.ug.sd.lu.im.bro1.LuckyCatBrowserFragment", "resetWebView", "java/lang/Throwable", ProfileManager.VERSION);
            th2.getMessage();
        }
    }

    public final void initViewData() {
        boolean z;
        String string;
        String string2;
        Bundle arguments = getArguments();
        if (arguments != null) {
            z = arguments.getBoolean("bundle_user_webview_title", false);
        } else {
            z = false;
        }
        if (this.c == null) {
            C1160410gC4.LIZJ("LuckyCatBrowserFragment", "initWebSettingData mWebView == null");
        } else {
            if (arguments != null) {
                string = arguments.getString("webview_bg_color");
                string2 = arguments.getString("webview_text_zoom");
            } else {
                string = "#ffffff";
                string2 = "";
            }
            if (!TextUtils.isEmpty(string)) {
                try {
                    this.c.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(string));
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.bro1.LuckyCatBrowserFragment", "initWebSettingData", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
            int webViewTextZoom = LuckyCatConfigManager.getInstance().getWebViewTextZoom();
            if (webViewTextZoom > 0) {
                this.c.getSettings().setTextZoom(webViewTextZoom);
            }
            if (!TextUtils.isEmpty(string2)) {
                try {
                    int iIntValue = Integer.valueOf(string2).intValue();
                    if (iIntValue > 0 && iIntValue <= 100) {
                        this.c.getSettings().setTextZoom(iIntValue);
                    }
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.ug.sd.lu.im.bro1.LuckyCatBrowserFragment", "initWebSettingData", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
        }
        boolean z2 = true;
        try {
            CookieManager.getInstance().setAcceptCookie(true);
        } catch (Throwable th3) {
            CatcherTrace.reportThrowable(th3, "c.b.ug.sd.lu.im.bro1.LuckyCatBrowserFragment", "initCookieManager", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (this.c != null) {
            C1154460g2T c1154460g2T = new C1154460g2T(this.c, getActivity(), this.f2965m, this);
            this.c.setWebChromeClient(c1154460g2T);
            c1154460g2T.LIZIZ = z;
        }
        C1157040g6d c1157040g6d = this.j;
        if (c1157040g6d != null) {
            c1157040g6d.LIZLLL();
            HandlerC1157060g6f handlerC1157060g6f = c1157040g6d.LJIILL;
            if (handlerC1157060g6f != null) {
                QmiHandler.removeCallbacksAndMessages2(handlerC1157060g6f, null);
            }
        }
        Bundle arguments2 = getArguments();
        FragmentActivity activity = getActivity();
        InterfaceC1156830g6I interfaceC1156830g6I = this.k;
        if (arguments2 == null || !arguments2.getBoolean("hide_loading")) {
            z2 = false;
        }
        C1157040g6d c1157040g6d2 = new C1157040g6d(activity, interfaceC1156830g6I, this, z2);
        this.j = c1157040g6d2;
        c1157040g6d2.LJIILIIL = this.n;
        if (arguments2 != null) {
            this.j.LIZLLL = arguments2.getBoolean("page_keep_alive", false);
        }
        this.j.LJIIJ = this.f;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        C1151490fxg c1151490fxg;
        InterfaceC1151290fxM interfaceC1151290fxM;
        InterfaceC1156830g6I interfaceC1156830g6I;
        WebView webView = this.c;
        if (webView != null) {
            ViewParent parent = webView.getParent();
            if (parent != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, this.c);
            }
            this.c.stopLoading();
            this.c.getSettings().setJavaScriptEnabled(false);
            this.c.clearHistory();
            this.c.clearView();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.c);
            this.c.destroy();
        }
        super.onDestroy();
        if (this.n != null && (interfaceC1156830g6I = this.k) != null && interfaceC1156830g6I.isShowLoadingView()) {
            this.n.LJIILL(90101, "page closed by user", false);
        }
        C1157070g6g c1157070g6g = this.f2965m;
        if (c1157070g6g != null && (c1151490fxg = c1157070g6g.LIZLLL) != null) {
            ViewParent viewParent = c1157070g6g.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onDestroy: ");
            boolean z = viewParent instanceof IWebView;
            sb.append(z);
            StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onDestroy: ");
            sb2.append(z);
            C1160410gC4.LIZJ("LuckyCatBridge3", StringBuilderCache.release(sb2));
            if (z) {
                JsBridgeManager.INSTANCE.unregisterJsBridgeWithWebView((IWebView) viewParent);
            }
            C1151300fxN c1151300fxN = c1151490fxg.LIZLLL;
            if (c1151300fxN != null && (interfaceC1151290fxM = c1151300fxN.LIZ) != null) {
                interfaceC1151290fxM.onDestroy();
            }
        }
        C1157040g6d c1157040g6d = this.j;
        if (c1157040g6d != null) {
            c1157040g6d.LIZLLL();
            HandlerC1157060g6f handlerC1157060g6f = c1157040g6d.LJIILL;
            if (handlerC1157060g6f != null) {
                QmiHandler.removeCallbacksAndMessages2(handlerC1157060g6f, null);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x001c, code lost:
    
        if (r4 != false) goto L9;
     */
    @Override // X.InterfaceC1151850fyG
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void g0(boolean r4) throws org.json.JSONException {
        /*
            r3 = this;
            X.0g6d r1 = r3.j
            if (r1 == 0) goto L1c
            boolean r0 = r1.LJIILJJIL
            if (r0 != 0) goto L1c
            r1.LJ = r4
            if (r4 == 0) goto L1f
            r1.LIZIZ()
            java.lang.String r0 = "page_ready"
            r1.LIZ(r0)
        L14:
            X.0g7i r0 = r3.n
            if (r0 == 0) goto L1b
            r0.LJIILIIL()
        L1b:
            return
        L1c:
            if (r4 == 0) goto L1f
            goto L14
        L1f:
            X.0g7i r2 = r3.n
            if (r2 == 0) goto L1b
            r1 = 90100(0x15ff4, float:1.26257E-40)
            java.lang.String r0 = "fe_page_load_error"
            r2.LJ(r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1157030g6c.g0(boolean):void");
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        initViewData();
        aa(this.g, this.h);
        boolean zLIZLLL = C1150310fvm.LIZ().LIZLLL("load_task_url_flag", Boolean.FALSE);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("has load luckycat url ");
        sb.append(zLIZLLL);
        StringBuilderCache.release(sb);
        if (!zLIZLLL) {
            C1150310fvm.LIZ().LJII("load_task_url_flag", true);
        }
    }

    public static String vV(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        try {
            Uri uri = Uri.parse(str);
            Set<String> queryParameterNames = uri.getQueryParameterNames();
            if (queryParameterNames != null && queryParameterNames.contains("device_score")) {
                return str;
            }
            float f = C1152080fyd.LIZ().LIZIZ;
            if (f == -1.0f) {
                return str;
            }
            return uri.buildUpon().appendQueryParameter("device_score", String.valueOf(f)).build().toString();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.bro1.LuckyCatBrowserFragment", "dealWithUrl", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return str;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        PageLoadReason pageLoadReason;
        String string;
        Bundle arguments = getArguments();
        String str = "";
        if (arguments != null) {
            String string2 = arguments.getString("task_tab_fragment_hashcode");
            if (!TextUtils.isEmpty(string2)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(hashCode());
                sb.append("");
                if (!string2.equals(StringBuilderCache.release(sb))) {
                    C1157710g7i c1157710g7i = this.n;
                    c1157710g7i.h = true;
                    PageInfo pageInfo = c1157710g7i.c;
                    if (pageInfo != null) {
                        pageInfo.LJIIZILJ = true;
                    }
                }
            }
        }
        super.onCreate(bundle);
        Bundle arguments2 = getArguments();
        if (arguments2 != null && (string = arguments2.getString("bundle_url")) != null) {
            str = string;
        }
        String strVV = vV(str);
        this.g = strVV;
        try {
            this.o = Uri.parse(strVV);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.bro1.LuckyCatBrowserFragment", "ind", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        boolean z = this.f;
        if (z) {
            pageLoadReason = PageLoadReason.TAB_CLICK;
        } else {
            pageLoadReason = PageLoadReason.NEW_PAGE;
        }
        this.h = pageLoadReason;
        C1157710g7i c1157710g7i2 = this.n;
        if (c1157710g7i2 != null) {
            ContainerType containerType = ContainerType.H5;
            c1157710g7i2.e = z;
            c1157710g7i2.g = containerType;
            c1157710g7i2.LJIILLIIL(this.g, pageLoadReason);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01a1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void wV(android.view.ViewGroup r14) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 529
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1157030g6c.wV(android.view.ViewGroup):void");
    }

    @Override // X.InterfaceC1151850fyG
    public final void DH(WebView webView, int i) {
        if (this.d == null) {
            return;
        }
        if (this.n != null) {
            LuckyCatConfigManager.getInstance().onProgressChanged(webView, i);
            int[] iArr = {0, 10, 20, 30, 40, 50, 60, 70, 80, 90};
            for (int i2 = 0; i2 < 10; i2++) {
                if (iArr[i2] == i) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("ug_sdk_luckycat_webview_on_progress_changed_;progress:");
                    sb.append(i);
                    C1160410gC4.LIZJ("UG_SDK_LUCKYCAT_PAGE_HOOK_TAG", StringBuilderCache.release(sb));
                }
            }
            if (i >= 100) {
                C1160410gC4.LIZJ("UG_SDK_LUCKYCAT_PAGE_HOOK_TAG", "ug_sdk_luckycat_webview_on_progress_changed");
            }
        }
        this.d.setProgress(i);
        if (i >= 100) {
            TimonTransmit.android_view_View_postDelayed(this.d, new Runnable() { // from class: X.0g6i
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1157030g6c c1157030g6c = this.a;
                    ProgressBar progressBar = c1157030g6c.d;
                    if (progressBar != null && progressBar.getVisibility() == 0) {
                        c1157030g6c.d.setVisibility(8);
                    }
                }
            }, 500L);
            if (this.j != null && !LuckyCatUtils.LIZLLL(this.g)) {
                this.j.LIZ("progress_finished");
            }
        }
        if (this.d.getVisibility() == 0) {
            return;
        }
        this.d.setVisibility(0);
    }

    @Override // X.InterfaceC1151850fyG
    public final void aa(String str, PageLoadReason pageLoadReason) {
        String str2;
        String str3;
        InterfaceC1156830g6I interfaceC1156830g6I;
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        C1156380g5Z.LIZLLL("ug_container_old_h5", str2);
        if (this.c == null) {
            return;
        }
        String strVV = vV(str);
        this.g = strVV;
        try {
            this.o = Uri.parse(strVV);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.bro1.LuckyCatBrowserFragment", "lour", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        this.h = pageLoadReason;
        if (PageLoadReason.PAGE_RELOAD == pageLoadReason || PageLoadReason.TAB_REFRESH == pageLoadReason || PageLoadReason.TAB_CLICK == pageLoadReason || PageLoadReason.NEW_PAGE == pageLoadReason) {
            try {
                LuckyCatConfigManager.getInstance().preFetch(this.g);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.bro1.LuckyCatBrowserFragment", "lour", "java/lang/Throwable", ProfileManager.VERSION);
                th.getMessage();
            }
        }
        LuckyCatConfigManager.getInstance().initMonitor(this.c, "");
        C1157710g7i c1157710g7i = this.n;
        if (c1157710g7i != null) {
            if (PageLoadReason.TAB_CLICK != pageLoadReason && PageLoadReason.NEW_PAGE != pageLoadReason) {
                c1157710g7i.LJIILLIIL(this.g, pageLoadReason);
            }
            this.n.LJII(this.g);
        }
        C1525720phH c1525720phH = this.e;
        if (c1525720phH != null) {
            WebView webView = this.c;
            String str4 = this.g;
            c1525720phH.LJ = str4;
            if (LuckyCatConfigManager.getInstance().isDebug() && !TextUtils.isEmpty(str4)) {
                Uri uri = Uri.parse(str4);
                if ((!TextUtils.isEmpty(uri.getQueryParameter("device_id"))) & (!TextUtils.isEmpty(uri.getQueryParameter("luckycat_version_code"))) & (!TextUtils.isEmpty(uri.getQueryParameter("luckycat_version_name"))) & (!TextUtils.isEmpty(uri.getQueryParameter("aid")))) {
                    C1159330gAK.LIZIZ("common_params");
                } else {
                    C1159330gAK.LIZ(100004, "common_params", "miss common params");
                }
            }
            LuckyCatConfigManager.getInstance().isDebug();
            C1157260g6z.LIZ(webView, c1525720phH.LJ);
        }
        if (pageLoadReason != null) {
            str3 = pageLoadReason.reason;
        } else {
            str3 = "null";
        }
        C1160410gC4.LIZJ("LuckyCatBrowserFragment", O.C("load reason : ", str3));
        C1160410gC4.LIZJ("LuckyCatBrowserFragment", O.C("load url : ", this.g));
        C1157040g6d c1157040g6d = this.j;
        if (c1157040g6d != null) {
            WebView webView2 = this.c;
            c1157040g6d.LJI = this.g;
            c1157040g6d.LJIIL = webView2;
            c1157040g6d.LJIILJJIL = false;
            if (LuckyCatConfigManager.getInstance().isEnableWebViewTimeOut()) {
                C1160410gC4.LIZJ("ErrorViewHelper", "startTimer");
                if (webView2 != null) {
                    c1157040g6d.LIZLLL();
                    c1157040g6d.LIZJ = new PthreadTimer("ErrorViewHelper");
                    c1157040g6d.LIZJ.schedule(new C1157050g6e(c1157040g6d, webView2), LuckyCatConfigManager.getInstance().getWebViewTimeOut() * 1000, 86400000L);
                    C1160410gC4.LIZJ("ErrorViewHelper", "startTimer start task");
                }
            }
            c1157040g6d.LIZIZ();
            if (c1157040g6d.LIZLLL) {
                c1157040g6d.LJFF = false;
                QmiHandler.removeMessages2(c1157040g6d.LJIILL, 90010);
                c1157040g6d.LJIILL.sendEmptyMessageDelayed(90010, LuckyCatConfigManager.getInstance().getWebViewTimeOut() * 1000);
            }
            if (c1157040g6d.LJIIJ) {
                if (QmiHandler.hasMessages2(c1157040g6d.LJIILL, 90011)) {
                    QmiHandler.removeMessages2(c1157040g6d.LJIILL, 90011);
                }
                c1157040g6d.LJIILL.sendEmptyMessageDelayed(90011, LuckyCatConfigManager.getInstance().getWebViewTabDetectBlankTime() * 1000);
            }
            if (LuckyCatConfigManager.getInstance().isEnableShowWebViewLoading() && !c1157040g6d.LIZ && (interfaceC1156830g6I = c1157040g6d.LIZIZ) != null && !interfaceC1156830g6I.isShowLoadingView()) {
                c1157040g6d.LIZIZ.showLoadingView();
                C1157710g7i c1157710g7i2 = c1157040g6d.LJIILIIL;
                if (c1157710g7i2 != null) {
                    c1157710g7i2.LJIJ();
                }
            }
        }
    }

    @Override // X.InterfaceC1151850fyG
    public final void VR(WebView webView, int i, String str) throws JSONException {
        if (this.j != null) {
            this.j.LIZJ(webView, i, str);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) throws JSONException {
        C1160410gC4.LIZJ("LuckyCatBrowserFragment", "onCreateView");
        ViewGroup viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, R.layout.__res_0x7f0d2353, viewGroup, false);
        this.l = viewGroup2;
        this.d = (ProgressBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.ywk);
        wV(viewGroup2);
        if (this.l != null && getContext() != null) {
            InterfaceC1156830g6I errorView = LuckyCatConfigManager.getInstance().getErrorView(getContext());
            this.k = errorView;
            if (errorView != null) {
                this.l.addView(errorView.getView(), 1, new ViewGroup.LayoutParams(-1, -1));
            }
        }
        return viewGroup2;
    }
}
