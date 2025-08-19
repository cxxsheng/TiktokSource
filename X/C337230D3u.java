package X;

import com.bytedance.android.ec.model.entranceinfo.EntranceInfoScene;
import com.bytedance.android.shopping.anchorv3.repository.api.AnchorV3PromotionRequestParamKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0D3u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C337230D3u {
    public static C337220D3t LIZ(EntranceInfoScene scene, String str) {
        JSONObject jSONObject;
        Intrinsics.checkNotNullParameter(scene, "scene");
        C337220D3t c337220D3t = new C337220D3t();
        if (str == null || (jSONObject = AnchorV3PromotionRequestParamKt.toJSONObject(str)) == null) {
            jSONObject = new JSONObject();
        }
        c337220D3t.LIZ = jSONObject;
        c337220D3t.LIZIZ = scene;
        return c337220D3t;
    }
}
