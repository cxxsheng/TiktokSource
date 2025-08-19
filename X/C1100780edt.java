package X;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0edt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1100780edt extends C1100720edn {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1100780edt(InterfaceC1100100ecn depContext, String eventName) {
        super(depContext, eventName);
        Intrinsics.checkNotNullParameter(depContext, "depContext");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
    }

    public final void LIZLLL(int i, long j, String message, boolean z) throws JSONException {
        Intrinsics.checkNotNullParameter(message, "message");
        LIZ(Integer.valueOf(z ? 1 : 0), "success");
        LIZ(Integer.valueOf(i), "code");
        LIZIZ(message, "msg");
        ((JSONObject) this.LJ.getValue()).put("duration", Long.valueOf(j));
    }
}
