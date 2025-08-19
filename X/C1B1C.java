package X;

import android.graphics.Rect;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.window.bean.BreakPointUpdate;
import com.bytedance.forest.chain.fetchers.BuiltinFetcher;
import com.google.android.material.appbar.AppBarLayout;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.o.c2feed.core.C2Feed;
import com.ss.android.ugc.aweme.o.focusplay.OScrollStateHelper;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.playlet.cinema.view.CinemaInterceptFrameLayout;
import com.ss.android.ugc.aweme.playlet.service.IPlayletCinemaService;
import com.ss.android.ugc.aweme.playlet.tab.CacheType;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.pendant.ability.GoldPendantService;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.greenrobot.eventbus.Subscribe;

/* renamed from: X.1B1C, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1B1C extends C1B1I {
    public final C1B1H b;
    public C2Feed c;
    public AppBarLayout d;
    public CinemaInterceptFrameLayout e;
    public final C1220420hkr f;

    @Override // X.C1B1I
    public final void onStop() {
    }

    @Override // X.C1B1I
    public final void onDestroy() {
        EventBusWrapper.unregister(this);
    }

    public final boolean LJII() {
        return TextUtils.equals(this.a.getPageName(), "homepage_playlet_cinema");
    }

    @Override // X.C1B1I
    public final void onResume() {
        if (!((C1B19) C1B5B.LIZ(LIZIZ())).LIZ) {
            EventBusWrapper.post(new C20222813xn());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1B1C(C1B1H context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = context;
        this.f = new C1220420hkr();
    }

    @Override // X.C1B1I
    public final void LIZJ(C1690660tzJ c1690660tzJ) {
        C2Feed c2Feed;
        OScrollStateHelper oScrollStateHelper;
        if (LJII() && (c2Feed = this.c) != null && (oScrollStateHelper = c2Feed.o) != null) {
            LifecycleOwner owner = LIZ();
            Intrinsics.checkNotNullParameter(owner, "owner");
            oScrollStateHelper.x.onPause(owner);
        }
    }

    @Subscribe
    public final void onDisableC2FeedScroll(C1356290lI0 event) {
        CinemaInterceptFrameLayout cinemaInterceptFrameLayout;
        Intrinsics.checkNotNullParameter(event, "event");
        if (TextUtils.equals(event.LIZIZ, this.a.getPageName()) && (cinemaInterceptFrameLayout = this.e) != null) {
            cinemaInterceptFrameLayout.setNeedInterceptMove(!event.LIZ);
        }
    }

    @Override // X.C1B1I
    public final void LIZLLL(C1690660tzJ c1690660tzJ) {
        RecyclerView recyclerView;
        OScrollStateHelper oScrollStateHelper;
        if (LJII()) {
            C2Feed c2Feed = this.c;
            if (c2Feed != null && (oScrollStateHelper = c2Feed.o) != null) {
                LifecycleOwner owner = LIZ();
                Intrinsics.checkNotNullParameter(owner, "owner");
                oScrollStateHelper.x.onResume(owner);
            }
            C2Feed c2Feed2 = this.c;
            if (c2Feed2 != null && (recyclerView = c2Feed2.getRecyclerView()) != null) {
                recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: X.0tzP
                    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                    public final void onScrollStateChanged(RecyclerView recyclerView2, int i) {
                        Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                        super.onScrollStateChanged(recyclerView2, i);
                        InterfaceC1690730tzQ interfaceC1690730tzQ = (InterfaceC1690730tzQ) GoldPendantService.INSTANCE.query(InterfaceC1690730tzQ.class);
                        if (interfaceC1690730tzQ != null) {
                            interfaceC1690730tzQ.onScrollStateChanged(i);
                        }
                    }
                });
            }
        }
    }

    public static void LJIIIIZZ(C2Feed c2Feed, BreakPointUpdate breakPointUpdate) {
        GridLayoutManager gridLayoutManager;
        GridLayoutManager gridLayoutManager2;
        int iLIZ = C1B0X.LIZ(breakPointUpdate);
        RecyclerView.LayoutManager layoutManager = null;
        if (IPadCommonServiceDelegate.INSTANCE.LJII()) {
            RecyclerView recyclerView = c2Feed.getRecyclerView();
            if (recyclerView != null) {
                layoutManager = recyclerView.getLayoutManager();
            }
            if ((layoutManager instanceof GridLayoutManager) && (gridLayoutManager2 = (GridLayoutManager) layoutManager) != null) {
                gridLayoutManager2.setSpanCount(iLIZ);
                return;
            }
            return;
        }
        RecyclerView recyclerView2 = c2Feed.getRecyclerView();
        if (recyclerView2 != null) {
            layoutManager = recyclerView2.getLayoutManager();
        }
        if (!(layoutManager instanceof GridLayoutManager) || (gridLayoutManager = (GridLayoutManager) layoutManager) == null) {
            return;
        }
        gridLayoutManager.setSpanCount(3);
    }

    public final void LJIIIZ(C2Feed c2Feed, BreakPointUpdate breakPointUpdate) {
        RecyclerView recyclerView = c2Feed.getRecyclerView();
        if (recyclerView != null) {
            if (IPadCommonServiceDelegate.INSTANCE.LJII()) {
                int iLIZ = C1B0X.LIZ(breakPointUpdate);
                CinemaInterceptFrameLayout cinemaInterceptFrameLayout = this.e;
                if (cinemaInterceptFrameLayout != null) {
                    IMExtKt.setLeftMargin(cinemaInterceptFrameLayout, 0);
                }
                CinemaInterceptFrameLayout cinemaInterceptFrameLayout2 = this.e;
                if (cinemaInterceptFrameLayout2 != null) {
                    IMExtKt.LJIILJJIL(cinemaInterceptFrameLayout2, 0);
                }
                RecyclerView.ItemDecoration itemDecorationLIZ = C1FFC.LIZIZ.LIZ(iLIZ, breakPointUpdate.getHorizontalBreakPoint().LIZIZ.LIZJ, breakPointUpdate.getHorizontalBreakPoint().LIZIZ.LIZIZ);
                if (itemDecorationLIZ != null) {
                    this.f.LIZLLL(recyclerView, itemDecorationLIZ);
                    return;
                }
                return;
            }
            this.f.LIZLLL(recyclerView, new RecyclerView.ItemDecoration() { // from class: X.05UN
                public static final int a = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                public static final int b = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));

                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    int i = a;
                    outRect.set(i, 0, i, b);
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:74:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x022f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // X.C1B1I
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(android.view.View r18, android.os.Bundle r19) {
        /*
            Method dump skipped, instructions count: 738
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1B1C.LJFF(android.view.View, android.os.Bundle):void");
    }

    public final void LJIIJ(String str, C1B1A c1b1a, C2Feed c2Feed, C1B11 c1b11, String str2) {
        if (!c1b11.LIZ.isEmpty()) {
            c1b1a.g.postValue(c1b11.LIZ);
            Boolean value = c1b1a.e.getValue();
            Boolean bool = Boolean.TRUE;
            if (!Intrinsics.areEqual(value, bool)) {
                c1b1a.e.postValue(bool);
                C1297660jlR c1297660jlRLIZIZ = C1297240jkl.LIZIZ(str);
                if (Intrinsics.areEqual(str2, BuiltinFetcher.BUILTIN_DIR)) {
                    c1297660jlRLIZIZ.LIZJ(CacheType.OFFLINE.getValue());
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (c1297660jlRLIZIZ.LJIIIIZZ == 0) {
                    c1297660jlRLIZIZ.LJIIIIZZ = jCurrentTimeMillis;
                }
                if (LJII()) {
                    IPlayletCinemaService.LIZ.getClass();
                    C1700620uFN.LIZ().LJIIJJI();
                }
            }
            c2Feed.LJFF(c1b11.LIZ, c1b11.LIZIZ);
        }
    }
}
