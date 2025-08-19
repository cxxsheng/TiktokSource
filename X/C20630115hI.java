package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15hI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20630115hI extends C0O4A {
    public String LJ;
    public String LJFF;
    public String LJI;
    public String LJII;
    public String LJIIIIZZ;
    public Integer LJIIIZ;
    public String LJIIJ;

    @Override // X.C0O4A
    public final void LJ() {
        String str = this.LJ;
        InterfaceC344160DUl.LIZ.getClass();
        C0DPF c0dpf = C344140DUj.LIZIZ;
        LIZJ("tag_id", str, c0dpf);
        LIZJ("tag_type", this.LJFF, c0dpf);
        LIZJ("tag_value", this.LJI, c0dpf);
        LIZJ("search_channel", this.LJII, c0dpf);
        LIZJ("log_id", this.LJIIIIZZ, c0dpf);
        LIZJ("status_code", String.valueOf(this.LJIIIZ), c0dpf);
        LIZJ("status_msg", this.LJIIJ, c0dpf);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20630115hI(String eventName) {
        super(eventName);
        Intrinsics.checkNotNullParameter(eventName, "eventName");
    }
}
