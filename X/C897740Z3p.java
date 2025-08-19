package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.CachalotFeedViewModule;
import com.ss.ugc.android.cachalot.common.container.core.GeneralFeedContainerCore;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Z3p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C897740Z3p implements InterfaceC884120YfX {
    public final /* synthetic */ CachalotFeedViewModule LIZ;

    @Override // X.InterfaceC884120YfX
    public final Pair<Integer, Integer> LIZIZ() {
        int top;
        View view;
        View view2;
        C0Z65 c0z65 = this.LIZ.f;
        int bottom = 0;
        if (c0z65 != null && (view2 = c0z65.getView()) != null) {
            top = view2.getTop();
        } else {
            top = 0;
        }
        Integer numValueOf = Integer.valueOf(top);
        C0Z65 c0z652 = this.LIZ.f;
        if (c0z652 != null && (view = c0z652.getView()) != null) {
            bottom = view.getBottom();
        }
        return new Pair<>(numValueOf, Integer.valueOf(bottom));
    }

    public C897740Z3p(CachalotFeedViewModule cachalotFeedViewModule) {
        this.LIZ = cachalotFeedViewModule;
    }

    @Override // X.InterfaceC884120YfX
    public final void LIZJ(C1205630hN0 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        C0Z65 c0z65 = this.LIZ.f;
        if (c0z65 != null) {
            c0z65.z(listener);
        }
    }

    @Override // X.InterfaceC884120YfX
    public final void LIZLLL(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        C0Z65 c0z65 = this.LIZ.f;
        if (c0z65 != null) {
            c0z65.s(runnable);
        }
    }

    @Override // X.InterfaceC884120YfX
    public final void LJ(int i) {
        C0Z65 c0z65 = this.LIZ.f;
        if (c0z65 != null) {
            c0z65.scrollBy(0, i);
        }
    }

    @Override // X.InterfaceC884120YfX
    public final void LJFF(ViewOnAttachStateChangeListenerC1220090hkK listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        C0Z65 c0z65 = this.LIZ.f;
        if (c0z65 != null) {
            c0z65.addOnAttachStateChangeListener(listener);
        }
    }

    @Override // X.InterfaceC884120YfX
    public final void LJII(C0ZIR runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        C0Z65 c0z65 = this.LIZ.f;
        if (c0z65 != null) {
            c0z65.Z(runnable);
        }
    }

    @Override // X.InterfaceC884120YfX
    public final void LJIIIIZZ(C900590ZEo listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        C0Z65 c0z65 = this.LIZ.f;
        if (c0z65 != null) {
            c0z65.J(listener);
        }
    }

    @Override // X.InterfaceC884120YfX
    public final int a(int i) {
        C0Z65 c0z65 = this.LIZ.f;
        if (c0z65 != null) {
            return c0z65.a(i);
        }
        return -1;
    }

    @Override // X.InterfaceC884120YfX
    public final int LJI(int i) {
        GeneralFeedContainerCore generalFeedContainerCore;
        C0Z65 c0z65 = this.LIZ.f;
        RecyclerView recyclerView = null;
        if ((c0z65 instanceof GeneralFeedContainerCore) && (generalFeedContainerCore = (GeneralFeedContainerCore) c0z65) != null) {
            recyclerView = generalFeedContainerCore.getRecyclerView();
        }
        return C0Z4P.LIZLLL(recyclerView, Integer.valueOf(i));
    }

    @Override // X.InterfaceC884120YfX
    public final void LLZLI(FeedStructModel node, int i) {
        Intrinsics.checkNotNullParameter(node, "node");
        C0Z65 c0z65 = this.LIZ.f;
        if (c0z65 != null) {
            c0z65.LLZLI(node, i);
        }
    }

    @Override // X.InterfaceC884120YfX
    public final void LIZ(int i, int i2) {
        C0Z65 c0z65;
        FeedStructModel feedStructModelL0 = this.LIZ.L0(i);
        if (feedStructModelL0 != null && (c0z65 = this.LIZ.f) != null) {
            c0z65.v(feedStructModelL0, i2);
        }
    }

    @Override // X.InterfaceC884120YfX
    public final void scrollToPositionWithOffset(int i, int i2) {
        C0Z65 c0z65;
        FeedStructModel feedStructModelL0 = this.LIZ.L0(i);
        if (feedStructModelL0 != null && (c0z65 = this.LIZ.f) != null) {
            c0z65.m(feedStructModelL0, i2);
        }
    }
}
