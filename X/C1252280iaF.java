package X;

import Y.ARunnableS363S0100000_27;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadThreadV2;

/* renamed from: X.0iaF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1252280iaF {
    public final C1252260iaD LIZ;
    public PthreadThreadV2 LIZIZ;

    public C1252280iaF(int i) {
        this.LIZ = new C1252260iaD(i);
        if (this.LIZIZ == null) {
            PthreadThreadV2 pthreadThreadV2 = new PthreadThreadV2(new ARunnableS363S0100000_27(this, 91), "qmi-timer");
            this.LIZIZ = pthreadThreadV2;
            ThreadMethodProxy.start(pthreadThreadV2);
        }
    }
}
