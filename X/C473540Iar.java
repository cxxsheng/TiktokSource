package X;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.bpea.hybrid.WebViewPageContextProvider;
import com.ss.android.ugc.aweme.bullet.experiments.HostLancetType;
import defpackage.v2;

/* renamed from: X.0Iar, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public class C473540Iar extends WebView {
    public static final /* synthetic */ int a = 0;

    public C484670Iso getAppContext() {
        return null;
    }

    public long getLoadingStatusCode() {
        return -3L;
    }

    public String getPerformanceTiming() {
        return null;
    }

    public void setScrollListener(InterfaceC473580Iav interfaceC473580Iav) {
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        if (C0WN4.LIZIZ(this, HostLancetType.WebViewLancet)) {
            super.onDetachedFromWindow();
        } else {
            WebViewPageContextProvider.INSTANCE.removePageContainer(this);
            super.onDetachedFromWindow();
        }
    }

    @Override // android.webkit.WebView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.m.v.web8.TTWebViewSupportWebView", "com_minigame_merge_miniapp_view_webcore_TTWebViewSupportWebView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.webkit.WebView
    public void evaluateJavascript(String str, ValueCallback<String> valueCallback) {
        SystemClock.elapsedRealtime();
        throw null;
    }

    @Override // android.webkit.WebView, android.view.View
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
    }
}
