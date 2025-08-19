package X;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewStub;
import android.view.accessibility.AccessibilityManager;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.chunkstreamprediction.InterruptibleDrawingViewHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.ui2.UIModule;
import com.ss.android.ugc.aweme.comment.adapter.BaseCommentAdapter;
import com.ss.android.ugc.aweme.comment.api.CmtVhUiUpdateEvent;
import com.ss.android.ugc.aweme.comment.api.ICommentItem;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.CommentListModuleState;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.CommentListRecyclerViewModel;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.ui.CommentViewDelegate;
import com.ss.android.ugc.aweme.comment.ui.commentlist.CommentListStatus;
import com.ss.android.ugc.aweme.comment.util.CommentUserCallbackType;
import com.ss.android.ugc.aweme.comment.util.CommentUserServiceDelegate;
import com.ss.android.ugc.aweme.comment.widget.CommentRecyclerView;
import com.ss.android.ugc.aweme.experiment.CommentFeatureSettingsForDiggBuryChain;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

@Deprecated(message = "后续会废弃，有修改请同步CommentListRecyclerUiModule")
/* renamed from: X.0dBX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1044760dBX extends UIModule<CommentListModuleState, CommentListRecyclerViewModel> {
    public final CommentListRecyclerViewModel e;
    public final Context f;
    public final Fragment g;
    public RecyclerView h;
    public final C1043750d9u i;
    public final DmtStatusView j;

    public final List<ICommentItem> im() {
        return ((CommentListModuleState) this.a.bl1()).LIZ;
    }

    public final BaseCommentAdapter<ICommentItem> LJJIIJ() {
        RecyclerView recyclerView = this.h;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView = null;
        }
        RecyclerView.Adapter adapter = recyclerView.getAdapter();
        if (!(adapter instanceof BaseCommentAdapter)) {
            return null;
        }
        return (BaseCommentAdapter) adapter;
    }

    public final void LJJIJ() {
        boolean z;
        boolean zIsCommentClose;
        C1043270d98 c1043270d98;
        BaseCommentAdapter<ICommentItem> baseCommentAdapterLJJIIJ = LJJIIJ();
        if (baseCommentAdapterLJJIIJ == null) {
            return;
        }
        CommentRoot<?> commentRootLLLZ = baseCommentAdapterLJJIIJ.LLLZ();
        VideoCommentPageParam videoCommentPageParamLLLZIL = baseCommentAdapterLJJIIJ.LLLZIL();
        if (commentRootLLLZ != null && videoCommentPageParamLLLZIL != null && videoCommentPageParamLLLZIL.isEnableComment() && !C1047100dFJ.LIZIZ(commentRootLLLZ)) {
            z = true;
        } else {
            z = false;
        }
        boolean z2 = !z;
        VideoCommentPageParam videoCommentPageParamLLLZIL2 = baseCommentAdapterLJJIIJ.LLLZIL();
        if (videoCommentPageParamLLLZIL2 != null) {
            zIsCommentClose = videoCommentPageParamLLLZIL2.isCommentClose();
        } else {
            zIsCommentClose = false;
        }
        if (z2) {
            c1043270d98 = new C1043270d98(CommentListStatus.FORBID_COMMENT);
        } else if (zIsCommentClose) {
            c1043270d98 = new C1043270d98(CommentListStatus.CLOSE_COMMENT);
        } else {
            c1043270d98 = new C1043270d98(CommentListStatus.EMPTY);
            c1043270d98.LIZIZ = C244600qH.LIZ;
            c1043270d98.LIZJ = false;
            c1043270d98.LIZLLL = baseCommentAdapterLJJIIJ.LLLZ();
        }
        this.i.d.setValue(c1043270d98);
    }

    public final void LJJIIZI(int i) {
        VM vm = this.a;
        C08TW c1045060dC1 = new C1045060dC1(i);
        vm.getClass();
        vm.cl1(c1045060dC1);
    }

    @Override // com.ss.android.ugc.aweme.arch.ui2.UIModule
    public final void LJJII(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        super.LJJII(rootView);
        if (rootView instanceof RecyclerView) {
            this.h = (RecyclerView) rootView;
        }
    }

    public final void JI(int i) {
        BaseCommentAdapter<ICommentItem> baseCommentAdapterLJJIIJ = LJJIIJ();
        if (baseCommentAdapterLJJIIJ == null) {
            return;
        }
        LJJIIZI(i);
        for (ICommentItem iCommentItem : baseCommentAdapterLJJIIJ.getData()) {
            Intrinsics.checkNotNullExpressionValue(iCommentItem, "next(...)");
            int viewType = iCommentItem.getViewType();
            if (viewType == 1 || viewType == 2 || viewType == 0 || viewType == 10 || viewType == 12) {
                return;
            }
        }
        baseCommentAdapterLJJIIJ.setShowFooter(false);
        LJJIJ();
    }

    public final void LJJIJIIJI(Comment comment) {
        final int position;
        Activity activity;
        if (comment != null && (comment.getCommentType() == 225 || C1047160dFP.LJI(comment))) {
            position = ((CommentListRecyclerViewModel) this.a).fR(comment.getFakeId());
        } else {
            position = C1047160dFP.LIZ.getPosition(comment);
        }
        if (position >= 0) {
            Context context = this.f;
            if ((context instanceof FragmentActivity) && (activity = (Activity) context) != null) {
                TimonTransmit.android_app_Activity_runOnUiThread(activity, new Runnable() { // from class: X.0dA1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        BaseCommentAdapter<ICommentItem> baseCommentAdapterLJJIIJ = this.a.LJJIIJ();
                        if (baseCommentAdapterLJJIIJ != null) {
                            baseCommentAdapterLJJIIJ.notifyItemChanged(position, CmtVhUiUpdateEvent.POST_STATUS);
                        }
                    }
                });
            }
        }
    }

    @Override // X.InterfaceC1038770d1s
    public final void JU(InterfaceC374110Ees interfaceC374110Ees) {
        CommentRecyclerView commentRecyclerView;
        int i;
        int i2;
        CommentViewDelegate commentViewDelegate;
        CommentRecyclerView commentRecyclerView2;
        final CommentListModuleState s = (CommentListModuleState) interfaceC374110Ees;
        Intrinsics.checkNotNullParameter(s, "s");
        BaseCommentAdapter<ICommentItem> baseCommentAdapterLJJIIJ = LJJIIJ();
        if (baseCommentAdapterLJJIIJ != null) {
            RecyclerView recyclerView = null;
            if (s.LJIIIIZZ) {
                DmtStatusView dmtStatusView = this.j;
                if (dmtStatusView != null) {
                    dmtStatusView.showLoading();
                }
                RecyclerView recyclerView2 = this.h;
                if (recyclerView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                    recyclerView2 = null;
                }
                if ((recyclerView2 instanceof CommentRecyclerView) && (commentRecyclerView2 = (CommentRecyclerView) recyclerView2) != null) {
                    InterruptibleDrawingViewHelper interruptibleDrawingViewHelper = commentRecyclerView2.c;
                    interruptibleDrawingViewHelper.b = false;
                    interruptibleDrawingViewHelper.c = false;
                }
                s.LJIIIIZZ = false;
                C1053000dOp.LJI("CommentListModule2#interruptDraw");
            }
            switch (C1044840dBf.LIZIZ[s.LIZIZ.ordinal()]) {
                case 1:
                    baseCommentAdapterLJJIIJ.setData(CollectionsKt___CollectionsKt.toMutableList((Collection) s.LIZ));
                    if (C012T.LIZ != 0) {
                        RecyclerView recyclerView3 = this.h;
                        if (recyclerView3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                        } else {
                            recyclerView = recyclerView3;
                        }
                        if (!recyclerView.isShown() && (commentViewDelegate = this.i.F) != null) {
                            commentViewDelegate.mi(0, false);
                            return;
                        }
                        return;
                    }
                    return;
                case 2:
                    int i3 = s.LIZJ;
                    if (i3 >= 0 && (i2 = s.LIZLLL) > 0) {
                        baseCommentAdapterLJJIIJ.mItems = s.LIZ;
                        baseCommentAdapterLJJIIJ.notifyItemRangeInserted(i3, i2);
                    }
                    if (s.LJFF >= 0) {
                        RecyclerView recyclerView4 = this.h;
                        if (recyclerView4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                        } else {
                            recyclerView = recyclerView4;
                        }
                        recyclerView.scrollToPosition(s.LJFF);
                        return;
                    }
                    return;
                case 3:
                    int size = baseCommentAdapterLJJIIJ.getData().size();
                    int size2 = s.LIZ.size() - size;
                    baseCommentAdapterLJJIIJ.mItems = s.LIZ;
                    if (size2 > 0) {
                        baseCommentAdapterLJJIIJ.notifyItemRangeInserted(size, size2);
                        return;
                    }
                    return;
                case 4:
                    List<ICommentItem> data = baseCommentAdapterLJJIIJ.getData();
                    baseCommentAdapterLJJIIJ.mItems = s.LIZ;
                    Intrinsics.checkNotNull(data);
                    C1680806bL.LIZ(baseCommentAdapterLJJIIJ, data, s.LIZ);
                    if (((AccessibilityManager) LJJ().getSystemService("accessibility")).isEnabled() && s.LJI >= 0) {
                        RecyclerView recyclerView5 = this.h;
                        if (recyclerView5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                        } else {
                            recyclerView = recyclerView5;
                        }
                        TimonTransmit.android_view_View_postDelayed(recyclerView, new Runnable() { // from class: X.0dBh
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                View view;
                                RecyclerView recyclerView6 = this.a.h;
                                if (recyclerView6 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                                    recyclerView6 = null;
                                }
                                RecyclerView.ViewHolder viewHolderFindViewHolderForLayoutPosition = recyclerView6.findViewHolderForLayoutPosition(s.LJI);
                                if (viewHolderFindViewHolderForLayoutPosition != null && (view = viewHolderFindViewHolderForLayoutPosition.itemView) != null) {
                                    view.sendAccessibilityEvent(8);
                                }
                                s.LJI = -1;
                            }
                        }, 500L);
                        return;
                    }
                    return;
                case 5:
                    baseCommentAdapterLJJIIJ.mItems = s.LIZ;
                    baseCommentAdapterLJJIIJ.notifyItemRangeChanged(s.LIZJ, s.LIZLLL, s.LJ);
                    return;
                case 6:
                    int i4 = s.LIZJ;
                    if (i4 >= 0 && (i = s.LIZLLL) > 0) {
                        baseCommentAdapterLJJIIJ.mItems = s.LIZ;
                        baseCommentAdapterLJJIIJ.notifyItemRangeRemoved(i4, i);
                        return;
                    }
                    return;
                case 7:
                    if (C1046360dE7.LIZ()) {
                        DmtStatusView dmtStatusView2 = this.j;
                        if (dmtStatusView2 != null) {
                            dmtStatusView2.reset();
                        }
                        RecyclerView recyclerView6 = this.h;
                        if (recyclerView6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                            recyclerView6 = null;
                        }
                        if ((recyclerView6 instanceof CommentRecyclerView) && (commentRecyclerView = (CommentRecyclerView) recyclerView6) != null) {
                            commentRecyclerView.c.LIZJ();
                        }
                        this.i.f.setValue(Boolean.TRUE);
                        C1053000dOp.LJI("CommentListModule2#resumeDraw：CHUNK_UPDATE");
                    }
                    C1046400dEB.LIZLLL = true;
                    List<Integer> list = s.LJII;
                    if (list != null) {
                        Iterator<T> it = list.iterator();
                        while (it.hasNext()) {
                            baseCommentAdapterLJJIIJ.notifyItemChanged(((Number) it.next()).intValue());
                        }
                        return;
                    }
                    return;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
    }

    public final LifecycleOwner LJJIIJZLJL(Context context, Fragment fragment) {
        if (fragment == null) {
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            return (ComponentActivity) context;
        }
        return fragment;
    }

    public final void YV0(int i, ICommentItem iCommentItem) {
        VM vm = this.a;
        C08TW c1044720dBT = new C1044720dBT(i, iCommentItem);
        vm.getClass();
        vm.cl1(c1044720dBT);
    }

    public final void fP0(int i, final boolean z) {
        RecyclerView recyclerView = this.h;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView = null;
        }
        TimonTransmit.android_view_View_postDelayed(recyclerView, new Runnable() { // from class: X.0dBi
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                RecyclerView recyclerView2 = this.a.h;
                C1364110lUc c1364110lUc = null;
                if (recyclerView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                    recyclerView2 = null;
                }
                if (z) {
                    c1364110lUc = new C1364110lUc();
                }
                recyclerView2.setItemAnimator(c1364110lUc);
            }
        }, i);
    }

    public final void LJJIJIIJIL(C1047890dGa c1047890dGa, Comment comment) {
        CommentUserCallbackType commentUserCallbackType;
        String str;
        User user;
        if (comment != null && (commentUserCallbackType = c1047890dGa.LJI) != null) {
            int i = C1044840dBf.LIZ[commentUserCallbackType.ordinal()];
            if (i != 1) {
                if (i == 2 && c1047890dGa.LJFF != null && (user = comment.getUser()) != null) {
                    user.setAvatarThumb(c1047890dGa.LJFF);
                    return;
                }
                return;
            }
            C10W7 c10w7 = c1047890dGa.LJ;
            if (c10w7 == null || TextUtils.isEmpty(c10w7.LIZJ)) {
                return;
            }
            User user2 = comment.getUser();
            String str2 = null;
            if (user2 != null) {
                C10W7 c10w72 = c1047890dGa.LJ;
                if (c10w72 != null) {
                    str = c10w72.LIZJ;
                } else {
                    str = null;
                }
                user2.setUserDisplayName(str);
            }
            User user3 = comment.getUser();
            if (user3 == null) {
                return;
            }
            C10W7 c10w73 = c1047890dGa.LJ;
            if (c10w73 != null) {
                str2 = c10w73.LIZJ;
            }
            user3.setRemarkName(str2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C1044760dBX(CommentListRecyclerViewModel commentListRecyclerViewModel, FragmentActivity mContext, Fragment fragment, int i) {
        C1043750d9u c1043750d9uLIZIZ;
        FragmentActivity fragmentActivity;
        View viewInflate;
        DmtStatusView dmtStatusView;
        View view;
        ViewStub viewStub;
        super(commentListRecyclerViewModel);
        Intrinsics.checkNotNullParameter(commentListRecyclerViewModel, "commentListRecyclerViewModel");
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        this.e = commentListRecyclerViewModel;
        this.f = mContext;
        this.g = fragment;
        if (fragment != 0) {
            c1043750d9uLIZIZ = C1037980d0b.LIZ(fragment);
        } else {
            Intrinsics.checkNotNull(mContext, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            c1043750d9uLIZIZ = C1037980d0b.LIZIZ(mContext);
        }
        this.i = c1043750d9uLIZIZ;
        MutableLiveData<VideoCommentPageParam> mutableLiveData = c1043750d9uLIZIZ.b;
        if (fragment == 0) {
            Intrinsics.checkNotNull(mContext, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            fragmentActivity = mContext;
        } else {
            fragmentActivity = fragment;
        }
        mutableLiveData.observe(fragmentActivity, new C508430Jq2(new ALambdaS908S0100000_24(this, 170)));
        c1043750d9uLIZIZ.r.observe(LJJIIJZLJL(mContext, fragment), new C508430Jq2(new ALambdaS908S0100000_24(this, 172)));
        new CommentUserServiceDelegate(LJJIIJZLJL(mContext, fragment), new CommentUserCallbackType[]{CommentUserCallbackType.REMARK_NAME, CommentUserCallbackType.AVATAR_SELF, CommentUserCallbackType.NICK_NAME_SELF}, new InterfaceC1050950dLW() { // from class: X.0dBa
            @Override // X.InterfaceC1050950dLW
            public final User LIZ(String str) {
                Comment commentLIZIZ;
                if (str == null || (commentLIZIZ = C1044780dBZ.LIZIZ(str, this.LIZ.im())) == null) {
                    return null;
                }
                return commentLIZIZ.getUser();
            }

            @Override // X.InterfaceC1050950dLW
            public final void LIZIZ(C1047890dGa c1047890dGa) {
                Comment comment;
                CmtVhUiUpdateEvent cmtVhUiUpdateEvent;
                User user;
                if (this.LIZ.LJJIIJ() != null) {
                    String str = c1047890dGa.LIZ;
                    int i2 = 0;
                    if (str != null && str.length() != 0 && c1047890dGa.LJI != null) {
                        try {
                            List<ICommentItem> listIm = this.LIZ.im();
                            C1044760dBX c1044760dBX = this.LIZ;
                            for (Object obj : listIm) {
                                int i3 = i2 + 1;
                                if (i2 < 0) {
                                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                                }
                                ICommentItem iCommentItem = (ICommentItem) obj;
                                if ((iCommentItem instanceof InterfaceC1040120d43) && (comment = ((InterfaceC1040120d43) iCommentItem).getComment()) != null && comment.getUser() != null) {
                                    Comment comment2 = ((InterfaceC1040120d43) iCommentItem).getComment();
                                    String str2 = c1047890dGa.LIZ;
                                    String uid = null;
                                    if (comment2 != null && (user = comment2.getUser()) != null) {
                                        uid = user.getUid();
                                    }
                                    if (TextUtils.equals(str2, uid)) {
                                        c1044760dBX.LJJIJIIJIL(c1047890dGa, comment2);
                                        CommentUserCallbackType commentUserCallbackType = c1047890dGa.LJI;
                                        if (commentUserCallbackType != null && C1044840dBf.LIZ[commentUserCallbackType.ordinal()] == 2 && (cmtVhUiUpdateEvent = CmtVhUiUpdateEvent.UPDATE_AVATAR) != null) {
                                            BaseCommentAdapter<ICommentItem> baseCommentAdapterLJJIIJ = c1044760dBX.LJJIIJ();
                                            if (baseCommentAdapterLJJIIJ != null) {
                                                baseCommentAdapterLJJIIJ.notifyItemChanged(i2, cmtVhUiUpdateEvent);
                                            }
                                        } else {
                                            BaseCommentAdapter<ICommentItem> baseCommentAdapterLJJIIJ2 = c1044760dBX.LJJIIJ();
                                            if (baseCommentAdapterLJJIIJ2 != null) {
                                                baseCommentAdapterLJJIIJ2.notifyItemChanged(i2);
                                            }
                                        }
                                    }
                                }
                                i2 = i3;
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.com33.lis17.com33.CommentListModule2$initUserInfoChanger$1", "onUserChange", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                    }
                }
            }
        });
        c1043750d9uLIZIZ.w.observe(LJJIIJZLJL(mContext, fragment), new C508430Jq2(new ALambdaS908S0100000_24(this, 171)));
        c1043750d9uLIZIZ.e.observe(LJJIIJZLJL(mContext, fragment), new C508430Jq2(new ALambdaS908S0100000_24(this, 173)));
        c1043750d9uLIZIZ.d.observe(LJJIIJZLJL(mContext, fragment), new C508430Jq2(new ALambdaS908S0100000_24(this, 175)));
        c1043750d9uLIZIZ.f.observe(LJJIIJZLJL(mContext, fragment), new C508430Jq2(new ALambdaS908S0100000_24(this, 174)));
        if (CommentFeatureSettingsForDiggBuryChain.LIZ() && i != 3) {
            if (fragment != 0) {
                C895003Uz.LIZIZ(fragment, new ALambdaS855S0100000_24(this, 285));
            } else if (mContext instanceof FragmentActivity) {
                C895003Uz.LIZIZ(mContext, new ALambdaS855S0100000_24(this, 286));
            }
        }
        if (C1046360dE7.LIZ()) {
            if (fragment != 0 && (view = fragment.getView()) != null && (viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.y1q)) != null) {
                viewInflate = viewStub.inflate();
            } else {
                viewInflate = null;
            }
            if (viewInflate instanceof DmtStatusView) {
                dmtStatusView = (DmtStatusView) viewInflate;
            } else {
                dmtStatusView = null;
            }
            this.j = dmtStatusView;
            if (dmtStatusView != null) {
                dmtStatusView.setBuilder(null);
            }
        }
    }
}
