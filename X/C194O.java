package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ad.base.log.AdALogHelper;
import com.ss.android.ugc.aweme.commercialize.lynx.AbsLynxAdButtonViewComponent;
import com.ss.android.ugc.aweme.commercialize.monitor.AdComponentMonitor;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Ref;

/* renamed from: X.194O, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C194O implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ AbsLynxAdButtonViewComponent a;
    public final /* synthetic */ Ref.IntRef b;

    public C194O(AbsLynxAdButtonViewComponent absLynxAdButtonViewComponent, Ref.IntRef intRef) {
        this.a = absLynxAdButtonViewComponent;
        this.b = intRef;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C1673830tYA<C20288214Jx> c1673830tYA;
        C1573050qvc c1573050qvc = this.a.U;
        if (c1573050qvc != null && (c1673830tYA = c1573050qvc.a) != null) {
            c1673830tYA.setValue(new C20288214Jx("LynxButton", ""));
        }
        AdALogHelper.LJIIIIZZ("LynxAdButton", "runnable, try show");
        AbsLynxAdButtonViewComponent absLynxAdButtonViewComponent = this.a;
        if (absLynxAdButtonViewComponent.W) {
            return;
        }
        AdComponentMonitor adComponentMonitor = absLynxAdButtonViewComponent.L;
        if (adComponentMonitor != null) {
            C194R c194r = adComponentMonitor.LJ;
            c194r.LJFF++;
            c194r.LIZJ = System.currentTimeMillis();
            C194Q c194q = c194r.LJIIIZ.LJFF;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("tryShow ");
            sb.append(c194r.LIZJ());
            c194q.LIZJ(StringBuilderCache.release(sb));
            C1571090qsS c1571090qsS = adComponentMonitor.LIZLLL;
            int i = adComponentMonitor.LJ.LJFF;
            c1571090qsS.getClass();
            C1570200qr1 c1570200qr1LIZ = c1571090qsS.LIZ(0, "adtrace_try_show", null, null, null);
            c1570200qr1LIZ.LJIILIIL.LIZJ(Integer.valueOf(i), "count");
            c1570200qr1LIZ.LIZIZ();
        }
        AbsLynxAdButtonViewComponent absLynxAdButtonViewComponent2 = this.a;
        if (absLynxAdButtonViewComponent2.B == null) {
            if (absLynxAdButtonViewComponent2.LLD()) {
                AbsLynxAdButtonViewComponent absLynxAdButtonViewComponent3 = this.a;
                if (!absLynxAdButtonViewComponent3.Z) {
                    absLynxAdButtonViewComponent3.H0 = true;
                    absLynxAdButtonViewComponent3.L0 = this.b.element;
                    return;
                }
            }
            AbsLynxAdButtonViewComponent absLynxAdButtonViewComponent4 = this.a;
            absLynxAdButtonViewComponent4.LJLLJ(this.b.element, absLynxAdButtonViewComponent4.LJLILLLLZI());
            return;
        }
        absLynxAdButtonViewComponent2.LJLZ();
    }
}
