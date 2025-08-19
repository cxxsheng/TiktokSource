package com.bytedance.android.gamecp.business.gamedetail.component.convertbtn.betadownload;

import X.C0X5B;
import X.C12BW;
import X.C19628111k4;
import X.C19628211k5;
import X.C19640611m5;
import X.C674000QPb;
import X.InterfaceC19618211iT;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sve_core.Store;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.ALambdaS564S0200000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class NewBetaDownloadPcEffect extends NewBetaDownloadCommonEffect implements C12BW {
    public final /* synthetic */ C0X5B f;

    @Override // X.C12BW
    public final void autoDispose(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "<this>");
        this.f.autoDispose(disposable);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewBetaDownloadPcEffect(Store store) {
        super(store);
        Intrinsics.checkNotNullParameter(store, "store");
        this.f = new C0X5B();
    }

    @Override // X.InterfaceC19675411rh
    public final void LIZ(InterfaceC19618211iT action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (action instanceof C19628211k5) {
            try {
                C19640611m5.LIZIZ(((C19628211k5) action).LIZ, ((C19628211k5) action).LIZIZ, LJFF());
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.g.bu.gam2.com3.con31.betadownload.NewBetaDownloadPcEffect", "rec1act", "java/lang/Exception", ProfileManager.VERSION);
                GameCPLogger.LIZIZ("NewBetaDownloadPcEffect", e.toString());
                return;
            }
        }
        if (action instanceof C674000QPb) {
            try {
                LJ(((C674000QPb) action).LIZ, new ALambdaS564S0200000_39(action, this, 21));
                return;
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.g.bu.gam2.com3.con31.betadownload.NewBetaDownloadPcEffect", "rec1act", "java/lang/Exception", ProfileManager.VERSION);
                GameCPLogger.LIZIZ("NewBetaDownloadPcEffect", e2.toString());
                return;
            }
        }
        if (action instanceof C19628111k4) {
            try {
                C19628111k4 c19628111k4 = (C19628111k4) action;
                LJ(c19628111k4.LIZ, new ALambdaS564S0200000_39(c19628111k4, this, 20));
            } catch (Exception e3) {
                CatcherTrace.reportThrowable(e3, "c.b.a.g.bu.gam2.com3.con31.betadownload.NewBetaDownloadPcEffect", "rec1act", "java/lang/Exception", ProfileManager.VERSION);
                GameCPLogger.LIZIZ("NewBetaDownloadPcEffect", e3.toString());
            }
        }
    }
}
