package X;

import android.app.Application;
import android.content.Context;
import com.bytedance.android.monitorV2.webview.HybridMonitorDefault;
import com.bytedance.android.monitorV2.webview.IWebViewMonitorHelper;
import com.bytedance.android.monitorV2.webview.WebViewMonitorHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lynx.hybrid.HybridEnvironment;
import com.bytedance.lynx.hybrid.webkit.WebKitView;
import com.bytedance.lynx.hybrid.webkit.extension.basic.BasicExtension;
import com.bytedance.pia.core.api.bridge.PiaMethod;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.webx.WebXEnv;
import com.bytedance.webx.core.webview.WebviewManager;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;

/* renamed from: X.0qeY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1562470qeY {
    public static IWebViewMonitorHelper.Config LIZ;
    public static int LIZIZ = 1;

    public static void LIZIZ() {
        Unit unit;
        IWebViewMonitorHelper.Config configBuildConfig = WebViewMonitorHelper.getInstance().buildConfig();
        LIZ = configBuildConfig;
        if (configBuildConfig != null) {
            configBuildConfig.setMonitor(new HybridMonitorDefault());
            configBuildConfig.setIsNeedMonitor(true);
            configBuildConfig.LIZ = new String[]{WebKitView.class.getName()};
        }
        HybridEnvironment.LJI.getClass();
        Application applicationLIZ = C1562830qf8.LIZ().LIZ();
        if (WebXEnv.LJI == null) {
            WebXEnv.LJI = applicationLIZ.getApplicationContext();
            WebXEnv.LJII = new C0W9A();
        }
        WebXEnv.initInstance("hybrid_webx_webkit", WebviewManager.class, new WebXEnv.InitBuilder() { // from class: X.0W9J
            @Override // com.bytedance.webx.WebXEnv.InitBuilder
            public final void LIZ(WebXEnv.Builder builder) {
                builder.addExtension(BasicExtension.class);
            }
        });
        Set<PiaMethod<?, ?>> set = C1562750qf0.LIZ;
        try {
            Context applicationContext = C1562830qf8.LIZ().LIZ().getApplicationContext();
            if (applicationContext != null && C1GBB.LIZ == null) {
                C1GBB.LIZ = applicationContext;
            }
            InterfaceC1483060oaT interfaceC1483060oaT = (InterfaceC1483060oaT) C525001uP.LIZ(InterfaceC1483060oaT.class);
            if (interfaceC1483060oaT != null) {
                interfaceC1483060oaT.LIZ(C1562750qf0.LIZIZ);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ly.hy.webkit.pi.PiaHelper", "initGlobal$hybrid_web_release", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0302  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x029c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.lynx.hybrid.webkit.WebKitView LIZ(X.InterfaceC1563760qgd r16, com.bytedance.lynx.hybrid.webkit.WebKitInitParams r17, com.bytedance.lynx.hybrid.param.HybridSchemaParam r18, final com.bytedance.lynx.hybrid.param.HybridContext r19, android.content.Context r20, X.C1562640qep r21) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 830
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1562470qeY.LIZ(X.0qgd, com.bytedance.lynx.hybrid.webkit.WebKitInitParams, com.bytedance.lynx.hybrid.param.HybridSchemaParam, com.bytedance.lynx.hybrid.param.HybridContext, android.content.Context, X.0qep):com.bytedance.lynx.hybrid.webkit.WebKitView");
    }
}
