package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0N4c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C592110N4c {
    public final Map<String, Object> LIZ = new LinkedHashMap();
    public final Map<String, Object> LIZIZ = new LinkedHashMap();
    public final LinkedHashMap<String, C592120N4d> LIZJ = new LinkedHashMap<>();

    public final JSONObject LIZIZ() {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            for (Map.Entry entry : ((LinkedHashMap) this.LIZ).entrySet()) {
                jSONObject2.putOpt((String) entry.getKey(), entry.getValue());
            }
            jSONObject.putOpt("common", jSONObject2);
            JSONArray jSONArray = new JSONArray();
            Iterator<Map.Entry<String, C592120N4d>> it = this.LIZJ.entrySet().iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next().getValue().LIZ());
            }
            Result.m1866constructorimpl(jSONObject.putOpt("stages", jSONArray));
            return jSONObject;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.op.ses.mo.ECPerfSessionData", "tjson", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return jSONObject;
        }
    }

    public final C592110N4c LIZ(String str) {
        C592110N4c c592110N4c = new C592110N4c();
        c592110N4c.LIZIZ.putAll(this.LIZIZ);
        c592110N4c.LIZ.putAll(this.LIZ);
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            C592120N4d c592120N4d = this.LIZJ.get(str);
            if (c592120N4d != null) {
                LinkedHashMap<String, C592120N4d> linkedHashMap = c592110N4c.LIZJ;
                C592120N4d c592120N4d2 = new C592120N4d(c592120N4d.LIZ, c592120N4d.LIZIZ);
                c592120N4d2.LIZJ = c592120N4d.LIZJ;
                c592120N4d2.LIZJ(c592120N4d.LIZLLL);
                linkedHashMap.put(str, c592120N4d2);
            }
            return c592110N4c;
        }
        LinkedHashMap<String, C592120N4d> linkedHashMap2 = this.LIZJ;
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(linkedHashMap2.size()));
        Iterator<T> it = linkedHashMap2.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Object key = entry.getKey();
            C592120N4d c592120N4d3 = (C592120N4d) entry.getValue();
            c592120N4d3.getClass();
            C592120N4d c592120N4d4 = new C592120N4d(c592120N4d3.LIZ, c592120N4d3.LIZIZ);
            c592120N4d4.LIZJ = c592120N4d3.LIZJ;
            c592120N4d4.LIZJ(c592120N4d3.LIZLLL);
            linkedHashMap3.put(key, c592120N4d4);
        }
        c592110N4c.LIZJ.putAll(linkedHashMap3);
        return c592110N4c;
    }
}
