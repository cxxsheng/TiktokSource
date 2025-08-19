package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01hE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C443301hE {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String enterFrom, String str, String str2) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        HashMap map = new HashMap();
        map.put("click_position", str);
        LIZIZ("cityhotspot_bottom_bar_click", enterFrom, str2, map);
    }

    public static void LIZIZ(String str, String str2, String str3, HashMap map) {
        Object objCreateFailure;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("enter_from", str2);
        if (str3 != null) {
            try {
                Object objFromJson = GsonUtil.getGson().fromJson(str3, new TypeToken<Map<String, ? extends String>>() { // from class: X.01hF
                }.getType());
                Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                for (Map.Entry entry : ((Map) objFromJson).entrySet()) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bi.ugcfeed.uti.NearbyUgcDetailMobUtil", "mbotbarinn", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Result.m1865boximpl(objCreateFailure);
        }
        for (Map.Entry entry2 : map.entrySet()) {
            linkedHashMap.put(entry2.getKey(), entry2.getValue());
        }
        C1002310c54.LIZJ(str, linkedHashMap);
    }
}
