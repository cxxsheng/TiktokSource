package X;

import android.net.Uri;
import android.os.SystemClock;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.18Eb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21292218Eb {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(C21292118Ea novelPluginReportParams) {
        boolean z;
        String queryParameter;
        Intrinsics.checkNotNullParameter(novelPluginReportParams, "novelPluginReportParams");
        try {
            String str = novelPluginReportParams.LIZJ;
            String str2 = novelPluginReportParams.LJFF;
            if (str2 == null) {
                if (str != null && str.length() != 0) {
                    z = false;
                } else {
                    z = true;
                }
                str2 = "";
                if (!z) {
                    try {
                        queryParameter = Uri.parse(Uri.parse(str).getQueryParameter("url")).getQueryParameter("parent_enterfrom");
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.nov1.nov3", "gpar4f", "java/lang/Throwable", ProfileManager.VERSION);
                        queryParameter = "unknown";
                    }
                    if (queryParameter != null) {
                        str2 = queryParameter;
                    }
                }
            }
            long jElapsedRealtime = SystemClock.elapsedRealtime() - novelPluginReportParams.LIZIZ;
            JSONObject jSONObject = novelPluginReportParams.LJI;
            jSONObject.put("sub_enter_from", str2);
            jSONObject.put("total_cost", jElapsedRealtime);
            jSONObject.put("succeed", novelPluginReportParams.LIZLLL);
            jSONObject.put("message", novelPluginReportParams.LJ);
            jSONObject.put("enter_from", novelPluginReportParams.LIZ);
            TrackerAttributionWrapper.appLogNewUtilsOnEventV3("novel_plugin_state", jSONObject, "com.bytedance.ies.ugc.aweme.novelapi.NovelPluginMonitor", "com.bytedance.ies.ugc.aweme.novelapi.NovelPluginMonitor", "reportNovelPluginSate", "(Lcom/bytedance/ies/ugc/aweme/novelapi/NovelPluginReportParams;)V", "0");
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.ie.u.aw.nov1.nov3", "rnovplusat3", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th2));
        }
    }
}
