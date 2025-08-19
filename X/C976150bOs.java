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

/* renamed from: X.0bOs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C976150bOs {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(String scene) {
        C976140bOr c976140bOr;
        Intrinsics.checkNotNullParameter(scene, "scene");
        C422801dv c422801dv = C422801dv.LIZ;
        C976140bOr c976140bOr2 = null;
        try {
            C422801dv.LIZ.getClass();
            Map<C423701e4, Object> map = C422801dv.LIZJ;
            if (map.containsKey(new C423701e4(scene, "life_mall_behavior_request_configs"))) {
                Object obj = ((LinkedHashMap) map).get(new C423701e4(scene, "life_mall_behavior_request_configs"));
                if (!(obj instanceof C976140bOr)) {
                    obj = null;
                }
                c976140bOr = (C976140bOr) obj;
            } else {
                JsonElement jsonElementLIZ = C422801dv.LIZ(scene, "life_mall_behavior_request_configs");
                if (jsonElementLIZ != null) {
                    Object objFromJson = C021T.LIZIZ().fromJson(jsonElementLIZ, new TypeToken<C976140bOr>() { // from class: X.0bOt
                    }.getType());
                    boolean z = objFromJson instanceof C976140bOr;
                    Object obj2 = objFromJson;
                    if (!z) {
                        obj2 = null;
                    }
                    c976140bOr2 = (C976140bOr) obj2;
                }
                map.put(new C423701e4(scene, "life_mall_behavior_request_configs"), c976140bOr2);
                c976140bOr = c976140bOr2;
            }
            if (c976140bOr != null) {
                return c976140bOr.LIZIZ();
            }
            return false;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.gue.exp1.LifeMallBehaviorRequestExp", "enableClickAppend", "java/lang/Throwable", ProfileManager.VERSION);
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

    public static boolean LIZIZ(String scene) {
        C976140bOr c976140bOr;
        Intrinsics.checkNotNullParameter(scene, "scene");
        C422801dv c422801dv = C422801dv.LIZ;
        C976140bOr c976140bOr2 = null;
        try {
            C422801dv.LIZ.getClass();
            Map<C423701e4, Object> map = C422801dv.LIZJ;
            if (map.containsKey(new C423701e4(scene, "life_mall_behavior_request_configs"))) {
                Object obj = ((LinkedHashMap) map).get(new C423701e4(scene, "life_mall_behavior_request_configs"));
                if (!(obj instanceof C976140bOr)) {
                    obj = null;
                }
                c976140bOr = (C976140bOr) obj;
            } else {
                JsonElement jsonElementLIZ = C422801dv.LIZ(scene, "life_mall_behavior_request_configs");
                if (jsonElementLIZ != null) {
                    Object objFromJson = C021T.LIZIZ().fromJson(jsonElementLIZ, new TypeToken<C976140bOr>() { // from class: X.0bOu
                    }.getType());
                    boolean z = objFromJson instanceof C976140bOr;
                    Object obj2 = objFromJson;
                    if (!z) {
                        obj2 = null;
                    }
                    c976140bOr2 = (C976140bOr) obj2;
                }
                map.put(new C423701e4(scene, "life_mall_behavior_request_configs"), c976140bOr2);
                c976140bOr = c976140bOr2;
            }
            if (c976140bOr != null) {
                return c976140bOr.LIZJ();
            }
            return false;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.gue.exp1.LifeMallBehaviorRequestExp", "enableShowAppend", "java/lang/Throwable", ProfileManager.VERSION);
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

    public static C975830bOM LIZJ(String scene) {
        C976140bOr c976140bOr;
        Intrinsics.checkNotNullParameter(scene, "scene");
        C422801dv c422801dv = C422801dv.LIZ;
        try {
            C422801dv.LIZ.getClass();
            Map<C423701e4, Object> map = C422801dv.LIZJ;
            if (map.containsKey(new C423701e4(scene, "life_mall_behavior_request_configs"))) {
                Object obj = ((LinkedHashMap) map).get(new C423701e4(scene, "life_mall_behavior_request_configs"));
                if (!(obj instanceof C976140bOr)) {
                    obj = null;
                }
                c976140bOr = (C976140bOr) obj;
            } else {
                JsonElement jsonElementLIZ = C422801dv.LIZ(scene, "life_mall_behavior_request_configs");
                if (jsonElementLIZ != null) {
                    Object objFromJson = C021T.LIZIZ().fromJson(jsonElementLIZ, new TypeToken<C976140bOr>() { // from class: X.0bOv
                    }.getType());
                    if (!(objFromJson instanceof C976140bOr)) {
                        objFromJson = null;
                    }
                    c976140bOr = (C976140bOr) objFromJson;
                } else {
                    c976140bOr = null;
                }
                map.put(new C423701e4(scene, "life_mall_behavior_request_configs"), c976140bOr);
            }
            if (c976140bOr == null) {
                return null;
            }
            return c976140bOr.LIZ();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.gue.exp1.LifeMallBehaviorRequestExp", "getClickConfiguration", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                Ensure.ensureNotReachHere(thM1869exceptionOrNullimpl);
                return null;
            }
            throw new KotlinNothingValueException();
        }
    }

    public static C975830bOM LIZLLL(String scene) {
        C976140bOr c976140bOr;
        Intrinsics.checkNotNullParameter(scene, "scene");
        C422801dv c422801dv = C422801dv.LIZ;
        try {
            C422801dv.LIZ.getClass();
            Map<C423701e4, Object> map = C422801dv.LIZJ;
            if (map.containsKey(new C423701e4(scene, "life_mall_behavior_request_configs"))) {
                Object obj = ((LinkedHashMap) map).get(new C423701e4(scene, "life_mall_behavior_request_configs"));
                if (!(obj instanceof C976140bOr)) {
                    obj = null;
                }
                c976140bOr = (C976140bOr) obj;
            } else {
                JsonElement jsonElementLIZ = C422801dv.LIZ(scene, "life_mall_behavior_request_configs");
                if (jsonElementLIZ != null) {
                    Object objFromJson = C021T.LIZIZ().fromJson(jsonElementLIZ, new TypeToken<C976140bOr>() { // from class: X.0bOw
                    }.getType());
                    if (!(objFromJson instanceof C976140bOr)) {
                        objFromJson = null;
                    }
                    c976140bOr = (C976140bOr) objFromJson;
                } else {
                    c976140bOr = null;
                }
                map.put(new C423701e4(scene, "life_mall_behavior_request_configs"), c976140bOr);
            }
            if (c976140bOr == null) {
                return null;
            }
            return c976140bOr.LIZLLL();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.gue.exp1.LifeMallBehaviorRequestExp", "getShowConfiguration", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                Ensure.ensureNotReachHere(thM1869exceptionOrNullimpl);
                return null;
            }
            throw new KotlinNothingValueException();
        }
    }
}
