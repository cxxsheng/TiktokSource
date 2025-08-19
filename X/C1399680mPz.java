package X;

import java.util.Map;

/* renamed from: X.0mPz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1399680mPz extends C0O4A {
    public String LJ;
    public String LJFF;
    public String LJI;
    public String LJII;
    public String LJIIIIZZ;
    public String LJIIIZ;
    public String LJIIJ;
    public String LJIIJJI;
    public Map<String, String> LJIIL;

    public C1399680mPz() {
        super("ec_video_play_finish");
    }

    @Override // X.C0O4A
    public final void LJ() {
        Map<String, String> map = this.LJIIL;
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                LIZIZ(entry.getKey(), entry.getValue());
            }
        }
        InterfaceC344160DUl.LIZ.getClass();
        C0DPF c0dpf = C344140DUj.LIZIZ;
        LIZJ("EVENT_ORIGIN_FEATURE", "TEMAI", c0dpf);
        LIZJ("enter_from", this.LJ, c0dpf);
        LIZJ("author_id", this.LJFF, c0dpf);
        LIZJ("group_id", this.LJI, c0dpf);
        LIZJ("times", this.LJII, c0dpf);
        LIZJ("aweme_type", this.LJIIIIZZ, c0dpf);
        LIZJ("anchor_type", this.LJIIIZ, c0dpf);
        LIZJ("is_from_ad", this.LJIIJ, c0dpf);
        LIZJ("ecom_json_str", this.LJIIJJI, c0dpf);
    }
}
