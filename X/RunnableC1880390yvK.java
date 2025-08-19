package X;

import com.ss.android.ugc.aweme.album.importpipeline.core.v2.TarotDataSourceStatusV2;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0yvK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class RunnableC1880390yvK implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ boolean a;
    public final /* synthetic */ InterfaceC1880400yvL<Object> b;
    public final /* synthetic */ AbstractC1880370yvI<Object> c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ boolean e;

    public RunnableC1880390yvK(boolean z, InterfaceC1880400yvL interfaceC1880400yvL, AbstractC1880370yvI abstractC1880370yvI, boolean z2, boolean z3) {
        this.a = z;
        this.b = interfaceC1880400yvL;
        this.c = abstractC1880370yvI;
        this.d = z2;
        this.e = z3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a) {
            this.b.LIZIZ(this.c);
        } else if (this.d) {
            this.b.LJ(this.c);
        } else {
            this.b.LJFF(this.c);
        }
        if (this.e) {
            this.b.LIZLLL(this.c);
        }
        AbstractC1880370yvI<Object> abstractC1880370yvI = this.c;
        if (abstractC1880370yvI.LIZ == TarotDataSourceStatusV2.SUCCESS) {
            this.b.LIZ(abstractC1880370yvI);
        }
    }
}
