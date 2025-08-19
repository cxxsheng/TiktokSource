package Y;

import X.C1908380zeT;
import X.C1908480zed;
import X.C1908520zeh;
import X.C1908530zei;
import X.C1914680zod;
import X.C1914690zoe;
import X.C1916390zrO;
import X.C1916670zrq;
import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import io.reactivex.functions.Action;
import kotlin.jvm.internal.Ref;

/* loaded from: classes32.dex */
public class AActionS206S0300000_37 implements Action {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // io.reactivex.functions.Action
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
            case 3:
                run$3(this);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void run$1(AActionS206S0300000_37 aActionS206S0300000_37) {
        ((DitoViewModel) aActionS206S0300000_37.l0).g.LJJIJIIJI().setValue(new C1908530zei("REQUEST_COMPLETE", null, null, (C1908480zed) aActionS206S0300000_37.l1, (C1914680zod) ((Ref.ObjectRef) aActionS206S0300000_37.l2).element, 6));
        ((DitoViewModel) aActionS206S0300000_37.l0).u = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void run$3(AActionS206S0300000_37 aActionS206S0300000_37) {
        ((com.bytedance.locallife.dito.core.viewmodel.DitoViewModel) aActionS206S0300000_37.l0).g.LJJIJIIJI().setValue(new C1908520zeh("REQUEST_COMPLETE", null, null, (C1908380zeT) aActionS206S0300000_37.l1, (C1914690zoe) ((Ref.ObjectRef) aActionS206S0300000_37.l2).element, 6));
        ((com.bytedance.locallife.dito.core.viewmodel.DitoViewModel) aActionS206S0300000_37.l0).u = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void run$0(AActionS206S0300000_37 aActionS206S0300000_37) {
        C1916670zrq c1916670zrq = C1916670zrq.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("thread:");
        sb.append(ThreadMethodProxy.currentThread().getName());
        sb.append(" COMPLETE");
        c1916670zrq.d("DitoChunkFrontExp", StringBuilderCache.release(sb));
        ((DitoViewModel) aActionS206S0300000_37.l0).g.LJJIJIIJI().setValue(new C1908530zei("REQUEST_COMPLETE", null, null, (C1908480zed) aActionS206S0300000_37.l1, (C1914680zod) ((Ref.ObjectRef) aActionS206S0300000_37.l2).element, 6));
        ((DitoViewModel) aActionS206S0300000_37.l0).u = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void run$2(AActionS206S0300000_37 aActionS206S0300000_37) {
        C1916390zrO c1916390zrO = C1916390zrO.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("thread:");
        sb.append(ThreadMethodProxy.currentThread().getName());
        sb.append(" COMPLETE");
        c1916390zrO.d("DitoChunkFrontExp", StringBuilderCache.release(sb));
        ((com.bytedance.locallife.dito.core.viewmodel.DitoViewModel) aActionS206S0300000_37.l0).g.LJJIJIIJI().setValue(new C1908520zeh("REQUEST_COMPLETE", null, null, (C1908380zeT) aActionS206S0300000_37.l1, (C1914690zoe) ((Ref.ObjectRef) aActionS206S0300000_37.l2).element, 6));
        ((com.bytedance.locallife.dito.core.viewmodel.DitoViewModel) aActionS206S0300000_37.l0).u = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AActionS206S0300000_37(Object obj, DitoViewModel ditoViewModel, C1908480zed c1908480zed, Ref.ObjectRef<C1914680zod> objectRef) {
        this.$t = objectRef;
        this.l0 = obj;
        this.l1 = ditoViewModel;
        this.l2 = c1908480zed;
    }
}
