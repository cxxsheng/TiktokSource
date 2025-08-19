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

/* renamed from: X.01e3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C423601e3 {
    public static boolean LIZ(String scene) {
        Integer num;
        Intrinsics.checkNotNullParameter(scene, "scene");
        C422801dv c422801dv = C422801dv.LIZ;
        Integer num2 = null;
        try {
            C422801dv.LIZ.getClass();
            Map<C423701e4, Object> map = C422801dv.LIZJ;
            if (map.containsKey(new C423701e4(scene, "life_mall_prefetch_data_config"))) {
                Object obj = ((LinkedHashMap) map).get(new C423701e4(scene, "life_mall_prefetch_data_config"));
                if (!(obj instanceof Integer)) {
                    obj = null;
                }
                num2 = (Integer) obj;
            } else {
                JsonElement jsonElementLIZ = C422801dv.LIZ(scene, "life_mall_prefetch_data_config");
                if (jsonElementLIZ != null) {
                    Object objFromJson = C021T.LIZIZ().fromJson(jsonElementLIZ, new TypeToken<Integer>() { // from class: X.01e5
                    }.getType());
                    if (!(objFromJson instanceof Integer)) {
                        objFromJson = null;
                    }
                    num = (Integer) objFromJson;
                } else {
                    num = null;
                }
                map.put(new C423701e4(scene, "life_mall_prefetch_data_config"), num);
                num2 = num;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.gue.per1.exp1.LifeMallDitoPrefetchExp", "ena", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                Ensure.ensureNotReachHere(thM1869exceptionOrNullimpl);
            } else {
                throw new KotlinNothingValueException();
            }
        }
        if (num2 == null || num2.intValue() < 1) {
            return false;
        }
        return true;
    }
}
