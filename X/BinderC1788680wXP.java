package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0wXP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public class BinderC1788680wXP extends AbstractBinderC1788690wXQ {
    public final /* synthetic */ C1788580wXF b;

    public BinderC1788680wXP(C1788580wXF c1788580wXF) {
        this.b = c1788580wXF;
    }

    @Override // X.InterfaceC1788730wXU
    public final void LJJIJLIJ(final String[] strArr) {
        this.b.LJI.execute(new Runnable() { // from class: X.0wXO
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.b.b.LIZLLL.notifyObserversByTableNames(strArr);
            }
        });
    }
}
