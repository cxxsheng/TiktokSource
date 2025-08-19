package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.homepage.tab.slomonitor.HomePageSLOMonitor;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1BXd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public abstract class AbstractC2210621BXd extends HomePageSLOMonitor {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC2210621BXd(String scene) {
        super(scene);
        Intrinsics.checkNotNullParameter(scene, "scene");
    }

    public final void LIZJ(List<String> tabidList) {
        Intrinsics.checkNotNullParameter(tabidList, "tabidList");
        C1BNP c1bnp = C1BNP.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("home_");
        sb.append(this.LIZ);
        sb.append("_build reportTabBuild:");
        sb.append(tabidList);
        c1bnp.LIZLLL("TabSLOMonitor", StringBuilderCache.release(sb));
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("tab_ids", tabidList);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("tab_counts", ((ArrayList) tabidList).size());
        LIZ("build", 0, jSONObject, jSONObject2);
    }

    public final void LJII(int i, Integer num, String tabid, String str) {
        Intrinsics.checkNotNullParameter(tabid, "tabid");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("tabid", tabid);
        jSONObject.put("position", i);
        jSONObject.put("parent_position", num);
        jSONObject.put("parent_id", str);
        LIZIZ(0, "show", jSONObject);
    }

    public static void LJFF(AbstractC2210621BXd abstractC2210621BXd, String str, long j, String str2, String str3, boolean z) {
        abstractC2210621BXd.LJ(2, 0, j, str, str2, str3, z, false);
    }

    public final void LIZLLL(String tabid, int i, String str, Integer num, Boolean bool, Long l) throws JSONException {
        boolean zBooleanValue;
        Intrinsics.checkNotNullParameter(tabid, "tabid");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("tabid", tabid);
        jSONObject.put("position", i);
        jSONObject.put("parent_position", num);
        jSONObject.put("parent_id", str);
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        jSONObject.put("is_intercept", zBooleanValue);
        if (l != null && l.longValue() > 0) {
            jSONObject.put("touch_to_click_time", l.longValue());
        }
        LIZIZ(0, "click", jSONObject);
    }

    public static void LJI(AbstractC2210621BXd abstractC2210621BXd, String str, long j, String str2, boolean z, int i, boolean z2, int i2) {
        boolean z3 = z2;
        int i3 = i;
        boolean z4 = z;
        if ((i2 & 8) != 0) {
            z4 = false;
        }
        if ((i2 & 16) != 0) {
            i3 = 0;
        }
        if ((i2 & 32) != 0) {
            z3 = false;
        }
        abstractC2210621BXd.LJ(1, i3, j, str, str2, null, z4, z3);
    }

    public final void LJ(int i, int i2, long j, String str, String str2, String str3, boolean z, boolean z2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("tabid", str);
            jSONObject.put("url", str2);
            jSONObject.put("extra_info", str3);
            jSONObject.put("is_opt", z);
            jSONObject.put("cache_type", i2);
            jSONObject.put("is_start", z2);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("duration", j);
            LIZ("lottie", i, jSONObject, jSONObject2);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ho.tab.slo2.tab37", "rtablot", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
