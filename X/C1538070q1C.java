package X;

import android.text.TextUtils;
import android.view.ActionMode;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.webkit.ValueCallback;
import android.widget.AbsListView;
import android.widget.GridView;
import android.widget.HorizontalScrollView;
import android.widget.ScrollView;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.android.annie.card.web.secLink.LiveSecLinkManager;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.ies.security.SecurityServiceImpl;
import com.bytedance.ies.security.settings.MultiPlatformSafeSettings;
import com.bytedance.ies.security.web.safe.SecLinkProcessorStub;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.bpea.hybrid.WebViewPageContextProvider;
import com.bytedance.webx.seclink.SecLinkFacade;
import com.bytedance.webx.seclink.base.ISecLinkStrategy;
import com.ss.android.ugc.aweme.bullet.experiments.HostLancetType;
import com.ss.android.ugc.aweme.teen.api.TeenInnerServiceProxy;
import defpackage.v2;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0q1C, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1538070q1C extends C839000Wox implements InterfaceC1538250q1U {
    public final List<C1538060q1B> v;
    public final ISecLinkStrategy w;
    public final boolean x;
    public WeakReference<ViewParent> y;
    public final boolean z;

    @Override // X.C0W76, android.webkit.WebView
    public final boolean canGoBack() {
        ISecLinkStrategy iSecLinkStrategy = this.w;
        if (iSecLinkStrategy != null) {
            if (LJIJJLI(this) && iSecLinkStrategy.canGoBack()) {
                return true;
            }
            return false;
        }
        return LJIJJLI(this);
    }

    @Override // android.webkit.WebView
    public final void destroy() {
        Iterator<T> it = this.v.iterator();
        while (it.hasNext()) {
            ((C1538060q1B) it.next()).LJIIJJI(this);
        }
        super.destroy();
    }

    @Override // android.webkit.WebView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        Iterator<T> it = this.v.iterator();
        while (it.hasNext()) {
            ((C1538060q1B) it.next()).LJIIJ(this);
        }
        super.onAttachedToWindow();
    }

    @Override // X.C839000Wox, X.C0W76, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        if (C0WN4.LIZIZ(this, HostLancetType.WebViewLancet)) {
            super.onDetachedFromWindow();
        } else {
            WebViewPageContextProvider.INSTANCE.removePageContainer(this);
            super.onDetachedFromWindow();
        }
    }

    @Override // X.C0W76, android.webkit.WebView
    public final void reload() {
        Iterator<T> it = this.v.iterator();
        while (it.hasNext()) {
            ((C1538060q1B) it.next()).LJJII(this);
        }
        super.reload();
    }

    @Override // X.C0W76, android.webkit.WebView
    public final void goBack() {
        Iterator<T> it = this.v.iterator();
        while (it.hasNext()) {
            ((C1538060q1B) it.next()).LJIILL(this);
        }
        ISecLinkStrategy iSecLinkStrategy = this.w;
        if (iSecLinkStrategy != null && iSecLinkStrategy.handleGoBack()) {
            return;
        }
        if (C0WN4.LIZIZ(this, HostLancetType.MultiPlatformLancet)) {
            LJIJ(this);
            return;
        }
        boolean zGoBack = SecurityServiceImpl.LJIIIIZZ().businessMutiPlatformSafeCall().goBack(this);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C1538070q1C.class.getCanonicalName());
        sb.append("@");
        sb.append(hashCode());
        StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("MultiPlatformSecurityLancet.goBack: permit=");
        sb2.append(!zGoBack);
        StringBuilderCache.release(sb2);
        if (zGoBack) {
            return;
        }
        LJIJ(this);
    }

    @Override // X.InterfaceC1538250q1U
    public void setCallback(InterfaceC1524250peu callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        ISecLinkStrategy iSecLinkStrategy = this.w;
        if (iSecLinkStrategy != null) {
            iSecLinkStrategy.LIZ(callback);
        }
    }

    public static boolean LJIJJLI(C839000Wox c839000Wox) {
        if (C0WN4.LIZIZ(c839000Wox, HostLancetType.MultiPlatformLancet)) {
            return LJIIZILJ(c839000Wox);
        }
        boolean zLJIIZILJ = LJIIZILJ(c839000Wox);
        if (zLJIIZILJ) {
            return SecurityServiceImpl.LJIIIIZZ().businessMutiPlatformSafeCall().canGoBack(c839000Wox);
        }
        return zLJIIZILJ;
    }

    @Override // X.InterfaceC1538250q1U
    public final void LIZIZ(String str) {
        ISecLinkStrategy iSecLinkStrategy = this.w;
        if (iSecLinkStrategy != null) {
            C1996607lB c1996607lB = LiveSecLinkManager.LIZ;
            if (LiveSecLinkManager.LIZJ() && SecLinkFacade.isSafeLinkEnable()) {
                iSecLinkStrategy.handleOverrideUrlLoading(str);
            }
        }
    }

    public static boolean LJIIZILJ(C839000Wox c839000Wox) {
        if (C0WN4.LIZIZ(c839000Wox, HostLancetType.SecLinkLancet)) {
            return super.canGoBack();
        }
        if (!MultiPlatformSafeSettings.INSTANCE.enableMultiPlatform()) {
            System.nanoTime();
            boolean zCanGoBack = SecLinkProcessorStub.INSTANCE.canGoBack(c839000Wox);
            System.nanoTime();
            if (super.canGoBack() && zCanGoBack) {
                return true;
            }
            return false;
        }
        return super.canGoBack();
    }

    public static void LJIJ(C839000Wox c839000Wox) {
        if (C0WN4.LIZIZ(c839000Wox, HostLancetType.SecLinkLancet)) {
            super.goBack();
            return;
        }
        if (!MultiPlatformSafeSettings.INSTANCE.enableMultiPlatform()) {
            System.nanoTime();
            boolean zGoBack = SecLinkProcessorStub.INSTANCE.goBack(c839000Wox);
            System.nanoTime();
            if (zGoBack) {
                return;
            }
        }
        super.goBack();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ViewParent LJJIFFI(View view) {
        ViewParent parent;
        View view2 = null;
        if (view == null || (parent = view.getParent()) == 0) {
            return null;
        }
        if (!(parent instanceof ViewPager) && !(parent instanceof AbsListView) && !(parent instanceof ScrollView) && !(parent instanceof HorizontalScrollView) && !(parent instanceof GridView)) {
            if (parent instanceof View) {
                view2 = (View) parent;
            }
            return LJJIFFI(view2);
        }
        return parent;
    }

    public final String LJJI(String str) {
        String strHandleLoadUrl;
        ISecLinkStrategy iSecLinkStrategy = this.w;
        if (iSecLinkStrategy != null) {
            if (LiveSecLinkManager.LIZJ() && SecLinkFacade.isSafeLinkEnable() && !TextUtils.isEmpty(str)) {
                strHandleLoadUrl = iSecLinkStrategy.handleLoadUrl(str);
                Intrinsics.checkNotNullExpressionValue(strHandleLoadUrl, "strategy.handleLoadUrl(url)");
                if (TextUtils.isEmpty(strHandleLoadUrl)) {
                }
                return strHandleLoadUrl;
            }
            strHandleLoadUrl = str;
            if (strHandleLoadUrl != null) {
                return strHandleLoadUrl;
            }
        }
        return str;
    }

    @Override // android.view.View
    public final ActionMode startActionMode(ActionMode.Callback callback) {
        if (this.x) {
            callback = new ActionModeCallbackC1533170ptI();
        }
        ActionMode actionModeStartActionMode = super.startActionMode(callback);
        Intrinsics.checkNotNullExpressionValue(actionModeStartActionMode, "super.startActionMode(\n …  else callback\n        )");
        return actionModeStartActionMode;
    }

    @Override // X.C839000Wox, X.C0W76, android.webkit.WebView, android.view.View
    public final boolean onTouchEvent(MotionEvent event) {
        ViewParent viewParent;
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.z) {
            WeakReference<ViewParent> weakReference = null;
            if (event.getAction() == 0) {
                ViewParent viewParentLJJIFFI = LJJIFFI(this);
                if (viewParentLJJIFFI != null) {
                    weakReference = new WeakReference<>(viewParentLJJIFFI);
                }
                this.y = weakReference;
                if (weakReference != null && (viewParent = weakReference.get()) != null) {
                    viewParent.requestDisallowInterceptTouchEvent(true);
                }
            } else if (event.getAction() == 3 || event.getAction() == 1) {
                this.y = null;
            }
        }
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(event));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, event, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.ann.car.web.v.ann82", "com_bytedance_android_annie_card_web_view_AnnieWebView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.C0W76, android.webkit.WebView
    public final void loadUrl(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        Iterator<T> it = this.v.iterator();
        while (it.hasNext()) {
            ((C1538060q1B) it.next()).LJIIZILJ(this, url);
        }
        String strLJJI = LJJI(url);
        if (C0WN4.LIZIZ(this, HostLancetType.MultiPlatformLancet)) {
            LJIJI(this, strLJJI);
            return;
        }
        String strOnLoadUrl = SecurityServiceImpl.LJIIIIZZ().businessMutiPlatformSafeCall().onLoadUrl(this, strLJJI);
        if (!TextUtils.isEmpty(strOnLoadUrl)) {
            strLJJI = strOnLoadUrl;
        }
        String strOnLoadUrl2 = TeenInnerServiceProxy.INSTANCE.onLoadUrl(this, strLJJI);
        if (!TextUtils.isEmpty(strOnLoadUrl2)) {
            strLJJI = strOnLoadUrl2;
        }
        LJIJI(this, strLJJI);
    }

    @Override // android.view.View
    public final ActionMode startActionMode(ActionMode.Callback callback, int i) {
        if (this.x) {
            callback = new ActionModeCallbackC1533170ptI();
        }
        ActionMode actionModeStartActionMode = super.startActionMode(callback, i);
        Intrinsics.checkNotNullExpressionValue(actionModeStartActionMode, "super.startActionMode(\n … callback, type\n        )");
        return actionModeStartActionMode;
    }

    public static void LJIJI(C839000Wox c839000Wox, String str) {
        if (C0WN4.LIZIZ(c839000Wox, HostLancetType.SecLinkLancet)) {
            LJIL(c839000Wox, str);
            return;
        }
        if (!MultiPlatformSafeSettings.INSTANCE.enableMultiPlatform()) {
            System.nanoTime();
            String strOnLoadUrl = SecLinkProcessorStub.INSTANCE.onLoadUrl(c839000Wox, str);
            System.nanoTime();
            if (!TextUtils.isEmpty(strOnLoadUrl)) {
                str = strOnLoadUrl;
            }
        }
        LJIL(c839000Wox, str);
    }

    @Override // android.webkit.WebView
    public final void evaluateJavascript(String script, ValueCallback<String> valueCallback) {
        Intrinsics.checkNotNullParameter(script, "script");
        try {
            super.evaluateJavascript(script, valueCallback);
            Iterator<T> it = this.v.iterator();
            while (it.hasNext()) {
                ((C1538060q1B) it.next()).LJIIL(script);
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ann.car.web.v.ann82", "evajav", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static void LJIL(C839000Wox c839000Wox, String str) {
        if (!HeliosOptimize.shouldSkip(8400104, c839000Wox)) {
            Object[] objArr = {str};
            if (!HeliosOptimize.shouldSkip(8400104, c839000Wox, objArr)) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)V");
                extraInfo.setHashTokenValue(1562516531);
                extraInfo.psm = 0;
                if (heliosApiHook.preInvoke(8400104, "com/bytedance/android/annie/card/web/view/RoundRectWebView", "loadUrl", c839000Wox, objArr, "void", extraInfo).isIntercept()) {
                    return;
                }
            }
        }
        super.loadUrl(str);
    }

    @Override // X.C0W76, android.webkit.WebView
    public final void loadUrl(String url, Map<String, String> additionalHttpHeaders) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(additionalHttpHeaders, "additionalHttpHeaders");
        Iterator<T> it = this.v.iterator();
        while (it.hasNext()) {
            ((C1538060q1B) it.next()).LJIIZILJ(this, url);
        }
        String strLJJI = LJJI(url);
        if (C0WN4.LIZIZ(this, HostLancetType.MultiPlatformLancet)) {
            LJIJJ(this, strLJJI, additionalHttpHeaders);
            return;
        }
        String strOnLoadUrl = SecurityServiceImpl.LJIIIIZZ().businessMutiPlatformSafeCall().onLoadUrl(this, strLJJI);
        if (!TextUtils.isEmpty(strOnLoadUrl)) {
            strLJJI = strOnLoadUrl;
        }
        String strOnLoadUrl2 = TeenInnerServiceProxy.INSTANCE.onLoadUrl(this, strLJJI);
        if (!TextUtils.isEmpty(strOnLoadUrl2)) {
            strLJJI = strOnLoadUrl2;
        }
        LJIJJ(this, strLJJI, additionalHttpHeaders);
    }

    public static void LJIJJ(C839000Wox c839000Wox, String str, Map map) {
        if (C0WN4.LIZIZ(c839000Wox, HostLancetType.SecLinkLancet)) {
            LJJ(c839000Wox, str, map);
            return;
        }
        if (!MultiPlatformSafeSettings.INSTANCE.enableMultiPlatform()) {
            System.nanoTime();
            String strOnLoadUrl = SecLinkProcessorStub.INSTANCE.onLoadUrl(c839000Wox, str);
            System.nanoTime();
            if (!TextUtils.isEmpty(strOnLoadUrl)) {
                str = strOnLoadUrl;
            }
        }
        LJJ(c839000Wox, str, map);
    }

    public static void LJJ(C839000Wox c839000Wox, String str, Map map) {
        if (!HeliosOptimize.shouldSkip(8400104, c839000Wox)) {
            Object[] objArr = {str, map};
            if (!HeliosOptimize.shouldSkip(8400104, c839000Wox, objArr)) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;Ljava/util/Map;)V");
                extraInfo.setHashTokenValue(860093427);
                extraInfo.psm = 0;
                if (heliosApiHook.preInvoke(8400104, "com/bytedance/android/annie/card/web/view/RoundRectWebView", "loadUrl", c839000Wox, objArr, "void", extraInfo).isIntercept()) {
                    return;
                }
            }
        }
        super.loadUrl(str, map);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0034 A[EDGE_INSN: B:97:0x0034->B:16:0x0034 BREAK  A[LOOP:0: B:41:0x00a9->B:98:?]] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00d7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C1538070q1C(android.content.Context r11, com.bytedance.android.annie.scheme.vo.refactor.CardParamVoNew r12, java.util.List<? extends X.C1538060q1B> r13) {
        /*
            Method dump skipped, instructions count: 402
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1538070q1C.<init>(android.content.Context, com.bytedance.android.annie.scheme.vo.refactor.CardParamVoNew, java.util.List):void");
    }

    @Override // android.webkit.WebView, android.view.View
    public final void onOverScrolled(int i, int i2, boolean z, boolean z2) {
        WeakReference<ViewParent> weakReference;
        if (this.z && (weakReference = this.y) != null) {
            ViewParent viewParent = weakReference.get();
            if (viewParent != null) {
                viewParent.requestDisallowInterceptTouchEvent(false);
            }
            this.y = null;
        }
        super.onOverScrolled(i, i2, z, z2);
    }
}
