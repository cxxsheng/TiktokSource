package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.lighten.core.CacheChoice;
import com.bytedance.lighten.core.ImagePiplinePriority;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.reflect.TypeToken;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.KotlinNothingValueException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0c35, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1001080c35 {
    public static Integer LIZ;
    public static Integer LIZIZ;
    public static Integer LIZJ;

    public static boolean LIZ(String str) {
        int iIntValue;
        C1001070c34 c1001070c34;
        Integer numLIZJ;
        if (str == null) {
            return false;
        }
        Integer numValueOf = LIZ;
        if (numValueOf == null) {
            C422801dv c422801dv = C422801dv.LIZ;
            C1001070c34 c1001070c342 = null;
            try {
                C422801dv.LIZ.getClass();
                Map<C423701e4, Object> map = C422801dv.LIZJ;
                if (map.containsKey(new C423701e4(str, "life_mall_image_opt_config"))) {
                    Object obj = ((LinkedHashMap) map).get(new C423701e4(str, "life_mall_image_opt_config"));
                    if (!(obj instanceof C1001070c34)) {
                        obj = null;
                    }
                    c1001070c34 = (C1001070c34) obj;
                } else {
                    JsonElement jsonElementLIZ = C422801dv.LIZ(str, "life_mall_image_opt_config");
                    if (jsonElementLIZ != null) {
                        Object objFromJson = C021T.LIZIZ().fromJson(jsonElementLIZ, new TypeToken<C1001070c34>() { // from class: X.0c36
                        }.getType());
                        boolean z = objFromJson instanceof C1001070c34;
                        Object obj2 = objFromJson;
                        if (!z) {
                            obj2 = null;
                        }
                        c1001070c342 = (C1001070c34) obj2;
                    }
                    map.put(new C423701e4(str, "life_mall_image_opt_config"), c1001070c342);
                    c1001070c34 = c1001070c342;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.gue.per1.exp1.lif11", "enahigpri2", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl != null) {
                    Ensure.ensureNotReachHere(thM1869exceptionOrNullimpl);
                } else {
                    throw new KotlinNothingValueException();
                }
            }
            if (c1001070c34 != null && (numLIZJ = c1001070c34.LIZJ()) != null) {
                iIntValue = numLIZJ.intValue();
            } else {
                iIntValue = 0;
            }
            numValueOf = Integer.valueOf(iIntValue);
        }
        LIZ = numValueOf;
        if (numValueOf == null || numValueOf.intValue() != 1) {
            return false;
        }
        return true;
    }

    public static boolean LIZIZ(String str) {
        int iIntValue;
        C1001070c34 c1001070c34;
        Integer numLIZIZ;
        if (str == null) {
            return false;
        }
        Integer numValueOf = LIZIZ;
        if (numValueOf == null) {
            C422801dv c422801dv = C422801dv.LIZ;
            C1001070c34 c1001070c342 = null;
            try {
                C422801dv.LIZ.getClass();
                Map<C423701e4, Object> map = C422801dv.LIZJ;
                if (map.containsKey(new C423701e4(str, "life_mall_image_opt_config"))) {
                    Object obj = ((LinkedHashMap) map).get(new C423701e4(str, "life_mall_image_opt_config"));
                    if (!(obj instanceof C1001070c34)) {
                        obj = null;
                    }
                    c1001070c34 = (C1001070c34) obj;
                } else {
                    JsonElement jsonElementLIZ = C422801dv.LIZ(str, "life_mall_image_opt_config");
                    if (jsonElementLIZ != null) {
                        Object objFromJson = C021T.LIZIZ().fromJson(jsonElementLIZ, new TypeToken<C1001070c34>() { // from class: X.0c37
                        }.getType());
                        boolean z = objFromJson instanceof C1001070c34;
                        Object obj2 = objFromJson;
                        if (!z) {
                            obj2 = null;
                        }
                        c1001070c342 = (C1001070c34) obj2;
                    }
                    map.put(new C423701e4(str, "life_mall_image_opt_config"), c1001070c342);
                    c1001070c34 = c1001070c342;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.gue.per1.exp1.lif11", "enasecusca", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl != null) {
                    Ensure.ensureNotReachHere(thM1869exceptionOrNullimpl);
                } else {
                    throw new KotlinNothingValueException();
                }
            }
            if (c1001070c34 != null && (numLIZIZ = c1001070c34.LIZIZ()) != null) {
                iIntValue = numLIZIZ.intValue();
            } else {
                iIntValue = 0;
            }
            numValueOf = Integer.valueOf(iIntValue);
        }
        LIZIZ = numValueOf;
        if (numValueOf == null || numValueOf.intValue() != 1) {
            return false;
        }
        return true;
    }

    public static void LIZJ(LightenImageRequestBuilder lightenImageRequestBuilder, int i, String scene) {
        int iLIZ;
        C1001070c34 c1001070c34;
        Intrinsics.checkNotNullParameter(lightenImageRequestBuilder, "<this>");
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (LIZ(scene)) {
            lightenImageRequestBuilder.LJJIIJZLJL = ImagePiplinePriority.HIGH;
        }
        Integer numValueOf = LIZJ;
        int iIntValue = 5;
        if (numValueOf == null) {
            C422801dv c422801dv = C422801dv.LIZ;
            C1001070c34 c1001070c342 = null;
            try {
                C422801dv.LIZ.getClass();
                Map<C423701e4, Object> map = C422801dv.LIZJ;
                if (map.containsKey(new C423701e4(scene, "life_mall_image_opt_config"))) {
                    Object obj = ((LinkedHashMap) map).get(new C423701e4(scene, "life_mall_image_opt_config"));
                    if (!(obj instanceof C1001070c34)) {
                        obj = null;
                    }
                    c1001070c34 = (C1001070c34) obj;
                } else {
                    JsonElement jsonElementLIZ = C422801dv.LIZ(scene, "life_mall_image_opt_config");
                    if (jsonElementLIZ != null) {
                        Object objFromJson = C021T.LIZIZ().fromJson(jsonElementLIZ, new TypeToken<C1001070c34>() { // from class: X.0c38
                        }.getType());
                        boolean z = objFromJson instanceof C1001070c34;
                        Object obj2 = objFromJson;
                        if (!z) {
                            obj2 = null;
                        }
                        c1001070c342 = (C1001070c34) obj2;
                    }
                    map.put(new C423701e4(scene, "life_mall_image_opt_config"), c1001070c342);
                    c1001070c34 = c1001070c342;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.gue.per1.exp1.lif11", "allord", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl != null) {
                    Ensure.ensureNotReachHere(thM1869exceptionOrNullimpl);
                } else {
                    throw new KotlinNothingValueException();
                }
            }
            if (c1001070c34 != null) {
                iLIZ = c1001070c34.LIZ();
            } else {
                iLIZ = 5;
            }
            numValueOf = Integer.valueOf(iLIZ);
        }
        LIZJ = numValueOf;
        if (numValueOf != null) {
            iIntValue = numValueOf.intValue();
        }
        if (i <= iIntValue && LIZIZ(scene)) {
            lightenImageRequestBuilder.LJJIJ = CacheChoice.CUSTOM;
            lightenImageRequestBuilder.LJJJJI = "life_homepage_image_cache";
        }
    }
}
