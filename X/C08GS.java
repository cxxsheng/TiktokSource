package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.HashMap;
import java.util.Map;
import kotlin.internal.ProgressionUtilKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.08GS, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08GS implements InterfaceC1280050jJ2 {
    public static final C08GS LIZ = new C08GS();

    @Override // X.InterfaceC1280050jJ2
    public final void LIZ(int i, Map<String, Object> map) {
        String str;
        int i2 = 0;
        if (i == 0 && (str = (String) ((HashMap) map).get("tasco_task_info")) != null) {
            String str2 = C1280020jIz.LIZIZ;
            Intrinsics.checkNotNullExpressionValue(str2, "access$getOKHTTP_CONNECTION_POOL$p(...)");
            if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) str2, false, 2, (Object) null) || StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "com.bytedance.mira", false, 2, (Object) null)) {
                return;
            }
        }
        try {
            String json = GsonUtil.toJson(map);
            JSONObject jSONObject = new JSONObject(json);
            Intrinsics.checkNotNull(json);
            int progressionLastElement = ProgressionUtilKt.getProgressionLastElement(0, json.length() - 1, ReportExperiment.REPORT_RANDOM_MAX);
            if (progressionLastElement >= 0) {
                while (true) {
                    int i3 = i2 + ReportExperiment.REPORT_RANDOM_MAX;
                    if (i3 < json.length()) {
                        Intrinsics.checkNotNullExpressionValue(json.substring(i2, i3), "substring(...)");
                    } else {
                        Intrinsics.checkNotNullExpressionValue(json.substring(i2), "substring(...)");
                    }
                    if (i2 == progressionLastElement) {
                        break;
                    } else {
                        i2 = i3;
                    }
                }
            }
            TerminalMonitor.monitorCommonLog("tasco_monitor", jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.thr2.TascoMonitorController$REPORTER$1", "r", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
