package X;

import O.O;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.business.GamePlatformType;
import com.bytedance.android.gamecp.common.track.GPCommonFilterName;
import com.bytedance.android.gamecp.common.track.GamecpTracker;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.11TQ, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11TQ {
    public static final /* synthetic */ int LIZ = 0;

    public static Map LIZIZ(HashMap legacyDataMap) {
        Intrinsics.checkNotNullParameter(legacyDataMap, "legacyDataMap");
        HashMap map = new HashMap();
        GamecpTracker gamecpTracker = GamecpTracker.LIZ;
        ArrayList arrayList = new ArrayList();
        Iterator<Map.Entry<GPCommonFilterName, List<String>>> it = GamecpTracker.LIZJ.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.addAll(it.next().getValue());
        }
        for (Map.Entry entry : legacyDataMap.entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (arrayList.contains(key)) {
                map.put(key, value);
            }
        }
        String str = (String) map.get("game_info");
        if (str == null || str.length() == 0) {
            map.put("game_info", LIZ(legacyDataMap));
        }
        return map;
    }

    public static void LIZJ(C19545211Sd downloadInfo) {
        JSONObject jSONObject;
        String str;
        Intrinsics.checkNotNullParameter(downloadInfo, "downloadInfo");
        try {
            HashMap<String, String> map = downloadInfo.LIZIZ;
            String str2 = map.get("attr");
            if (str2 != null && str2.length() != 0) {
                jSONObject = new JSONObject(str2);
            } else {
                jSONObject = new JSONObject();
            }
            String strOptString = jSONObject.optString("current_game_id");
            if (strOptString == null || strOptString.length() == 0) {
                String str3 = downloadInfo.LJIIJ;
                if (str3 == null) {
                    str3 = "";
                }
                jSONObject.put("current_game_id", str3);
            }
            String strOptString2 = jSONObject.optString("current_game_type");
            if (strOptString2 == null || strOptString2.length() == 0) {
                jSONObject.put("current_game_type", GamePlatformType.MOBILE_GAME.toTrackString());
            }
            String strOptString3 = jSONObject.optString("current_game_name");
            if (strOptString3 == null || strOptString3.length() == 0) {
                jSONObject.put("current_game_name", downloadInfo.LJJJJZI);
            }
            String strOptString4 = jSONObject.optString("test_id");
            if ((strOptString4 == null || strOptString4.length() == 0) && (str = downloadInfo.LJJZ) != null && str.length() != 0) {
                jSONObject.put("test_id", downloadInfo.LJJZ);
            }
            map.put("attr", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.tr.com30", "fil1cugai", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static String LIZ(HashMap legacyDataMap) {
        boolean z;
        boolean z2;
        JSONObject jSONObject;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        Intrinsics.checkNotNullParameter(legacyDataMap, "legacyDataMap");
        JSONObject jSONObject2 = new JSONObject();
        String str = (String) legacyDataMap.get("game_id");
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            try {
                JSONObject jSONObject3 = new JSONObject();
                String strC = O.C("app_", str);
                jSONObject3.put("biz_mode", legacyDataMap.get("biz_mode"));
                jSONObject3.put("biz_id", legacyDataMap.get("biz_id"));
                jSONObject3.put("biz_type", legacyDataMap.get("biz_type"));
                jSONObject3.put("biz_extra", legacyDataMap.get("biz_extra"));
                try {
                    String str2 = (String) legacyDataMap.get("game_attr");
                    if (str2 == null) {
                        str2 = "{}";
                    }
                    JSONObject jSONObject4 = new JSONObject(str2);
                    Iterator<String> itKeys = jSONObject4.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        jSONObject3.put(next, jSONObject4.opt(next));
                    }
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.g.bu.tr.com30", "con1gaifle", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
                jSONObject3.put("game_platform", "app");
                Result.m1866constructorimpl(jSONObject2.put(strC, jSONObject3));
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.a.g.bu.tr.com30", "con1gaifle", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th2));
            }
        }
        String str3 = (String) legacyDataMap.get("mp_info");
        if (str3 != null && str3.length() != 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        String str4 = "";
        if (!z2) {
            try {
                JSONObject jSONObject5 = new JSONObject(str3);
                Iterator<String> itKeys2 = jSONObject5.keys();
                while (itKeys2.hasNext()) {
                    String next2 = itKeys2.next();
                    JSONObject jSONObject6 = new JSONObject();
                    new StringBuilder();
                    String strC2 = O.C("mini_", next2);
                    jSONObject6.put("game_platform", "mini");
                    try {
                        Object objOpt = jSONObject5.opt(next2);
                        if (objOpt instanceof JSONObject) {
                            jSONObject = (JSONObject) objOpt;
                        } else if (objOpt instanceof String) {
                            jSONObject = new JSONObject((String) objOpt);
                        } else {
                            jSONObject = new JSONObject();
                        }
                        Result.m1866constructorimpl(jSONObject6.put("game_name", jSONObject.optString("mp_name", "")));
                    } catch (Throwable th3) {
                        CatcherTrace.reportThrowable(th3, "c.b.a.g.bu.tr.com30", "con1gaifle", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th3));
                    }
                    jSONObject2.put(strC2, jSONObject6);
                }
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th4) {
                CatcherTrace.reportThrowable(th4, "c.b.a.g.bu.tr.com30", "con1gaifle", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th4));
            }
        }
        try {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        } catch (Throwable th5) {
            th = th5;
        }
        try {
            Result.m1866constructorimpl(Unit.INSTANCE);
            return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        } catch (Throwable th6) {
            th = th6;
            str4 = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.tr.com30", "con1gaifle", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return str4;
        }
    }
}
