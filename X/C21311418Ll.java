package X;

import android.app.Activity;
import android.content.Context;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.18Ll, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public class C21311418Ll implements InterfaceC1550930qLw {
    public final /* synthetic */ Activity LIZ;
    public final /* synthetic */ String LIZIZ;
    public final /* synthetic */ boolean LIZJ;
    public final /* synthetic */ InterfaceC817480VvL LIZLLL;
    public final /* synthetic */ C21311018Lh LJ;

    @Override // X.InterfaceC1550930qLw
    public final void onGranted() {
        RunnableC436420GxB.LIZ(new Runnable() { // from class: X.18Lm
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C21311418Ll c21311418Ll = this.a;
                C21311018Lh c21311018Lh = c21311418Ll.LJ;
                Context applicationContext = c21311418Ll.LIZ.getApplicationContext();
                C21311418Ll c21311418Ll2 = this.a;
                C18LK c18lkLJII = c21311018Lh.LJII(applicationContext, c21311418Ll2.LIZIZ, c21311418Ll2.LIZJ);
                C21311418Ll c21311418Ll3 = this.a;
                C21311018Lh c21311018Lh2 = c21311418Ll3.LJ;
                InterfaceC817480VvL interfaceC817480VvL = c21311418Ll3.LIZLLL;
                c21311018Lh2.getClass();
                C21311018Lh.LJIIIZ(c18lkLJII, interfaceC817480VvL);
                C21311018Lh.LJIIJ("delete", true);
            }
        });
    }

    @Override // X.InterfaceC1550930qLw
    public final void onDenied(String str) {
        C21311018Lh c21311018Lh = this.LJ;
        C18LK c18lk = new C18LK(-6, "msg_permission_denied");
        InterfaceC817480VvL interfaceC817480VvL = this.LIZLLL;
        c21311018Lh.getClass();
        C21311018Lh.LJIIIZ(c18lk, interfaceC817480VvL);
        C21311018Lh.LJIIJ("delete", false);
    }

    public C21311418Ll(C21311018Lh c21311018Lh, Activity activity, String str, boolean z, InterfaceC817480VvL interfaceC817480VvL) {
        this.LJ = c21311018Lh;
        this.LIZ = activity;
        this.LIZIZ = str;
        this.LIZJ = z;
        this.LIZLLL = interfaceC817480VvL;
    }
}
