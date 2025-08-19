package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.1Dvo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public class C2275851Dvo extends AbstractRunnableC2276191DwM {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C2275721Dvb a;
    public final /* synthetic */ AbstractRunnableC2276191DwM b;
    public final /* synthetic */ C2275631DvS c;

    @Override // java.lang.Runnable
    public final void run() {
        String strLJIIJJI = ((C2275461DvB) this.c.LIZ).LJIIJJI("NavigationManager execute operation directly");
        ((C2275461DvB) this.c.LIZ).LIZIZ(this.a, new Runnable() { // from class: X.1Dw3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C2275851Dvo c2275851Dvo = this.a;
                c2275851Dvo.c.LIZJ.LIZ(c2275851Dvo.b);
            }
        });
        ((C2275461DvB) this.c.LIZ).LJIILIIL(strLJIIJJI);
    }

    public C2275851Dvo(C2275631DvS c2275631DvS, C2275721Dvb c2275721Dvb, C2275871Dvq c2275871Dvq) {
        this.c = c2275631DvS;
        this.a = c2275721Dvb;
        this.b = c2275871Dvq;
    }
}
