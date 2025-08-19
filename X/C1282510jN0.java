package X;

import android.app.Activity;
import com.bytedance.apm.ApmContext;
import com.bytedance.apm6.cpu.ApmCpuManager;
import com.bytedance.apm6.cpu.exception.StateType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;

/* renamed from: X.0jN0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1282510jN0 extends C1282560jN5 {
    public volatile C1282520jN1 LIZ;
    public final InterfaceC1282620jNB LIZIZ;

    public final void LIZIZ() {
        C1282520jN1 c1282520jN1 = this.LIZ;
        synchronized (c1282520jN1) {
            InterfaceC1282470jMw interfaceC1282470jMw = c1282520jN1.LJFF;
            if (interfaceC1282470jMw != null && c1282520jN1.LIZ) {
                interfaceC1282470jMw.LIZJ();
                c1282520jN1.LIZ = false;
            }
        }
    }

    public C1282510jN0() {
        InterfaceC1282620jNB interfaceC1282620jNB = (InterfaceC1282620jNB) C1283360jON.LIZ(InterfaceC1282620jNB.class);
        this.LIZIZ = interfaceC1282620jNB;
        this.LIZ = new C1282520jN1(interfaceC1282620jNB);
        final C1282520jN1 c1282520jN1 = this.LIZ;
        AbstractC1282310jMg abstractC1282310jMg = new AbstractC1282310jMg(c1282520jN1) { // from class: X.0jMs
            @Override // X.AbstractC1282310jMg
            public final boolean LJI() {
                return false;
            }

            @Override // X.InterfaceC1282470jMw
            public final StateType provideType() {
                return StateType.PROCESS_DETECT;
            }

            @Override // X.AbstractC1282310jMg
            public final long LJ() {
                if (this.LIZLLL) {
                    return 600000L;
                }
                return 30000L;
            }

            @Override // X.AbstractC1282310jMg
            public final boolean LJFF(boolean z) {
                if (z) {
                    C1282480jMx.LIZ.getClass();
                    C1282520jN1 c1282520jN12 = this.LIZ;
                    synchronized (c1282520jN12) {
                        c1282520jN12.LIZ(c1282520jN12.LJIIIIZZ);
                    }
                }
                return z;
            }
        };
        final C1282520jN1 c1282520jN12 = this.LIZ;
        AbstractC1282310jMg abstractC1282310jMg2 = new AbstractC1282310jMg(c1282520jN12) { // from class: X.0jMq
            public int LJ;

            @Override // X.InterfaceC1282470jMw
            public final StateType provideType() {
                return StateType.PROCESS_DOUBLE_DETECT;
            }

            @Override // X.AbstractC1282310jMg
            public final long LJ() {
                if (this.LIZLLL) {
                    return Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL;
                }
                return 5000L;
            }

            @Override // X.AbstractC1282310jMg
            public final boolean LJI() {
                this.LJ = 0;
                this.LIZ.LIZIZ();
                return true;
            }

            @Override // X.AbstractC1282310jMg, X.AbstractC1282450jMu, X.InterfaceC1282470jMw
            public final void LIZ(boolean z) {
                if (z) {
                    this.LJ = 0;
                }
                super.LIZ(z);
            }

            @Override // X.AbstractC1282310jMg
            public final boolean LJFF(boolean z) {
                if (z) {
                    this.LJ++;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("over time: ");
                    sb.append(this.LJ);
                    sb.append(" max over time: ");
                    sb.append(2);
                    LIZLLL(StringBuilderCache.release(sb));
                    if (this.LJ < 2) {
                        return false;
                    }
                    this.LJ = 0;
                    C1282520jN1 c1282520jN13 = this.LIZ;
                    synchronized (c1282520jN13) {
                        c1282520jN13.LIZ(c1282520jN13.LJIIIZ);
                    }
                    return true;
                }
                this.LJ = 0;
                this.LIZ.LIZIZ();
                return true;
            }
        };
        C1282490jMy c1282490jMy = new C1282490jMy(this.LIZ);
        C1282440jMt c1282440jMt = new C1282440jMt(this.LIZ);
        final C1282520jN1 c1282520jN13 = this.LIZ;
        AbstractC1282450jMu abstractC1282450jMu = new AbstractC1282450jMu(c1282520jN13) { // from class: X.0jMr
            @Override // X.AbstractC1282450jMu, X.InterfaceC1282470jMw
            public final void LIZJ() {
                super.LIZJ();
            }

            @Override // X.InterfaceC1282470jMw
            public final StateType provideType() {
                return StateType.IDLE;
            }

            @Override // X.AbstractC1282450jMu, X.InterfaceC1282470jMw
            public final void LIZ(boolean z) {
                super.LIZ(z);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("life cycle change when state is idle, lifecycle change to back?: ");
                sb.append(z);
                LIZLLL(StringBuilderCache.release(sb));
                this.LIZ.LIZIZ();
            }

            @Override // X.AbstractC1282450jMu, X.InterfaceC1282470jMw
            public final void LIZIZ(C1282330jMi c1282330jMi, boolean z) {
                super.LIZIZ(c1282330jMi, z);
                this.LIZ.LIZIZ();
            }
        };
        C1282520jN1 c1282520jN14 = this.LIZ;
        if (!c1282520jN14.LIZIZ) {
            c1282520jN14.LJII = abstractC1282310jMg;
            c1282520jN14.LJIIIIZZ = abstractC1282310jMg2;
            c1282520jN14.LJIIIZ = c1282490jMy;
            c1282520jN14.LJIIJ = c1282440jMt;
            c1282520jN14.LJIIJJI = abstractC1282450jMu;
            try {
                c1282520jN14.LJ = C1282060jMH.LIZ(ApmContext.getContext());
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.apm6.cpu5.exc8.CpuExceptionStateMachine", "in", "java/lang/Throwable", ProfileManager.VERSION);
            }
            c1282520jN14.LIZIZ = true;
        }
        this.LIZIZ.LIZ(this);
    }

    @Override // X.C1282560jN5, X.InterfaceC1283390jOQ
    public final void onBackground(Activity activity) {
        C1282520jN1 c1282520jN1 = this.LIZ;
        synchronized (c1282520jN1) {
            InterfaceC1282470jMw interfaceC1282470jMw = c1282520jN1.LJFF;
            if (interfaceC1282470jMw != null && c1282520jN1.LIZ) {
                if (c1282520jN1.LIZJ) {
                    return;
                }
                c1282520jN1.LIZJ = true;
                interfaceC1282470jMw.LIZ(true);
            }
        }
    }

    @Override // X.C1282560jN5, X.InterfaceC1283390jOQ
    public final void onFront(Activity activity) {
        C1282520jN1 c1282520jN1 = this.LIZ;
        synchronized (c1282520jN1) {
            InterfaceC1282470jMw interfaceC1282470jMw = c1282520jN1.LJFF;
            if (interfaceC1282470jMw != null && c1282520jN1.LIZ) {
                if (!c1282520jN1.LIZJ) {
                    return;
                }
                c1282520jN1.LIZJ = false;
                interfaceC1282470jMw.LIZ(false);
            }
        }
    }

    public final void LIZ(C1282330jMi c1282330jMi) {
        C1282520jN1 c1282520jN1 = this.LIZ;
        synchronized (c1282520jN1) {
            if (!c1282520jN1.LIZ && c1282520jN1.LIZIZ) {
                c1282520jN1.LJI = c1282330jMi;
                boolean z = true;
                c1282520jN1.LIZ = true;
                C1282320jMh.LIZ = ApmCpuManager.getInstance().getCpuSceneString();
                if (c1282520jN1.LIZLLL.isForeground()) {
                    z = false;
                }
                c1282520jN1.LIZJ = z;
                c1282520jN1.LIZIZ();
            }
        }
    }
}
