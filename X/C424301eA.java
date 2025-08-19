package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.reflect.TypeToken;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.KotlinNothingValueException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01eA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C424301eA {
    public final Map<String, Object> LIZ;
    public Map<String, String> LIZIZ;

    public C424301eA(String scene) {
        Map<String, Object> map;
        Intrinsics.checkNotNullParameter(scene, "scene");
        C422801dv c422801dv = C422801dv.LIZ;
        Map<String, Object> map2 = null;
        try {
            C422801dv.LIZ.getClass();
            Map<C423701e4, Object> map3 = C422801dv.LIZJ;
            if (map3.containsKey(new C423701e4(scene, "life_mall_lynx_append_query"))) {
                Object obj = ((LinkedHashMap) map3).get(new C423701e4(scene, "life_mall_lynx_append_query"));
                map2 = (Map) (obj instanceof Map ? obj : null);
            } else {
                JsonElement jsonElementLIZ = C422801dv.LIZ(scene, "life_mall_lynx_append_query");
                if (jsonElementLIZ != null) {
                    Object objFromJson = C021T.LIZIZ().fromJson(jsonElementLIZ, new TypeToken<Map<String, ? extends String>>() { // from class: X.01eB
                    }.getType());
                    map = (Map) (objFromJson instanceof Map ? objFromJson : null);
                } else {
                    map = null;
                }
                map3.put(new C423701e4(scene, "life_mall_lynx_append_query"), map);
                map2 = map;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.gue.exp1.lif38", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                Ensure.ensureNotReachHere(thM1869exceptionOrNullimpl);
            } else {
                throw new KotlinNothingValueException();
            }
        }
        this.LIZ = map2;
    }
}
