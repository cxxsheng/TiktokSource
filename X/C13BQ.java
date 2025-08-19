package X;

import com.bytedance.apm.trace.fps.FpsTracer;

/* renamed from: X.13BQ, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13BQ extends C1287700jVN {
    public C13BS LJIJI;
    public int LJIJJ;
    public int LJIJJLI;
    public int LJIL;
    public int LJJ;
    public int LJJI;
    public int LJJIFFI;
    public final int LJJII;
    public volatile C13BV LJJIII;
    public FpsTracer.IFPSCallBack LJJIIJ;

    public C13BQ() {
        super("client_ai_feature");
        this.LJIJI = new C13BS();
        this.LJIJJ = 0;
        this.LJIJJLI = 1;
        this.LJIL = 3;
        this.LJJ = 7;
        this.LJJI = 14;
        this.LJJIFFI = 0;
        this.LJJII = 3;
    }

    @Override // X.C1287700jVN
    public final void LIZIZ() {
        if (this.LJJIFFI == 0) {
            return;
        }
        C13BS c13bs = this.LJIJI;
        c13bs.LIZIZ = this.LJIJJ;
        c13bs.LIZ = (float) ((((r2 * 100) * C1289940jYz.LIZIZ) / (r2 + c13bs.LIZJ)) / 100.0d);
        if (this.LJJIII != null) {
            this.LJJIII.LIZ(this.LJIJI);
        }
        this.LJIJI = new C13BS();
        this.LJJIFFI = 0;
        this.LJIJJ = 0;
    }

    @Override // X.C1287700jVN
    public final void LIZJ(FpsTracer.IFPSCallBack iFPSCallBack) {
        this.LJJIIJ = iFPSCallBack;
    }

    @Override // X.C1287700jVN
    public final void LIZ(long j) {
        if (j < 0) {
            return;
        }
        int i = ((int) j) * 100;
        this.LJJIFFI++;
        if (i > 0) {
            int iMax = Math.max(Math.min(i / ((int) (C1289940jYz.LIZ * 100.0f)), C1289940jYz.LIZIZ - 1), 0);
            if (iMax > 0) {
                this.LJIJI.LIZJ += iMax;
            }
            if (iMax >= this.LJJII) {
                this.LJIJI.getClass();
            }
            if (iMax > this.LJIJJ) {
                this.LJIJJ = iMax;
            }
            if (iMax >= this.LJIJJLI) {
                if (iMax < this.LJIL) {
                    this.LJIJI.getClass();
                } else if (iMax < this.LJJ) {
                    this.LJIJI.LIZLLL++;
                } else if (iMax < this.LJJI) {
                    this.LJIJI.LJ++;
                } else {
                    this.LJIJI.LJFF++;
                }
            }
            this.LJIJI.getClass();
        }
    }
}
