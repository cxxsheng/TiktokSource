package X;

import android.app.Activity;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.18Li, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public class C21311118Li implements InterfaceC1550930qLw {
    public final /* synthetic */ Activity LIZ;
    public final /* synthetic */ C816680Vu3 LIZIZ;
    public final /* synthetic */ InterfaceC817480VvL LIZJ;
    public final /* synthetic */ C21311018Lh LIZLLL;

    @Override // X.InterfaceC1550930qLw
    public final void onGranted() {
        RunnableC436420GxB.LIZ(new Runnable() { // from class: X.18Lj
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C21311118Li c21311118Li = this.a;
                C18LK c18lkLIZIZ = c21311118Li.LIZLLL.LIZIZ(c21311118Li.LIZ.getApplicationContext(), this.a.LIZIZ);
                C21311118Li c21311118Li2 = this.a;
                C21311018Lh c21311018Lh = c21311118Li2.LIZLLL;
                InterfaceC817480VvL interfaceC817480VvL = c21311118Li2.LIZJ;
                c21311018Lh.getClass();
                C21311018Lh.LJIIIZ(c18lkLIZIZ, interfaceC817480VvL);
                C21311018Lh.LJIIJ("add", false);
            }
        });
    }

    @Override // X.InterfaceC1550930qLw
    public final void onDenied(String str) {
        C21311018Lh c21311018Lh = this.LIZLLL;
        C18LK c18lk = new C18LK(-6, "msg_permission_denied");
        InterfaceC817480VvL interfaceC817480VvL = this.LIZJ;
        c21311018Lh.getClass();
        C21311018Lh.LJIIIZ(c18lk, interfaceC817480VvL);
        C21311018Lh.LJIIJ("add", false);
    }

    public C21311118Li(C21311018Lh c21311018Lh, Activity activity, C816680Vu3 c816680Vu3, InterfaceC817480VvL interfaceC817480VvL) {
        this.LIZLLL = c21311018Lh;
        this.LIZ = activity;
        this.LIZIZ = c816680Vu3;
        this.LIZJ = interfaceC817480VvL;
    }
}
