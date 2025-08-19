package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iEw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1239070iEw {
    public static InterfaceC1239080iEx LIZ;
    public static final Gson LIZIZ = new Gson();
    public static final ConcurrentHashMap<String, Object> LIZJ = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, Object> LIZLLL = new ConcurrentHashMap<>();

    static {
        if (Intrinsics.areEqual(LiveAudienceAvatarConfig.DEFAULT, "mock")) {
            InterfaceC1239090iEy.LIZ.getClass();
            C1239100iEz.LIZ().initSettings();
        }
    }

    public static int LIZJ(String str) {
        Object obj = LIZJ.get(str);
        if (obj != null && (obj instanceof Integer)) {
            return ((Number) obj).intValue();
        }
        InterfaceC1239080iEx interfaceC1239080iEx = LIZ;
        if (interfaceC1239080iEx == null) {
            return 0;
        }
        return interfaceC1239080iEx.getInt(str);
    }

    public static void LJ(Object obj, String str) {
        LIZJ.put(str, obj);
    }

    public static boolean LIZ(String str, boolean z) {
        Object obj = LIZJ.get(str);
        if (obj != null && (obj instanceof Boolean)) {
            return ((Boolean) obj).booleanValue();
        }
        InterfaceC1239080iEx interfaceC1239080iEx = LIZ;
        if (interfaceC1239080iEx == null) {
            return z;
        }
        return interfaceC1239080iEx.getBoolean(str, z);
    }

    public static String LIZLLL(String str, String str2) {
        String string;
        Object obj = LIZJ.get(str);
        if (obj != null && (obj instanceof String)) {
            return (String) obj;
        }
        InterfaceC1239080iEx interfaceC1239080iEx = LIZ;
        if (interfaceC1239080iEx != null && (string = interfaceC1239080iEx.getString(str, str2)) != null) {
            return string;
        }
        return str2;
    }

    public static Object LIZIZ(Class cls, String str) {
        JsonObject jsonObjectLIZIZ;
        Object objFromJson = LIZJ.get(str);
        if (Intrinsics.areEqual(LiveAudienceAvatarConfig.DEFAULT, "mock") && objFromJson != null) {
            if (Intrinsics.areEqual(objFromJson.getClass(), cls)) {
                return objFromJson;
            }
            if (Intrinsics.areEqual(objFromJson.getClass(), String.class) && (!Intrinsics.areEqual(cls, String.class))) {
                return GsonProtectorUtils.fromJson(LIZIZ, (String) objFromJson, cls);
            }
        }
        if (objFromJson != null && Intrinsics.areEqual(objFromJson.getClass(), cls)) {
            return objFromJson;
        }
        InterfaceC1239080iEx interfaceC1239080iEx = LIZ;
        if (interfaceC1239080iEx != null && (jsonObjectLIZIZ = interfaceC1239080iEx.LIZIZ(str)) != null) {
            try {
                objFromJson = LIZIZ.fromJson((JsonElement) jsonObjectLIZIZ, (Class<Object>) cls);
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.squirtle.sec.con1.SquirtleConfigHolder", "gcon", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            if (objFromJson != null) {
                LIZJ.put(str, objFromJson);
                LIZLLL.remove(str);
                return objFromJson;
            }
        }
        return null;
    }
}
