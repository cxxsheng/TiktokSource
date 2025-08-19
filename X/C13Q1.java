package X;

import Y.ARunnableS376S0100000_40;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.WeakNetAbility;
import com.ss.android.ugc.aweme.feature.api.MLDataCenterService;
import com.ss.android.ugc.aweme.speedpredictor.api.ISpeedCalculator;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.ttvideoengine.TTVideoEngine;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.13Q1, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13Q1 implements C13RT {
    public boolean LIZ;
    public int LIZIZ = Integer.MIN_VALUE;

    @Override // X.C13RT
    public final int LIZJ() {
        return C20049013Px.LIZJ;
    }

    @Override // X.C13RT
    public final int getAverageSpeedInKBps() {
        LJ();
        return C20049013Px.LIZLLL();
    }

    @Override // X.C13RT
    public final void LIZ() {
        LJ();
        C20049013Px.LJ().LIZ();
    }

    @Override // X.C13RT
    public final void calculateSpeed() {
        LJ();
        C20049013Px.LJ().calculateSpeed();
    }

    @Override // X.C13RT
    public final void LIZIZ() {
        try {
            if (ABManager.getInstance().getBooleanValue(true, "player_setting_delay_set_speed_manager", 31744, false)) {
                ThreadPoolHelper.getIOExecutor().execute(new ARunnableS376S0100000_40(this, 32));
                return;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.vi.ex.pla144", "isena", "java/lang/Throwable", ProfileManager.VERSION);
        }
        LJ();
    }

    public final synchronized void LJ() {
        if (this.LIZ) {
            return;
        }
        synchronized (this) {
            if (!this.LIZ) {
                C20049013Px.LJ().LIZIZ = new InterfaceC20049113Py() { // from class: X.13CZ
                    public final Map<C13CV, C13CW> LIZ = new HashMap();
                    public final ISpeedCalculator LIZIZ = C01VX.LIZ().getSpeedCalculator();
                    public final boolean LIZJ = PlayerSettingCenter.INSTANCE.getENABLE_NATIVE_SPEED_MONITOR();

                    @Override // X.InterfaceC20049113Py
                    public final void LIZ() {
                        this.LIZIZ.LIZ();
                    }

                    @Override // X.InterfaceC20049113Py
                    public final double calculateSpeed() {
                        return this.LIZIZ.calculateSpeed();
                    }

                    @Override // X.InterfaceC20049213Pz
                    public final double getSpeed() {
                        if (this.LIZJ) {
                            return TTVideoEngine.getNetworkSpeedFromPredictor();
                        }
                        return this.LIZIZ.getSpeedInBitPerSec();
                    }

                    @Override // X.InterfaceC20049113Py
                    public final void LIZIZ(double d) {
                        this.LIZIZ.LIZIZ(d);
                    }

                    @Override // X.InterfaceC20049113Py
                    public final void setSpeedQueueSize(int i) {
                        if (this.LIZJ) {
                            TTVideoEngine.businessEvent(1002, i);
                        } else {
                            this.LIZIZ.setSpeedQueueSize(i);
                        }
                    }

                    @Override // X.InterfaceC20049113Py
                    public final void LIZJ(C13CV c13cv) {
                        C13CU c13cu = new C13CU(c13cv);
                        this.LIZIZ.LIZJ(c13cu);
                        ((HashMap) this.LIZ).put(c13cv, c13cu);
                    }

                    @Override // X.InterfaceC20049113Py
                    public final void monitorVideoSpeed(double d, double d2, long j) {
                        this.LIZIZ.LJFF(new C13CL(8.0d * d2, j));
                        if (C19944712u2.LIZ) {
                            MLDataCenterService.instance().addVideoSpeed(d, d2, j);
                        }
                    }
                };
                if (this.LIZIZ != Integer.MIN_VALUE) {
                    C20049013Px.LJ().setSpeedQueueSize(this.LIZIZ);
                }
                this.LIZ = true;
            }
        }
    }

    @Override // X.C13RT
    public final void LIZLLL(int i) {
        C20049013Px.LIZJ = i;
    }

    @Override // X.C13RT
    public final void setSpeedQueueSize(int i) {
        try {
            if (ABManager.getInstance().getBooleanValue(true, "player_setting_delay_set_speed_manager", 31744, false) && !this.LIZ) {
                this.LIZIZ = i;
                return;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.vi.ex.pla144", "isena", "java/lang/Throwable", ProfileManager.VERSION);
        }
        C20049013Px.LJ().setSpeedQueueSize(i);
    }

    @Override // X.C13RT
    public final void monitorVideoSpeed(final double d, final double d2, final long j) {
        LJ();
        Runnable runnable = new Runnable() { // from class: X.13Q0
            @Override // java.lang.Runnable
            public final void run() {
                C20049013Px.LJ().monitorVideoSpeed(d, d2, j);
            }
        };
        if (PlayerSettingCenter.INSTANCE.getEnableOddOpt() && !PlayerSettingCenter.isEnableOddOptpt2().booleanValue()) {
            ThreadPoolHelper.getIOExecutor().execute(runnable);
        } else {
            runnable.run();
        }
        C13Q2 c13q2LIZ = C13Q2.LIZ();
        c13q2LIZ.LIZ = d / 1000.0d;
        c13q2LIZ.LIZIZ = System.currentTimeMillis();
        if (c13q2LIZ.LIZ < 400.0d) {
            if (!c13q2LIZ.LIZJ) {
                c13q2LIZ.LIZLLL = System.currentTimeMillis();
            }
            c13q2LIZ.LIZJ = true;
            c13q2LIZ.LJ += j;
            if (c13q2LIZ.LIZ < 140.0d) {
                if (!c13q2LIZ.LJFF) {
                    c13q2LIZ.LJI = System.currentTimeMillis();
                }
                c13q2LIZ.LJFF = true;
                c13q2LIZ.LJII += j;
            } else if (c13q2LIZ.LJFF) {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("weak_level", 1);
                eventMapBuilderNewBuilder.appendParam("weak_start_timestamp", c13q2LIZ.LJI);
                eventMapBuilderNewBuilder.appendParam("weak_end_timestamp", System.currentTimeMillis());
                eventMapBuilderNewBuilder.appendParam("duration", c13q2LIZ.LJII);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("internet_speed_recovery", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.networkopt.VideoSpeedManager", "com.ss.android.ugc.aweme.networkopt.VideoSpeedManager", "reportSuperWeakNetEvent", "()V", "0");
                c13q2LIZ.LJFF = false;
                c13q2LIZ.LJII = 0L;
            }
            if (WeakNetAbility.LIZ()) {
                c13q2LIZ.LJIIIIZZ = true;
                C13Q3.LIZJ().LIZ();
                C13Q2.LIZIZ(c13q2LIZ.LIZ, 3);
                return;
            }
            return;
        }
        if (c13q2LIZ.LIZJ) {
            EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder2.appendParam("weak_level", 0);
            eventMapBuilderNewBuilder2.appendParam("weak_start_timestamp", c13q2LIZ.LIZLLL);
            eventMapBuilderNewBuilder2.appendParam("weak_end_timestamp", System.currentTimeMillis());
            eventMapBuilderNewBuilder2.appendParam("duration", c13q2LIZ.LJ);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("internet_speed_recovery", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.networkopt.VideoSpeedManager", "com.ss.android.ugc.aweme.networkopt.VideoSpeedManager", "reportWeakNetEvent", "()V", "0");
            c13q2LIZ.LIZJ = false;
            c13q2LIZ.LJ = 0L;
        }
        if (!WeakNetAbility.LIZ() || !c13q2LIZ.LJIIIIZZ) {
            return;
        }
        C13Q2.LIZIZ(c13q2LIZ.LIZ, 6);
        c13q2LIZ.LJIIIIZZ = false;
    }
}
