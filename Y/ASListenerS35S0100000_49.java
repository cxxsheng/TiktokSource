package Y;

import X.C1065330dii;
import X.C1132004Od;
import X.C1181120gjT;
import X.C1EEF;
import X.C1EEM;
import X.C1EM5;
import X.C1EMX;
import X.C1ENQ;
import X.C1ENR;
import X.C1EU4;
import X.C2284051ELo;
import X.C2284061ELp;
import X.C2290791Eeo;
import X.C2290801Eep;
import X.C2290811Eeq;
import X.C2291391Efm;
import X.C617840O5b;
import X.InterfaceC2284041ELn;
import X.InterfaceC985200bdT;
import android.animation.Animator;
import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.bytedance.android.ec.hybrid.xelement.ecomfoldview.ECLynxFoldSlot;
import com.bytedance.android.format.live.rips.interaction.cleanscreen.message.FormatLiveMessageUI;
import com.bytedance.android.live.core.performance.TimeCostUtil;
import com.bytedance.android.live.core.utils.GlobalHandler;
import com.bytedance.android.livesdk.chatroom.ui.SmoothLinearLayoutManager;
import com.bytedance.android.livesdk.feed.LiveDrawerFeedCategoryFragment;
import com.bytedance.android.livesdk.feed.drawerfeed.autoplay.DrawerFeedPreviewHelper;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.lynx.tasm.EventEmitter;
import com.lynx.tasm.behavior.ui.list.ListViewHolder;
import com.lynx.tasm.behavior.ui.view.UIComponent;
import com.lynx.tasm.event.LynxCustomEvent;
import com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.DoubleFeedViewModel;
import com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.ECVideoDoubleFeedDetailFragment;
import com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.model.VideoDoubleFeedParam;
import com.ss.android.ugc.aweme.feed.llm.assist.RAChatRecyclerView;
import com.ss.android.ugc.aweme.widget.span.pager.PagerSnapAlignHelper;
import com.ss.android.ugc.aweme.xsearch.searchlist.SearchListBounceManager;
import com.ss.android.ugc.aweme.xsearch.searchstacklist.SearchStackLayoutManager;
import com.ss.android.ugc.aweme.xsearch.searchstacklist.SearchStackStyleManager;
import com.ss.ugc.android.editor.track.maintrack.TrimTrackScrollerHelper;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS880S0100000_49;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes46.dex */
public class ASListenerS35S0100000_49 extends RecyclerView.OnScrollListener {
    public final int $t;
    public Object l0;

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
        switch (this.$t) {
            case 2:
                onScrollStateChanged$0(this, recyclerView, i);
                break;
            case 3:
                onScrollStateChanged$1(this, recyclerView, i);
                break;
            case 4:
                onScrollStateChanged$2(this, recyclerView, i);
                break;
            case 5:
                onScrollStateChanged$3(this, recyclerView, i);
                break;
            case 6:
                onScrollStateChanged$4(this, recyclerView, i);
                break;
            case 7:
                onScrollStateChanged$5(this, recyclerView, i);
                break;
            case 8:
                onScrollStateChanged$6(this, recyclerView, i);
                break;
            case 9:
                onScrollStateChanged$7(this, recyclerView, i);
                break;
            case 10:
                onScrollStateChanged$8(this, recyclerView, i);
                break;
            case 11:
                onScrollStateChanged$9(this, recyclerView, i);
                break;
            case 12:
                onScrollStateChanged$10(this, recyclerView, i);
                break;
            case 13:
                onScrollStateChanged$11(this, recyclerView, i);
                break;
            case 14:
                onScrollStateChanged$12(this, recyclerView, i);
                break;
            case 15:
                onScrollStateChanged$13(this, recyclerView, i);
                break;
            default:
                super.onScrollStateChanged(recyclerView, i);
                break;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
        switch (this.$t) {
            case 0:
                onScrolled$0(this, recyclerView, i, i2);
                break;
            case 1:
                onScrolled$1(this, recyclerView, i, i2);
                break;
            case 2:
                onScrolled$2(this, recyclerView, i, i2);
                break;
            case 3:
                onScrolled$3(this, recyclerView, i, i2);
                break;
            case 4:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            default:
                super.onScrolled(recyclerView, i, i2);
                break;
            case 5:
                onScrolled$4(this, recyclerView, i, i2);
                break;
            case 6:
                onScrolled$5(this, recyclerView, i, i2);
                break;
            case 13:
                onScrolled$6(this, recyclerView, i, i2);
                break;
            case 14:
                onScrolled$7(this, recyclerView, i, i2);
                break;
            case 15:
                onScrolled$8(this, recyclerView, i, i2);
                break;
        }
    }

    public ASListenerS35S0100000_49(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onScrollStateChanged$10(ASListenerS35S0100000_49 aSListenerS35S0100000_49, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        ((SearchStackStyleManager) aSListenerS35S0100000_49.l0).b.recognizeGesturere();
    }

    public static final void onScrollStateChanged$6(ASListenerS35S0100000_49 aSListenerS35S0100000_49, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        RAChatRecyclerView rAChatRecyclerView = (RAChatRecyclerView) aSListenerS35S0100000_49.l0;
        int i2 = rAChatRecyclerView.b;
        rAChatRecyclerView.b = i;
        if (i2 == 1) {
            rAChatRecyclerView.getScrollToEndController().LIZIZ = null;
        }
    }

    public static final void onScrollStateChanged$0(ASListenerS35S0100000_49 aSListenerS35S0100000_49, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i != 0) {
            if (i == 1) {
                ((FormatLiveMessageUI) aSListenerS35S0100000_49.l0).mIsSmoothScroll = false;
            }
        } else {
            FormatLiveMessageUI formatLiveMessageUI = (FormatLiveMessageUI) aSListenerS35S0100000_49.l0;
            if (!formatLiveMessageUI.mIsSmoothScroll) {
                return;
            }
            formatLiveMessageUI.updateScrollState(FormatLiveMessageUI.ListScrollState.NORMAL);
        }
    }

    public static final void onScrollStateChanged$1(ASListenerS35S0100000_49 aSListenerS35S0100000_49, RecyclerView recyclerView, int i) {
        super.onScrollStateChanged(recyclerView, i);
        if (i == 0) {
            C1ENQ.LLLLZ(((C1ENR) aSListenerS35S0100000_49.l0).LIZ.x);
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            if (layoutManager instanceof StaggeredGridLayoutManager) {
                StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager;
                int i2 = staggeredGridLayoutManager.findFirstVisibleItemPositions(null)[0];
                if (i2 >= 0 && i2 < 3) {
                    staggeredGridLayoutManager.invalidateSpanAssignments();
                    return;
                }
                return;
            }
            return;
        }
        QmiHandler.removeCallbacksAndMessages2(((C1ENR) aSListenerS35S0100000_49.l0).LIZ.f4794t, null);
    }

    public static final void onScrollStateChanged$11(ASListenerS35S0100000_49 aSListenerS35S0100000_49, RecyclerView recyclerView, int i) {
        TrimTrackScrollerHelper trimTrackScrollerHelper;
        Function1<? super Integer, Unit> function1;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        TrimTrackScrollerHelper trimTrackScrollerHelper2 = (TrimTrackScrollerHelper) aSListenerS35S0100000_49.l0;
        int i2 = trimTrackScrollerHelper2.l;
        int i3 = trimTrackScrollerHelper2.j;
        if ((i2 == i3 || !recyclerView.canScrollHorizontally(i3)) && (function1 = (trimTrackScrollerHelper = (TrimTrackScrollerHelper) aSListenerS35S0100000_49.l0).h) != null) {
            function1.invoke(Integer.valueOf(trimTrackScrollerHelper.k));
        }
    }

    public static final void onScrollStateChanged$13(ASListenerS35S0100000_49 aSListenerS35S0100000_49, RecyclerView recyclerView, int i) {
        super.onScrollStateChanged(recyclerView, i);
        if (i != 0) {
            ((C1EM5) aSListenerS35S0100000_49.l0).l.getClass();
        } else {
            ((C1EM5) aSListenerS35S0100000_49.l0).l.getClass();
        }
        C1EM5 c1em5 = (C1EM5) aSListenerS35S0100000_49.l0;
        if (c1em5.w && i == 0) {
            c1em5.f4782t.setVisibility(0);
        }
        C2284051ELo.LIZ.LIZJ(i);
        C1132004Od c1132004Od = C1132004Od.LIZ;
        TimeCostUtil.Tag.LiveFeedScroll.name();
        ((C1EM5) aSListenerS35S0100000_49.l0).getContext();
        c1132004Od.getClass();
    }

    public static final void onScrollStateChanged$2(ASListenerS35S0100000_49 aSListenerS35S0100000_49, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (i != 0) {
            TimonTransmit.android_view_View_removeCallbacks(recyclerView, ((DrawerFeedPreviewHelper) aSListenerS35S0100000_49.l0).LIZLLL);
            QmiHandler.removeCallbacks2(GlobalHandler.LIZIZ(), ((DrawerFeedPreviewHelper) aSListenerS35S0100000_49.l0).LJ);
        } else {
            TimonTransmit.android_view_View_postDelayed(recyclerView, ((DrawerFeedPreviewHelper) aSListenerS35S0100000_49.l0).LIZLLL, 300L);
        }
    }

    public static final void onScrollStateChanged$5(ASListenerS35S0100000_49 aSListenerS35S0100000_49, RecyclerView recyclerView, int i) {
        VideoDoubleFeedParam videoDoubleFeedParam;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (i == 1) {
            ECVideoDoubleFeedDetailFragment eCVideoDoubleFeedDetailFragment = (ECVideoDoubleFeedDetailFragment) aSListenerS35S0100000_49.l0;
            if (eCVideoDoubleFeedDetailFragment.u) {
                eCVideoDoubleFeedDetailFragment.u = false;
                Context context = eCVideoDoubleFeedDetailFragment.getContext();
                DoubleFeedViewModel doubleFeedViewModelUV = ((ECVideoDoubleFeedDetailFragment) aSListenerS35S0100000_49.l0).uV();
                C1EEF c1eef = new C1EEF();
                if (doubleFeedViewModelUV != null) {
                    videoDoubleFeedParam = doubleFeedViewModelUV.d;
                } else {
                    videoDoubleFeedParam = null;
                }
                c1eef.LJ = C1EEM.LIZ(videoDoubleFeedParam);
                C1065330dii.LIZ(c1eef, context);
            }
        }
    }

    public static final void onScrollStateChanged$9(ASListenerS35S0100000_49 aSListenerS35S0100000_49, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (i != 0) {
            if (i == 1) {
                SearchStackLayoutManager searchStackLayoutManager = (SearchStackLayoutManager) aSListenerS35S0100000_49.l0;
                searchStackLayoutManager.l = false;
                Animator animator = searchStackLayoutManager.o;
                if (animator != null && animator.isRunning()) {
                    animator.cancel();
                    return;
                }
                return;
            }
            return;
        }
        SearchStackLayoutManager searchStackLayoutManager2 = (SearchStackLayoutManager) aSListenerS35S0100000_49.l0;
        if (!searchStackLayoutManager2.l) {
            searchStackLayoutManager2.l = true;
            searchStackLayoutManager2.LJIILLIIL();
        } else {
            searchStackLayoutManager2.l = false;
        }
    }

    public static final void onScrollStateChanged$12(ASListenerS35S0100000_49 aSListenerS35S0100000_49, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i == 1) {
            ((ArrayList) ((C1EMX) aSListenerS35S0100000_49.l0).q).clear();
        } else if (i == 0) {
            C1EMX c1emx = (C1EMX) aSListenerS35S0100000_49.l0;
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager");
            c1emx.s = ((LinearLayoutManager) layoutManager).findFirstCompletelyVisibleItemPosition();
            C1EMX c1emx2 = (C1EMX) aSListenerS35S0100000_49.l0;
            RecyclerView.LayoutManager layoutManager2 = recyclerView.getLayoutManager();
            Intrinsics.checkNotNull(layoutManager2, "null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager");
            View viewFindViewByPosition = layoutManager2.findViewByPosition(((C1EMX) aSListenerS35S0100000_49.l0).s);
            if (viewFindViewByPosition != null) {
                viewFindViewByPosition.getTop();
            }
            c1emx2.getClass();
        }
        ((C1EMX) aSListenerS35S0100000_49.l0).getClass();
        C2284051ELo.LIZ.LIZJ(i);
        if (((C1EMX) aSListenerS35S0100000_49.l0).getContext() != null) {
            C1132004Od.LIZ.getClass();
        }
    }

    public static final void onScrollStateChanged$4(ASListenerS35S0100000_49 aSListenerS35S0100000_49, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        InterfaceC985200bdT interfaceC985200bdT = ((C1EU4) aSListenerS35S0100000_49.l0).d;
        if (interfaceC985200bdT != null) {
            interfaceC985200bdT.LIZLLL(i);
        }
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    C1EU4 c1eu4 = (C1EU4) aSListenerS35S0100000_49.l0;
                    c1eu4.i = 0;
                    c1eu4.j = 0;
                    ViewCompat.postOnAnimation(c1eu4.b.getRecyclerView(), (C1EU4) aSListenerS35S0100000_49.l0);
                    return;
                }
                return;
            }
            ((C1EU4) aSListenerS35S0100000_49.l0).a.stopScroll();
            return;
        }
        InterfaceC985200bdT interfaceC985200bdT2 = ((C1EU4) aSListenerS35S0100000_49.l0).d;
        if (interfaceC985200bdT2 == null) {
            return;
        }
        interfaceC985200bdT2.LIZJ();
    }

    public static final void onScrollStateChanged$3(ASListenerS35S0100000_49 aSListenerS35S0100000_49, RecyclerView recyclerView, int i) {
        int top;
        View viewFindViewByPosition;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i == 1) {
            ((ArrayList) ((LiveDrawerFeedCategoryFragment) aSListenerS35S0100000_49.l0).H).clear();
        } else if (i != 0) {
        }
        boolean zCanScrollVertically = true ^ recyclerView.canScrollVertically(-1);
        if (((LiveDrawerFeedCategoryFragment) aSListenerS35S0100000_49.l0).GV() != zCanScrollVertically) {
            LiveDrawerFeedCategoryFragment liveDrawerFeedCategoryFragment = (LiveDrawerFeedCategoryFragment) aSListenerS35S0100000_49.l0;
            liveDrawerFeedCategoryFragment.A = zCanScrollVertically;
            InterfaceC2284041ELn interfaceC2284041ELn = liveDrawerFeedCategoryFragment.x;
            if (interfaceC2284041ELn != null) {
                interfaceC2284041ELn.LJJIIJZLJL(liveDrawerFeedCategoryFragment.GV());
            }
        }
        if (i == 0) {
            ((LiveDrawerFeedCategoryFragment) aSListenerS35S0100000_49.l0).B = C2284061ELp.LIZ(recyclerView.getLayoutManager());
            LiveDrawerFeedCategoryFragment liveDrawerFeedCategoryFragment2 = (LiveDrawerFeedCategoryFragment) aSListenerS35S0100000_49.l0;
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            if (layoutManager != null && (viewFindViewByPosition = layoutManager.findViewByPosition(((LiveDrawerFeedCategoryFragment) aSListenerS35S0100000_49.l0).B)) != null) {
                top = viewFindViewByPosition.getTop();
            } else {
                top = 0;
            }
            liveDrawerFeedCategoryFragment2.C = top;
        }
        InterfaceC2284041ELn interfaceC2284041ELn2 = ((LiveDrawerFeedCategoryFragment) aSListenerS35S0100000_49.l0).x;
        if (interfaceC2284041ELn2 != null) {
            interfaceC2284041ELn2.onScrollStateChanged(recyclerView, i);
        }
        C2284051ELo.LIZ.LIZJ(i);
        if (((LiveDrawerFeedCategoryFragment) aSListenerS35S0100000_49.l0).getContext() != null) {
            C1132004Od.LIZ.getClass();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v23, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r8v0, types: [X.1Eeo, androidx.recyclerview.widget.RecyclerView$SmoothScroller] */
    public static final void onScrollStateChanged$7(ASListenerS35S0100000_49 aSListenerS35S0100000_49, RecyclerView recyclerView, int i) {
        UIComponent uIComponent;
        final int i2;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        ((C2290801Eep) aSListenerS35S0100000_49.l0).LIZIZ.recognizeGesturere();
        C2290801Eep c2290801Eep = (C2290801Eep) aSListenerS35S0100000_49.l0;
        c2290801Eep.LIZLLL = i;
        if (c2290801Eep.LIZ.LJIIJ && c2290801Eep.LJFF == null && i == 0 && c2290801Eep.LIZIZ(recyclerView)) {
            final C2290801Eep c2290801Eep2 = (C2290801Eep) aSListenerS35S0100000_49.l0;
            final ListViewHolder listViewHolderLIZ = c2290801Eep2.LIZ(recyclerView);
            C2290791Eeo c2290791Eeo = c2290801Eep2.LJFF;
            if ((c2290791Eeo != null && c2290791Eeo.isRunning()) || listViewHolderLIZ == null || (uIComponent = listViewHolderLIZ.getUIComponent()) == null || (i2 = c2290801Eep2.LIZ.LJJI) == 0) {
                return;
            }
            final int width = uIComponent.getWidth();
            float f = width;
            float f2 = i2;
            if (((long) ((f / f2) * 200)) <= 0) {
                return;
            }
            RecyclerView.LayoutManager layoutManager = ((RecyclerView) c2290801Eep2.LIZIZ.getView()).getLayoutManager();
            if (!(layoutManager instanceof LinearLayoutManager) || layoutManager == 0) {
                return;
            }
            PagerSnapAlignHelper pagerSnapAlignHelper = (PagerSnapAlignHelper) c2290801Eep2.LIZ.LJJIII.getValue();
            c2290801Eep2.LJ = pagerSnapAlignHelper.LIZ;
            pagerSnapAlignHelper.LIZLLL(3);
            if (f > f2 * 0.88f) {
                C1181120gjT.LIZLLL("SearchListBounceManager", "onScrollToEnd()");
                C617840O5b c617840O5b = c2290801Eep2.LIZ.LJIILLIIL;
                if (c617840O5b != null) {
                    c617840O5b.onEvent("scrolltobounce", MapsKt__MapsKt.emptyMap(), new ALambdaS880S0100000_49(c2290801Eep2, 242));
                }
            }
            final Context context = c2290801Eep2.LIZIZ.getView().getContext();
            ?? r8 = new LinearSmoothScroller(context) { // from class: X.1Eeo
                /* JADX WARN: Multi-variable type inference failed */
                @Override // androidx.recyclerview.widget.LinearSmoothScroller, androidx.recyclerview.widget.RecyclerView.SmoothScroller
                public final void onStop() {
                    C2290801Eep c2290801Eep3 = c2290801Eep2;
                    ListViewHolder listViewHolder = listViewHolderLIZ;
                    if (listViewHolder == null) {
                        c2290801Eep3.getClass();
                        return;
                    }
                    int adapterPosition = 0;
                    c2290801Eep3.LIZ.LJJIFFI = false;
                    UIComponent uIComponent2 = listViewHolder.getUIComponent();
                    if (uIComponent2 != null) {
                        uIComponent2.setWidth(0);
                    }
                    listViewHolder.itemView.requestLayout();
                    PagerSnapAlignHelper pagerSnapAlignHelper2 = (PagerSnapAlignHelper) c2290801Eep3.LIZ.LJJIII.getValue();
                    pagerSnapAlignHelper2.attachToRecyclerView((RecyclerView) c2290801Eep3.LIZIZ.getView());
                    pagerSnapAlignHelper2.LIZLLL(c2290801Eep3.LJ);
                    if (listViewHolder.getAdapterPosition() > 0) {
                        adapterPosition = listViewHolder.getAdapterPosition() - 1;
                    }
                    ((RecyclerView) c2290801Eep3.LIZIZ.getView()).scrollToPosition(adapterPosition);
                    c2290801Eep3.LJFF = null;
                }

                @Override // androidx.recyclerview.widget.LinearSmoothScroller
                public final float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
                    Intrinsics.checkNotNullParameter(displayMetrics, "displayMetrics");
                    return 200.0f / i2;
                }

                @Override // androidx.recyclerview.widget.LinearSmoothScroller, androidx.recyclerview.widget.RecyclerView.SmoothScroller
                public final void onTargetFound(View targetView, RecyclerView.State state, RecyclerView.SmoothScroller.Action action) {
                    Intrinsics.checkNotNullParameter(targetView, "targetView");
                    Intrinsics.checkNotNullParameter(state, "state");
                    Intrinsics.checkNotNullParameter(action, "action");
                    int iCalculateTimeForScrolling = calculateTimeForScrolling(width);
                    if (iCalculateTimeForScrolling > 0) {
                        action.update(-width, 0, iCalculateTimeForScrolling, this.mLinearInterpolator);
                    }
                }
            };
            c2290801Eep2.LJFF = r8;
            r8.setTargetPosition(listViewHolderLIZ.getAdapterPosition() - 1);
            layoutManager.startSmoothScroll(r8);
            c2290801Eep2.LIZJ(false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v23, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r8v0, types: [X.1Eeq, androidx.recyclerview.widget.RecyclerView$SmoothScroller] */
    public static final void onScrollStateChanged$8(ASListenerS35S0100000_49 aSListenerS35S0100000_49, RecyclerView recyclerView, int i) {
        UIComponent uIComponent;
        final int i2;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        ((SearchListBounceManager) aSListenerS35S0100000_49.l0).b.recognizeGesturere();
        SearchListBounceManager searchListBounceManager = (SearchListBounceManager) aSListenerS35S0100000_49.l0;
        searchListBounceManager.f = i;
        if (searchListBounceManager.a.LJIIJJI && searchListBounceManager.h == null && i == 0 && searchListBounceManager.LIZIZ(recyclerView)) {
            final SearchListBounceManager searchListBounceManager2 = (SearchListBounceManager) aSListenerS35S0100000_49.l0;
            final ListViewHolder listViewHolderLIZ = searchListBounceManager2.LIZ(recyclerView);
            C2290811Eeq c2290811Eeq = searchListBounceManager2.h;
            if ((c2290811Eeq != null && c2290811Eeq.isRunning()) || listViewHolderLIZ == null || (uIComponent = listViewHolderLIZ.getUIComponent()) == null || (i2 = searchListBounceManager2.a.LJJIIJZLJL) == 0) {
                return;
            }
            final int width = uIComponent.getWidth();
            float f = width;
            float f2 = i2;
            if (((long) ((f / f2) * 200)) <= 0) {
                return;
            }
            RecyclerView.LayoutManager layoutManager = ((RecyclerView) searchListBounceManager2.b.getView()).getLayoutManager();
            if (!(layoutManager instanceof LinearLayoutManager) || layoutManager == 0) {
                return;
            }
            PagerSnapAlignHelper pagerSnapAlignHelper = (PagerSnapAlignHelper) searchListBounceManager2.a.LJJIJ.getValue();
            searchListBounceManager2.g = pagerSnapAlignHelper.LIZ;
            pagerSnapAlignHelper.LIZLLL(3);
            if (f > f2 * 0.88f) {
                C1181120gjT.LIZLLL("SearchListBounceManager", "onScrollToEnd()");
                C617840O5b c617840O5b = searchListBounceManager2.a.LJIJJ;
                if (c617840O5b != null) {
                    c617840O5b.onEvent("scrolltobounce", MapsKt__MapsKt.emptyMap(), new ALambdaS880S0100000_49(searchListBounceManager2, 248));
                }
            }
            final Context context = searchListBounceManager2.b.getView().getContext();
            ?? r8 = new LinearSmoothScroller(context) { // from class: X.1Eeq
                /* JADX WARN: Multi-variable type inference failed */
                @Override // androidx.recyclerview.widget.LinearSmoothScroller, androidx.recyclerview.widget.RecyclerView.SmoothScroller
                public final void onStop() {
                    SearchListBounceManager searchListBounceManager3 = searchListBounceManager2;
                    ListViewHolder listViewHolder = listViewHolderLIZ;
                    if (listViewHolder == null) {
                        searchListBounceManager3.getClass();
                        return;
                    }
                    int adapterPosition = 0;
                    searchListBounceManager3.a.LJJIIZ = false;
                    UIComponent uIComponent2 = listViewHolder.getUIComponent();
                    if (uIComponent2 != null) {
                        uIComponent2.setWidth(0);
                    }
                    listViewHolder.itemView.requestLayout();
                    PagerSnapAlignHelper pagerSnapAlignHelper2 = (PagerSnapAlignHelper) searchListBounceManager3.a.LJJIJ.getValue();
                    pagerSnapAlignHelper2.attachToRecyclerView((RecyclerView) searchListBounceManager3.b.getView());
                    pagerSnapAlignHelper2.LIZLLL(searchListBounceManager3.g);
                    if (listViewHolder.getAdapterPosition() > 0) {
                        adapterPosition = listViewHolder.getAdapterPosition() - 1;
                    }
                    ((RecyclerView) searchListBounceManager3.b.getView()).scrollToPosition(adapterPosition);
                    searchListBounceManager3.h = null;
                }

                @Override // androidx.recyclerview.widget.LinearSmoothScroller
                public final float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
                    Intrinsics.checkNotNullParameter(displayMetrics, "displayMetrics");
                    return 200.0f / i2;
                }

                @Override // androidx.recyclerview.widget.LinearSmoothScroller, androidx.recyclerview.widget.RecyclerView.SmoothScroller
                public final void onTargetFound(View targetView, RecyclerView.State state, RecyclerView.SmoothScroller.Action action) {
                    Intrinsics.checkNotNullParameter(targetView, "targetView");
                    Intrinsics.checkNotNullParameter(state, "state");
                    Intrinsics.checkNotNullParameter(action, "action");
                    int iCalculateTimeForScrolling = calculateTimeForScrolling(width);
                    if (iCalculateTimeForScrolling > 0) {
                        action.update(-width, 0, iCalculateTimeForScrolling, this.mLinearInterpolator);
                    }
                }
            };
            searchListBounceManager2.h = r8;
            r8.setTargetPosition(Math.max(listViewHolderLIZ.getAdapterPosition() - 1, 0));
            layoutManager.startSmoothScroll(r8);
            searchListBounceManager2.LIZJ(false);
        }
    }

    public static final void onScrolled$7(ASListenerS35S0100000_49 aSListenerS35S0100000_49, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        ((C1EMX) aSListenerS35S0100000_49.l0).getClass();
    }

    public static final void onScrolled$3(ASListenerS35S0100000_49 aSListenerS35S0100000_49, RecyclerView recyclerView, int i, int i2) {
        super.onScrolled(recyclerView, i, i2);
        if (i > 0 || i2 > 0) {
            QmiHandler.removeCallbacksAndMessages2(((C1ENR) aSListenerS35S0100000_49.l0).LIZ.f4794t, null);
        }
    }

    public static final void onScrolled$5(ASListenerS35S0100000_49 aSListenerS35S0100000_49, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        InterfaceC985200bdT interfaceC985200bdT = ((C1EU4) aSListenerS35S0100000_49.l0).d;
        if (interfaceC985200bdT != null) {
            interfaceC985200bdT.LIZIZ(i, i2);
        }
    }

    public static final void onScrolled$8(ASListenerS35S0100000_49 aSListenerS35S0100000_49, RecyclerView recyclerView, int i, int i2) {
        super.onScrolled(recyclerView, i, i2);
        if (i2 != 0) {
            C1EM5 c1em5 = (C1EM5) aSListenerS35S0100000_49.l0;
            if (c1em5.w) {
                c1em5.f4782t.setVisibility(8);
            }
        }
    }

    public static final void onScrolled$4(ASListenerS35S0100000_49 aSListenerS35S0100000_49, RecyclerView recyclerView, int i, int i2) {
        InterfaceC2284041ELn interfaceC2284041ELn;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        boolean z = !recyclerView.canScrollVertically(-1);
        if (((LiveDrawerFeedCategoryFragment) aSListenerS35S0100000_49.l0).GV() != z) {
            LiveDrawerFeedCategoryFragment liveDrawerFeedCategoryFragment = (LiveDrawerFeedCategoryFragment) aSListenerS35S0100000_49.l0;
            liveDrawerFeedCategoryFragment.A = z;
            InterfaceC2284041ELn interfaceC2284041ELn2 = liveDrawerFeedCategoryFragment.x;
            if (interfaceC2284041ELn2 != null) {
                interfaceC2284041ELn2.LJJIIJZLJL(liveDrawerFeedCategoryFragment.GV());
            }
        }
        if (i2 != 0 && (interfaceC2284041ELn = ((LiveDrawerFeedCategoryFragment) aSListenerS35S0100000_49.l0).x) != null) {
            interfaceC2284041ELn.NS();
        }
    }

    public static final void onScrolled$6(ASListenerS35S0100000_49 aSListenerS35S0100000_49, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        TrimTrackScrollerHelper trimTrackScrollerHelper = (TrimTrackScrollerHelper) aSListenerS35S0100000_49.l0;
        int i3 = trimTrackScrollerHelper.l + i;
        trimTrackScrollerHelper.l = i3;
        int iAbs = Math.abs(i3);
        TrimTrackScrollerHelper trimTrackScrollerHelper2 = (TrimTrackScrollerHelper) aSListenerS35S0100000_49.l0;
        if (iAbs > trimTrackScrollerHelper2.g && !trimTrackScrollerHelper2.f14161m) {
            trimTrackScrollerHelper2.a.LJII();
            ((TrimTrackScrollerHelper) aSListenerS35S0100000_49.l0).f14161m = true;
        }
    }

    public static final void onScrolled$0(ASListenerS35S0100000_49 aSListenerS35S0100000_49, RecyclerView recyclerView, int i, int i2) {
        boolean z;
        boolean z2;
        C2291391Efm c2291391Efm = (C2291391Efm) aSListenerS35S0100000_49.l0;
        int iComputeHorizontalScrollOffset = recyclerView.computeHorizontalScrollOffset();
        int iComputeVerticalScrollOffset = recyclerView.computeVerticalScrollOffset();
        int iComputeVerticalScrollRange = c2291391Efm.s.computeVerticalScrollRange();
        int i3 = c2291391Efm.r;
        if (iComputeVerticalScrollRange - i3 > 0 && i3 >= c2291391Efm.a) {
            z = true;
        } else {
            z = false;
        }
        c2291391Efm.f4836t = z;
        int iComputeHorizontalScrollRange = c2291391Efm.s.computeHorizontalScrollRange();
        int i4 = c2291391Efm.q;
        if (iComputeHorizontalScrollRange - i4 > 0 && i4 >= c2291391Efm.a) {
            z2 = true;
        } else {
            z2 = false;
        }
        c2291391Efm.u = z2;
        boolean z3 = c2291391Efm.f4836t;
        if (!z3 && !z2) {
            if (c2291391Efm.v != 0) {
                c2291391Efm.LJFF(0);
                return;
            }
            return;
        }
        if (z3) {
            float f = i3;
            c2291391Efm.l = (int) ((f * (iComputeVerticalScrollOffset + (f / 2.0f))) / iComputeVerticalScrollRange);
            c2291391Efm.k = Math.min(i3, (i3 * i3) / iComputeVerticalScrollRange);
        }
        if (c2291391Efm.u) {
            float f2 = i4;
            c2291391Efm.o = (int) ((f2 * (iComputeHorizontalScrollOffset + (f2 / 2.0f))) / iComputeHorizontalScrollRange);
            c2291391Efm.n = Math.min(i4, (i4 * i4) / iComputeHorizontalScrollRange);
        }
        int i5 = c2291391Efm.v;
        if (i5 != 0 && i5 != 1) {
            return;
        }
        c2291391Efm.LJFF(1);
    }

    public static final void onScrolled$1(ASListenerS35S0100000_49 aSListenerS35S0100000_49, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        int iPx2dip = UIUtils.px2dip(((ECLynxFoldSlot) aSListenerS35S0100000_49.l0).getLynxContext().getContext(), recyclerView.computeVerticalScrollOffset());
        float fAbs = Math.abs(iPx2dip - ((ECLynxFoldSlot) aSListenerS35S0100000_49.l0).lastOffset);
        ECLynxFoldSlot eCLynxFoldSlot = (ECLynxFoldSlot) aSListenerS35S0100000_49.l0;
        if (fAbs < eCLynxFoldSlot.granularity) {
            return;
        }
        eCLynxFoldSlot.lastOffset = iPx2dip;
        EventEmitter eventEmitter = eCLynxFoldSlot.getLynxContext().getEventEmitter();
        LynxCustomEvent lynxCustomEvent = new LynxCustomEvent(((ECLynxFoldSlot) aSListenerS35S0100000_49.l0).offsetTargetTag, "nestedListOffset");
        ECLynxFoldSlot eCLynxFoldSlot2 = (ECLynxFoldSlot) aSListenerS35S0100000_49.l0;
        lynxCustomEvent.addDetail("offset", Integer.valueOf(iPx2dip));
        lynxCustomEvent.addDetail("height", Integer.valueOf(eCLynxFoldSlot2.coefficient));
        eventEmitter.sendCustomEvent(lynxCustomEvent);
    }

    public static final void onScrolled$2(ASListenerS35S0100000_49 aSListenerS35S0100000_49, RecyclerView recyclerView, int i, int i2) {
        SmoothLinearLayoutManager smoothLinearLayoutManager;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        FormatLiveMessageUI formatLiveMessageUI = (FormatLiveMessageUI) aSListenerS35S0100000_49.l0;
        int iFindLastVisibleItemPosition = 0;
        if (!formatLiveMessageUI.mFirstScreenHasFull && (smoothLinearLayoutManager = formatLiveMessageUI.linearLayoutManager) != null && smoothLinearLayoutManager.findFirstCompletelyVisibleItemPosition() > 0) {
            ((FormatLiveMessageUI) aSListenerS35S0100000_49.l0).mFirstScreenHasFull = true;
        }
        if (i2 < -10) {
            ((FormatLiveMessageUI) aSListenerS35S0100000_49.l0).isManualScrollUp = true;
        }
        if (recyclerView.canScrollVertically(1)) {
            FormatLiveMessageUI formatLiveMessageUI2 = (FormatLiveMessageUI) aSListenerS35S0100000_49.l0;
            if (formatLiveMessageUI2.mIsSmoothScroll) {
                return;
            }
            if (formatLiveMessageUI2.canExpand) {
                TextView textView = formatLiveMessageUI2.mNewMessageCountView;
                if (textView != null) {
                    textView.setVisibility(8);
                }
                View view = ((FormatLiveMessageUI) aSListenerS35S0100000_49.l0).mNewMessageHintView;
                if (view != null) {
                    view.setVisibility(0);
                }
            }
            SmoothLinearLayoutManager smoothLinearLayoutManager2 = ((FormatLiveMessageUI) aSListenerS35S0100000_49.l0).linearLayoutManager;
            if (smoothLinearLayoutManager2 != null) {
                iFindLastVisibleItemPosition = smoothLinearLayoutManager2.findLastVisibleItemPosition();
            }
            FormatLiveMessageUI formatLiveMessageUI3 = (FormatLiveMessageUI) aSListenerS35S0100000_49.l0;
            int i3 = formatLiveMessageUI3.mLastViewedPosition;
            if (iFindLastVisibleItemPosition > i3) {
                formatLiveMessageUI3.updateNewMessageHint(formatLiveMessageUI3.mCurrentHintCount - (iFindLastVisibleItemPosition - i3), "onScrolled");
                ((FormatLiveMessageUI) aSListenerS35S0100000_49.l0).mLastViewedPosition = iFindLastVisibleItemPosition;
                return;
            }
            return;
        }
        ((FormatLiveMessageUI) aSListenerS35S0100000_49.l0).updateScrollState(FormatLiveMessageUI.ListScrollState.NORMAL);
        ((FormatLiveMessageUI) aSListenerS35S0100000_49.l0).updateNewMessageHint(0, "bottom");
    }
}
