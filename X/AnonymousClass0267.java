package X;

import kotlin.collections.CollectionsKt___CollectionsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0267, reason: invalid class name */
/* loaded from: classes.dex */
public final class AnonymousClass0267 {
    public static final JSONObject LIZ(AnonymousClass0265 anonymousClass0265) throws JSONException {
        if (anonymousClass0265.LJI == null) {
            String strLIZJ = C026V.LIZJ(anonymousClass0265.LJ);
            if (strLIZJ == null) {
                strLIZJ = "";
            }
            anonymousClass0265.LJI = strLIZJ;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", anonymousClass0265.LJIIIIZZ);
        jSONObject.put("refer", anonymousClass0265.LJ);
        jSONObject.put("happen", anonymousClass0265.LIZIZ);
        jSONObject.put("hit_features", "router_related_api");
        jSONObject.put("normalized_refer", anonymousClass0265.LJI);
        jSONObject.put("related_keypath", CollectionsKt___CollectionsKt.joinToString$default(anonymousClass0265.LJFF, "|", null, null, 0, null, null, 62, null));
        return jSONObject;
    }
}
