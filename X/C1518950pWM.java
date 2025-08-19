package X;

import android.view.View;
import android.webkit.WebView;
import com.bytedance.android.monitorV2.entity.CustomInfo;
import com.bytedance.android.monitorV2.lynx.LynxViewMonitor;
import com.bytedance.android.monitorV2.webview.WebViewMonitorHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.LynxView;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0pWM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1518950pWM {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(View hybridView, String methodName, String url, String errorMsg) {
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        Intrinsics.checkNotNullParameter(hybridView, "hybridView");
        try {
            CustomInfo.Builder builder = new CustomInfo.Builder("jsb2_finish_with_failure");
            builder.setSample(0);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("url", url);
            jSONObject.put("methodName", methodName);
            jSONObject.put("errorMsg", errorMsg);
            builder.setCategory(jSONObject);
            builder.setUrl(url);
            CustomInfo customInfo = builder.build();
            if (hybridView instanceof LynxView) {
                LynxViewMonitor instance = LynxViewMonitor.Companion.getINSTANCE();
                Intrinsics.checkNotNullExpressionValue(customInfo, "customInfo");
                instance.customReport(hybridView, customInfo);
            } else if (hybridView instanceof WebView) {
                WebViewMonitorHelper.getInstance().customReport((WebView) hybridView, customInfo);
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sd.xb.cn.ut.XBridgeMonitorHelper", "reportJSBFailed", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
