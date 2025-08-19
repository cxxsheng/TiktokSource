package X;

/* renamed from: X.0v7h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1734300v7h {
    public static final /* synthetic */ int LJIIIZ = 0;
    public long LIZ;
    public long LIZIZ;
    public long LIZJ;
    public long LIZLLL;
    public boolean LJ;
    public int LJFF;
    public int LJI;
    public int LJII;
    public int LJIIIIZZ = -1;

    public final void LIZJ() {
        this.LIZ = 0L;
        this.LIZIZ = 0L;
        this.LIZJ = 0L;
        this.LIZLLL = 0L;
        this.LJ = false;
        this.LJFF = 0;
        this.LJI = 0;
        this.LJII = 0;
        this.LJIIIIZZ = -1;
    }

    public final void LIZIZ(String str) {
        long j = 0;
        if (this.LIZ <= 0) {
            return;
        }
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJIL(this.LJIIIIZZ, "enter_type");
        c1849320y7D.LJIJJLI(this.LIZIZ - this.LIZ, "network_cost");
        int i = this.LJFF;
        if (i == 1) {
            c1849320y7D.LJIL(0, "success");
            j = this.LIZIZ;
        } else if (i == 2) {
            j = this.LIZJ;
            c1849320y7D.LJIL(0, "success");
        } else if (i == 3) {
            c1849320y7D.LJIL(1, "success");
            c1849320y7D.LJIJJLI(this.LIZLLL - this.LIZJ, "bind_cost");
            j = this.LIZLLL;
        }
        if (str != null) {
            c1849320y7D.LJJIFFI("error_reason", str);
        }
        if (this.LJFF >= 2) {
            c1849320y7D.LJIJJLI(this.LIZJ - this.LIZIZ, "local_process_time");
            c1849320y7D.LJIL(this.LJI, "server_response_count");
            c1849320y7D.LJIL(this.LJII, "filtered_count");
        }
        c1849320y7D.LJIL(this.LJFF, "stage");
        c1849320y7D.LJIL(this.LJ ? 1 : 0, "from_cache");
        c1849320y7D.LJIJJLI(j - this.LIZ, "total_cost");
        C1866710yZG.LJFF("im_reply_recom_emoji_perf", c1849320y7D.builder());
        LIZJ();
    }

    public final void LIZ(int i, String str, boolean z) {
        this.LIZIZ = System.currentTimeMillis();
        this.LJFF = 1;
        this.LJI = i;
        if (!z) {
            LIZIZ(str);
        }
    }
}
