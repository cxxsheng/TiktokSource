package X;

import android.webkit.WebView;
import com.bytedance.android.annie.service.setting.AnnieConfigSettingKeys;
import com.bytedance.android.monitorV2.entity.FetchError;
import com.bytedance.android.monitorV2.webview.IWebViewMonitorHelper;
import com.bytedance.android.monitorV2.webview.WebViewMonitorHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0pje, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1527190pje implements InterfaceC1482300oZF {
    public static final C1527190pje LIZ = new C1527190pje();
    public static final boolean LIZIZ;

    @Override // X.InterfaceC1482300oZF
    public final IWebViewMonitorHelper.Config LIZIZ() {
        IWebViewMonitorHelper.Config configBuildConfig = WebViewMonitorHelper.getInstance().buildConfig();
        configBuildConfig.setVirtualAID("88888");
        return configBuildConfig;
    }

    @Override // X.InterfaceC1482300oZF
    public final C1GXN buildConfig() {
        C1GXE.LJII.getClass();
        C1GXN c1gxn = new C1GXN();
        c1gxn.LIZ = "88888";
        return c1gxn;
    }

    static {
        Boolean boolLIZ = AnnieConfigSettingKeys.LIVE_HYBRID_USE_MONITOR_SAMPLE_RATE.LIZ();
        Intrinsics.checkNotNullExpressionValue(boolLIZ, "getValue(...)");
        LIZIZ = boolLIZ.booleanValue();
    }

    @Override // X.InterfaceC1482300oZF
    public final void LIZJ(IWebViewMonitorHelper.Config config) {
        WebViewMonitorHelper.getInstance().initConfig(config);
    }

    @Override // X.InterfaceC1482300oZF
    public final void initConfig(C1GXN c1gxn) {
        C1GXE.LJII.initConfig(c1gxn);
    }

    @Override // X.InterfaceC1482300oZF
    public final void LIZ(WebView webView, String str, String method, int i, String str2) {
        Intrinsics.checkNotNullParameter(method, "method");
        Object objValueOf = 0;
        if (str2 != null) {
            try {
                int iLastIndexOf$default = StringsKt__StringsKt.lastIndexOf$default((CharSequence) str2, "InternalErrorCode=", 0, false, 6, (Object) null);
                String strSubstring = str2.substring(iLastIndexOf$default + 18, StringsKt__StringsKt.indexOf$default((CharSequence) str2, ',', iLastIndexOf$default, false, 4, (Object) null));
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                objValueOf = Integer.valueOf(Integer.parseInt(strSubstring));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.l.bro1.moi.liv742", "trgercodfme", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
                if (!Result.m1872isFailureimpl(objCreateFailure)) {
                    objValueOf = objCreateFailure;
                }
                objValueOf = (Number) objValueOf;
            }
        }
        if (LIZIZ) {
            FetchError fetchError = new FetchError();
            fetchError.url = str;
            fetchError.LIZ = i;
            Intrinsics.checkNotNull(objValueOf, "null cannot be cast to non-null type kotlin.Int");
            fetchError.requestErrorCode = ((Integer) objValueOf).intValue();
            fetchError.requestErrorMsg = str2;
            fetchError.method = method;
            WebViewMonitorHelper.getInstance().handleFetchError(webView, fetchError);
            return;
        }
        C1527180pjd c1527180pjd = new C1527180pjd();
        c1527180pjd.LIZIZ = str;
        c1527180pjd.LIZJ = i;
        Intrinsics.checkNotNull(objValueOf, "null cannot be cast to non-null type kotlin.Int");
        c1527180pjd.LIZLLL = ((Integer) objValueOf).intValue();
        c1527180pjd.LJ = str2;
        c1527180pjd.LIZ = method;
        C1GXE.LJII.handleFetchError(webView, c1527180pjd);
    }
}
