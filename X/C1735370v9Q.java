package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0v9Q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public class C1735370v9Q {
    public static final /* synthetic */ int LJII = 0;
    public long LIZ;
    public long LIZIZ;
    public long LIZJ;
    public int LIZLLL;
    public AbstractC1735650v9s LJ;
    public C1735400v9T LJFF = new C1735400v9T(null, true);
    public final String LJI = "event_gif_search_perf";

    public String LIZ() {
        return this.LJI;
    }

    public final void LIZJ(String str) {
        if (str == null) {
            return;
        }
        this.LIZ = 0L;
        this.LIZIZ = 0L;
        this.LIZJ = 0L;
        this.LIZLLL = 0;
        this.LJFF = new C1735400v9T(str, false);
        this.LJ = null;
        this.LIZ = System.currentTimeMillis();
    }

    public final void LIZIZ(String str) {
        if (str != null && Intrinsics.areEqual(str, this.LJFF.LIZ) && !this.LJFF.LIZIZ) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.LJFF.LIZIZ = true;
            String strLIZ = LIZ();
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJIJJLI(this.LIZIZ - this.LIZ, "pre_search_cost");
            c1849320y7D.LJIJJLI(this.LIZJ - this.LIZIZ, "search_cost");
            c1849320y7D.LJIL(1, "success");
            c1849320y7D.LJIL(this.LIZLLL, "timing");
            c1849320y7D.LJIJJLI(jCurrentTimeMillis - this.LIZJ, "search_render_cost");
            c1849320y7D.LJIJJLI(jCurrentTimeMillis - this.LIZ, "total_duration");
            c1849320y7D.LJIL(C1735560v9j.LIZ(this.LJ), "from_cache");
            c1849320y7D.LJJIFFI("search_keyword", str);
            c1849320y7D.LJIL(str.length(), "search_keyword_length");
            C1866710yZG.LJFF(strLIZ, c1849320y7D.builder());
        }
    }
}
