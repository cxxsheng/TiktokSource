package X;

import android.content.Context;
import com.bytedance.apm.ApmAgent;
import com.bytedance.crash.Npth;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0hav, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1214260hav {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Context context, String sceneValue, boolean z) {
        Intrinsics.checkNotNullParameter(sceneValue, "sceneValue");
        if (context != null && Intrinsics.areEqual("ec_commodity_search", "ec_commodity_search")) {
            if (z) {
                Npth.addTags(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("ec_commodity_search", sceneValue)));
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("scene_value", sceneValue);
                ApmAgent.monitorEvent("ec_search_crash_monitor", jSONObject, null, null);
                return;
            }
            Npth.removeTag("ec_commodity_search");
        }
    }
}
