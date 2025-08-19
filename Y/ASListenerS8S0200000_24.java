package Y;

import X.AbstractC1023460cdB;
import X.C0G0D;
import X.C1037870d0Q;
import X.C1037910d0U;
import X.C1043750d9u;
import X.C1045350dCU;
import X.C1045850dDI;
import X.C1046170dDo;
import X.C1046920dF1;
import X.C1047190dFS;
import X.C1047200dFT;
import X.C1047220dFV;
import X.C1047230dFW;
import X.C1047240dFX;
import X.C1047270dFa;
import X.C1050560dKt;
import X.C1051540dMT;
import X.C1053000dOp;
import X.C1056400dUJ;
import X.C1067640dmR;
import X.C1067700dmX;
import X.InterfaceC1047420dFp;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.photodraweeview.ExtensionsKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ad.comment.fragment.AdPhotoViewerDialog;
import com.ss.android.ugc.aweme.cmtmanager.businessviewmodel.CmtManagerFetchDataHelper;
import com.ss.android.ugc.aweme.cmtmanager.qmodel.CmtModel;
import com.ss.android.ugc.aweme.comment.adapter.BaseCommentAdapter;
import com.ss.android.ugc.aweme.comment.adapter.CommentPreBindWrapper;
import com.ss.android.ugc.aweme.comment.presenter.CommentFetchPresenter;
import com.ss.android.ugc.aweme.commerce.sdk.eckolvideo.KolVideoDoubleListActivity;
import com.ss.android.ugc.aweme.views.WrapLinearLayoutManager;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public class ASListenerS8S0200000_24 extends RecyclerView.OnScrollListener {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
        switch (this.$t) {
            case 1:
                onScrollStateChanged$0(this, recyclerView, i);
                break;
            case 2:
            case 3:
            case 6:
            case 8:
            default:
                super.onScrollStateChanged(recyclerView, i);
                break;
            case 4:
                onScrollStateChanged$1(this, recyclerView, i);
                break;
            case 5:
                onScrollStateChanged$2(this, recyclerView, i);
                break;
            case 7:
                onScrollStateChanged$3(this, recyclerView, i);
                break;
            case 9:
                onScrollStateChanged$4(this, recyclerView, i);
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
            case 7:
            default:
                super.onScrolled(recyclerView, i, i2);
                break;
            case 6:
                onScrolled$5(this, recyclerView, i, i2);
                break;
            case 8:
                onScrolled$6(this, recyclerView, i, i2);
                break;
            case 9:
                onScrolled$7(this, recyclerView, i, i2);
                break;
            case 10:
                onScrolled$8(this, recyclerView, i, i2);
                break;
        }
    }

    public ASListenerS8S0200000_24(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }

    public static final void onScrollStateChanged$3(ASListenerS8S0200000_24 aSListenerS8S0200000_24, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        ConstraintLayout constraintLayout = ((C1037870d0Q) aSListenerS8S0200000_24.l0).g;
        boolean z = true;
        if (constraintLayout != null && constraintLayout.getVisibility() == 0) {
            C1043750d9u c1043750d9u = (C1043750d9u) aSListenerS8S0200000_24.l1;
            if (i == 0) {
                z = false;
            }
            c1043750d9u.P = z;
        }
    }

    public static final void onScrollStateChanged$4(ASListenerS8S0200000_24 aSListenerS8S0200000_24, RecyclerView recyclerView, int i) {
        LinearLayoutManager linearLayoutManager;
        int itemCount;
        C1050560dKt c1050560dKt;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
            RecyclerView recyclerView2 = (RecyclerView) aSListenerS8S0200000_24.l0;
            C1051540dMT c1051540dMT = (C1051540dMT) aSListenerS8S0200000_24.l1;
            int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
            RecyclerView.Adapter adapter = recyclerView2.getAdapter();
            if (adapter != null) {
                itemCount = adapter.getItemCount();
            } else {
                itemCount = 0;
            }
            if (i == 0 && itemCount - iFindLastVisibleItemPosition < 3 && (c1050560dKt = c1051540dMT.g) != null && c1050560dKt.e) {
                c1051540dMT.uV(2);
            }
        }
    }

    public static final void onScrollStateChanged$0(ASListenerS8S0200000_24 aSListenerS8S0200000_24, RecyclerView recyclerView, int i) {
        RecyclerView recyclerView2;
        RecyclerView.LayoutManager layoutManager;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i == 0) {
            CommentPreBindWrapper commentPreBindWrapper = ((C1047200dFT) aSListenerS8S0200000_24.l0).p;
            if (commentPreBindWrapper != null) {
                commentPreBindWrapper.LJIILJJIL = false;
                try {
                    commentPreBindWrapper.LIZJ();
                    return;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.com33.lis17.com33.re.CommentListNewUiModule$bindRecyclerView$1", "oscr1sta1cha1", "java/lang/Exception", ProfileManager.VERSION);
                    if ((e instanceof ArrayIndexOutOfBoundsException) && (recyclerView2 = ((C1047200dFT) aSListenerS8S0200000_24.l0).i) != null && (layoutManager = recyclerView2.getLayoutManager()) != null) {
                        layoutManager.setItemPrefetchEnabled(false);
                    }
                    Ensure.ensureNotReachHere(e, "commentPreBindExceptionIdle");
                    C1053000dOp.LJFF("PreBind#idle error: " + e);
                    return;
                }
            }
            return;
        }
        CommentPreBindWrapper commentPreBindWrapper2 = ((C1047200dFT) aSListenerS8S0200000_24.l0).p;
        if (commentPreBindWrapper2 != null) {
            commentPreBindWrapper2.LJIILJJIL = true;
            commentPreBindWrapper2.LJIILIIL = false;
        }
    }

    public static final void onScrollStateChanged$1(ASListenerS8S0200000_24 aSListenerS8S0200000_24, RecyclerView recyclerView, int i) {
        RecyclerView recyclerView2;
        RecyclerView.LayoutManager layoutManager;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i == 0) {
            CommentPreBindWrapper commentPreBindWrapper = ((C1047230dFW) aSListenerS8S0200000_24.l0).l;
            if (commentPreBindWrapper != null) {
                commentPreBindWrapper.LJIILJJIL = false;
                try {
                    commentPreBindWrapper.LIZJ();
                    return;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.ui.com33.CommentRecyclerPanel$bindRecyclerView$1", "oscr1sta1cha1", "java/lang/Exception", ProfileManager.VERSION);
                    if ((e instanceof ArrayIndexOutOfBoundsException) && (recyclerView2 = ((C1047230dFW) aSListenerS8S0200000_24.l0).h) != null && (layoutManager = recyclerView2.getLayoutManager()) != null) {
                        layoutManager.setItemPrefetchEnabled(false);
                    }
                    Ensure.ensureNotReachHere(e, "commentPreBindExceptionIdle");
                    C1053000dOp.LJFF("PreBind#idle error: " + e);
                    return;
                }
            }
            return;
        }
        CommentPreBindWrapper commentPreBindWrapper2 = ((C1047230dFW) aSListenerS8S0200000_24.l0).l;
        if (commentPreBindWrapper2 != null) {
            commentPreBindWrapper2.LJIILJJIL = true;
            commentPreBindWrapper2.LJIILIIL = false;
        }
    }

    public static final void onScrollStateChanged$2(ASListenerS8S0200000_24 aSListenerS8S0200000_24, RecyclerView recyclerView, int i) {
        StaggeredGridLayoutManager staggeredGridLayoutManager;
        int itemCount;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if ((layoutManager instanceof StaggeredGridLayoutManager) && (staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager) != null) {
            RecyclerView recyclerView2 = (RecyclerView) aSListenerS8S0200000_24.l0;
            KolVideoDoubleListActivity kolVideoDoubleListActivity = (KolVideoDoubleListActivity) aSListenerS8S0200000_24.l1;
            int i2 = staggeredGridLayoutManager.findLastCompletelyVisibleItemPositions(new int[2])[0];
            RecyclerView.Adapter adapter = recyclerView2.getAdapter();
            if (adapter != null) {
                itemCount = adapter.getItemCount();
            } else {
                itemCount = 0;
            }
            if (i == 0 && itemCount - i2 < 3) {
                kolVideoDoubleListActivity.W3().Zk1(false);
            }
            if (!kolVideoDoubleListActivity.l && i == 0) {
                Context context = recyclerView2.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                C1067640dmR.LIZ(new C1067700dmX("slide_kol_video_page"), context);
                kolVideoDoubleListActivity.l = true;
            }
        }
    }

    public static final void onScrolled$7(ASListenerS8S0200000_24 aSListenerS8S0200000_24, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
    }

    public static final void onScrolled$0(ASListenerS8S0200000_24 aSListenerS8S0200000_24, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        View viewFindCenterView$default = ExtensionsKt.findCenterView$default((RecyclerView) aSListenerS8S0200000_24.l0, ((AdPhotoViewerDialog) aSListenerS8S0200000_24.l1).orientationHelper, null, 2, null);
        if (viewFindCenterView$default != null) {
            AdPhotoViewerDialog adPhotoViewerDialog = (AdPhotoViewerDialog) aSListenerS8S0200000_24.l1;
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            if (layoutManager != null) {
                adPhotoViewerDialog.currentPos = layoutManager.getPosition(viewFindCenterView$default);
                adPhotoViewerDialog.updatePosUI();
            }
        }
    }

    public static final void onScrolled$2(ASListenerS8S0200000_24 aSListenerS8S0200000_24, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) aSListenerS8S0200000_24.l0;
        if (linearLayoutManager != null && linearLayoutManager.findLastVisibleItemPosition() != 0) {
            recyclerView.removeOnScrollListener(aSListenerS8S0200000_24);
            ViewGroup viewGroup = ((C1037910d0U) aSListenerS8S0200000_24.l1).g;
            if (viewGroup != null && viewGroup.getVisibility() == 0) {
                C1037910d0U c1037910d0U = (C1037910d0U) aSListenerS8S0200000_24.l1;
                c1037910d0U.h = true;
                ViewGroup viewGroup2 = c1037910d0U.g;
                if (viewGroup2 != null) {
                    viewGroup2.setVisibility(8);
                }
            }
        }
    }

    public static final void onScrolled$5(ASListenerS8S0200000_24 aSListenerS8S0200000_24, RecyclerView recyclerView, int i, int i2) {
        C1045850dDI c1045850dDI;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        int iFindLastVisibleItemPosition = ((WrapLinearLayoutManager) aSListenerS8S0200000_24.l0).findLastVisibleItemPosition();
        int itemCount = ((WrapLinearLayoutManager) aSListenerS8S0200000_24.l0).getItemCount();
        if (iFindLastVisibleItemPosition >= 8 && itemCount - iFindLastVisibleItemPosition < 8 && (c1045850dDI = ((C1047270dFa) aSListenerS8S0200000_24.l1).i) != null && !c1045850dDI.g && Intrinsics.areEqual(c1045850dDI.i, Boolean.TRUE)) {
            ((C1047270dFa) aSListenerS8S0200000_24.l1).loadMore();
        }
    }

    public static final void onScrolled$6(ASListenerS8S0200000_24 aSListenerS8S0200000_24, RecyclerView recyclerView, int i, int i2) {
        C1045850dDI c1045850dDI;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        int iFindLastVisibleItemPosition = ((WrapLinearLayoutManager) aSListenerS8S0200000_24.l0).findLastVisibleItemPosition();
        int itemCount = ((WrapLinearLayoutManager) aSListenerS8S0200000_24.l0).getItemCount();
        if (iFindLastVisibleItemPosition >= 8 && itemCount - iFindLastVisibleItemPosition < 8 && (c1045850dDI = ((C1047190dFS) aSListenerS8S0200000_24.l1).l) != null && !c1045850dDI.g && Intrinsics.areEqual(c1045850dDI.i, Boolean.TRUE)) {
            ((C1047190dFS) aSListenerS8S0200000_24.l1).loadMore();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onScrolled$1(ASListenerS8S0200000_24 aSListenerS8S0200000_24, RecyclerView recyclerView, int i, int i2) {
        boolean zLIZLLL;
        Fragment fragment;
        InterfaceC1047420dFp interfaceC1047420dFp;
        BaseCommentAdapter baseCommentAdapter;
        Boolean boolValueOf;
        CommentFetchPresenter commentFetchPresenterKa1;
        AbstractC1023460cdB abstractC1023460cdB;
        Boolean boolValueOf2;
        CommentFetchPresenter commentFetchPresenterKa12;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        int iFindLastVisibleItemPosition = ((WrapLinearLayoutManager) aSListenerS8S0200000_24.l1).findLastVisibleItemPosition();
        int itemCount = ((WrapLinearLayoutManager) aSListenerS8S0200000_24.l1).getItemCount();
        C1047200dFT c1047200dFT = (C1047200dFT) aSListenerS8S0200000_24.l0;
        int i3 = c1047200dFT.q;
        if (iFindLastVisibleItemPosition >= i3 && itemCount - iFindLastVisibleItemPosition < i3) {
            Fragment fragment2 = c1047200dFT.f;
            RecyclerView.Adapter adapter = null;
            if (fragment2 != null) {
                InterfaceC1047420dFp interfaceC1047420dFp2 = (InterfaceC1047420dFp) C1056400dUJ.LIZ(InterfaceC1047420dFp.class, fragment2);
                if (interfaceC1047420dFp2 != null && (commentFetchPresenterKa12 = interfaceC1047420dFp2.ka1()) != null) {
                    boolValueOf2 = Boolean.valueOf(commentFetchPresenterKa12.isLoading());
                } else {
                    boolValueOf2 = null;
                }
                if (C0G0D.LIZLLL(boolValueOf2)) {
                    return;
                }
            }
            Fragment fragment3 = ((C1047200dFT) aSListenerS8S0200000_24.l0).f;
            if (fragment3 != null) {
                InterfaceC1047420dFp interfaceC1047420dFp3 = (InterfaceC1047420dFp) C1056400dUJ.LIZ(InterfaceC1047420dFp.class, fragment3);
                if (interfaceC1047420dFp3 != null && (commentFetchPresenterKa1 = interfaceC1047420dFp3.ka1()) != null && (abstractC1023460cdB = (AbstractC1023460cdB) commentFetchPresenterKa1.getModel()) != null) {
                    boolValueOf = Boolean.valueOf(abstractC1023460cdB.isHasMore());
                } else {
                    boolValueOf = null;
                }
                zLIZLLL = C0G0D.LIZLLL(boolValueOf);
            } else {
                zLIZLLL = false;
            }
            if (Boolean.valueOf(zLIZLLL).booleanValue()) {
                RecyclerView recyclerView2 = ((C1047200dFT) aSListenerS8S0200000_24.l0).i;
                if (recyclerView2 != null) {
                    adapter = recyclerView2.getAdapter();
                }
                if (((adapter instanceof BaseCommentAdapter) && (baseCommentAdapter = (BaseCommentAdapter) adapter) != null && baseCommentAdapter.LLLZLZ()) || (fragment = ((C1047200dFT) aSListenerS8S0200000_24.l0).f) == null || (interfaceC1047420dFp = (InterfaceC1047420dFp) C1056400dUJ.LIZ(InterfaceC1047420dFp.class, fragment)) == null) {
                    return;
                }
                interfaceC1047420dFp.loadMore();
            }
        }
    }

    public static final void onScrolled$3(ASListenerS8S0200000_24 aSListenerS8S0200000_24, RecyclerView recyclerView, int i, int i2) {
        boolean z;
        C1046170dDo c1046170dDo;
        MutableLiveData<Integer> mutableLiveData;
        int i3;
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
        CmtManagerFetchDataHelper cmtManagerFetchDataHelper;
        CmtModel cmtModel;
        CmtManagerFetchDataHelper cmtManagerFetchDataHelper2;
        CmtModel cmtModel2;
        C1045350dCU c1045350dCUZk1;
        Boolean bool;
        C1045350dCU c1045350dCUZk12;
        Boolean bool2;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        C1047240dFX c1047240dFX = (C1047240dFX) aSListenerS8S0200000_24.l0;
        WrapLinearLayoutManager wrapLinearLayoutManager = (WrapLinearLayoutManager) aSListenerS8S0200000_24.l1;
        c1047240dFX.getClass();
        int iFindLastVisibleItemPosition = wrapLinearLayoutManager.findLastVisibleItemPosition();
        int itemCount = wrapLinearLayoutManager.getItemCount();
        if (iFindLastVisibleItemPosition >= 8 && itemCount - iFindLastVisibleItemPosition < 8 && (cmtManagerFetchDataHelper = c1047240dFX.i) != null && (((cmtModel = cmtManagerFetchDataHelper.c) == null || (c1045350dCUZk12 = cmtModel.Zk1()) == null || (bool2 = c1045350dCUZk12.LIZLLL) == null || !bool2.booleanValue()) && (cmtManagerFetchDataHelper2 = c1047240dFX.i) != null && (cmtModel2 = cmtManagerFetchDataHelper2.c) != null && (c1045350dCUZk1 = cmtModel2.Zk1()) != null && (bool = c1045350dCUZk1.LIZJ) != null && bool.booleanValue())) {
            c1047240dFX.loadMore();
        }
        RecyclerView recyclerView2 = c1047240dFX.h;
        if (recyclerView2 != null && (viewHolderFindViewHolderForAdapterPosition = recyclerView2.findViewHolderForAdapterPosition(0)) != null && (viewHolderFindViewHolderForAdapterPosition instanceof C1046920dF1)) {
            z = true;
        } else {
            z = false;
        }
        if (z != c1047240dFX.l) {
            c1047240dFX.l = z;
            CmtModel cmtModel3 = c1047240dFX.j;
            if (cmtModel3 != null && (c1046170dDo = cmtModel3.a) != null && (mutableLiveData = c1046170dDo.LJIIIIZZ) != null) {
                if (z) {
                    i3 = 0;
                } else {
                    i3 = 1;
                }
                mutableLiveData.setValue(i3);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onScrolled$4(ASListenerS8S0200000_24 aSListenerS8S0200000_24, RecyclerView recyclerView, int i, int i2) {
        Boolean boolValueOf;
        BaseCommentAdapter baseCommentAdapter;
        CommentFetchPresenter commentFetchPresenterKa1;
        AbstractC1023460cdB abstractC1023460cdB;
        Boolean boolValueOf2;
        CommentFetchPresenter commentFetchPresenterKa12;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        int iFindLastVisibleItemPosition = ((WrapLinearLayoutManager) aSListenerS8S0200000_24.l1).findLastVisibleItemPosition();
        int itemCount = ((WrapLinearLayoutManager) aSListenerS8S0200000_24.l1).getItemCount();
        C1047230dFW c1047230dFW = (C1047230dFW) aSListenerS8S0200000_24.l0;
        int i3 = c1047230dFW.n;
        if (iFindLastVisibleItemPosition >= i3 && itemCount - iFindLastVisibleItemPosition < i3) {
            Fragment fragment = c1047230dFW.g;
            RecyclerView.Adapter adapter = null;
            if (fragment != null) {
                InterfaceC1047420dFp interfaceC1047420dFp = (InterfaceC1047420dFp) C1056400dUJ.LIZ(InterfaceC1047420dFp.class, fragment);
                if (interfaceC1047420dFp != null && (commentFetchPresenterKa12 = interfaceC1047420dFp.ka1()) != null) {
                    boolValueOf2 = Boolean.valueOf(commentFetchPresenterKa12.isLoading());
                } else {
                    boolValueOf2 = null;
                }
                if (C0G0D.LIZLLL(boolValueOf2)) {
                    return;
                }
            }
            Fragment fragment2 = ((C1047230dFW) aSListenerS8S0200000_24.l0).g;
            if (fragment2 != null) {
                InterfaceC1047420dFp interfaceC1047420dFp2 = (InterfaceC1047420dFp) C1056400dUJ.LIZ(InterfaceC1047420dFp.class, fragment2);
                if (interfaceC1047420dFp2 != null && (commentFetchPresenterKa1 = interfaceC1047420dFp2.ka1()) != null && (abstractC1023460cdB = (AbstractC1023460cdB) commentFetchPresenterKa1.getModel()) != null) {
                    boolValueOf = Boolean.valueOf(abstractC1023460cdB.isHasMore());
                } else {
                    boolValueOf = null;
                }
                if (C0G0D.LIZLLL(boolValueOf)) {
                    RecyclerView recyclerView2 = ((C1047230dFW) aSListenerS8S0200000_24.l0).h;
                    if (recyclerView2 != null) {
                        adapter = recyclerView2.getAdapter();
                    }
                    if ((adapter instanceof BaseCommentAdapter) && (baseCommentAdapter = (BaseCommentAdapter) adapter) != null && baseCommentAdapter.LLLZLZ()) {
                        return;
                    }
                    ((C1047230dFW) aSListenerS8S0200000_24.l0).loadMore();
                }
            }
        }
    }

    public static final void onScrolled$8(ASListenerS8S0200000_24 aSListenerS8S0200000_24, RecyclerView recyclerView, int i, int i2) {
        boolean z;
        MutableLiveData<Integer> mutableLiveData;
        int i3;
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
        CmtManagerFetchDataHelper cmtManagerFetchDataHelper;
        CmtModel cmtModel;
        CmtManagerFetchDataHelper cmtManagerFetchDataHelper2;
        CmtModel cmtModel2;
        C1045350dCU c1045350dCUZk1;
        Boolean bool;
        C1045350dCU c1045350dCUZk12;
        Boolean bool2;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        C1047220dFV c1047220dFV = (C1047220dFV) aSListenerS8S0200000_24.l0;
        WrapLinearLayoutManager wrapLinearLayoutManager = (WrapLinearLayoutManager) aSListenerS8S0200000_24.l1;
        c1047220dFV.getClass();
        int iFindLastVisibleItemPosition = wrapLinearLayoutManager.findLastVisibleItemPosition();
        int itemCount = wrapLinearLayoutManager.getItemCount();
        if (iFindLastVisibleItemPosition >= 8 && itemCount - iFindLastVisibleItemPosition < 8 && (cmtManagerFetchDataHelper = c1047220dFV.k) != null && (((cmtModel = cmtManagerFetchDataHelper.c) == null || (c1045350dCUZk12 = cmtModel.Zk1()) == null || (bool2 = c1045350dCUZk12.LIZLLL) == null || !bool2.booleanValue()) && (cmtManagerFetchDataHelper2 = c1047220dFV.k) != null && (cmtModel2 = cmtManagerFetchDataHelper2.c) != null && (c1045350dCUZk1 = cmtModel2.Zk1()) != null && (bool = c1045350dCUZk1.LIZJ) != null && bool.booleanValue())) {
            c1047220dFV.loadMore();
        }
        RecyclerView recyclerView2 = c1047220dFV.i;
        if (recyclerView2 != null && (viewHolderFindViewHolderForAdapterPosition = recyclerView2.findViewHolderForAdapterPosition(0)) != null && (viewHolderFindViewHolderForAdapterPosition instanceof C1046920dF1)) {
            z = true;
        } else {
            z = false;
        }
        if (z != c1047220dFV.f2850m) {
            c1047220dFV.f2850m = z;
            C1046170dDo c1046170dDo = c1047220dFV.l.a;
            if (c1046170dDo != null && (mutableLiveData = c1046170dDo.LJIIIIZZ) != null) {
                if (z) {
                    i3 = 0;
                } else {
                    i3 = 1;
                }
                mutableLiveData.setValue(i3);
            }
        }
    }
}
