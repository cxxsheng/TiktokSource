package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cgr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1025740cgr extends C0O4A {
    public String LJ;
    public String LJFF;
    public String LJI;
    public Integer LJII;
    public String LJIIIIZZ;
    public String LJIIIZ;
    public String LJIIJ;

    @Override // X.C0O4A
    public final void LJ() {
        String str = this.LJ;
        InterfaceC344160DUl.LIZ.getClass();
        C0DPF c0dpf = C344140DUj.LIZIZ;
        LIZJ("enter_from", str, c0dpf);
        LIZJ("author_id", this.LJFF, c0dpf);
        LIZJ("group_id", this.LJI, c0dpf);
        LIZJ("follow_status", C0O4A.LJFF(this.LJII, this.LJFF), c0dpf);
        LIZJ("product_id", this.LJIIIIZZ, c0dpf);
        LIZJ("layout", this.LJIIIZ, c0dpf);
        LIZJ("coupon_info", this.LJIIJ, c0dpf);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1025740cgr(String event) {
        super(event);
        Intrinsics.checkNotNullParameter(event, "event");
    }
}
