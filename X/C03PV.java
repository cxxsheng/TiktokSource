package X;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.03PV, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03PV extends AbstractC8145030a {
    public static final C03PV c = new C03PV();
    public static final String d = "current_session_play_interaction_info";

    @Override // X.InterfaceC886503Rs
    public final String LJII() {
        return d;
    }

    @Override // X.AbstractC8145030a
    public final void LJIIIZ(C030M context) {
        JSONObject jSONObject;
        Intrinsics.checkNotNullParameter(context, "context");
        if (C879603Pb.LIZ.length() > 0 && (jSONObject = C879603Pb.LIZ) != null) {
            this.a.LIZ(jSONObject);
        }
    }
}
