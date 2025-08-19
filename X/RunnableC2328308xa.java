package X;

import com.ss.android.ugc.aweme.longervideo.landscape.common.ConstantsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.08xa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class RunnableC2328308xa implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ InterfaceC2327708xU a;

    public RunnableC2328308xa(InterfaceC2327708xU interfaceC2327708xU) {
        this.a = interfaceC2327708xU;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ConstantsKt.LIZ().storeLong("key_any_guide_show_time", System.currentTimeMillis());
        this.a.onShow();
        ((CopyOnWriteArrayList) C2328208xZ.LIZ).remove(this.a);
    }
}
