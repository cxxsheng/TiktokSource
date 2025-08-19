package X;

import com.bytedance.android.gamecp.host_api.model.abtest.ClientABTestKey;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gamecp.cloudgame_impl.helper.performance.precise.PreciseExposureHelper;
import com.bytedance.gamecp.cloudgame_impl.helper.performance.precise.PreciseMatchHelper;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.124o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C197387124o {
    public static String LIZ(String str) {
        Object objCreateFailure;
        List<String> listLIZIZ;
        boolean z;
        boolean z2;
        Object objCreateFailure2;
        PreciseExposureHelper.c.getValue().getClass();
        String json = null;
        try {
            listLIZIZ = C197390124r.LIZ().LIZIZ();
            if (listLIZIZ != null && !listLIZIZ.isEmpty()) {
                z = true;
            } else {
                z = false;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.g.cl.h.pe.precise.PreciseRtcLibraParser", "gvpaandman8con", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (z) {
            if (str != null && str.length() != 0) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (!z2) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (String str2 : listLIZIZ) {
                    ClientABTestKey clientABTestKey = new ClientABTestKey(str2, String.class, "", "云游戏性能配置实验");
                    String str3 = (String) C197388124p.LIZIZ(clientABTestKey);
                    try {
                        objCreateFailure2 = new JSONObject(str3);
                        Result.m1866constructorimpl(objCreateFailure2);
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.g.cl.h.pe.precise.PreciseRtcLibraParser", "gvpaandman8con", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure2 = ResultKt.createFailure(th2);
                        Result.m1866constructorimpl(objCreateFailure2);
                    }
                    if (Result.m1872isFailureimpl(objCreateFailure2)) {
                        objCreateFailure2 = null;
                    }
                    JSONObject jSONObject = (JSONObject) objCreateFailure2;
                    if (jSONObject != null && PreciseMatchHelper.LIZ(str, clientABTestKey, jSONObject)) {
                        linkedHashMap.put(StringsKt__StringsKt.removePrefix(str2, (CharSequence) "live_gmcp_client_exposure_rtc_mana_"), str3);
                    }
                }
                if (!linkedHashMap.isEmpty()) {
                    json = new Gson().toJson(linkedHashMap);
                }
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl != null) {
                    C1484260ocP.LIZJ("PreciseRtcLibraParser", thM1869exceptionOrNullimpl, false);
                }
            }
        }
        return json;
    }
}
