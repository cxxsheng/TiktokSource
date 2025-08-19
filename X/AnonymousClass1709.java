package X;

import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1709, reason: invalid class name */
/* loaded from: classes39.dex */
public final class AnonymousClass1709 {
    public static final void LIZ(C170E c170e, JSONObject anchorSeiInfo) throws JSONException {
        Intrinsics.checkNotNullParameter(c170e, "<this>");
        Intrinsics.checkNotNullParameter(anchorSeiInfo, "anchorSeiInfo");
        anchorSeiInfo.put("mix_owner_index", c170e.LIZIZ);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("x", Float.valueOf(c170e.LIZJ.left));
        jSONObject.put("y", Float.valueOf(c170e.LIZJ.top));
        jSONObject.put("w", Float.valueOf(c170e.LIZJ.width()));
        jSONObject.put("h", Float.valueOf(c170e.LIZJ.height()));
        anchorSeiInfo.put(MiPushMessage.KEY_CONTENT, jSONObject);
    }
}
