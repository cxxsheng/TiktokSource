package X;

import android.graphics.Typeface;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08h9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2226408h9 {
    public final Gson LIZ = new Gson();
    public Map<String, JsonObject> LIZIZ;
    public C1IWJ LIZJ;
    public C1IWM LIZLLL;
    public C269120AZv LJ;
    public C2250708l4 LJFF;
    public Typeface LJI;

    public final Map<String, Object> LIZ(String str) {
        JsonObject jsonObject;
        Map linkedHashMap;
        Map linkedHashMap2;
        Map<String, JsonObject> map = this.LIZIZ;
        JsonObject jsonObject2 = null;
        if (map != null) {
            jsonObject = map.get("page_skin_config");
        } else {
            jsonObject = null;
        }
        if (jsonObject == null) {
            linkedHashMap = new LinkedHashMap();
        } else {
            try {
                Gson gson = this.LIZ;
                Object objFromJson = gson.fromJson(gson.toJson((JsonElement) jsonObject), new TypeToken<Map<String, Object>>() { // from class: X.01oD
                }.getType());
                Intrinsics.checkNotNull(objFromJson);
                linkedHashMap = (Map) objFromJson;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.new1.poi76", "tlypra", "java/lang/Exception", ProfileManager.VERSION);
                linkedHashMap = new LinkedHashMap();
            }
        }
        if (!TextUtils.isEmpty(str)) {
            Map<String, JsonObject> map2 = this.LIZIZ;
            if (map2 != null) {
                jsonObject2 = map2.get(str);
            }
            if (jsonObject2 == null) {
                linkedHashMap2 = new LinkedHashMap();
            } else {
                try {
                    Gson gson2 = this.LIZ;
                    Object objFromJson2 = gson2.fromJson(gson2.toJson((JsonElement) jsonObject2), new TypeToken<Map<String, Object>>() { // from class: X.01oE
                    }.getType());
                    Intrinsics.checkNotNull(objFromJson2);
                    linkedHashMap2 = (Map) objFromJson2;
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.new1.poi76", "tlypra", "java/lang/Exception", ProfileManager.VERSION);
                    linkedHashMap2 = new LinkedHashMap();
                }
            }
            for (Map.Entry entry : linkedHashMap2.entrySet()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return linkedHashMap;
    }
}
