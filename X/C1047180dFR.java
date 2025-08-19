package X;

import X.C03B7;
import X.C1060860dbV;
import X.C1060870dbW;
import Y.AObjectS162S0100000_24;
import Y.ASListenerS8S0200000_24;
import android.graphics.Rect;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.cmtmanager.businessviewmodel.CmtManagerFetchDataHelper;
import com.ss.android.ugc.aweme.cmtmanager.qmodel.CmtModel;
import com.ss.android.ugc.aweme.comment.adapter.BaseCommentAdapter;
import com.ss.android.ugc.aweme.comment.adapter.CommentPreBindWrapper;
import com.ss.android.ugc.aweme.comment.api.ICommentItem;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.CommentListReplyDataFetchHelper;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.CommentRVModule;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.CommentListRecyclerViewModel;
import com.ss.android.ugc.aweme.comment.experiment.CommentUpdatePageParamSettings;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentImageStruct;
import com.ss.android.ugc.aweme.comment.param.CommentListScene;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.statistics.SupportedCmtTrackChainEvents;
import com.ss.android.ugc.aweme.comment.ui.CommentViewDelegate;
import com.ss.android.ugc.aweme.comment.ui.viewmodels.refactor.CommentListActionListener;
import com.ss.android.ugc.aweme.comment.ui.viewmodels.refactor.CommentListBuryListener;
import com.ss.android.ugc.aweme.comment.ui.viewmodels.refactor.CommentListDiggListener;
import com.ss.android.ugc.aweme.comment.ui.viewmodels.refactor.CommentListLongPressAndShareListener;
import com.ss.android.ugc.aweme.comment.ui.viewmodels.refactor.CommentListOnDeleteListener;
import com.ss.android.ugc.aweme.comment.ui.viewmodels.refactor.CommentListOnImageAndAvatarClickListener;
import com.ss.android.ugc.aweme.comment.ui.viewmodels.refactor.CommentListOnLongPressToTriggerSearchListener;
import com.ss.android.ugc.aweme.comment.ui.viewmodels.refactor.CommentListOnReplyButtonClickListener;
import com.ss.android.ugc.aweme.comment.ui.viewmodels.refactor.CommentListOnReplyCollapseListener;
import com.ss.android.ugc.aweme.comment.ui.viewmodels.refactor.CommentListOnRetryListener;
import com.ss.android.ugc.aweme.comment.ui.viewmodels.refactor.CommentManagerOnDeleteListener;
import com.ss.android.ugc.aweme.comment.viewmodel.CommentColorViewModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.replytree.replylist.viewmodel.ReplyTreeFetchDataHelper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FpsMonitorFactory;
import com.ss.android.ugc.aweme.views.FpsRecyclerView;
import com.ss.android.ugc.aweme.views.WrapLinearLayoutManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.jvm.internal.ALambdaS298S0300000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.greenrobot.eventbus.Subscribe;

@Deprecated(message = "尽量不要添加逻辑，后续逻辑迁移到CommentListPanelUiModule，有修改请同步")
/* renamed from: X.0dFR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1047180dFR {
    public final FragmentActivity LIZ;
    public final Fragment LIZIZ;
    public final int LIZJ;
    public VideoCommentPageParam LIZLLL = new VideoCommentPageParam("", "", 0, CommentListScene.UNKNOWN);
    public CommentRoot<?> LJ;
    public InterfaceC1046730dEi LJFF;
    public final C1047230dFW LJI;
    public final C1047240dFX LJII;
    public final C1047270dFa LJIIIIZZ;
    public CommentViewDelegate LJIIIZ;
    public CommentListRecyclerViewModel LJIIJ;

    public final C1043750d9u LIZIZ() {
        Fragment fragment = this.LIZIZ;
        if (fragment != null) {
            return C1037980d0b.LIZ(fragment);
        }
        FragmentActivity fragmentActivity = this.LIZ;
        Intrinsics.checkNotNull(fragmentActivity);
        return C1037980d0b.LIZIZ(fragmentActivity);
    }

    public final void LJI(boolean z) {
        CommentViewDelegate commentViewDelegate = this.LJIIIZ;
        if (commentViewDelegate != null) {
            commentViewDelegate.LJIIIIZZ(z);
        }
    }

    @Subscribe
    public final void onCommentSelfPublishEvent(C1047510dFy event) {
        Intrinsics.checkNotNullParameter(event, "event");
        throw null;
    }

    public final void LJIIIIZZ(InterfaceC1046730dEi interfaceC1046730dEi) {
        if (interfaceC1046730dEi == null) {
            return;
        }
        this.LJFF = interfaceC1046730dEi;
        C1047230dFW c1047230dFW = this.LJI;
        if (c1047230dFW != null) {
            c1047230dFW.f2851m = interfaceC1046730dEi;
        }
        C1047240dFX c1047240dFX = this.LJII;
        if (c1047240dFX != null) {
            c1047240dFX.k = interfaceC1046730dEi;
        }
        C1047270dFa c1047270dFa = this.LJIIIIZZ;
        if (c1047270dFa != null) {
            c1047270dFa.k = interfaceC1046730dEi;
            CommentListActionListener commentListActionListener = c1047270dFa.l;
            if (commentListActionListener != null) {
                commentListActionListener.g = interfaceC1046730dEi;
            }
        }
    }

    public final void LJIIIZ(CommentRoot<?> commentRoot) {
        this.LJ = commentRoot;
        LIZIZ().a.setValue(commentRoot);
        C1047270dFa c1047270dFa = this.LJIIIIZZ;
        if (c1047270dFa != null) {
            c1047270dFa.b.a.setValue(commentRoot);
        }
    }

    @Subscribe
    public final void onProfileFollowEvent(C928630aAE c928630aAE) {
        CommentViewDelegate commentViewDelegate;
        C1044760dBX c1044760dBX;
        BaseCommentAdapter<ICommentItem> baseCommentAdapterLJJIIJ;
        if (c928630aAE != null) {
            Object obj = c928630aAE.LIZIZ;
            if (obj instanceof User) {
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.profile.model.User");
                User user = (User) obj;
                if (TextUtils.equals(user.getUid(), this.LIZLLL.getAuthorUid()) && (commentViewDelegate = this.LJIIIZ) != null && (c1044760dBX = commentViewDelegate.k) != null && (baseCommentAdapterLJJIIJ = c1044760dBX.LJJIIJ()) != null) {
                    baseCommentAdapterLJJIIJ.e(user);
                }
            }
        }
    }

    public final void LIZLLL(Comment comment) {
        if (comment == null) {
            return;
        }
        C1047160dFP c1047160dFP = C1047160dFP.LIZ;
        if (!c1047160dFP.isRetrying(comment)) {
            C1047160dFP.LJII(comment);
        }
        CommentViewDelegate commentViewDelegate = this.LJIIIZ;
        if (commentViewDelegate != null) {
            AbstractC1049810dJg abstractC1049810dJgLIZLLL = C1047160dFP.LIZLLL(comment);
            if (abstractC1049810dJgLIZLLL instanceof C1047490dFw) {
                abstractC1049810dJgLIZLLL.getClass();
            }
            boolean z = !c1047160dFP.isDuringPosting(comment);
            if (z && (!comment.getContainsFakeVideo())) {
                commentViewDelegate.LJFF(comment);
            }
            if (!c1047160dFP.isRetrying(comment)) {
                c1047160dFP.setPosting(comment);
            }
            if (!z) {
                commentViewDelegate.k.LJJIJIIJI(comment);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0095  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(com.ss.android.ugc.aweme.comment.model.CommentResponse r10) {
        /*
            Method dump skipped, instructions count: 297
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1047180dFR.LJFF(com.ss.android.ugc.aweme.comment.model.CommentResponse):void");
    }

    public final void LJ(int i, String str) {
        Comment fakeComment;
        List<CommentImageStruct> imageList;
        CommentViewDelegate commentViewDelegate = this.LJIIIZ;
        if (commentViewDelegate != null && (fakeComment = C1047160dFP.LIZ.getFakeComment(str)) != null && (imageList = fakeComment.getImageList()) != null && imageList.size() != 0) {
            Iterator<T> it = imageList.iterator();
            while (it.hasNext()) {
                ((CommentImageStruct) it.next()).setUploadProgress(i);
            }
            CommentListRecyclerViewModel commentListRecyclerViewModel = commentViewDelegate.d;
            C1044560dBD c1044560dBD = new C1044560dBD(fakeComment);
            commentListRecyclerViewModel.getClass();
            commentListRecyclerViewModel.cl1(c1044560dBD);
        }
    }

    public final void LJIIJ(final VideoCommentPageParam videoCommentPageParam, boolean z) {
        C1047270dFa c1047270dFa;
        if (videoCommentPageParam == null) {
            return;
        }
        String groupId = this.LIZLLL.getGroupId();
        String str = "";
        if (groupId == null) {
            groupId = "";
        }
        C1046610dEW c1046610dEW = new C1046610dEW(" start show comment list panel on pageparam ", groupId);
        c1046610dEW.LIZ.put("isResetFragment", String.valueOf(z));
        Map<String, String> map = c1046610dEW.LIZ;
        String enterFrom = videoCommentPageParam.getEnterFrom();
        if (enterFrom != null) {
            str = enterFrom;
        }
        map.put("enter_from", str);
        C1064340dh7.LIZIZ.LJFF(new C1064360dh9("commentlog_panel_show_list"), c1046610dEW);
        C1054560dRL.LIZ(videoCommentPageParam, new AbstractC1054570dRM() { // from class: com.ss.android.ugc.aweme.comment.ui.CommentListPanel$addTrackNode$1
            @Override // X.InterfaceC1051350dMA
            public final void nh(C03B7 params, String eventName) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                C1060860dbV c1060860dbVLIZ = C1060870dbW.LIZ(new ALambdaS298S0300000_24(params, this.a, videoCommentPageParam, 13));
                c1060860dbVLIZ.LIZIZ = eventName;
                c1060860dbVLIZ.LIZ(SupportedCmtTrackChainEvents.CLOSE_COMMENT);
            }
        });
        this.LIZLLL = videoCommentPageParam;
        LIZIZ().b.setValue(videoCommentPageParam);
        if (!((Boolean) CommentUpdatePageParamSettings.LIZ.getValue()).booleanValue() && (c1047270dFa = this.LJIIIIZZ) != null) {
            c1047270dFa.b.b.setValue(videoCommentPageParam);
        }
        if (z) {
            C19353610gt.LIZJ("comment_list").LIZLLL();
        }
    }

    public final void LIZ(RecyclerView recyclerView, CommentListRecyclerViewModel commentListRecyclerViewModel) {
        FragmentActivity fragmentActivity;
        CommentRVModule commentRVModule;
        FragmentActivity fragmentActivity2;
        CommentRoot<?> commentRoot;
        VideoCommentPageParam videoCommentPageParam;
        CommentRoot<?> commentRoot2;
        int i;
        CommentListRecyclerViewModel commentListRecyclerViewModel2;
        CommentListRecyclerViewModel commentListRecyclerViewModel3;
        FpsRecyclerView fpsRecyclerView;
        VideoCommentPageParam videoCommentPageParam2;
        Aweme aweme;
        Aweme aweme2;
        String aid;
        Aweme aweme3;
        C1046170dDo c1046170dDo;
        MutableLiveData<Integer> mutableLiveData;
        VideoCommentPageParam videoCommentPageParam3;
        CommentListActionListener commentListActionListener;
        CommentListActionListener commentListActionListener2;
        if (recyclerView != null && (fragmentActivity = this.LIZ) != null) {
            if (commentListRecyclerViewModel != null) {
                commentListRecyclerViewModel.g.LJIIIZ = C1041290d5w.LIZIZ(fragmentActivity);
            }
            this.LJIIJ = commentListRecyclerViewModel;
            if (commentListRecyclerViewModel != null) {
                commentListRecyclerViewModel.g.LJJI = this.LIZIZ;
                this.LJIIIZ = new CommentViewDelegate(this.LIZJ, this.LIZ, this.LIZIZ, recyclerView, commentListRecyclerViewModel);
            }
            CommentViewDelegate commentViewDelegate = this.LJIIIZ;
            if (commentViewDelegate != null) {
                C1047230dFW c1047230dFW = this.LJI;
                if (c1047230dFW != null) {
                    c1047230dFW.h = recyclerView;
                    if (recyclerView instanceof FpsRecyclerView) {
                        Intrinsics.checkNotNull(recyclerView, "null cannot be cast to non-null type com.ss.android.ugc.aweme.views.FpsRecyclerView");
                        ((FpsRecyclerView) recyclerView).setLabel("comment_list");
                    }
                    RecyclerView recyclerView2 = c1047230dFW.h;
                    if (recyclerView2 != null) {
                        recyclerView2.setItemAnimator(new C1364110lUc());
                    }
                    FpsMonitorFactory.Companion.create("comment_list").startRecyclerView(c1047230dFW.h);
                    WrapLinearLayoutManager wrapLinearLayoutManager = new WrapLinearLayoutManager(c1047230dFW.f);
                    RecyclerView recyclerView3 = c1047230dFW.h;
                    Intrinsics.checkNotNull(recyclerView3);
                    recyclerView3.setLayoutManager(wrapLinearLayoutManager);
                    CommentPreBindWrapper commentPreBindWrapper = new CommentPreBindWrapper(c1047230dFW.h);
                    c1047230dFW.l = commentPreBindWrapper;
                    RecyclerView recyclerView4 = c1047230dFW.h;
                    if (recyclerView4 != null) {
                        recyclerView4.setViewCacheExtension(new C1047280dFb(commentPreBindWrapper.LIZIZ));
                    }
                    commentViewDelegate.l.LJI = c1047230dFW.l;
                    RecyclerView recyclerView5 = c1047230dFW.h;
                    Intrinsics.checkNotNull(recyclerView5);
                    recyclerView5.addOnScrollListener(new ASListenerS8S0200000_24(c1047230dFW, wrapLinearLayoutManager, 4));
                    c1047230dFW.k = commentViewDelegate;
                    c1047230dFW.b.F = commentViewDelegate;
                    ArrayList arrayList = new ArrayList();
                    CommentListActionListener commentListActionListener3 = new CommentListActionListener(c1047230dFW.f, c1047230dFW.g);
                    arrayList.add(commentListActionListener3);
                    c1047230dFW.j = commentListActionListener3;
                    arrayList.add(new C1037990d0c(c1047230dFW.f, c1047230dFW.g));
                    C1046790dEo c1046790dEo = new C1046790dEo(c1047230dFW.f, c1047230dFW.g);
                    arrayList.add(c1046790dEo);
                    arrayList.add(new C1047460dFt());
                    arrayList.add(new C1047350dFi(c1047230dFW.f, c1047230dFW.g));
                    arrayList.add(new CommentListOnReplyButtonClickListener(c1047230dFW.f, c1047230dFW.g));
                    arrayList.add(new CommentListOnReplyCollapseListener(c1047230dFW.f, c1047230dFW.g));
                    arrayList.add(new CommentListOnRetryListener(c1047230dFW.f, c1047230dFW.g, c1047230dFW.f2851m));
                    arrayList.add(new CommentListOnLongPressToTriggerSearchListener(c1047230dFW.f, c1047230dFW.g));
                    arrayList.add(new C1043630d9i(c1047230dFW.f, c1047230dFW.g));
                    arrayList.add(new C1047400dFn(c1047230dFW.g));
                    arrayList.add(new C1043810dA0(c1047230dFW.g));
                    arrayList.add(new CommentListLongPressAndShareListener(c1047230dFW.f, c1047230dFW.g, c1047230dFW.f2851m));
                    CommentListDiggListener commentListDiggListener = new CommentListDiggListener(c1047230dFW.f, c1047230dFW.g);
                    arrayList.add(new CommentListOnImageAndAvatarClickListener(c1047230dFW.f, c1047230dFW.g, commentListDiggListener, c1046790dEo, c1047230dFW.f2851m));
                    arrayList.add(new CommentListOnDeleteListener(c1047230dFW.f, c1047230dFW.g));
                    arrayList.add(commentListDiggListener);
                    arrayList.add(new CommentListBuryListener(c1047230dFW.f, c1047230dFW.g));
                    c1047230dFW.b.H = new C644350P9a(arrayList);
                    new C1045000dBv(c1047230dFW.f, c1047230dFW.g);
                    InterfaceC2238708j8<C21629419e5> interfaceC2238708j8 = c1047230dFW.i;
                    if (interfaceC2238708j8 != null && (commentListActionListener2 = c1047230dFW.j) != null) {
                        commentListActionListener2.h = interfaceC2238708j8;
                    }
                    InterfaceC1046730dEi interfaceC1046730dEi = c1047230dFW.f2851m;
                    if (interfaceC1046730dEi != null && (commentListActionListener = c1047230dFW.j) != null) {
                        commentListActionListener.g = interfaceC1046730dEi;
                    }
                }
                C1047240dFX c1047240dFX = this.LJII;
                VideoCommentPageParam videoCommentPageParam4 = null;
                if (c1047240dFX != null) {
                    c1047240dFX.h = recyclerView;
                    if (recyclerView instanceof FpsRecyclerView) {
                        Intrinsics.checkNotNull(recyclerView, "null cannot be cast to non-null type com.ss.android.ugc.aweme.views.FpsRecyclerView");
                        ((FpsRecyclerView) recyclerView).setLabel("comment_list");
                    }
                    FpsMonitorFactory.Companion.create("comment_list").startRecyclerView(c1047240dFX.h);
                    WrapLinearLayoutManager wrapLinearLayoutManager2 = new WrapLinearLayoutManager(c1047240dFX.f);
                    RecyclerView recyclerView6 = c1047240dFX.h;
                    Intrinsics.checkNotNull(recyclerView6);
                    recyclerView6.setLayoutManager(wrapLinearLayoutManager2);
                    RecyclerView recyclerView7 = c1047240dFX.h;
                    Intrinsics.checkNotNull(recyclerView7);
                    recyclerView7.addOnScrollListener(new ASListenerS8S0200000_24(c1047240dFX, wrapLinearLayoutManager2, 3));
                    c1047240dFX.b.F = commentViewDelegate;
                    c1047240dFX.i = new CmtManagerFetchDataHelper(c1047240dFX.f, c1047240dFX.g, c1047240dFX.j);
                    ArrayList arrayList2 = new ArrayList();
                    CommentListActionListener commentListActionListener4 = new CommentListActionListener(c1047240dFX.f, c1047240dFX.g);
                    arrayList2.add(commentListActionListener4);
                    commentListActionListener4.g = c1047240dFX.k;
                    arrayList2.add(new C1037990d0c(c1047240dFX.f, c1047240dFX.g));
                    C1046790dEo c1046790dEo2 = new C1046790dEo(c1047240dFX.f, c1047240dFX.g);
                    arrayList2.add(c1046790dEo2);
                    arrayList2.add(new C1047450dFs(c1047240dFX.k));
                    arrayList2.add(new C1047350dFi(c1047240dFX.f, c1047240dFX.g));
                    arrayList2.add(new CommentListOnReplyButtonClickListener(c1047240dFX.f, c1047240dFX.g));
                    arrayList2.add(new CommentListOnReplyCollapseListener(c1047240dFX.f, c1047240dFX.g));
                    arrayList2.add(new CommentListOnRetryListener(c1047240dFX.f, c1047240dFX.g, c1047240dFX.k));
                    arrayList2.add(new CommentListOnLongPressToTriggerSearchListener(c1047240dFX.f, c1047240dFX.g));
                    arrayList2.add(new C1043630d9i(c1047240dFX.f, c1047240dFX.g));
                    arrayList2.add(new CommentListBuryListener(c1047240dFX.f, c1047240dFX.g));
                    CommentListDiggListener commentListDiggListener2 = new CommentListDiggListener(c1047240dFX.f, c1047240dFX.g);
                    arrayList2.add(commentListDiggListener2);
                    arrayList2.add(new CommentManagerOnDeleteListener(c1047240dFX.f, c1047240dFX.g));
                    arrayList2.add(new CommentListLongPressAndShareListener(c1047240dFX.f, c1047240dFX.g, c1047240dFX.k));
                    arrayList2.add(new CommentListOnImageAndAvatarClickListener(c1047240dFX.f, c1047240dFX.g, commentListDiggListener2, c1046790dEo2, c1047240dFX.k));
                    c1047240dFX.b.H = new C644350P9a(arrayList2);
                    MutableLiveData<VideoCommentPageParam> mutableLiveData2 = c1047240dFX.b.b;
                    CmtModel cmtModel = c1047240dFX.j;
                    if (cmtModel != null) {
                        videoCommentPageParam2 = cmtModel.h;
                    } else {
                        videoCommentPageParam2 = null;
                    }
                    mutableLiveData2.setValue(videoCommentPageParam2);
                    MutableLiveData<CommentRoot<?>> mutableLiveData3 = c1047240dFX.b.a;
                    CmtModel cmtModel2 = c1047240dFX.j;
                    if (cmtModel2 != null) {
                        aweme = cmtModel2.c;
                    } else {
                        aweme = null;
                    }
                    mutableLiveData3.setValue(C1050820dLJ.LIZ(aweme));
                    CmtModel cmtModel3 = c1047240dFX.j;
                    if (cmtModel3 != null) {
                        aweme2 = cmtModel3.c;
                    } else {
                        aweme2 = null;
                    }
                    CommentRoot<?> commentRootLIZ = C1050820dLJ.LIZ(aweme2);
                    c1047240dFX.d = commentRootLIZ;
                    if (commentRootLIZ != null) {
                        CommentRVModule commentRVModule2 = commentViewDelegate.l;
                        CmtModel cmtModel4 = c1047240dFX.j;
                        if (cmtModel4 != null) {
                            videoCommentPageParam3 = cmtModel4.h;
                        } else {
                            videoCommentPageParam3 = null;
                        }
                        commentRVModule2.LJIIIZ(commentRootLIZ, videoCommentPageParam3, c1047240dFX, null, null, c1047240dFX.b.H);
                    }
                    commentViewDelegate.d.A1(c1047240dFX.d);
                    CmtModel cmtModel5 = c1047240dFX.j;
                    if (cmtModel5 != null && (c1046170dDo = cmtModel5.a) != null && (mutableLiveData = c1046170dDo.LIZJ) != null) {
                        mutableLiveData.postValue(8);
                    }
                    MutableLiveData<String> mutableLiveData4 = c1047240dFX.b.c;
                    CmtModel cmtModel6 = c1047240dFX.j;
                    if (cmtModel6 == null || (aweme3 = cmtModel6.c) == null || (aid = aweme3.getAid()) == null) {
                        aid = "";
                    }
                    mutableLiveData4.postValue(aid);
                }
                C1047270dFa c1047270dFa = this.LJIIIIZZ;
                if (c1047270dFa != null) {
                    c1047270dFa.h = recyclerView;
                    if ((recyclerView instanceof FpsRecyclerView) && (fpsRecyclerView = (FpsRecyclerView) recyclerView) != null) {
                        fpsRecyclerView.setLabel("comment_list");
                    }
                    FpsMonitorFactory.Companion.create("comment_list").startRecyclerView(c1047270dFa.h);
                    WrapLinearLayoutManager wrapLinearLayoutManager3 = new WrapLinearLayoutManager(c1047270dFa.f);
                    RecyclerView recyclerView8 = c1047270dFa.h;
                    if (recyclerView8 != null) {
                        recyclerView8.setLayoutManager(wrapLinearLayoutManager3);
                    }
                    recyclerView.addOnScrollListener(new ASListenerS8S0200000_24(wrapLinearLayoutManager3, c1047270dFa, 6));
                    c1047270dFa.b.F = commentViewDelegate;
                    c1047270dFa.j = new ReplyTreeFetchDataHelper(c1047270dFa.f, c1047270dFa.g, c1047270dFa.i);
                    ArrayList arrayList3 = new ArrayList();
                    CommentListActionListener commentListActionListener5 = new CommentListActionListener(c1047270dFa.f, c1047270dFa.g);
                    arrayList3.add(commentListActionListener5);
                    c1047270dFa.l = commentListActionListener5;
                    arrayList3.add(new C1037990d0c(c1047270dFa.f, c1047270dFa.g));
                    C1046790dEo c1046790dEo3 = new C1046790dEo(c1047270dFa.f, c1047270dFa.g);
                    arrayList3.add(c1046790dEo3);
                    arrayList3.add(new C1047350dFi(c1047270dFa.f, c1047270dFa.g));
                    arrayList3.add(new CommentListOnReplyButtonClickListener(c1047270dFa.f, c1047270dFa.g));
                    arrayList3.add(new CommentListOnReplyCollapseListener(c1047270dFa.f, c1047270dFa.g));
                    arrayList3.add(new CommentListOnRetryListener(c1047270dFa.f, c1047270dFa.g, c1047270dFa.k));
                    arrayList3.add(new CommentListOnLongPressToTriggerSearchListener(c1047270dFa.f, c1047270dFa.g));
                    arrayList3.add(new C1043630d9i(c1047270dFa.f, c1047270dFa.g));
                    arrayList3.add(new C1047400dFn(c1047270dFa.g));
                    CommentListDiggListener commentListDiggListener3 = new CommentListDiggListener(c1047270dFa.f, c1047270dFa.g);
                    arrayList3.add(new CommentListLongPressAndShareListener(c1047270dFa.f, c1047270dFa.g, c1047270dFa.k));
                    arrayList3.add(new CommentListOnImageAndAvatarClickListener(c1047270dFa.f, c1047270dFa.g, commentListDiggListener3, c1046790dEo3, c1047270dFa.k));
                    arrayList3.add(new CommentListOnDeleteListener(c1047270dFa.f, c1047270dFa.g));
                    arrayList3.add(commentListDiggListener3);
                    arrayList3.add(new CommentListBuryListener(c1047270dFa.f, c1047270dFa.g));
                    c1047270dFa.b.H = new C644350P9a(arrayList3);
                    new CommentListReplyDataFetchHelper(c1047270dFa.f, c1047270dFa.g);
                    new C1045000dBv(c1047270dFa.f, c1047270dFa.g);
                    MutableLiveData<CommentRoot<?>> mutableLiveData5 = c1047270dFa.b.a;
                    C1045850dDI c1045850dDI = c1047270dFa.i;
                    if (c1045850dDI != null) {
                        commentRoot = c1045850dDI.a;
                    } else {
                        commentRoot = null;
                    }
                    mutableLiveData5.setValue(commentRoot);
                    MutableLiveData<VideoCommentPageParam> mutableLiveData6 = c1047270dFa.b.b;
                    C1045850dDI c1045850dDI2 = c1047270dFa.i;
                    if (c1045850dDI2 != null) {
                        videoCommentPageParam = c1045850dDI2.b;
                    } else {
                        videoCommentPageParam = null;
                    }
                    mutableLiveData6.setValue(videoCommentPageParam);
                    C1045850dDI c1045850dDI3 = c1047270dFa.i;
                    if (c1045850dDI3 != null && (commentListRecyclerViewModel3 = c1045850dDI3.d) != null) {
                        commentListRecyclerViewModel3.Zi0(null, c1047270dFa.g);
                    }
                    C1045850dDI c1045850dDI4 = c1047270dFa.i;
                    if (c1045850dDI4 != null && (commentListRecyclerViewModel2 = c1045850dDI4.d) != null) {
                        commentListRecyclerViewModel2.initAction();
                    }
                    C1045850dDI c1045850dDI5 = c1047270dFa.i;
                    if (c1045850dDI5 != null) {
                        commentRoot2 = c1045850dDI5.a;
                    } else {
                        commentRoot2 = null;
                    }
                    c1047270dFa.d = commentRoot2;
                    if (commentRoot2 != null) {
                        CommentRVModule commentRVModule3 = commentViewDelegate.l;
                        if (c1045850dDI5 != null) {
                            videoCommentPageParam4 = c1045850dDI5.b;
                        }
                        commentRVModule3.LJIIIZ(commentRoot2, videoCommentPageParam4, c1047270dFa, null, c1047270dFa.g, c1047270dFa.b.H);
                    }
                    MutableLiveData<C1044910dBm> mutableLiveData7 = c1047270dFa.b.e;
                    C1044910dBm c1044910dBm = new C1044910dBm();
                    if (((CommentColorViewModel) c1047270dFa.c.getValue()).al1()) {
                        i = R.color.__res_0x7f060198;
                    } else if (((CommentColorViewModel) c1047270dFa.c.getValue()).Zk1()) {
                        i = R.color.__res_0x7f060097;
                    } else {
                        i = R.color.TextReverse3;
                    }
                    c1044910dBm.LIZ = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c1047270dFa.f, i));
                    c1044910dBm.LIZIZ = c1047270dFa.f.getString(R.string.__res_0x7f11166d);
                    mutableLiveData7.setValue(c1044910dBm);
                }
            }
            CommentViewDelegate commentViewDelegate2 = this.LJIIIZ;
            if (commentViewDelegate2 != null && (commentRVModule = commentViewDelegate2.l) != null && (fragmentActivity2 = this.LIZ) != null) {
                C1050390dKc c1050390dKcLIZ = C1063240dfL.LIZ(fragmentActivity2);
                AObjectS162S0100000_24 aObjectS162S0100000_24 = new AObjectS162S0100000_24(commentRVModule, 34);
                c1050390dKcLIZ.getClass();
                c1050390dKcLIZ.q.observe(fragmentActivity2, aObjectS162S0100000_24);
            }
        }
    }

    public C1047180dFR(int i, Fragment fragment, FragmentActivity fragmentActivity) {
        C1318760kJT c1318760kJTYk1;
        Lifecycle lifecycle;
        this.LIZ = fragmentActivity;
        this.LIZIZ = fragment;
        this.LIZJ = i;
        EventBusWrapper.register(this);
        if (fragmentActivity != null) {
            if (i == 0) {
                this.LJI = new C1047230dFW(fragmentActivity, fragment);
            } else if (i == 1) {
                this.LJII = new C1047240dFX(fragmentActivity, fragment);
            } else if (i == 3) {
                this.LJIIIIZZ = new C1047270dFa(fragmentActivity, fragment);
            }
        }
        if (fragment != null) {
            c1318760kJTYk1 = C1318760kJT.Yk1(ViewModelProviders.of(fragment), fragment);
        } else {
            Intrinsics.checkNotNull(fragmentActivity);
            c1318760kJTYk1 = C1318760kJT.Yk1(ViewModelProviders.of(fragmentActivity), fragmentActivity);
            Intrinsics.checkNotNullExpressionValue(c1318760kJTYk1, "let(...)");
        }
        LIZIZ().D = c1318760kJTYk1;
        if (fragmentActivity != null && (lifecycle = fragmentActivity.getLifecycle()) != null) {
            lifecycle.addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0dFj
                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_DESTROY) {
                        onDestroy();
                    }
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                public final void onDestroy() {
                    C1047180dFR c1047180dFR = this.a;
                    c1047180dFR.getClass();
                    EventBusWrapper.unregister(c1047180dFR);
                    if (c1047180dFR.LJI != null) {
                        C1040250d4G.LIZ = null;
                    }
                }
            });
        }
    }

    public final void LJII(int i, Comment comment, boolean z) {
        CommentRVModule commentRVModule;
        int iCoerceAtLeast;
        CommentViewDelegate commentViewDelegate = this.LJIIIZ;
        if (commentViewDelegate != null && (commentRVModule = commentViewDelegate.l) != null) {
            if (z && comment == null) {
                return;
            }
            if (z) {
                RecyclerView.ViewHolder viewHolderLIZLLL = commentRVModule.LIZLLL(comment, false);
                if (!commentRVModule.LJ.dl1()) {
                    CommentRVModule.LJIIJ(viewHolderLIZLLL, true);
                }
                Rect rectLIZ = C0MF9.LIZ(viewHolderLIZLLL);
                if (rectLIZ != null) {
                    int[] iArr = new int[2];
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(commentRVModule.LIZ, iArr);
                    iCoerceAtLeast = rectLIZ.top - RangesKt___RangesKt.coerceAtLeast(iArr[1], 0);
                    int iCoerceAtLeast2 = RangesKt___RangesKt.coerceAtLeast(0, (commentRVModule.LIZ.computeVerticalScrollRange() - commentRVModule.LIZ.computeVerticalScrollOffset()) - commentRVModule.LIZ.getHeight());
                    if (iCoerceAtLeast > iCoerceAtLeast2) {
                        commentRVModule.LIZ.animate().translationY(iCoerceAtLeast2 - iCoerceAtLeast).setDuration(300L).start();
                        iCoerceAtLeast = iCoerceAtLeast2;
                    }
                } else {
                    iCoerceAtLeast = 0;
                }
                commentRVModule.LJII = iCoerceAtLeast;
            } else {
                commentRVModule.LIZ.animate().translationY(0.0f).setDuration(300L).start();
                iCoerceAtLeast = -commentRVModule.LJII;
                commentRVModule.LJII = 0;
                if (!commentRVModule.LJ.dl1()) {
                    CommentRVModule.LJIIJ(commentRVModule.LIZLLL(comment, false), false);
                }
            }
            commentRVModule.LIZ.smoothScrollBy(0, iCoerceAtLeast + i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00be A[PHI: r1
      0x00be: PHI (r1v6 boolean) = (r1v4 boolean), (r1v9 boolean) binds: [B:74:0x013c, B:52:0x00bd] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0142  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(java.lang.Exception r14, int r15, com.ss.android.ugc.aweme.comment.model.Comment r16, boolean r17) {
        /*
            Method dump skipped, instructions count: 334
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1047180dFR.LIZJ(java.lang.Exception, int, com.ss.android.ugc.aweme.comment.model.Comment, boolean):void");
    }
}
