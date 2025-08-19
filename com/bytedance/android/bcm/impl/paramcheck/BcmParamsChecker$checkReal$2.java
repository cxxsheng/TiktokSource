package com.bytedance.android.bcm.impl.paramcheck;

import X.C2302581Exp;
import X.C2302601Exr;
import X.C2302691Ey0;
import X.C2304061F0n;
import X.InterfaceC2302561Exn;
import X.InterfaceC2302571Exo;
import com.bytedance.android.btm.api.inner.ALogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.ALambdaS575S0200000_50;

/* loaded from: classes47.dex */
public final class BcmParamsChecker$checkReal$2 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ InterfaceC2302561Exn a;
    public final /* synthetic */ C2302581Exp b;

    public BcmParamsChecker$checkReal$2(InterfaceC2302561Exn interfaceC2302561Exn, C2302581Exp c2302581Exp) {
        this.a = interfaceC2302561Exn;
        this.b = c2302581Exp;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        C2302691Ey0 c2302691Ey0 = new C2302691Ey0();
        CopyOnWriteArrayList<InterfaceC2302571Exo> copyOnWriteArrayList = BcmParamsChecker.LIZIZ;
        InterfaceC2302561Exn interfaceC2302561Exn = this.a;
        C2302581Exp c2302581Exp = this.b;
        try {
            Iterator<InterfaceC2302571Exo> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                List<C2302601Exr> listLIZ = it.next().LIZ(interfaceC2302561Exn, c2302581Exp, c2302691Ey0.LIZIZ);
                ((ArrayList) c2302691Ey0.LIZ).addAll(listLIZ);
                if (c2302691Ey0.LIZIZ && listLIZ.isEmpty()) {
                    z = true;
                } else {
                    z = false;
                }
                c2302691Ey0.LIZIZ = z;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.bc.im.paramcheck.BcmParamsChecker", "runCheckers", "java/lang/Throwable", ProfileManager.VERSION);
            C2304061F0n.LIZIZ(4003, "bcm params check error", null, null, th, null, 188);
        }
        ALogger.INSTANCE.bcm("ParamsChecker", false, new ALambdaS575S0200000_50(this, c2302691Ey0, 1));
        if (!c2302691Ey0.LIZIZ) {
            this.a.LIZ(c2302691Ey0);
        }
    }
}
