package X;

import Y.AObjectS179S0300000_43;
import Y.AObjectS46S0000000_43;
import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17AV, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17AV implements C17AT {
    public final Context LIZ;
    public C171D LIZIZ;
    public final FrameLayout LIZJ;
    public final C17AX LIZLLL;
    public C21027517Ag LJ;
    public IRoom LJFF;
    public boolean LJI;
    public boolean LJII;
    public C172B LJIIIIZZ;
    public final Lazy LJIIIZ;

    @Override // X.C17AT
    public final void LIZ() {
        C17AX c17ax = this.LIZLLL;
        c17ax.LIZIZ = false;
        c17ax.LIZJ = null;
    }

    public final boolean LJ() {
        return ((Boolean) this.LJIIIZ.getValue()).booleanValue();
    }

    public final void LIZJ() {
        C172B c172b = this.LJIIIIZZ;
        if (c172b != null) {
            ViewGroup viewGroup = c172b.LIZ;
            if (viewGroup != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
            }
            C17MI c17mi = c172b.LIZJ;
            if (c17mi != null) {
                c17mi.dispose();
            }
            c172b.LIZJ = null;
        }
        this.LJIIIIZZ = null;
        this.LJ = null;
        C17AX c17ax = this.LIZLLL;
        c17ax.LIZIZ = false;
        c17ax.LIZJ = null;
        c17ax.LIZ.clear();
        this.LJII = false;
    }

    public final void LIZLLL() {
        IRoom iRoom;
        if (!this.LJII && this.LJI) {
            if ((LJ() && this.LIZIZ == null) || (iRoom = this.LJFF) == null) {
                return;
            }
            this.LJ = new C21027517Ag(this.LIZLLL);
            C172B c172b = new C172B();
            this.LJIIIIZZ = c172b;
            Context context = this.LIZ;
            FrameLayout container = this.LIZJ;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(container, "container");
            c172b.LIZ = container;
            c172b.LIZIZ = this;
            if (((Boolean) c172b.LIZLLL.getValue()).booleanValue()) {
                c172b.LIZJ = ((C17AI) C1486800ogV.LIZ(C17AI.class)).IC0(context, null, new AObjectS179S0300000_43(c172b, iRoom, this, 6));
            } else {
                c172b.LIZJ = ((C17AI) C1486800ogV.LIZ(C17AI.class)).bD(context, null, new AObjectS179S0300000_43(c172b, iRoom, this, 7));
            }
            this.LJII = true;
        }
    }

    @Override // X.C17AT
    public final void LIZIZ(C17MI c17mi) {
        this.LIZLLL.LIZ(c17mi);
    }

    public C17AV(Context context, C21031517Bu scope) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.LIZ = context;
        this.LIZJ = new FrameLayout(context);
        this.LIZLLL = new C17AX();
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(new AObjectS46S0000000_43(362));
    }
}
