package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Gs1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2349941Gs1 implements InterfaceC2200441AxT, InterfaceC2349971Gs4 {
    public final CopyOnWriteArrayList<InterfaceC2349971Gs4> a = new CopyOnWriteArrayList<>();

    public final void LIZ() {
        this.a.clear();
    }

    @Override // X.InterfaceC2349971Gs4
    public final boolean seek() {
        Iterator<InterfaceC2349971Gs4> it = this.a.iterator();
        boolean zSeek = false;
        while (it.hasNext()) {
            try {
                InterfaceC2349971Gs4 next = it.next();
                if (!zSeek) {
                    zSeek = next.seek();
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.xe.def3.pl.eng.im.pl.AudioPlayerOperationInterceptorDispatcher", "see", "java/lang/Exception", ProfileManager.VERSION);
                C2349701Grd.LIZ.LIZIZ("MusicPlayerOperationInterceptorDispatcher", e.getMessage());
            }
        }
        return zSeek;
    }

    @Override // X.InterfaceC2200441AxT
    public final void LJ(InterfaceC2349971Gs4 interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        this.a.remove(interceptor);
    }

    @Override // X.InterfaceC2200441AxT
    public final void LJIIJJI(InterfaceC2349971Gs4 interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        if (!this.a.contains(interceptor)) {
            this.a.add(interceptor);
        }
    }

    @Override // X.InterfaceC2349971Gs4
    public final boolean LIZIZ(C2200371AxM c2200371AxM) {
        Iterator<InterfaceC2349971Gs4> it = this.a.iterator();
        boolean zLIZIZ = false;
        while (it.hasNext()) {
            try {
                InterfaceC2349971Gs4 next = it.next();
                if (!zLIZIZ) {
                    zLIZIZ = next.LIZIZ(c2200371AxM);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.xe.def3.pl.eng.im.pl.AudioPlayerOperationInterceptorDispatcher", "sto", "java/lang/Exception", ProfileManager.VERSION);
                C2349701Grd.LIZ.LIZIZ("MusicPlayerOperationInterceptorDispatcher", e.getMessage());
            }
        }
        return zLIZIZ;
    }

    @Override // X.InterfaceC2349971Gs4
    public final boolean LIZJ(C2200371AxM c2200371AxM) {
        Iterator<InterfaceC2349971Gs4> it = this.a.iterator();
        boolean zLIZJ = false;
        while (it.hasNext()) {
            try {
                InterfaceC2349971Gs4 next = it.next();
                if (!zLIZJ) {
                    zLIZJ = next.LIZJ(c2200371AxM);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.xe.def3.pl.eng.im.pl.AudioPlayerOperationInterceptorDispatcher", "pau", "java/lang/Exception", ProfileManager.VERSION);
                C2349701Grd.LIZ.LIZIZ("MusicPlayerOperationInterceptorDispatcher", e.getMessage());
            }
        }
        return zLIZJ;
    }

    @Override // X.InterfaceC2349971Gs4
    public final boolean LIZLLL(C2200371AxM c2200371AxM) {
        Iterator<InterfaceC2349971Gs4> it = this.a.iterator();
        boolean zLIZLLL = false;
        while (it.hasNext()) {
            try {
                InterfaceC2349971Gs4 next = it.next();
                if (!zLIZLLL) {
                    zLIZLLL = next.LIZLLL(c2200371AxM);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.xe.def3.pl.eng.im.pl.AudioPlayerOperationInterceptorDispatcher", "res3", "java/lang/Exception", ProfileManager.VERSION);
                C2349701Grd.LIZ.LIZIZ("MusicPlayerOperationInterceptorDispatcher", e.getMessage());
            }
        }
        return zLIZLLL;
    }

    @Override // X.InterfaceC2349971Gs4
    public final boolean LJFF(C2200371AxM c2200371AxM) {
        Iterator<InterfaceC2349971Gs4> it = this.a.iterator();
        boolean zLJFF = false;
        while (it.hasNext()) {
            try {
                InterfaceC2349971Gs4 next = it.next();
                if (!zLJFF) {
                    zLJFF = next.LJFF(c2200371AxM);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.xe.def3.pl.eng.im.pl.AudioPlayerOperationInterceptorDispatcher", "pl", "java/lang/Exception", ProfileManager.VERSION);
                C2349701Grd.LIZ.LIZIZ("MusicPlayerOperationInterceptorDispatcher", e.getMessage());
            }
        }
        return zLJFF;
    }

    @Override // X.InterfaceC2349971Gs4
    public final C2349611GrU LJIIIZ(C2349611GrU c2349611GrU) {
        Iterator<InterfaceC2349971Gs4> it = this.a.iterator();
        while (it.hasNext()) {
            try {
                c2349611GrU = it.next().LJIIIZ(c2349611GrU);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.xe.def3.pl.eng.im.pl.AudioPlayerOperationInterceptorDispatcher", "processPlayable", "java/lang/Exception", ProfileManager.VERSION);
                C2349701Grd.LIZ.LIZIZ("MusicPlayerOperationInterceptorDispatcher", e.getMessage());
            }
        }
        return c2349611GrU;
    }
}
