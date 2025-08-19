package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.dito.Dito;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02MP, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02MP {
    public static final Map<String, Object> LIZ(Object obj) {
        Intrinsics.checkNotNullParameter(obj, "<this>");
        Dito dito = Dito.LIZ;
        Gson gsonLIZJ = C1912680zlP.LIZJ();
        try {
            Object objFromJson = gsonLIZJ.fromJson(GsonProtectorUtils.toJson(gsonLIZJ, obj), new TypeToken<Map<String, Object>>() { // from class: X.01lk
            }.getType());
            Intrinsics.checkNotNullExpressionValue(objFromJson, "{\n        gson.fromJson(…nString, typeToken)\n    }");
            return (Map) objFromJson;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.dit.com.dit41", "tma", "java/lang/Exception", ProfileManager.VERSION);
            return new LinkedHashMap();
        }
    }
}
