package X;

import com.ss.android.ugc.aweme.video.IPlayerManager;

/* renamed from: X.0Y1L, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Y1L {
    public static volatile C0Y1L LJIIIIZZ;
    public IPlayerManager LIZ;
    public String LIZIZ;
    public long LIZJ = -1;
    public boolean LIZLLL;
    public boolean LJ;
    public int LJFF;
    public boolean LJI;
    public boolean LJII;

    public final void LIZJ() {
        this.LJII = true;
    }

    public final void LJ() {
        this.LIZJ = -1L;
    }

    public final IPlayerManager LIZ() {
        IPlayerManager iPlayerManager = this.LIZ;
        if (iPlayerManager != null) {
            iPlayerManager.hashCode();
        }
        return this.LIZ;
    }

    public static C0Y1L LIZIZ() {
        if (LJIIIIZZ == null) {
            synchronized (C0Y1L.class) {
                if (LJIIIIZZ == null) {
                    LJIIIIZZ = new C0Y1L();
                }
            }
        }
        return LJIIIIZZ;
    }

    public final void LIZLLL(IPlayerManager iPlayerManager) {
        IPlayerManager iPlayerManager2 = this.LIZ;
        if (iPlayerManager2 != null) {
            iPlayerManager2.hashCode();
        }
        if (iPlayerManager != null) {
            iPlayerManager.hashCode();
        }
        this.LIZ = iPlayerManager;
    }
}
