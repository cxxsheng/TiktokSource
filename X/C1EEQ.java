package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EEQ, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1EEQ extends C0O4A {
    public String LJ;
    public String LJFF;
    public String LJI;
    public String LJII;
    public String LJIIIIZZ;
    public String LJIIIZ;
    public String LJIIJ;
    public String LJIIJJI;
    public String LJIIL;

    @Override // X.C0O4A
    public final void LJ() {
        String str = this.LJ;
        InterfaceC344160DUl.LIZ.getClass();
        C0DPF c0dpf = C344140DUj.LIZIZ;
        LIZJ("entrance_location", str, c0dpf);
        LIZJ("store_source_page", this.LJFF, c0dpf);
        LIZJ("store_source_method", this.LJI, c0dpf);
        LIZJ("store_group_type", this.LJII, c0dpf);
        LIZJ("store_type", this.LJIIIIZZ, c0dpf);
        LIZJ("author_id", this.LJIIIZ, c0dpf);
        LIZJ("similar_entrance_form", this.LJIIJ, c0dpf);
        LIZJ("similar_card_type", this.LJIIJJI, c0dpf);
        LIZJ("vertical_category_new", this.LJIIL, c0dpf);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1EEQ(String eventName) {
        super(eventName);
        Intrinsics.checkNotNullParameter(eventName, "eventName");
    }
}
