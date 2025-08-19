package X;

import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.01cl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C415601cl {
    public static final void LIZ(final Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        Task.call(new Callable() { // from class: X.01cm
            @Override // java.util.concurrent.Callable
            public final Object call() {
                block.invoke();
                return Unit.INSTANCE;
            }
        }, Task.UI_THREAD_EXECUTOR);
    }

    public static final List<Object> LIZIZ(JSONArray jSONArray) throws JSONException {
        Intrinsics.checkNotNullParameter(jSONArray, "<this>");
        ArrayList arrayList = new ArrayList();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            try {
                Object objLIZJ = jSONArray.get(i);
                if (objLIZJ instanceof JSONArray) {
                    objLIZJ = LIZIZ((JSONArray) objLIZJ);
                } else if (objLIZJ instanceof JSONObject) {
                    objLIZJ = LIZJ((JSONObject) objLIZJ);
                }
                Intrinsics.checkNotNull(objLIZJ);
                arrayList.add(objLIZJ);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.ut.ViewUtilsKt", "tli", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return arrayList;
    }

    public static final Map<String, Object> LIZJ(JSONObject jSONObject) throws JSONException {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        HashMap map = new HashMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            try {
                String next = itKeys.next();
                Object objLIZJ = jSONObject.get(next);
                if (objLIZJ instanceof JSONArray) {
                    objLIZJ = LIZIZ((JSONArray) objLIZJ);
                } else if (objLIZJ instanceof JSONObject) {
                    objLIZJ = LIZJ((JSONObject) objLIZJ);
                }
                map.put(next, objLIZJ);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.ut.ViewUtilsKt", "tma", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return map;
    }
}
