package X;

import O.O;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01UZ, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01UZ {
    public static final Map<Object, Object> LIZIZ(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        try {
            Object objFromJson = new Gson().fromJson(str, Map.class);
            Intrinsics.checkNotNull(objFromJson, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.Any?, kotlin.Any?>");
            return (Map) objFromJson;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ent.p.sea.sea1.ut.StringExtKt", "tma", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.log("LifeEntranceStringExt", O.C("handleGrouponTask error: parse fail ", e.getMessage()));
            return null;
        }
    }

    public static final Map<String, String> LIZ(Map<Object, ? extends Object> map) {
        String string;
        String string2;
        if (map == null) {
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            for (Map.Entry<Object, ? extends Object> entry : map.entrySet()) {
                Object key = entry.getKey();
                Object value = entry.getValue();
                String str = "";
                if (key == null || (string = key.toString()) == null) {
                    string = "";
                }
                if (value != null && (string2 = value.toString()) != null) {
                    str = string2;
                }
                if (key != null && !TextUtils.isEmpty(string)) {
                    linkedHashMap.put(string, str);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ent.p.sea.sea1.ut.StringExtKt", "con1tstrma", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.log("LifeEntranceStringExt", O.C("handleGrouponTask error: parse fail ", e.getMessage()));
        }
        return linkedHashMap;
    }
}
