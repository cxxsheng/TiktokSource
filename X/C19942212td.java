package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.12td, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19942212td {
    public static int LIZ;
    public static boolean LIZIZ;

    public static void LIZ() {
        JSONObject jSONObject;
        JSONArray jSONArrayOptJSONArray;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        if (C19942412tf.LJIIJ && !LIZIZ) {
            LIZIZ = true;
            try {
                String strLJFF = C199926134f.LJFF("f_live_ecom_save_content");
                if (strLJFF.length() == 0 || (jSONArrayOptJSONArray = (jSONObject = new JSONObject(strLJFF)).optJSONArray("keys")) == null || (jSONObjectOptJSONObject = jSONObject.optJSONObject("map")) == null) {
                    return;
                }
                int length = jSONArrayOptJSONArray.length();
                for (int i = 0; i < length; i++) {
                    String strOptString = jSONArrayOptJSONArray.optString(i, null);
                    if (strOptString != null && (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(strOptString)) != null) {
                        Intrinsics.checkNotNullParameter(C19942412tf.LJII, "<this>");
                        String strOptString2 = jSONObjectOptJSONObject2.optString("roomId");
                        Intrinsics.checkNotNull(strOptString2);
                        C19942412tf c19942412tf = new C19942412tf(strOptString2);
                        c19942412tf.LIZJ(jSONObjectOptJSONObject2);
                        if (c19942412tf.LIZIZ.length() > 0) {
                            C19935612sZ c19935612sZ = C19942412tf.LJIIIZ;
                            if (!CollectionsKt___CollectionsKt.contains(c19935612sZ.LIZ, c19942412tf.LIZIZ)) {
                                c19935612sZ.LIZ(strOptString);
                                ConcurrentHashMap<String, C19942412tf> concurrentHashMap = C19942412tf.LJIIIIZZ;
                                if (!concurrentHashMap.contains(c19942412tf.LIZIZ)) {
                                    concurrentHashMap.put(c19942412tf.LIZIZ, c19942412tf);
                                }
                            }
                        }
                    }
                    return;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ml.fea.pro16.eco.eco16", "losacon2", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }
}
