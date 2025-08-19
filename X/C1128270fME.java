package X;

import android.app.Activity;
import com.GlobalProxyLancet;
import com.bytedance.ug.sdk.tools.lifecycle.LifecycleSDK;
import com.bytedance.ug.sdk.tools.lifecycle.callback.EmptyLifecycleCallback;
import com.ss.android.ugc.aweme.backflow.command.utils.RecordStage;
import com.ss.android.ugc.aweme.backflow.command.utils.ShareTimingTracker$reportEvent$1;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import org.json.JSONObject;

/* renamed from: X.0fME, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1128270fME extends EmptyLifecycleCallback {
    public static RecordStage c;
    public static long d;
    public static final C1128270fME a = new C1128270fME();
    public static final CopyOnWriteArrayList<RecordStage> b = new CopyOnWriteArrayList<>();
    public static boolean e = true;

    static {
        LifecycleSDK.registerAppLifecycleCallback(a);
    }

    @Override // com.bytedance.ug.sdk.tools.lifecycle.callback.EmptyLifecycleCallback, com.bytedance.ug.sdk.tools.lifecycle.callback.AppStatusCallback
    public final void onEnterBackground(Activity activity) {
        e = false;
    }

    public static void LJIJI(long j, RecordStage stage, String str) {
        Intrinsics.checkNotNullParameter(stage, "stage");
        CopyOnWriteArrayList<RecordStage> copyOnWriteArrayList = b;
        if (!copyOnWriteArrayList.contains(stage) || e) {
            copyOnWriteArrayList.add(stage);
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new ShareTimingTracker$reportEvent$1("reflow_timing_track", j, stage, str, null), 3, null);
        }
    }

    public static void LJIJ(String str, long j, RecordStage recordStage, String str2) {
        String value;
        if (recordStage == RecordStage.START_INIT) {
            d = j;
            c = recordStage;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.putOpt("stage", recordStage.getValue());
        RecordStage recordStage2 = c;
        if (recordStage2 != null) {
            value = recordStage2.getValue();
        } else {
            value = null;
        }
        jSONObject.putOpt("prev_stage", value);
        jSONObject.putOpt("duration", Long.valueOf(j - C997103oM.LIZ.LJIIIIZZ));
        jSONObject.putOpt("duration_diff", Long.valueOf(j - d));
        jSONObject.putOpt("local_time_ms", Long.valueOf(j));
        jSONObject.putOpt("is_cold_start", Boolean.valueOf(e));
        if (str2 != null) {
            jSONObject.putOpt("type", str2);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, jSONObject, "com.ss.android.ugc.aweme.backflow.command.utils.ShareTimingTracker", "com.ss.android.ugc.aweme.backflow.command.utils.ShareTimingTracker", "doReportEvent", "(Ljava/lang/String;JLcom/ss/android/ugc/aweme/backflow/command/utils/RecordStage;Ljava/lang/String;)V", "0");
        c = recordStage;
        d = j;
    }
}
