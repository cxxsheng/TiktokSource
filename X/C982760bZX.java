package X;

import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.NearbyC2FeedData;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.monitor.NearbyC2FmpManager;
import com.bytedance.locallife.aweme.groupon.container.impl.model.FeedTab;
import com.bytedance.locallife.aweme.groupon.guesslike.contain.GuessLikeRecyclerView;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import com.ss.android.ugc.aweme.views.FpsRecyclerView;
import kotlin.Deprecated;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bZX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C982760bZX extends AbstractC982660bZN implements InterfaceC991420bnV {
    public final C1002760c5n h;
    public boolean i;
    public boolean j;
    public boolean k;

    @Override // X.AbstractC982660bZN, X.InterfaceC984800bcp
    @Deprecated(message = "Saas不走这个方法")
    public final void LJJJJI(NearbyC2FeedData<?> data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    @Override // X.InterfaceC991420bnV
    public final void LJJJJLI() {
        this.h.al1();
    }

    @Override // X.AbstractC982660bZN, X.InterfaceC984800bcp
    public final void onDestroy() {
        this.h.destroy();
    }

    @Override // X.AbstractC982660bZN, X.InterfaceC984800bcp
    public final void LJJJJLL() {
        GuessLikeRecyclerView recyclerView;
        InterfaceC982810bZc interfaceC982810bZc = this.a.LJIIL;
        GuessLikeRecyclerView recyclerView2 = null;
        if (interfaceC982810bZc != null) {
            recyclerView = interfaceC982810bZc.getRecyclerView();
        } else {
            recyclerView = null;
        }
        if ((recyclerView instanceof FpsRecyclerView) && recyclerView != null) {
            recyclerView.LJIJJLI(this);
        }
        C1002760c5n c1002760c5n = this.h;
        InterfaceC982810bZc interfaceC982810bZc2 = this.a.LJIIL;
        if (interfaceC982810bZc2 != null) {
            recyclerView2 = interfaceC982810bZc2.getRecyclerView();
        }
        c1002760c5n.Yk1(recyclerView2);
    }

    @Override // X.AbstractC982660bZN, X.InterfaceC984800bcp
    public final void LJI(C973470bKY data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C982760bZX(C982670bZO feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.h = new C1002760c5n(false);
        this.i = true;
        this.j = true;
        this.k = true;
    }

    @Override // X.AbstractC982660bZN, X.InterfaceC984800bcp
    public final void LIZLLL(final NearbyC2FeedData<?> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (!C213200lD.LIZ && this.a.LIZ.LIZ != FeedTab.RECOMMEND.getTabId()) {
            InterfaceC982810bZc interfaceC982810bZc = this.a.LJIIL;
            if (interfaceC982810bZc != null) {
                interfaceC982810bZc.LJI(new InterfaceC1002100c4j() { // from class: X.0bZb
                    @Override // X.InterfaceC1002100c4j
                    public final void onComplete() {
                        InterfaceC982810bZc interfaceC982810bZc2 = this.LIZ.a.LJIIL;
                        if (interfaceC982810bZc2 != null) {
                            interfaceC982810bZc2.LJIIIZ(this);
                        }
                    }
                });
                return;
            }
            return;
        }
        InterfaceC982810bZc interfaceC982810bZc2 = this.a.LJIIL;
        if (interfaceC982810bZc2 == null) {
            return;
        }
        interfaceC982810bZc2.LJI(new InterfaceC1002100c4j() { // from class: X.0bZe
            @Override // X.InterfaceC1002100c4j
            public final void onComplete() {
                Boolean boolValueOf;
                RecyclerView.LayoutManager layoutManager;
                StaggeredGridLayoutManager staggeredGridLayoutManager;
                int iIntValue;
                NearbyC2FmpManager nearbyC2FmpManager;
                GuessLikeRecyclerView recyclerView;
                InterfaceC982810bZc interfaceC982810bZc3 = this.LIZ.a.LJIIL;
                if (interfaceC982810bZc3 != null) {
                    interfaceC982810bZc3.LJIIIZ(this);
                }
                NearbyC2FmpManager nearbyC2FmpManager2 = this.LIZ.g;
                if (nearbyC2FmpManager2 != null) {
                    boolValueOf = Boolean.valueOf(nearbyC2FmpManager2.LJJJLL);
                } else {
                    boolValueOf = null;
                }
                if (C547560LSt.LIZLLL(boolValueOf, false)) {
                    InterfaceC982810bZc interfaceC982810bZc4 = this.LIZ.a.LJIIL;
                    if (interfaceC982810bZc4 != null && (recyclerView = interfaceC982810bZc4.getRecyclerView()) != null) {
                        layoutManager = recyclerView.getLayoutManager();
                    } else {
                        layoutManager = null;
                    }
                    if ((layoutManager instanceof StaggeredGridLayoutManager) && (staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager) != null) {
                        C982760bZX c982760bZX = this.LIZ;
                        NearbyC2FeedData<?> nearbyC2FeedData = data;
                        int[] iArrFindLastVisibleItemPositions = staggeredGridLayoutManager.findLastVisibleItemPositions(null);
                        Intrinsics.checkNotNull(iArrFindLastVisibleItemPositions);
                        Integer orNull = ArraysKt___ArraysKt.getOrNull(iArrFindLastVisibleItemPositions, iArrFindLastVisibleItemPositions.length - 1);
                        if (orNull != null && (iIntValue = orNull.intValue()) > 0 && (nearbyC2FmpManager = c982760bZX.g) != null) {
                            nearbyC2FmpManager.LIZJ(iIntValue, nearbyC2FeedData.isCache());
                        }
                    }
                }
            }
        });
    }

    @Override // X.AbstractC982660bZN, X.InterfaceC984800bcp
    public final void LJJJJZI(final C973470bKY data) {
        GuessLikeRecyclerView recyclerView;
        ViewTreeObserver viewTreeObserver;
        Intrinsics.checkNotNullParameter(data, "data");
        C983450bae c983450bae = this.f;
        if (c983450bae.LJ <= 0) {
            c983450bae.LJ = System.currentTimeMillis();
        }
        if (!C213200lD.LIZ && this.a.LIZ.LIZ != FeedTab.RECOMMEND.getTabId()) {
            this.h.cl1(new InterfaceC1002810c5s() { // from class: X.0bZa
                @Override // X.InterfaceC1002810c5s
                public final void LIZ() {
                    C982760bZX c982760bZX = this.LIZ;
                    if (c982760bZX.j) {
                        C983450bae c983450bae2 = c982760bZX.f;
                        C983680bb1.LJ(c983450bae2.LIZ, c983450bae2.LIZLLL, c983450bae2.LJ);
                    }
                }

                @Override // X.InterfaceC1002810c5s
                public final void LIZIZ(long j) {
                    InterfaceC982730bZU interfaceC982730bZUDq;
                    C982760bZX c982760bZX = this.LIZ;
                    c982760bZX.j = false;
                    if (!data.LJII && (interfaceC982730bZUDq = c982760bZX.a.LJIIJJI.Dq()) != null) {
                        interfaceC982730bZUDq.LJJJLL();
                    }
                }
            });
            return;
        }
        this.h.cl1(new InterfaceC1002810c5s() { // from class: X.0bZY
            @Override // X.InterfaceC1002810c5s
            public final void LIZ() {
                NearbyC2FmpManager nearbyC2FmpManager;
                C982760bZX c982760bZX = this.LIZ;
                if (c982760bZX.j && (nearbyC2FmpManager = c982760bZX.g) != null) {
                    nearbyC2FmpManager.LJ(ProfileManager.VERSION, data.LJII);
                }
            }

            @Override // X.InterfaceC1002810c5s
            public final void LIZIZ(long j) {
                InterfaceC982730bZU interfaceC982730bZUDq;
                C982760bZX c982760bZX = this.LIZ;
                if (c982760bZX.j) {
                    if (c982760bZX.i) {
                        c982760bZX.i = false;
                        NearbyC2FmpManager nearbyC2FmpManager = c982760bZX.g;
                        if (nearbyC2FmpManager != null) {
                            nearbyC2FmpManager.LJJJ(j);
                        }
                    }
                    NearbyC2FmpManager nearbyC2FmpManager2 = this.LIZ.g;
                    if (nearbyC2FmpManager2 != null) {
                        nearbyC2FmpManager2.LJJIZ(j, data.LJII);
                    }
                    if (!data.LJII) {
                        C982760bZX c982760bZX2 = this.LIZ;
                        c982760bZX2.j = false;
                        NearbyC2FmpManager nearbyC2FmpManager3 = c982760bZX2.g;
                        if (nearbyC2FmpManager3 != null) {
                            nearbyC2FmpManager3.LJJIL = true;
                        }
                    }
                    C983450bae c983450bae2 = this.LIZ.f;
                    C983680bb1.LJ(c983450bae2.LIZ, c983450bae2.LIZLLL, c983450bae2.LJ);
                }
                if (!data.LJII && (interfaceC982730bZUDq = this.LIZ.a.LJIIJJI.Dq()) != null) {
                    interfaceC982730bZUDq.LJJJLL();
                }
            }
        });
        if (this.k) {
            this.k = false;
            InterfaceC982810bZc interfaceC982810bZc = this.a.LJIIL;
            if (interfaceC982810bZc != null && (recyclerView = interfaceC982810bZc.getRecyclerView()) != null && (viewTreeObserver = recyclerView.getViewTreeObserver()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(viewTreeObserver, new ViewTreeObserver.OnPreDrawListener() { // from class: X.0bZZ
                    @Override // android.view.ViewTreeObserver.OnPreDrawListener
                    public final boolean onPreDraw() {
                        GuessLikeRecyclerView recyclerView2;
                        ViewTreeObserver viewTreeObserver2;
                        NearbyC2FmpManager nearbyC2FmpManager = this.a.g;
                        if (nearbyC2FmpManager != null) {
                            nearbyC2FmpManager.LJJJIL(System.currentTimeMillis());
                        }
                        InterfaceC982810bZc interfaceC982810bZc2 = this.a.a.LJIIL;
                        if (interfaceC982810bZc2 != null && (recyclerView2 = interfaceC982810bZc2.getRecyclerView()) != null && (viewTreeObserver2 = recyclerView2.getViewTreeObserver()) != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(viewTreeObserver2, this);
                        }
                        OnPreDrawLancet.cancelCount = 0;
                        return true;
                    }
                });
            }
        }
        NearbyC2FmpManager nearbyC2FmpManager = this.g;
        if (nearbyC2FmpManager == null) {
            return;
        }
        nearbyC2FmpManager.LJJLIIJ(data.LJII);
    }
}
