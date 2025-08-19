package X;

import Y.AObjectS179S0300000_43;
import Y.AObjectS46S0000000_43;
import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.revlink.impl.pk.feedview.FeedPkLynxWidget;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17AW, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17AW implements C17AU {
    public final Context LIZ;
    public final InterfaceC20971716vI LIZIZ;
    public C17CX LIZJ;
    public final FrameLayout LIZLLL;
    public final C17AX LJ;
    public C21027417Af LJFF;
    public IRoom LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;
    public C172A LJIIIZ;
    public final Lazy LJIIJ;

    @Override // X.C17AU
    public final void LIZ() {
        C17AX c17ax = this.LJ;
        c17ax.LIZIZ = false;
        c17ax.LIZJ = null;
    }

    public final boolean LJ() {
        return ((Boolean) this.LJIIJ.getValue()).booleanValue();
    }

    public final void LIZJ() {
        C172A c172a = this.LJIIIZ;
        if (c172a != null) {
            ViewGroup viewGroup = c172a.LIZ;
            if (viewGroup != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
            }
            C17MI c17mi = c172a.LIZJ;
            if (c17mi != null) {
                c17mi.dispose();
            }
            c172a.LIZJ = null;
        }
        this.LJIIIZ = null;
        this.LJFF = null;
        C17AX c17ax = this.LJ;
        c17ax.LIZIZ = false;
        c17ax.LIZJ = null;
        c17ax.LIZ.clear();
        this.LJIIIIZZ = false;
    }

    public final void LIZLLL() {
        IRoom iRoom;
        if (!this.LJIIIIZZ && this.LJII) {
            if ((LJ() && this.LIZJ == null) || (iRoom = this.LJI) == null) {
                return;
            }
            this.LJFF = new C21027417Af(this.LJ);
            C172A c172a = new C172A();
            this.LJIIIZ = c172a;
            Context context = this.LIZ;
            FrameLayout container = this.LIZLLL;
            InterfaceC20971716vI service = this.LIZIZ;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(container, "container");
            Intrinsics.checkNotNullParameter(service, "service");
            c172a.LIZ = container;
            c172a.LIZIZ = this;
            c172a.LIZLLL = service;
            if (((Boolean) c172a.LJ.getValue()).booleanValue()) {
                c172a.LIZJ = ((C17AI) C1486800ogV.LIZ(C17AI.class)).IC0(context, null, new AObjectS179S0300000_43(c172a, iRoom, this, 12));
            } else {
                c172a.LIZJ = ((C17AI) C1486800ogV.LIZ(C17AI.class)).bD(context, null, new AObjectS179S0300000_43(c172a, iRoom, this, 13));
            }
            C172A.LIZJ(c172a.LIZJ, service);
            this.LJIIIIZZ = true;
        }
    }

    @Override // X.C17AU
    public final void LIZIZ(C17MI c17mi) {
        this.LJ.LIZ(c17mi);
    }

    public C17AW(Context context, FeedPkLynxWidget service) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(service, "service");
        this.LIZ = context;
        this.LIZIZ = service;
        this.LIZLLL = new FrameLayout(context);
        this.LJ = new C17AX();
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(new AObjectS46S0000000_43(290));
    }
}
