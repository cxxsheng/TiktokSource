package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import java.util.LinkedHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1FNg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2309971FNg {
    public static final /* synthetic */ int LIZ = 0;

    public static int LIZLLL(String showType) {
        Intrinsics.checkNotNullParameter(showType, "showType");
        if (Intrinsics.areEqual(showType, "follow_video")) {
            return 1;
        }
        if (Intrinsics.areEqual(showType, "change_small")) {
            return 2;
        }
        return -1;
    }

    public static void LIZ(int i, String activityId, int i2, int i3, String str) {
        Intrinsics.checkNotNullParameter(activityId, "activityId");
        LJ("activity_video_enter_activity_page", i, activityId, i2, i3, str, null);
    }

    public static void LIZIZ(int i, String activityId, int i2, int i3, String str, Function1 function1) {
        Intrinsics.checkNotNullParameter(activityId, "activityId");
        LJ("activity_video_show", i, activityId, i2, i3, str, function1);
    }

    public static void LJ(String str, int i, String str2, int i2, int i3, String str3, Function1 function1) {
        JSONObject jSONObject;
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("activity_id", str2);
            linkedHashMap.put("show_type", Integer.valueOf(i2));
            linkedHashMap.put("video_type", Integer.valueOf(i3));
            linkedHashMap.put("aweme_id", str3);
            if (function1 == null) {
                jSONObject = new JSONObject(linkedHashMap);
            } else {
                function1.invoke(linkedHashMap);
                jSONObject = new JSONObject(linkedHashMap);
            }
            TerminalMonitor.monitorStatusRate(str, i, jSONObject);
            CampaignLogger.INSTANCE.w("activity_video", str + "  -  status=" + i + " - " + jSONObject);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.spe.int24.ter2", "ter1moe", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
