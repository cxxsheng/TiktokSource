package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.1Dvn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public class C2275841Dvn extends AbstractRunnableC2276191DwM {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C2275661DvV a;
    public final /* synthetic */ AbstractRunnableC2276191DwM b;
    public final /* synthetic */ C2275671DvW c;

    @Override // java.lang.Runnable
    public final void run() {
        String strLJIIJJI = ((C2275461DvB) this.c.LIZ).LJIIJJI("NavigationManager execute operation directly");
        ((C2275461DvB) this.c.LIZ).LIZIZ(this.a, new Runnable() { // from class: X.1Dw2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C2275841Dvn c2275841Dvn = this.a;
                c2275841Dvn.c.LIZIZ.LIZ(c2275841Dvn.b);
            }
        });
        ((C2275461DvB) this.c.LIZ).LJIILIIL(strLJIIJJI);
    }

    public C2275841Dvn(C2275671DvW c2275671DvW, C2275661DvV c2275661DvV, C2275861Dvp c2275861Dvp) {
        this.c = c2275671DvW;
        this.a = c2275661DvV;
        this.b = c2275861Dvp;
    }
}
