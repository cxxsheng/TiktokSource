package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.effectmanager.common.utils.JsonExtKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0n2Y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1423590n2Y {
    public static List LIZ(List effectList) {
        Map<String, Object> map;
        Intrinsics.checkNotNullParameter(effectList, "effectList");
        ArrayList arrayList = new ArrayList();
        Iterator it = effectList.iterator();
        while (it.hasNext()) {
            try {
                JSONObject jSONObjectAnyToJSONObject = FastJSONObject.anyToJSONObject(C2325508x8.LIZIZ(), it.next());
                Intrinsics.checkNotNullExpressionValue(jSONObjectAnyToJSONObject, "anyToJSONObject(...)");
                map = JsonExtKt.toMap(jSONObjectAnyToJSONObject);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.hrbrid.br.st.EffectUtils", "effectToMap", "java/lang/Exception", ProfileManager.VERSION);
                map = null;
            }
            if (map != null) {
                arrayList.add(map);
            }
        }
        return arrayList;
    }
}
