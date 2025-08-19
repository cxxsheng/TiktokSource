package X;

import java.util.ArrayList;

/* renamed from: X.0Io7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C481760Io7 {
    public static final ArrayList<C481910IoM> LIZ = new ArrayList<>();
    public static final int LIZIZ = LIZ(0, "st_init");
    public static final int LIZJ = LIZ(8, "st_load_tma_core");
    public static final int LIZLLL = LIZ(8, "st_load_tmg_core");
    public static final int LJ = LIZ(10, "st_load_template_html");
    public static final int LJFF = LIZ(9, "st_meta");
    public static final int LJI = LIZ(13, "st_pkg_install");
    public static final int LJII = LIZ(27, "st_load_main_js");
    public static final int LJIIIIZZ = LIZ(28, "st_load_page_frame_js");
    public static final int LJIIIZ = LIZ(3, "st_dom_ready");
    public static final int LJIIJ = LIZ(2, "st_first_page_render");
    public static final int LJIIJJI = LIZ(0, "st_first_screen_paint");

    public static int LIZ(int i, String str) {
        ArrayList<C481910IoM> arrayList = LIZ;
        int size = arrayList.size();
        arrayList.add(new C481910IoM(size, i, str));
        return size;
    }
}
