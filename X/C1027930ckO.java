package X;

import org.json.JSONObject;

/* renamed from: X.0ckO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1027930ckO extends C0O4A {
    public String LJ;
    public final JSONObject LJFF;
    public final JSONObject LJI;
    public final JSONObject LJII;
    public final StringBuilder LJIIIIZZ;
    public Long LJIIIZ;
    public Long LJIIJ;
    public String LJIIJJI;

    public C1027930ckO() {
        super("commerce_page_render_time");
        this.LJFF = new JSONObject();
        this.LJI = new JSONObject();
        this.LJII = new JSONObject();
        this.LJIIIIZZ = new StringBuilder();
    }

    @Override // X.C0O4A
    public final void LJ() {
        String strValueOf = String.valueOf(this.LJIIIZ);
        InterfaceC344160DUl.LIZ.getClass();
        C0DPF c0dpf = C344140DUj.LIZIZ;
        LIZJ("render_time", strValueOf, c0dpf);
        LIZJ("interact_time", String.valueOf(this.LJIIJ), c0dpf);
        LIZJ("session_id", this.LJIIJJI, c0dpf);
        LIZJ("goods_id", null, c0dpf);
        LIZJ("author_id", null, c0dpf);
        LIZJ("video_id", null, c0dpf);
        LIZJ("page_id", this.LJ, c0dpf);
    }
}
