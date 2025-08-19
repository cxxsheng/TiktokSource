package Y;

import X.C19625611jf;
import X.C19636011lL;
import X.C19638011lf;
import X.C19654911oO;
import X.C19655211oR;
import X.C19655811oX;
import X.C19655911oY;
import X.C19656011oZ;
import X.C19656111oa;
import X.C19657011oj;
import X.C19657411on;
import X.C19658011ot;
import X.C19658811p1;
import X.C19666211qD;
import X.C19672911rI;
import X.C19677511s2;
import X.C19707811wv;
import X.C19708911x6;
import X.C19723511zS;
import X.InterfaceC673990QPa;
import android.view.View;
import android.view.ViewParent;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.android.gamecp.business.comment.CommentDetailListView;
import com.bytedance.android.gamecp.business.comment.CommentReplyListView;
import com.bytedance.android.gamecp.business.comment.adapter.CommentReplyListAdapter;
import com.bytedance.android.gamecp.business.comment.data.CommentDetail;
import com.bytedance.android.gamecp.business.comment.data.CommentReplyDetail;
import com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget;
import com.bytedance.android.gamecp.business.gamedetail.component.layoutcomponent.collist.ColListWidget;
import com.bytedance.android.gamecp.business.gamedetail.component.nav.NavBarWidget;
import com.bytedance.android.gamecp.business.gamedetail.page.detail.DetailTabWidget;
import com.bytedance.android.gamecp.business.gamedetail.page.lynx.GameLynxTabWidgetV4;
import com.bytedance.android.gamecp.business.gamedetail.view.NestedChildRecyclerView;
import com.bytedance.android.gamecp.business.gamedetail.view.NestedParentRecyclerView;
import com.bytedance.android.gamecp.business.gamedetail.view.comment.GamePromoteCommentDetailAdapterV2;
import com.bytedance.android.gamecp.common.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.adapter.GamePromoteStrategyContentAdapter;
import com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.adapter.GamePromoteStrategyContentAdapterV2;
import com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.page.GameStrategyListDialog;
import com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.page.GameStrategyTabWidgetV4;
import com.bytedance.android.gamecp.host_api.service.IHostMonitorService;
import com.bytedance.ies.sve_core.PureWidget;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* loaded from: classes35.dex */
public class ASListenerS27S0100000_39 extends RecyclerView.OnScrollListener {
    public final int $t;
    public Object l0;

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
        switch (this.$t) {
            case 3:
                onScrollStateChanged$0(this, recyclerView, i);
                break;
            case 5:
                onScrollStateChanged$1(this, recyclerView, i);
                break;
            case 6:
                onScrollStateChanged$2(this, recyclerView, i);
                break;
            case 13:
                onScrollStateChanged$3(this, recyclerView, i);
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
                onScrolled$4(this, recyclerView, i, i2);
                break;
            case 5:
                onScrolled$5(this, recyclerView, i, i2);
                break;
            case 6:
            default:
                super.onScrolled(recyclerView, i, i2);
                break;
            case 7:
                onScrolled$6(this, recyclerView, i, i2);
                break;
            case 8:
                onScrolled$7(this, recyclerView, i, i2);
                break;
            case 9:
                onScrolled$8(this, recyclerView, i, i2);
                break;
            case 10:
                onScrolled$9(this, recyclerView, i, i2);
                break;
            case 11:
                onScrolled$10(this, recyclerView, i, i2);
                break;
            case 12:
                onScrolled$11(this, recyclerView, i, i2);
                break;
            case 13:
                onScrolled$12(this, recyclerView, i, i2);
                break;
            case 14:
                onScrolled$13(this, recyclerView, i, i2);
                break;
        }
    }

    public ASListenerS27S0100000_39(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onScrollStateChanged$0(ASListenerS27S0100000_39 aSListenerS27S0100000_39, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i != 0 && i != 1) {
            return;
        }
        ((NavBarWidget) aSListenerS27S0100000_39.l0).B = false;
    }

    public static final void onScrollStateChanged$1(ASListenerS27S0100000_39 aSListenerS27S0100000_39, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i != 0) {
            C19655911oY.LIZIZ("gamecp_game_detail_tab_detail");
        } else {
            C19655911oY.LIZJ("gamecp_game_detail_tab_detail");
        }
    }

    public static final void onScrollStateChanged$3(ASListenerS27S0100000_39 aSListenerS27S0100000_39, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i != 0) {
            C19655911oY.LIZIZ("gamecp_game_detail_tab_strategy");
        } else {
            C19655911oY.LIZJ("gamecp_game_detail_tab_strategy");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onScrollStateChanged$2(ASListenerS27S0100000_39 aSListenerS27S0100000_39, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        String str = null;
        if (i != 0) {
            IHostMonitorService iHostMonitorService = C19655911oY.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("gamecp_game_detail_lynx_tab_");
            C19654911oO c19654911oO = (C19654911oO) ((GameLynxTabWidgetV4) aSListenerS27S0100000_39.l0).props();
            if (c19654911oO != null) {
                str = c19654911oO.LIZIZ;
            }
            sb.append(str);
            C19655911oY.LIZIZ(StringBuilderCache.release(sb));
            return;
        }
        IHostMonitorService iHostMonitorService2 = C19655911oY.LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("gamecp_game_detail_lynx_tab_");
        C19654911oO c19654911oO2 = (C19654911oO) ((GameLynxTabWidgetV4) aSListenerS27S0100000_39.l0).props();
        if (c19654911oO2 != null) {
            str = c19654911oO2.LIZIZ;
        }
        sb2.append(str);
        C19655911oY.LIZJ(StringBuilderCache.release(sb2));
    }

    public static final void onScrolled$10(ASListenerS27S0100000_39 aSListenerS27S0100000_39, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        C19707811wv c19707811wv = (C19707811wv) aSListenerS27S0100000_39.l0;
        long j = c19707811wv.v + i2;
        c19707811wv.v = j;
        int i3 = C19677511s2.h;
        C19655811oX.LIZ(Long.valueOf(j));
    }

    public static final void onScrolled$12(ASListenerS27S0100000_39 aSListenerS27S0100000_39, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        GameStrategyTabWidgetV4 gameStrategyTabWidgetV4 = (GameStrategyTabWidgetV4) aSListenerS27S0100000_39.l0;
        long j = gameStrategyTabWidgetV4.z + i2;
        gameStrategyTabWidgetV4.z = j;
        int i3 = C19677511s2.h;
        C19655811oX.LIZ(Long.valueOf(j));
    }

    public static final void onScrolled$4(ASListenerS27S0100000_39 aSListenerS27S0100000_39, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        DetailTabWidget detailTabWidget = (DetailTabWidget) aSListenerS27S0100000_39.l0;
        long j = detailTabWidget.o + i2;
        detailTabWidget.o = j;
        int i3 = C19677511s2.h;
        C19655811oX.LIZ(Long.valueOf(j));
    }

    public static final void onScrolled$6(ASListenerS27S0100000_39 aSListenerS27S0100000_39, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        C19655211oR c19655211oR = (C19655211oR) aSListenerS27S0100000_39.l0;
        long j = c19655211oR.l + i2;
        c19655211oR.l = j;
        int i3 = C19677511s2.h;
        C19655811oX.LIZ(Long.valueOf(j));
    }

    public static final void onScrolled$9(ASListenerS27S0100000_39 aSListenerS27S0100000_39, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        GameStrategyListDialog gameStrategyListDialog = (GameStrategyListDialog) aSListenerS27S0100000_39.l0;
        long j = gameStrategyListDialog.totalScrollY + i2;
        gameStrategyListDialog.totalScrollY = j;
        int i3 = C19677511s2.h;
        C19655811oX.LIZ(Long.valueOf(j));
    }

    public static final void onScrolled$7(ASListenerS27S0100000_39 aSListenerS27S0100000_39, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        NestedParentRecyclerView nestedParentRecyclerView = (NestedParentRecyclerView) aSListenerS27S0100000_39.l0;
        nestedParentRecyclerView.setTotalDy(nestedParentRecyclerView.getTotalDy() + i2);
        if (((NestedParentRecyclerView) aSListenerS27S0100000_39.l0).LJJII()) {
            ((NestedParentRecyclerView) aSListenerS27S0100000_39.l0).LJJ();
        }
        NestedParentRecyclerView nestedParentRecyclerView2 = (NestedParentRecyclerView) aSListenerS27S0100000_39.l0;
        if (nestedParentRecyclerView2.d) {
            nestedParentRecyclerView2.setTotalDy(0);
            ((NestedParentRecyclerView) aSListenerS27S0100000_39.l0).setStartFling(false);
        }
    }

    public static final void onScrolled$0(ASListenerS27S0100000_39 aSListenerS27S0100000_39, RecyclerView recyclerView, int i, int i2) {
        RecyclerView.LayoutManager layoutManager;
        ArrayList<CommentDetail> arrayList;
        GamePromoteCommentDetailAdapterV2 gamePromoteCommentDetailAdapterV2;
        ArrayList<CommentDetail> arrayList2;
        CommentDetail commentDetail;
        RecyclerView recyclerView2;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        RecyclerView recyclerView3 = ((CommentDetailListView) aSListenerS27S0100000_39.l0).a;
        if (recyclerView3 != null) {
            layoutManager = recyclerView3.getLayoutManager();
        } else {
            layoutManager = null;
        }
        Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        int iFindLastVisibleItemPosition = ((LinearLayoutManager) layoutManager).findLastVisibleItemPosition();
        GamePromoteCommentDetailAdapterV2 gamePromoteCommentDetailAdapterV22 = ((CommentDetailListView) aSListenerS27S0100000_39.l0).b;
        if (gamePromoteCommentDetailAdapterV22 != null && (arrayList = gamePromoteCommentDetailAdapterV22.c) != null && iFindLastVisibleItemPosition == arrayList.size() - 1 && (gamePromoteCommentDetailAdapterV2 = ((CommentDetailListView) aSListenerS27S0100000_39.l0).b) != null && (arrayList2 = gamePromoteCommentDetailAdapterV2.c) != null && (commentDetail = arrayList2.get(iFindLastVisibleItemPosition)) != null && commentDetail.c && (recyclerView2 = ((CommentDetailListView) aSListenerS27S0100000_39.l0).a) != null) {
            recyclerView2.smoothScrollToPosition(iFindLastVisibleItemPosition);
        }
        if (!recyclerView.canScrollVertically(1)) {
            CommentDetailListView commentDetailListView = (CommentDetailListView) aSListenerS27S0100000_39.l0;
            if (commentDetailListView.h) {
                commentDetailListView.LIZLLL(commentDetailListView.d);
            }
        }
        CommentDetailListView commentDetailListView2 = (CommentDetailListView) aSListenerS27S0100000_39.l0;
        long j = commentDetailListView2.u + i2;
        commentDetailListView2.u = j;
        int i3 = C19677511s2.h;
        C19655811oX.LIZ(Long.valueOf(j));
    }

    public static final void onScrolled$11(ASListenerS27S0100000_39 aSListenerS27S0100000_39, RecyclerView recyclerView, int i, int i2) {
        RecyclerView.LayoutManager layoutManager;
        C19707811wv c19707811wv;
        GamePromoteStrategyContentAdapter gamePromoteStrategyContentAdapter;
        C19707811wv c19707811wv2;
        GamePromoteStrategyContentAdapter gamePromoteStrategyContentAdapter2;
        RecyclerView recyclerView2;
        boolean z;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        RecyclerView recyclerView3 = ((C19707811wv) aSListenerS27S0100000_39.l0).l;
        if (recyclerView3 != null) {
            if (recyclerView3.canScrollVertically(-1)) {
                z = true;
            } else {
                z = false;
            }
            recyclerView3.setNestedScrollingEnabled(z);
        }
        RecyclerView recyclerView4 = ((C19707811wv) aSListenerS27S0100000_39.l0).l;
        if (recyclerView4 != null) {
            layoutManager = recyclerView4.getLayoutManager();
        } else {
            layoutManager = null;
        }
        Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        int iFindLastVisibleItemPosition = ((LinearLayoutManager) layoutManager).findLastVisibleItemPosition();
        GamePromoteStrategyContentAdapter gamePromoteStrategyContentAdapter3 = ((C19707811wv) aSListenerS27S0100000_39.l0).k;
        if (gamePromoteStrategyContentAdapter3 != null && iFindLastVisibleItemPosition == gamePromoteStrategyContentAdapter3.getItemCount() - 1 && (gamePromoteStrategyContentAdapter2 = (c19707811wv2 = (C19707811wv) aSListenerS27S0100000_39.l0).k) != null && gamePromoteStrategyContentAdapter2.p && (recyclerView2 = c19707811wv2.l) != null) {
            recyclerView2.smoothScrollToPosition(iFindLastVisibleItemPosition);
        }
        if (!recyclerView.canScrollVertically(1) && (gamePromoteStrategyContentAdapter = (c19707811wv = (C19707811wv) aSListenerS27S0100000_39.l0).k) != null && gamePromoteStrategyContentAdapter.p) {
            c19707811wv.sendIntent(new C19708911x6(0));
        }
    }

    public static final void onScrolled$13(ASListenerS27S0100000_39 aSListenerS27S0100000_39, RecyclerView recyclerView, int i, int i2) {
        RecyclerView.LayoutManager layoutManager;
        GameStrategyTabWidgetV4 gameStrategyTabWidgetV4;
        GamePromoteStrategyContentAdapterV2 gamePromoteStrategyContentAdapterV2;
        GameStrategyTabWidgetV4 gameStrategyTabWidgetV42;
        GamePromoteStrategyContentAdapterV2 gamePromoteStrategyContentAdapterV22;
        RecyclerView recyclerView2;
        boolean z;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        RecyclerView recyclerView3 = ((GameStrategyTabWidgetV4) aSListenerS27S0100000_39.l0).l;
        if (recyclerView3 != null) {
            if (recyclerView3.canScrollVertically(-1)) {
                z = true;
            } else {
                z = false;
            }
            recyclerView3.setNestedScrollingEnabled(z);
        }
        RecyclerView recyclerView4 = ((GameStrategyTabWidgetV4) aSListenerS27S0100000_39.l0).l;
        if (recyclerView4 != null) {
            layoutManager = recyclerView4.getLayoutManager();
        } else {
            layoutManager = null;
        }
        Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        int iFindLastVisibleItemPosition = ((LinearLayoutManager) layoutManager).findLastVisibleItemPosition();
        GamePromoteStrategyContentAdapterV2 gamePromoteStrategyContentAdapterV23 = ((GameStrategyTabWidgetV4) aSListenerS27S0100000_39.l0).k;
        if (gamePromoteStrategyContentAdapterV23 != null && iFindLastVisibleItemPosition == gamePromoteStrategyContentAdapterV23.getItemCount() - 1 && (gamePromoteStrategyContentAdapterV22 = (gameStrategyTabWidgetV42 = (GameStrategyTabWidgetV4) aSListenerS27S0100000_39.l0).k) != null && gamePromoteStrategyContentAdapterV22.r && (recyclerView2 = gameStrategyTabWidgetV42.l) != null) {
            recyclerView2.smoothScrollToPosition(iFindLastVisibleItemPosition);
        }
        if (!recyclerView.canScrollVertically(1) && (gamePromoteStrategyContentAdapterV2 = (gameStrategyTabWidgetV4 = (GameStrategyTabWidgetV4) aSListenerS27S0100000_39.l0).k) != null && gamePromoteStrategyContentAdapterV2.r) {
            gameStrategyTabWidgetV4.sendIntent(new C19708911x6(0));
        }
    }

    public static final void onScrolled$8(ASListenerS27S0100000_39 aSListenerS27S0100000_39, RecyclerView recyclerView, int i, int i2) {
        int i3;
        NestedParentRecyclerView nestedParentRecyclerView;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        NestedChildRecyclerView nestedChildRecyclerView = (NestedChildRecyclerView) aSListenerS27S0100000_39.l0;
        if (nestedChildRecyclerView.f) {
            nestedChildRecyclerView.f = !nestedChildRecyclerView.canScrollVertically(-1);
            return;
        }
        if (nestedChildRecyclerView.LJIJJLI()) {
            NestedChildRecyclerView nestedChildRecyclerView2 = (NestedChildRecyclerView) aSListenerS27S0100000_39.l0;
            if (nestedChildRecyclerView2.c == null) {
                ViewParent parent = nestedChildRecyclerView2.getParent();
                while (true) {
                    nestedParentRecyclerView = null;
                    if (!(parent instanceof NestedParentRecyclerView)) {
                        if (parent != null) {
                            parent = parent.getParent();
                            if (parent == null) {
                                break;
                            }
                        } else {
                            parent = null;
                            break;
                        }
                    } else {
                        break;
                    }
                }
                if (parent instanceof NestedParentRecyclerView) {
                    nestedParentRecyclerView = (NestedParentRecyclerView) parent;
                }
                nestedChildRecyclerView2.c = nestedParentRecyclerView;
            }
            NestedParentRecyclerView nestedParentRecyclerView2 = nestedChildRecyclerView2.c;
            if (nestedParentRecyclerView2 != null && nestedChildRecyclerView2.LJIJJLI() && (i3 = nestedChildRecyclerView2.b) != 0) {
                nestedChildRecyclerView2.a.getClass();
                if (C19723511zS.LIZ(i3) > Math.abs(nestedParentRecyclerView2.getTotalDy())) {
                    nestedParentRecyclerView2.fling(0, nestedChildRecyclerView2.b);
                }
                nestedParentRecyclerView2.setTotalDy(0);
                nestedChildRecyclerView2.b = 0;
            }
        }
        NestedChildRecyclerView nestedChildRecyclerView3 = (NestedChildRecyclerView) aSListenerS27S0100000_39.l0;
        if (nestedChildRecyclerView3.d) {
            nestedChildRecyclerView3.d = false;
        }
    }

    public static final void onScrolled$1(ASListenerS27S0100000_39 aSListenerS27S0100000_39, RecyclerView recyclerView, int i, int i2) {
        RecyclerView.LayoutManager layoutManager;
        ArrayList<CommentReplyDetail> arrayList;
        CommentReplyListAdapter commentReplyListAdapter;
        ArrayList<CommentReplyDetail> arrayList2;
        CommentReplyDetail commentReplyDetail;
        CommentReplyListAdapter commentReplyListAdapter2;
        ArrayList<CommentReplyDetail> arrayList3;
        CommentReplyDetail commentReplyDetail2;
        RecyclerView recyclerView2;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        CommentReplyListView commentReplyListView = (CommentReplyListView) aSListenerS27S0100000_39.l0;
        RecyclerView recyclerView3 = commentReplyListView.c;
        if (recyclerView3 != null) {
            layoutManager = recyclerView3.getLayoutManager();
        } else {
            layoutManager = null;
        }
        Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
        int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
        CommentReplyListAdapter commentReplyListAdapter3 = commentReplyListView.d;
        if (commentReplyListAdapter3 != null && (arrayList = commentReplyListAdapter3.c) != null && iFindLastVisibleItemPosition == arrayList.size() - 1 && (commentReplyListAdapter = commentReplyListView.d) != null && (arrayList2 = commentReplyListAdapter.c) != null && (commentReplyDetail = arrayList2.get(iFindLastVisibleItemPosition)) != null && commentReplyDetail.a == 5 && (commentReplyListAdapter2 = commentReplyListView.d) != null && (arrayList3 = commentReplyListAdapter2.c) != null && (commentReplyDetail2 = arrayList3.get(iFindLastVisibleItemPosition)) != null && commentReplyDetail2.d && (recyclerView2 = commentReplyListView.c) != null) {
            recyclerView2.smoothScrollToPosition(iFindLastVisibleItemPosition);
        }
        if (!recyclerView.canScrollVertically(1) && commentReplyListView.p) {
            commentReplyListView.LIZ(-1, commentReplyListView.h, commentReplyListView.g, "", 1L);
        }
        View viewFindViewByPosition = linearLayoutManager.findViewByPosition(1);
        if (viewFindViewByPosition != null) {
            if (viewFindViewByPosition.getTop() < 0) {
                View view = commentReplyListView.e;
                if (view != null) {
                    UtilityKotlinExtentionsKt.LJIIJ(view);
                    return;
                }
                return;
            }
            View view2 = commentReplyListView.e;
            if (view2 == null) {
                return;
            }
            UtilityKotlinExtentionsKt.LJIIIIZZ(view2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onScrolled$2(ASListenerS27S0100000_39 aSListenerS27S0100000_39, RecyclerView recyclerView, int i, int i2) {
        C19656011oZ c19656011oZ;
        C19638011lf c19638011lf;
        RecyclerView.LayoutManager layoutManager;
        C19656111oa c19656111oa;
        C19656011oZ c19656011oZ2;
        RecyclerView.Adapter adapter;
        NestedChildRecyclerView nestedChildRecyclerViewZb;
        C19656011oZ c19656011oZ3;
        C19638011lf c19638011lf2;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        C19656111oa c19656111oa2 = (C19656111oa) ((ColListWidget) aSListenerS27S0100000_39.l0).props();
        boolean z = false;
        if (c19656111oa2 != null && (c19656011oZ = c19656111oa2.LIZJ) != null && (c19638011lf = c19656011oZ.LIZ) != null && c19638011lf.LIZ()) {
            C19656111oa c19656111oa3 = (C19656111oa) ((ColListWidget) aSListenerS27S0100000_39.l0).props();
            if (c19656111oa3 != null && (c19656011oZ3 = c19656111oa3.LIZJ) != null && (c19638011lf2 = c19656011oZ3.LIZ) != null && c19638011lf2.LIZIZ()) {
                return;
            }
            NestedChildRecyclerView nestedChildRecyclerViewZb2 = ((ColListWidget) aSListenerS27S0100000_39.l0).Zb();
            if (nestedChildRecyclerViewZb2 != null) {
                layoutManager = nestedChildRecyclerViewZb2.getLayoutManager();
            } else {
                layoutManager = null;
            }
            Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
            int iFindLastVisibleItemPosition = ((LinearLayoutManager) layoutManager).findLastVisibleItemPosition();
            NestedChildRecyclerView nestedChildRecyclerViewZb3 = ((ColListWidget) aSListenerS27S0100000_39.l0).Zb();
            if (nestedChildRecyclerViewZb3 != null && (adapter = nestedChildRecyclerViewZb3.getAdapter()) != null && iFindLastVisibleItemPosition == adapter.getItemCount() - 1 && (nestedChildRecyclerViewZb = ((ColListWidget) aSListenerS27S0100000_39.l0).Zb()) != null) {
                nestedChildRecyclerViewZb.smoothScrollToPosition(iFindLastVisibleItemPosition);
            }
            if (!recyclerView.canScrollVertically(1) && (c19656111oa = (C19656111oa) ((ColListWidget) aSListenerS27S0100000_39.l0).props()) != null && (c19656011oZ2 = c19656111oa.LIZJ) != null && c19656011oZ2.LIZ != null) {
                ColListWidget colListWidget = (ColListWidget) aSListenerS27S0100000_39.l0;
                List<C19658011ot> listFh = colListWidget.Fh();
                if (i2 != 0) {
                    z = true;
                }
                colListWidget.sendIntent(new C19636011lL(listFh, z));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onScrolled$3(ASListenerS27S0100000_39 aSListenerS27S0100000_39, RecyclerView recyclerView, int i, int i2) {
        int itemCount;
        DetailPageViewItemProps detailPageViewItemProps;
        String strLIZ;
        C19657411on c19657411on;
        List<C19658011ot> list;
        Object next;
        String strLIZIZ;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        if (!((NavBarWidget) aSListenerS27S0100000_39.l0).B && i2 != 0) {
            int iComputeVerticalScrollRange = recyclerView.computeVerticalScrollRange();
            int iComputeVerticalScrollExtent = (int) (recyclerView.computeVerticalScrollExtent() * (recyclerView.computeVerticalScrollOffset() / (iComputeVerticalScrollRange - r2)));
            RecyclerView.Adapter adapter = recyclerView.getAdapter();
            if (adapter != null) {
                itemCount = adapter.getItemCount();
            } else {
                itemCount = 0;
            }
            IntRange intRange = new IntRange(0, itemCount);
            int first = intRange.getFirst();
            int last = intRange.getLast();
            if (first > last) {
                return;
            }
            while (true) {
                RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(first);
                if (viewHolderFindViewHolderForAdapterPosition != null) {
                    NavBarWidget navBarWidget = (NavBarWidget) aSListenerS27S0100000_39.l0;
                    if (viewHolderFindViewHolderForAdapterPosition instanceof C19672911rI) {
                        C19672911rI c19672911rI = (C19672911rI) viewHolderFindViewHolderForAdapterPosition;
                        if ((c19672911rI.a instanceof BaseGameDetailWidget) && iComputeVerticalScrollExtent >= viewHolderFindViewHolderForAdapterPosition.itemView.getTop() && iComputeVerticalScrollExtent <= viewHolderFindViewHolderForAdapterPosition.itemView.getBottom()) {
                            PureWidget pureWidget = c19672911rI.a;
                            Intrinsics.checkNotNull(pureWidget, "null cannot be cast to non-null type com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget<out com.bytedance.ies.sve_list.ItemProps>");
                            InterfaceC673990QPa interfaceC673990QPaProps = pureWidget.props();
                            String str = null;
                            if ((interfaceC673990QPaProps instanceof DetailPageViewItemProps) && (detailPageViewItemProps = (DetailPageViewItemProps) interfaceC673990QPaProps) != null && (strLIZ = detailPageViewItemProps.LIZ()) != null && (c19657411on = (C19657411on) navBarWidget.props()) != null && (list = c19657411on.LIZIZ) != null) {
                                Iterator<T> it = list.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        next = it.next();
                                        if (Intrinsics.areEqual(((C19658011ot) next).LIZ(), strLIZ)) {
                                            break;
                                        }
                                    } else {
                                        next = null;
                                        break;
                                    }
                                }
                                C19658011ot c19658011ot = (C19658011ot) next;
                                if (c19658011ot != null && (strLIZIZ = c19658011ot.LIZIZ()) != null) {
                                    C19657411on c19657411on2 = (C19657411on) navBarWidget.props();
                                    if (c19657411on2 != null) {
                                        str = c19657411on2.LJ;
                                    }
                                    if (!Intrinsics.areEqual(str, strLIZIZ)) {
                                        navBarWidget.obtainStore().Yk1(C19625611jf.LIZ(), new C19666211qD(strLIZIZ));
                                    }
                                }
                            }
                        }
                    }
                }
                if (first != last) {
                    first++;
                } else {
                    return;
                }
            }
        }
    }

    public static final void onScrolled$5(ASListenerS27S0100000_39 aSListenerS27S0100000_39, RecyclerView recyclerView, int i, int i2) {
        int itemCount;
        DetailPageViewItemProps detailPageViewItemProps;
        String strLIZ;
        List<C19658811p1> list;
        String str;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        if (i2 == 0) {
            return;
        }
        int iComputeVerticalScrollRange = recyclerView.computeVerticalScrollRange();
        int iComputeVerticalScrollExtent = (int) (recyclerView.computeVerticalScrollExtent() * (recyclerView.computeVerticalScrollOffset() / (iComputeVerticalScrollRange - r2)));
        RecyclerView.Adapter adapter = recyclerView.getAdapter();
        if (adapter != null) {
            itemCount = adapter.getItemCount();
        } else {
            itemCount = 0;
        }
        IntRange intRange = new IntRange(0, itemCount);
        int first = intRange.getFirst();
        int last = intRange.getLast();
        if (first > last) {
            return;
        }
        while (true) {
            RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(first);
            if (viewHolderFindViewHolderForAdapterPosition != null) {
                C19657011oj c19657011oj = (C19657011oj) aSListenerS27S0100000_39.l0;
                if (viewHolderFindViewHolderForAdapterPosition instanceof C19672911rI) {
                    C19672911rI c19672911rI = (C19672911rI) viewHolderFindViewHolderForAdapterPosition;
                    if ((c19672911rI.a instanceof BaseGameDetailWidget) && iComputeVerticalScrollExtent >= viewHolderFindViewHolderForAdapterPosition.itemView.getTop() && iComputeVerticalScrollExtent <= viewHolderFindViewHolderForAdapterPosition.itemView.getBottom()) {
                        PureWidget pureWidget = c19672911rI.a;
                        Intrinsics.checkNotNull(pureWidget, "null cannot be cast to non-null type com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget<out com.bytedance.ies.sve_list.ItemProps>");
                        InterfaceC673990QPa interfaceC673990QPaProps = pureWidget.props();
                        Object obj = null;
                        if ((interfaceC673990QPaProps instanceof DetailPageViewItemProps) && (detailPageViewItemProps = (DetailPageViewItemProps) interfaceC673990QPaProps) != null && (strLIZ = detailPageViewItemProps.LIZ()) != null && (list = c19657011oj.l) != null) {
                            Iterator<T> it = list.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    break;
                                }
                                Object next = it.next();
                                String str2 = ((C19658811p1) next).LIZ;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("tab_");
                                sb.append(strLIZ);
                                if (Intrinsics.areEqual(str2, StringBuilderCache.release(sb))) {
                                    obj = next;
                                    break;
                                }
                            }
                            C19658811p1 c19658811p1 = (C19658811p1) obj;
                            if (c19658811p1 != null && (str = c19658811p1.LIZIZ) != null && !Intrinsics.areEqual(str, c19657011oj.o)) {
                                c19657011oj.Dh(str);
                            }
                        }
                    }
                }
            }
            if (first != last) {
                first++;
            } else {
                return;
            }
        }
    }
}
