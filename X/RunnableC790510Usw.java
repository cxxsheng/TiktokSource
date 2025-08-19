package X;

import android.view.Choreographer;
import android.view.View;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Usw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class RunnableC790510Usw implements Runnable {
    public CallbackRunnable _d_p;
    public final InterfaceC790530Usy a;
    public final String b;
    public final int c;
    public final int d;
    public final View e;

    @Override // java.lang.Runnable
    public final void run() {
        Choreographer.getInstance().postFrameCallback(new Choreographer.FrameCallback() { // from class: X.0Usx
            @Override // android.view.Choreographer.FrameCallback
            public final void doFrame(long j) {
                RunnableC790510Usw runnableC790510Usw = this.a;
                runnableC790510Usw.a.LIZ(runnableC790510Usw.c, runnableC790510Usw.b);
                RunnableC790510Usw runnableC790510Usw2 = this.a;
                new C0VBI(runnableC790510Usw2.a, runnableC790510Usw2.b, runnableC790510Usw2.d, runnableC790510Usw2.e).run();
            }
        });
    }

    public RunnableC790510Usw(InterfaceC790530Usy monitorManager, String businessId, int i, int i2, View view) {
        Intrinsics.checkNotNullParameter(monitorManager, "monitorManager");
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        Intrinsics.checkNotNullParameter(view, "view");
        this.a = monitorManager;
        this.b = businessId;
        this.c = i;
        this.d = i2;
        this.e = view;
    }
}
