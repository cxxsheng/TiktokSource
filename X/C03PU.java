package X;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.03PU, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03PU extends AbstractC8145030a {
    public static final C03PU c = new C03PU();
    public static final String d = "feed_play_interaction_info";

    @Override // X.InterfaceC886503Rs
    public final String LJII() {
        return d;
    }

    @Override // X.AbstractC8145030a
    public final void LJIIIZ(C030M context) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        C03PX c03px = C03PX.LIZ;
        JSONObject jSONObject = C03PX.LIZLLL;
        if (jSONObject == null || jSONObject.length() <= 0) {
            jSONObject = C03PX.LIZJ;
            if (jSONObject.length() <= 0) {
                return;
            }
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("homepage_hot", jSONObject);
        this.a.LIZ(jSONObject2);
    }
}
