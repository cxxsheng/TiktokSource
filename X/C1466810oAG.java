package X;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0oAG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1466810oAG implements InterfaceC21088017Xn {
    public final /* synthetic */ C1466780oAD LIZ;

    public C1466810oAG(C1466780oAD c1466780oAD) {
        this.LIZ = c1466780oAD;
    }

    @Override // X.InterfaceC21088017Xn
    public final void onSuccess(String counterId) throws JSONException {
        Intrinsics.checkNotNullParameter(counterId, "counterId");
        C1466780oAD c1466780oAD = this.LIZ;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("counter_id", counterId);
        c1466780oAD.LJIIZILJ(jSONObject);
        this.LIZ.b.getRuntime().LIZ();
    }

    @Override // X.InterfaceC21088017Xn
    public final void onFailed(int i, String errorMsg) throws JSONException {
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        LJIIL(i, null, errorMsg);
    }
}
