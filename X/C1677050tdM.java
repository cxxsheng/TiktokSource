package X;

import com.bytedance.ies.hunter.base.HunterContainerView;
import com.bytedance.ies.ugc.aweme.hunter.utils.HunterVisibilityChangeScene;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0tdM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1677050tdM {
    public static final void LIZ(HunterContainerView hunterContainerView, boolean z) {
        Intrinsics.checkNotNullParameter(hunterContainerView, "<this>");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("visible", z);
        jSONObject.put("time", System.currentTimeMillis());
        hunterContainerView.LJIIZILJ("hunterListScrollChange", jSONObject);
    }

    public static final void LIZIZ(HunterContainerView hunterContainerView, boolean z, HunterVisibilityChangeScene source) {
        Intrinsics.checkNotNullParameter(hunterContainerView, "<this>");
        Intrinsics.checkNotNullParameter(source, "source");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("visible", z);
        jSONObject.put("source", source.getSource());
        jSONObject.put("time", System.currentTimeMillis());
        hunterContainerView.LJIIZILJ("hunterVisibilityChange", jSONObject);
    }
}
