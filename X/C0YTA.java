package X;

import com.bytedance.android.atm.api.AtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.mannor_data.model.ComponentData;
import com.ss.android.mannor_data.model.StyleTemplate;
import java.util.HashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0YTA, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YTA {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final Map<String, Object> LIZ(StyleTemplate styleTemplate) {
        Map<String, ComponentData> componentDataMap;
        Object objCreateFailure;
        HashMap map = new HashMap();
        if (styleTemplate == null) {
            componentDataMap = null;
        } else {
            componentDataMap = styleTemplate.getComponentDataMap();
        }
        if (componentDataMap == null) {
            return map;
        }
        for (Map.Entry<String, ComponentData> entry : componentDataMap.entrySet()) {
            try {
                objCreateFailure = (Map) new Gson().fromJson(entry.getValue().getAtpConfig(), new TypeToken<Map<String, ? extends Object>>() { // from class: X.01T9
                }.getType());
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.man1.api.capability.MannorGeneralAbility", "formatAtpConfig", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            Map<String, ? extends Object> map2 = (Map) objCreateFailure;
            if (map2 != null) {
                AtmSDK.INSTANCE.formatComponentRules(map2);
                map.put(entry.getKey(), map2);
            }
        }
        return map;
    }

    public static Map LIZIZ(String str, Map map) {
        Object obj;
        Object objCreateFailure;
        Object obj2 = null;
        if (map == null) {
            obj = null;
        } else {
            try {
                obj = map.get(str);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.man1.api.capability.MannorGeneralAbility", "getAsMap", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
        }
        if (obj instanceof Map) {
            objCreateFailure = (Map) obj;
        } else {
            objCreateFailure = null;
        }
        Result.m1866constructorimpl(objCreateFailure);
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj2 = objCreateFailure;
        }
        return (Map) obj2;
    }
}
