package X;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.discover.absettings.SearchFlashWhiteMobFixExperiment;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.CachalotFeedViewModule;
import com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.flowfeed.utils.w;
import com.ss.android.ugc.aweme.search.api.business.OnScrollListenerOnce;
import com.ss.android.ugc.aweme.search.components.absettings.MonitorSearchAutoPlayEventExperiment;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import com.ss.ugc.android.cachalot.core.renderpipeline.RenderCombinedType;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Z3q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C897750Z3q implements RecyclerViewAbstract {
    public final int LIZ;
    public final /* synthetic */ CachalotFeedViewModule LIZIZ;

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
    public final int getOrientation() {
        return this.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
    public final int LIZIZ() {
        C0Z65 c0z65 = this.LIZIZ.f;
        if (c0z65 != null) {
            return c0z65.LIZIZ();
        }
        return -1;
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
    public final int LIZLLL() {
        C0Z65 c0z65 = this.LIZIZ.f;
        if (c0z65 != null) {
            return c0z65.LIZLLL();
        }
        return -1;
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
    public final int LJIIJJI() {
        C0Z65 c0z65 = this.LIZIZ.f;
        if (c0z65 != null) {
            return c0z65.LJIIJJI();
        }
        return -1;
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
    public final boolean canScrollVertically() {
        C0Z65 c0z65 = this.LIZIZ.f;
        if (c0z65 != null) {
            return c0z65.canScrollVertically(1);
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
    public final Context getContext() {
        C0ZHL c0zhlB0 = this.LIZIZ.B0();
        if (c0zhlB0 != null) {
            return c0zhlB0.LIZJ;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
    public final int getFirstVisibleItemPosition() {
        C0Z65 c0z65 = this.LIZIZ.f;
        if (c0z65 != null) {
            return c0z65.getFirstVisibleItemPosition();
        }
        return -1;
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
    public final int LJII() {
        RecyclerView recyclerView;
        C0Z65 c0z65 = this.LIZIZ.f;
        if (c0z65 != null && (recyclerView = c0z65.getRecyclerView()) != null) {
            return recyclerView.getScrollState();
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
    public final int LJIILL() {
        List<CachalotCard<?>> listLLZZZZ;
        CachalotCard cachalotCard;
        C0Z65 c0z65 = this.LIZIZ.f;
        if (c0z65 != null && (listLLZZZZ = c0z65.LLZZZZ()) != null && (cachalotCard = (CachalotCard) CollectionsKt___CollectionsKt.firstOrNull((List) listLLZZZZ)) != null) {
            return cachalotCard.getBindPosition();
        }
        return -1;
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
    public final boolean LJIJ() {
        RecyclerView recyclerView;
        C0Z65 c0z65 = this.LIZIZ.f;
        if (c0z65 != null && (recyclerView = c0z65.getRecyclerView()) != null) {
            return recyclerView.isComputingLayout();
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
    public final int computeVerticalScrollOffset() {
        int iH = 0;
        if (SearchFlashWhiteMobFixExperiment.LIZ()) {
            C0Z65 c0z65 = this.LIZIZ.f;
            if (c0z65 != null) {
                iH = c0z65.H();
            }
            return -iH;
        }
        C0Z65 c0z652 = this.LIZIZ.f;
        if (c0z652 == null) {
            return 0;
        }
        return c0z652.H();
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
    public final int getPaddingTop() {
        View view;
        C0Z65 c0z65 = this.LIZIZ.f;
        if (c0z65 != null && (view = c0z65.getView()) != null) {
            return view.getPaddingTop();
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
    public final RecyclerView getRecyclerView() {
        Lazy lazy = MonitorSearchAutoPlayEventExperiment.LIZ;
        if (!MonitorSearchAutoPlayEventExperiment.LIZIZ) {
            return null;
        }
        View viewLJJIJL = this.LIZIZ.LJJIJL();
        if (!(viewLJJIJL instanceof RecyclerView)) {
            return null;
        }
        return (RecyclerView) viewLJJIJL;
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
    public final void LJIIL(w listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
    public final void LJ(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        C0Z65 c0z65 = this.LIZIZ.f;
        if (c0z65 != null) {
            c0z65.LJ(runnable);
        }
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
    public final void LJIIIZ(a0.b runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        C0Z65 c0z65 = this.LIZIZ.f;
        if (c0z65 != null) {
            c0z65.LJIIIZ(runnable);
        }
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
    public final void LJIIJ(View.OnLayoutChangeListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        C0Z65 c0z65 = this.LIZIZ.f;
        if (c0z65 != null) {
            c0z65.LJIIJ(listener);
        }
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
    public final void LJIILIIL(C0ZIV listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        C0Z65 c0z65 = this.LIZIZ.f;
        if (c0z65 != null) {
            c0z65.E(listener);
        }
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
    public final int LJIIZILJ(int i) {
        C0Z65 c0z65 = this.LIZIZ.f;
        if (c0z65 == null) {
            return 0;
        }
        return c0z65.c0(0, i);
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
    public final void LJIJI(Runnable runnable) {
        C0YN2.LJIIIIZZ(this.LIZIZ.LJJIJL(), runnable);
    }

    public C897750Z3q(CachalotFeedViewModule cachalotFeedViewModule) {
        this.LIZIZ = cachalotFeedViewModule;
        C0Z65 c0z65 = cachalotFeedViewModule.f;
        int i = 0;
        if (c0z65 != null && c0z65.a0()) {
            i = 1;
        }
        this.LIZ = i;
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
    public final void LJI(final OnScrollListenerOnce listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        final CachalotFeedViewModule cachalotFeedViewModule = this.LIZIZ;
        C0Z65 c0z65 = cachalotFeedViewModule.f;
        if (c0z65 != null) {
            c0z65.J(new C900590ZEo() { // from class: X.0Yht
                @Override // X.C900590ZEo, X.C0ZFA
                public final void onScrollStateChanged(int i) {
                    C0Z65 c0z652;
                    listener.onScrollStateChanged(i);
                    if (listener.shouldRemove(i) && (c0z652 = cachalotFeedViewModule.f) != null) {
                        c0z652.z(this);
                    }
                }

                @Override // X.C900590ZEo, X.C0ZFA
                public final void LIZIZ(int i, int i2) {
                    listener.onScrolled(i, i2);
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
    public final int LJIIIIZZ(int i) {
        CachalotCard cachalotCard;
        C0Z65 c0z65 = this.LIZIZ.f;
        if (c0z65 == null || (cachalotCard = (CachalotCard) CollectionsKt___CollectionsKt.firstOrNull((List) c0z65.LLZZZZ())) == null || cachalotCard.getBindPosition() != i) {
            return 0;
        }
        return cachalotCard.getCardTop();
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
    public final void LJIILLIIL(final w listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        C0Z65 c0z65 = this.LIZIZ.f;
        if (c0z65 != null) {
            c0z65.J(new C900590ZEo() { // from class: X.0Z3r
                @Override // X.C900590ZEo, X.C0ZFA
                public final void onScrollStateChanged(int i) {
                    listener.LIZ(i);
                }

                @Override // X.C900590ZEo, X.C0ZFA
                public final void LIZIZ(int i, int i2) {
                    listener.LIZIZ(i, i2);
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.0Ykk, android.view.View$OnLayoutChangeListener] */
    @Override // com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract
    public final void LJIILJJIL(final HashMap<Integer, Integer> map, final Function0<Unit> triggerUpdate) {
        List<CachalotCard<?>> listLLZZZZ;
        String renderType;
        Intrinsics.checkNotNullParameter(map, "map");
        Intrinsics.checkNotNullParameter(triggerUpdate, "triggerUpdate");
        C0Z65 c0z65 = this.LIZIZ.f;
        if (c0z65 != null && (listLLZZZZ = c0z65.LLZZZZ()) != null) {
            for (final CachalotCard<?> cachalotCard : listLLZZZZ) {
                final ?? r2 = new View.OnLayoutChangeListener() { // from class: X.0Ykk
                    @Override // android.view.View.OnLayoutChangeListener
                    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                        map.put(Integer.valueOf(cachalotCard.getBindPosition()), Integer.valueOf(cachalotCard.getCardBottom() - cachalotCard.getCardTop()));
                        triggerUpdate.invoke();
                    }
                };
                RenderCombinedType renderCombinedType = cachalotCard.getRenderCombinedType();
                if (renderCombinedType != null) {
                    renderType = renderCombinedType.getRenderType();
                } else {
                    renderType = null;
                }
                if (Intrinsics.areEqual(renderType, ProfileManager.VERSION)) {
                    cachalotCard.getView().addOnLayoutChangeListener(r2);
                    cachalotCard.getView().addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0Ykl
                        @Override // android.view.View.OnAttachStateChangeListener
                        public final void onViewAttachedToWindow(View v) {
                            Intrinsics.checkNotNullParameter(v, "v");
                        }

                        @Override // android.view.View.OnAttachStateChangeListener
                        public final void onViewDetachedFromWindow(View v) {
                            Intrinsics.checkNotNullParameter(v, "v");
                            cachalotCard.getView().removeOnLayoutChangeListener(r2);
                            cachalotCard.getView().removeOnAttachStateChangeListener(this);
                        }
                    });
                }
                map.put(Integer.valueOf(cachalotCard.getBindPosition()), Integer.valueOf(cachalotCard.getCardBottom() - cachalotCard.getCardTop()));
            }
        }
    }
}
