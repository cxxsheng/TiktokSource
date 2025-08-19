package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NxW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C614990NxW extends C0O4A {
    public String LJ;
    public String LJFF;
    public String LJI;
    public String LJII;
    public String LJIIIIZZ;

    @Override // X.C0O4A
    public final void LJ() {
        String str = this.LJ;
        InterfaceC344160DUl.LIZ.getClass();
        C0DPF c0dpf = C344140DUj.LIZIZ;
        LIZJ("page_name", str, c0dpf);
        LIZJ("enter_from", this.LJFF, c0dpf);
        LIZJ("group_id", this.LJI, c0dpf);
        LIZJ("author_id", this.LJII, c0dpf);
        LIZJ("ecom_group_type", this.LJIIIIZZ, c0dpf);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C614990NxW(String eventName) {
        super(eventName);
        Intrinsics.checkNotNullParameter(eventName, "eventName");
    }
}
