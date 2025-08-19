package X;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.02yE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C803502yE extends AbstractC8145030a implements InterfaceC21672819l5 {
    public static final C803502yE c = new C803502yE();
    public static final String d = "yumme_bigcard_req_cnt";

    @Override // X.InterfaceC21672819l5
    public final void LIZLLL(long j, String str, JSONObject jSONObject) {
    }

    @Override // X.InterfaceC21672819l5
    public final void LJ(long j, String str) {
    }

    @Override // X.InterfaceC21672819l5
    public void onSessionBatchEvent(long j, String str, JSONObject jSONObject) {
    }

    @Override // X.InterfaceC886503Rs
    public final String LJII() {
        return d;
    }

    @Override // X.AbstractC8145030a
    public final void LJIIIZ(C030M context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a.LIZ(Integer.valueOf(C803602yF.LIZ));
    }
}
