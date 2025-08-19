package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.webx.seclink.SecLinkFacade;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qso, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1571310qso {
    public final C1557290qWC LIZ;
    public final Function1<C1557280qWB, Boolean> LIZIZ;
    public final TransmitHandler LIZJ;
    public final C1571550qtC LIZLLL;
    public final C1571400qsx LJ;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0qsx] */
    public C1571310qso(C1557290qWC business, Function1<? super C1557280qWB, Boolean> callback) {
        Intrinsics.checkNotNullParameter(business, "business");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ = business;
        this.LIZIZ = callback;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "FlexibleSecStrategy$RiskChecker_<init>_mainHandler");
        this.LIZJ = transmitHandler;
        this.LIZLLL = C1571550qtC.LIZ();
        this.LJ = new InterfaceC1571670qtO() { // from class: X.0qsx
            @Override // X.InterfaceC1571670qtO
            public final void LIZ(final String url, final C1557280qWB c1557280qWB) {
                Intrinsics.checkNotNullParameter(url, "url");
                final C1571310qso c1571310qso = this.LIZ;
                c1571310qso.LIZJ.post(new Runnable() { // from class: X.0qsy
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C1557280qWB c1557280qWB2 = c1557280qWB;
                        if (c1557280qWB2 != null) {
                            c1571310qso.LIZIZ.invoke(c1557280qWB2).booleanValue();
                            return;
                        }
                        C1557280qWB c1557280qWB3 = new C1557280qWB(url);
                        c1557280qWB3.LIZIZ = false;
                        c1571310qso.LIZIZ.invoke(c1557280qWB3).booleanValue();
                    }
                });
            }

            @Override // X.InterfaceC1571670qtO
            public final void onFail(final String url, String message) {
                Intrinsics.checkNotNullParameter(url, "url");
                Intrinsics.checkNotNullParameter(message, "message");
                final C1571310qso c1571310qso = this.LIZ;
                c1571310qso.LIZJ.post(new Runnable() { // from class: X.0qsz
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C1557280qWB c1557280qWB = new C1557280qWB(url);
                        c1557280qWB.LIZIZ = false;
                        c1571310qso.LIZIZ.invoke(c1557280qWB);
                    }
                });
            }
        };
    }

    public final C1557280qWB LIZJ(String url, String scene) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (C1571470qt4.LJI(url)) {
            C1557280qWB c1557280qWB = new C1557280qWB(url);
            c1557280qWB.LIZIZ = true;
            c1557280qWB.LIZJ = 0;
            c1557280qWB.LIZLLL = false;
            return c1557280qWB;
        }
        return this.LIZLLL.LIZIZ(scene, url);
    }

    public final void LIZ(int i, String url, String scene) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(scene, "scene");
        C1557280qWB c1557280qWBLIZJ = LIZJ(url, scene);
        if (c1557280qWBLIZJ != null && c1557280qWBLIZJ.LIZIZ) {
            this.LIZIZ.invoke(c1557280qWBLIZJ);
        } else {
            C1571470qt4.LIZJ(url, "", scene, i, this.LIZ.LIZ(scene, url), "", this.LJ, false);
        }
    }

    public final boolean LIZIZ(int i, String url, String scene) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(scene, "scene");
        C1557280qWB c1557280qWBLIZJ = LIZJ(url, scene);
        if (c1557280qWBLIZJ != null && c1557280qWBLIZJ.LIZIZ) {
            this.LIZIZ.invoke(c1557280qWBLIZJ);
            return false;
        }
        try {
            C1557280qWB c1557280qWB = (C1557280qWB) C1571470qt4.LIZIZ(i, url, "", scene, null, this.LIZ.LIZ(url, scene), true).get(SecLinkFacade.LIZIZ.LJII, TimeUnit.MILLISECONDS);
            if (c1557280qWB != null) {
                this.LIZIZ.invoke(c1557280qWB).booleanValue();
            } else {
                C1557280qWB c1557280qWB2 = new C1557280qWB(url);
                c1557280qWB2.LIZIZ = false;
                this.LIZIZ.invoke(c1557280qWB2).booleanValue();
            }
            return c1557280qWB.LIZLLL;
        } catch (InterruptedException e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.sec.web.saf2.fle", "sych", "java/lang/InterruptedException", ProfileManager.VERSION);
            return false;
        } catch (TimeoutException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ie.sec.web.saf2.fle", "sych", "java/util/concurrent/TimeoutException", ProfileManager.VERSION);
            return false;
        } catch (Exception e3) {
            CatcherTrace.reportThrowable(e3, "c.b.ie.sec.web.saf2.fle", "sych", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }
}
