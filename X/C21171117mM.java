package X;

import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.17mM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21171117mM implements InterfaceC21187917p4 {
    public final InterfaceC21187917p4 LIZ;
    public Map<String, ? extends Object> LIZIZ;

    public C21171117mM(InterfaceC21187917p4 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ = callback;
        this.LIZIZ = new HashMap();
    }

    @Override // X.InterfaceC21187917p4
    public final void LIZ(int i) throws JSONException {
        if (i != 1) {
            if (i == 2) {
                C21168817lz.LIZ("ttlive_wallet_pay_show_cahiser", 0, this.LIZIZ);
            }
        } else {
            C21168817lz.LIZ("ttlive_wallet_pay_query_order", 0, this.LIZIZ);
        }
        this.LIZ.LIZ(i);
    }

    @Override // X.InterfaceC21187917p4
    public final void LIZIZ(C21182417oB c21182417oB) throws JSONException {
        Integer numValueOf = Integer.valueOf(c21182417oB.LIZ);
        if (numValueOf != null) {
            if (numValueOf.intValue() == 2) {
                C21168817lz.LIZ("ttlive_wallet_pay_cancel", 0, this.LIZIZ);
            } else if (numValueOf.intValue() == 5) {
                C21168817lz.LIZ("ttlive_wallet_pay_other_failed", 0, this.LIZIZ);
            }
        }
        int i = c21182417oB.LIZ;
        if (i == 4 || i == 5) {
            c21182417oB.LIZ = 3;
        }
        this.LIZ.LIZIZ(c21182417oB);
    }
}
