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

/* renamed from: X.01e8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C424101e8 {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(String scene) {
        Integer num;
        Intrinsics.checkNotNullParameter(scene, "scene");
        C422801dv c422801dv = C422801dv.LIZ;
        Integer num2 = null;
        try {
            C422801dv.LIZ.getClass();
            Map<C423701e4, Object> map = C422801dv.LIZJ;
            if (map.containsKey(new C423701e4(scene, "life_mall_video_card_render_opt"))) {
                Object obj = ((LinkedHashMap) map).get(new C423701e4(scene, "life_mall_video_card_render_opt"));
                if (!(obj instanceof Integer)) {
                    obj = null;
                }
                num = (Integer) obj;
            } else {
                JsonElement jsonElementLIZ = C422801dv.LIZ(scene, "life_mall_video_card_render_opt");
                if (jsonElementLIZ != null) {
                    Object objFromJson = C021T.LIZIZ().fromJson(jsonElementLIZ, new TypeToken<Integer>() { // from class: X.01e9
                    }.getType());
                    boolean z = objFromJson instanceof Integer;
                    Object obj2 = objFromJson;
                    if (!z) {
                        obj2 = null;
                    }
                    num2 = (Integer) obj2;
                }
                map.put(new C423701e4(scene, "life_mall_video_card_render_opt"), num2);
                num = num2;
            }
            if (num != null && num.intValue() == 1) {
                return true;
            }
            return false;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.gue.per1.exp1.lif13", "ena", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                Ensure.ensureNotReachHere(thM1869exceptionOrNullimpl);
                return false;
            }
            throw new KotlinNothingValueException();
        }
    }
}
