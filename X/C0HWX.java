package X;

import android.app.Application;
import android.content.Context;
import com.bytedance.alliance.services.impl.InstrumentationServiceImpl;
import com.bytedance.alliance.services.interfaze.IInstrumentationService;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0HWX, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HWX {
    public static volatile C0HWL LIZLLL;
    public static volatile C446540HWf LJ;
    public static volatile C0HXP LJFF;
    public static volatile C446500HWb LJI;
    public static volatile C446590HWk LJII;
    public static volatile C0HWM LJIIIIZZ;
    public static volatile C0HX9 LJIIIZ;
    public static volatile InstrumentationServiceImpl LJIIJ;
    public static volatile C0HWI LJIIJJI;
    public static volatile C0HYF LJIIL;
    public static volatile C447170HYq LJIILIIL;
    public static volatile C446340HVl LJIILJJIL;
    public static volatile C446440HVv LJIILL;
    public static volatile C0HXE LJIILLIIL;
    public Context LIZ;
    public Application LIZIZ;
    public boolean LIZJ;

    public final Context LJFF() {
        Context context = this.LIZ;
        if (context != null) {
            return context;
        }
        return C0HAY.LIZ;
    }

    public final InterfaceC445930HTw LIZ() {
        if (LJIILLIIL == null) {
            synchronized (this) {
                if (LJIILLIIL == null) {
                    LJIILLIIL = new C0HXE();
                }
            }
        }
        return LJIILLIIL;
    }

    public final C0HWY LIZIZ() {
        if (LJIIIZ == null) {
            synchronized (C0HX9.class) {
                if (LJIIIZ == null) {
                    LJIIIZ = new C0HX9(LJFF());
                }
            }
        }
        return LJIIIZ;
    }

    public final C0HWH LIZJ() {
        if (LJIIL == null) {
            synchronized (this) {
                if (LJIIL == null) {
                    LJIIL = new C0HYF();
                }
            }
        }
        return LJIIL;
    }

    public final C0HLI LJ() {
        if (LJI == null) {
            synchronized (this) {
                if (LJI == null) {
                    LJI = new C446500HWb(LJFF());
                }
            }
        }
        return LJI;
    }

    public final C0HWF LJI() {
        if (LJIIJJI == null) {
            synchronized (this) {
                if (LJIIJJI == null) {
                    LJIIJJI = new C0HWI();
                }
            }
        }
        return LJIIJJI;
    }

    public final C0HLL LJII() {
        if (LIZLLL == null) {
            synchronized (this) {
                if (LIZLLL == null) {
                    LIZLLL = new C0HWL(LJFF());
                }
            }
        }
        return LIZLLL;
    }

    public final IInstrumentationService LJIIIIZZ() {
        if (LJIIJ == null) {
            synchronized (this) {
                if (LJIIJ == null) {
                    LJIIJ = new InstrumentationServiceImpl();
                }
            }
        }
        return LJIIJ;
    }

    public final InterfaceC446430HVu LJIIIZ() {
        if (LJIILL == null) {
            synchronized (this) {
                if (LJIILL == null) {
                    LJIILL = new C446440HVv();
                }
            }
        }
        return LJIILL;
    }

    public final InterfaceC446360HVn LJIIJ() {
        if (LJIILJJIL == null) {
            synchronized (this) {
                if (LJIILJJIL == null) {
                    LJIILJJIL = new C446340HVl();
                }
            }
        }
        return LJIILJJIL;
    }

    public final C0HLS LJIIJJI() {
        if (LJIIIIZZ == null) {
            synchronized (this) {
                if (LJIIIIZZ == null) {
                    LJIIIIZZ = new C0HWM(LJFF());
                }
            }
        }
        return LJIIIIZZ;
    }

    public final C0HWZ LJIIL() {
        if (LJIILIIL == null) {
            synchronized (this) {
                if (LJIILIIL == null) {
                    LJIILIIL = new C447170HYq();
                }
            }
        }
        return LJIILIIL;
    }

    public final C0HLJ LJIILIIL() {
        if (LJ == null) {
            synchronized (C446540HWf.class) {
                if (LJ == null) {
                    LJ = new C446540HWf(LJFF());
                }
            }
        }
        return LJ;
    }

    public final C0HW5 LJIILJJIL() {
        if (LJFF == null) {
            synchronized (this) {
                if (LJFF == null) {
                    LJFF = new C0HXP(LJFF());
                }
            }
        }
        return LJFF;
    }

    public final C0HWW LIZLLL() {
        if (LJII == null) {
            synchronized (this) {
                if (LJII == null) {
                    LJII = new C446590HWk();
                    C446590HWk c446590HWk = LJII;
                    Context contextLJFF = LJFF();
                    c446590HWk.getClass();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("[initContext]context:");
                    sb.append(contextLJFF);
                    C0HTH.LIZ("BasicConfigService", StringBuilderCache.release(sb));
                    c446590HWk.LIZLLL = contextLJFF;
                }
            }
        }
        return LJII;
    }

    public final void LJIILL(Context context) {
        if (this.LIZ == null && context != null) {
            this.LIZ = context;
        }
        Context context2 = this.LIZ;
        if (context2 != null && this.LIZIZ == null) {
            Application application = (Application) context2.getApplicationContext();
            this.LIZIZ = application;
            if (application != null) {
                C0HAY.LIZ(application);
            }
        }
    }
}
