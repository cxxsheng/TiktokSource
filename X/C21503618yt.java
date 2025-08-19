package X;

import com.bytedance.scene.Scene;
import com.ss.android.mannor_data.model.AdData;
import java.util.Iterator;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.18yt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21503618yt {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZ(C21505818zF c21505818zF, String label, JSONObject jSONObject) throws JSONException {
        Long creativeId;
        Iterator<String> itKeys;
        Intrinsics.checkNotNullParameter(label, "label");
        if (c21505818zF != null) {
            JSONObject jSONObject2 = new JSONObject(MapsKt__MapsJVMKt.mapOf(TuplesKt.to(Scene.SCENE_SERVICE, c21505818zF.LJIILJJIL)));
            if (jSONObject != null && (itKeys = jSONObject.keys()) != null) {
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    jSONObject2.put(next, jSONObject.opt(next));
                }
            }
            AdData adData = c21505818zF.LIZIZ;
            if (adData == null) {
                creativeId = null;
            } else {
                creativeId = adData.getCreativeId();
            }
            C21502618yj.LIZ(label, "mannor_monitor", null, null, String.valueOf(creativeId), c21505818zF.LJ, null, jSONObject2, null);
        }
    }

    public static void LIZIZ(C21505818zF c21505818zF, String status, JSONObject jSONObject) throws JSONException {
        AnonymousClass1905 anonymousClass1905;
        Iterator<String> itKeys;
        Map<String, Object> map;
        Intrinsics.checkNotNullParameter(status, "status");
        C190B c190bLIZ = C21505118z8.LIZ.LIZ();
        if (c190bLIZ != null && (anonymousClass1905 = c190bLIZ.LJII) != null && anonymousClass1905.LIZ) {
            JSONObject jSONObject2 = new JSONObject();
            if (c21505818zF != null && (map = c21505818zF.LJIIZILJ) != null) {
                for (Map.Entry<String, Object> entry : map.entrySet()) {
                    jSONObject2.put(entry.getKey(), entry.getValue());
                }
            }
            if (jSONObject != null && (itKeys = jSONObject.keys()) != null) {
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    jSONObject2.put(next, jSONObject.opt(next));
                }
            }
            jSONObject2.put("status", status);
            C21502618yj.LIZIZ("mannor_monitor", jSONObject2);
        }
    }
}
