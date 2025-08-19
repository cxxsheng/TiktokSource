package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OMI, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OMI implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C0OV6 a;
    public final /* synthetic */ String b;

    public C0OMI(C0OV6 c0ov6, String str) {
        this.a = c0ov6;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        final C0OV6 c0ov6 = this.a;
        AbstractC621950OKw abstractC621950OKw = new AbstractC621950OKw(c0ov6) { // from class: X.0OMH
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(c0ov6, "livesdk_ecom_product_introduce");
                Intrinsics.checkNotNullParameter(c0ov6, "controller");
                LIZLLL("room_id", C622130OLo.LJIIJ(c0ov6, "room_id"));
                LIZLLL("anchor_id", C622130OLo.LJIIJ(c0ov6, "anchor_id"));
                LIZLLL("enter_from_merge", C622130OLo.LJIIJ(c0ov6, "enter_from_merge"));
                LIZLLL("enter_method", C622130OLo.LJIIJ(c0ov6, "enter_method"));
                LIZLLL("ecom_group_type", C622130OLo.LJIIJ(c0ov6, "ecom_group_type"));
                LIZLLL("action_type", C622130OLo.LJIIJ(c0ov6, "action_type"));
            }
        };
        abstractC621950OKw.LIZLLL("product_id", this.b);
        abstractC621950OKw.LIZLLL("status", "in");
        abstractC621950OKw.LJII();
    }
}
