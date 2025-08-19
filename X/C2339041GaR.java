package X;

import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.android.marketing.sdk.impl.data.TrackData;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.Collection;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.1GaR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2339041GaR {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZLLL(String str, String str2, String str3, String str4, String str5) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("rit", str);
            jSONObject.putOpt("comp_name", str2);
            jSONObject.putOpt("action_name", str3);
            jSONObject.putOpt("page_name", str4);
            jSONObject.putOpt("enter_from", str5);
            LIZ("ec_marketing_action", jSONObject, null, null, 12);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.mar.sd.im.ut.ecm6", "momar1per1act", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static void LIZ(String name, JSONObject category, JSONObject jSONObject, JSONObject jSONObject2, int i) {
        if ((i & 4) != 0) {
            jSONObject = null;
        }
        if ((i & 8) != 0) {
            jSONObject2 = null;
        }
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(category, "category");
        try {
            category.putOpt("EVENT_ORIGIN_FEATURE", "TEMAI");
            ApmAgent.monitorEvent(name, category, jSONObject, jSONObject2);
            JSONObject jSONObject3 = new JSONObject();
            C496101pk.LIZJ(jSONObject3, category, false);
            C496101pk.LIZJ(jSONObject3, jSONObject, false);
            C496101pk.LIZJ(jSONObject3, jSONObject2, false);
            TrackerAttributionWrapper.appLogNewUtilsOnEventV3(name, jSONObject3, "com.bytedance.android.marketing.sdk.impl.utils.ECMarketingMonitor", "com.bytedance.android.marketing.sdk.impl.utils.ECMarketingMonitor", "monitor", "(Ljava/lang/String;Lorg/json/JSONObject;Lorg/json/JSONObject;Lorg/json/JSONObject;)V", "0");
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.mar.sd.im.ut.ecm6", "mo", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static void LIZIZ(TrackData trackData, String page, List rits, int i, String errorMsg) {
        Intrinsics.checkNotNullParameter(trackData, "trackData");
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(rits, "rits");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("status", Integer.valueOf(i));
            jSONObject.putOpt("page", page);
            jSONObject.putOpt("err_msg", errorMsg);
            jSONObject.put("rits", new JSONArray((Collection) rits));
            ECHybridGsonUtilKt.LIZ(jSONObject, C496101pk.LIZLLL(trackData));
            LIZ("ec_marketing_init", jSONObject, null, null, 12);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.mar.sd.im.ut.ecm6", "momar1in", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static void LIZJ(TrackData trackData, String str, int i, String str2, String str3) {
        Intrinsics.checkNotNullParameter(trackData, "trackData");
        try {
            JSONObject jSONObject = new JSONObject();
            ECHybridGsonUtilKt.LIZ(jSONObject, C496101pk.LIZLLL(trackData));
            jSONObject.putOpt("schema", str);
            jSONObject.putOpt("status", Integer.valueOf(i));
            jSONObject.putOpt("comp_name", str2);
            jSONObject.putOpt("rit", str3);
            LIZ("ec_marketing_monitor_load", jSONObject, null, null, 12);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.mar.sd.im.ut.ecm6", "momar1lo", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
