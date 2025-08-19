package X;

import Y.AConsumerS136S0100000_49;
import Y.AObjectS184S0100000_49;
import Y.AObserverS275S0100000_49;
import Y.ASListenerS35S0100000_49;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.livesdk.feed.feed.FeedDataKey;

/* renamed from: X.1ENR, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1ENR {
    public final C1ENQ LIZ;
    public final RecyclerView LIZIZ;
    public final C2284431ENa LIZJ;
    public RecyclerView.LayoutManager LIZLLL;
    public RecyclerView.ItemDecoration LJ;
    public final LifecycleOwner LJFF;
    public boolean LJI;
    public C1ENZ LJII;
    public C0B8Y LJIIIIZZ;
    public String LJIIIZ;
    public boolean LJIIJ;
    public final AObjectS184S0100000_49 LJIIJJI = new AObjectS184S0100000_49(this, 6);

    public final void LIZ() {
        C1ENQ c1enq = this.LIZ;
        C2284441ENb<T> c2284441ENb = c1enq.b;
        if (c2284441ENb != 0) {
            c2284441ENb.j.removeObserver(c1enq.c);
            c1enq.b.d.removeObserver(c1enq.d);
            c1enq.b.e.removeObserver(c1enq.e);
            c1enq.b.h.removeObserver(c1enq.f);
            c1enq.b.g.removeObserver(c1enq.g);
            c1enq.b.i.removeObserver(c1enq.h);
        }
        this.LJII = null;
        this.LIZJ.f4797t.removeObserver(this.LJIIJJI);
    }

    public final void LIZIZ() {
        C1ENQ c1enq = this.LIZ;
        InterfaceC289120BEt interfaceC289120BEt = new InterfaceC289120BEt() { // from class: X.1ENS
            @Override // X.InterfaceC289120BEt
            public final C0B8Y LIZIZ() {
                return this.LIZ.LJIIIIZZ;
            }

            @Override // X.InterfaceC289120BEt
            public final FeedDataKey LIZ() {
                return this.LIZ.LIZJ.bl1();
            }
        };
        c1enq.getClass();
        c1enq.u = interfaceC289120BEt.LIZ();
        c1enq.s = new Object[]{interfaceC289120BEt, c1enq.z, c1enq.A, c1enq.B, c1enq.C, c1enq.D};
        this.LIZIZ.setAdapter(this.LIZ);
        this.LIZ.getClass();
        this.LIZIZ.setLayoutManager(this.LIZLLL);
        this.LIZIZ.addOnScrollListener(new ASListenerS35S0100000_49(this, 3));
        RecyclerView.ItemDecoration itemDecoration = this.LJ;
        if (itemDecoration != null) {
            this.LIZIZ.addItemDecoration(itemDecoration);
        }
        this.LIZ.LLLLLZ(this.LIZJ);
        this.LIZ.z.subscribe(new AConsumerS136S0100000_49(this, 55), new C694602gf());
        this.LIZ.A.subscribe(new AConsumerS136S0100000_49(this, 56), new C694602gf());
        this.LIZJ.start();
        this.LIZJ.s.pW0(this.LJFF);
        this.LIZJ.f4797t.observeForever(this.LJIIJJI);
        this.LIZJ.f4796J.observe(this.LJFF, new AObserverS275S0100000_49(this, 0));
        this.LIZJ.y.observe(this.LJFF, new AObserverS275S0100000_49(this, 1));
    }

    public C1ENR(LifecycleOwner lifecycleOwner, C1ENQ c1enq, RecyclerView recyclerView, C2284431ENa c2284431ENa) {
        this.LJFF = lifecycleOwner;
        this.LIZ = c1enq;
        this.LIZIZ = recyclerView;
        this.LIZJ = c2284431ENa;
    }
}
