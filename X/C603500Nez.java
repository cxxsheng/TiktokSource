package X;

import com.bytedance.android.ec.sdk.helper.ECEventService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Nez, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C603500Nez {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String url, String type, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(type, "type");
        ECEventService eCEventService = ECEventService.INSTANCE;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("url", url);
            jSONObject.putOpt("container_type", type);
            if (z) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            Result.m1866constructorimpl(jSONObject.putOpt("success", str));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.tab1.ann1.ut.MobUtils", "mobHybridComponentCreate", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        eCEventService.logV3("ec_tabkit_create_hybrid_component", jSONObject);
    }

    public static void LIZIZ(String str, String str2, Map map, boolean z) {
        String str3;
        Unit unit;
        ECEventService eCEventService = ECEventService.INSTANCE;
        JSONObject jSONObject = new JSONObject();
        if (str == null) {
            str = "";
        }
        try {
            jSONObject.putOpt("load_url", str);
            jSONObject.putOpt("load_type", str2);
            if (z) {
                str3 = ProfileManager.VERSION;
            } else {
                str3 = "0";
            }
            jSONObject.putOpt("success", str3);
            if (map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    jSONObject.putOpt((String) entry.getKey(), entry.getValue());
                }
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.tab1.ann1.ut.MobUtils", "mobLynxLoad", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        eCEventService.logV3("ec_tabkit_anniex_lynx_load", jSONObject);
    }

    public static void LIZJ(String str, String str2, String str3, boolean z) {
        String str4;
        ECEventService eCEventService = ECEventService.INSTANCE;
        JSONObject jSONObject = new JSONObject();
        if (str == null) {
            str = "";
        }
        try {
            jSONObject.putOpt("load_url", str);
            jSONObject.putOpt("load_type", str2);
            jSONObject.putOpt("stage", str3);
            if (z) {
                str4 = ProfileManager.VERSION;
            } else {
                str4 = "0";
            }
            Result.m1866constructorimpl(jSONObject.putOpt("is_downgrade", str4));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.tab1.ann1.ut.MobUtils", "mobLynxLoadProcess", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        eCEventService.logV3("ec_tabkit_anniex_lynx_load_process", jSONObject);
    }
}
