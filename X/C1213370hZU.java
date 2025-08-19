package X;

import com.ss.android.ugc.aweme.search.monitor.SearchFastSlowSlideMonitor;

/* renamed from: X.0hZU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1213370hZU {
    public float LIZ;
    public long LIZIZ;
    public float LIZJ;
    public long LIZLLL;
    public long LJ;
    public long LJFF;
    public long LJI;
    public long LJII;
    public C1212870hYg LJIIIIZZ;
    public final SearchFastSlowSlideMonitor LJIIIZ = new SearchFastSlowSlideMonitor();

    public final void LIZIZ() {
        if (this.LIZJ != 0.0f && this.LJFF > 0) {
            this.LIZLLL += System.currentTimeMillis() - this.LJFF;
            this.LJFF = 0L;
        }
    }

    public final void LIZJ() {
        if (this.LIZ != 0.0f && this.LJ > 0) {
            this.LIZIZ += System.currentTimeMillis() - this.LJ;
            this.LJ = 0L;
        }
    }

    public final void LIZ() {
        this.LIZ = 0.0f;
        this.LIZIZ = 0L;
        this.LIZJ = 0.0f;
        this.LIZLLL = 0L;
        this.LJ = 0L;
        this.LJFF = 0L;
        this.LJI = 0L;
        this.LJII = 0L;
        SearchFastSlowSlideMonitor searchFastSlowSlideMonitor = this.LJIIIZ;
        searchFastSlowSlideMonitor.LIZ = 0.0f;
        searchFastSlowSlideMonitor.LIZIZ = 0.0f;
        searchFastSlowSlideMonitor.LIZLLL = 0;
        searchFastSlowSlideMonitor.LJ = 0L;
        searchFastSlowSlideMonitor.LJFF = 0L;
    }
}
