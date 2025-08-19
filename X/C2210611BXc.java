package X;

import com.bytedance.scene.Scene;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1BXc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2210611BXc extends AbstractC2210621BXd {
    public static final C2210611BXc LIZJ = new C2210611BXc();

    public C2210611BXc() {
        super("tab");
    }

    public final void LJIIIIZZ(String tabid, String componentId, String badgeType, String scene, String str) {
        Intrinsics.checkNotNullParameter(tabid, "tabid");
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        Intrinsics.checkNotNullParameter(badgeType, "badgeType");
        Intrinsics.checkNotNullParameter(scene, "scene");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("tabid", tabid);
        jSONObject.put("component_id", componentId);
        jSONObject.put(Scene.SCENE_SERVICE, scene);
        jSONObject.put("badge_type", badgeType);
        jSONObject.put("extra_info", str);
        LIZIZ(0, "badge_not_show", jSONObject);
    }
}
