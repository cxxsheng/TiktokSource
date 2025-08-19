package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ckX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1028020ckX extends C0O4A {
    public String LJ;
    public String LJFF;
    public String LJI;
    public String LJII;
    public String LJIIIIZZ;
    public String LJIIIZ;
    public String LJIIJ;

    @Override // X.C0O4A
    public final void LJ() {
        String str = this.LJFF;
        InterfaceC344160DUl.LIZ.getClass();
        C0DPF c0dpf = C344140DUj.LIZIZ;
        LIZJ("author_id", str, c0dpf);
        LIZJ("aweme_id", this.LJ, c0dpf);
        LIZJ("meta_param", this.LJI, c0dpf);
        LIZJ("video_source_page", this.LJII, c0dpf);
        LIZJ("from_ad_data", this.LJIIIIZZ, c0dpf);
        LIZJ("from_star_atlas", this.LJIIIZ, c0dpf);
        LIZJ("fail_msg", this.LJIIJ, c0dpf);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1028020ckX(String event) {
        super(event);
        Intrinsics.checkNotNullParameter(event, "event");
    }
}
