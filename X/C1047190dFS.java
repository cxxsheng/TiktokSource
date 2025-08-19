package X;

import Y.ASListenerS8S0200000_24;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.CommentListReplyDataFetchHelper;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.refactor.CommentListPanelUiModule;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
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
import com.ss.android.ugc.aweme.comment.viewmodel.CommentColorViewModel;
import com.ss.android.ugc.aweme.replytree.replylist.viewmodel.ReplyTreeFetchDataHelper;
import com.ss.android.ugc.aweme.utils.FpsMonitorFactory;
import com.ss.android.ugc.aweme.views.FpsRecyclerView;
import com.ss.android.ugc.aweme.views.WrapLinearLayoutManager;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dFS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1047190dFS extends CommentListPanelUiModule<C1039190d2Y> implements InterfaceC1512505pI {
    public final C1047690dGG k;
    public final C1045850dDI l;

    /* renamed from: m, reason: collision with root package name */
    public ReplyTreeFetchDataHelper f2848m;

    @Override // com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.refactor.CommentListPanelUiModule, X.InterfaceC1039160d2V
    public final RecyclerView getRecyclerView() {
        return this.i;
    }

    @Override // X.InterfaceC1512505pI
    public final void loadMore() {
        ReplyTreeFetchDataHelper replyTreeFetchDataHelper = this.f2848m;
        if (replyTreeFetchDataHelper != null) {
            replyTreeFetchDataHelper.loadMore();
        }
    }

    @Override // com.ss.android.ugc.aweme.arch.ui2.UIModule
    public final void LJIL() {
        InterfaceC1044830dBe interfaceC1044830dBeLJJIJ;
        InterfaceC1043310d9C interfaceC1043310d9CLJJIIZI = LJJIIZI();
        VideoCommentPageParam videoCommentPageParam = null;
        if (interfaceC1043310d9CLJJIIZI != null) {
            interfaceC1043310d9CLJJIIZI.Zi0(null, this.f);
        }
        InterfaceC1043310d9C interfaceC1043310d9CLJJIIZI2 = LJJIIZI();
        if (interfaceC1043310d9CLJJIIZI2 != null) {
            interfaceC1043310d9CLJJIIZI2.initAction();
        }
        CommentRoot<?> commentRoot = this.k.d;
        if (commentRoot != null && (interfaceC1044830dBeLJJIJ = LJJIJ()) != null) {
            C1045850dDI c1045850dDI = this.l;
            if (c1045850dDI != null) {
                videoCommentPageParam = c1045850dDI.b;
            }
            interfaceC1044830dBeLJJIJ.K10(commentRoot, videoCommentPageParam, this, null, this.f, LJJIIJ().H);
        }
    }

    @Override // com.ss.android.ugc.aweme.arch.ui2.UIModule
    public final void LJJII(View rootView) {
        FpsRecyclerView fpsRecyclerView;
        CommentRoot<?> commentRoot;
        int i;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        super.LJJII(rootView);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.v1l);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.i = recyclerView;
        VideoCommentPageParam videoCommentPageParam = null;
        if (recyclerView instanceof FpsRecyclerView) {
            fpsRecyclerView = (FpsRecyclerView) recyclerView;
        } else {
            fpsRecyclerView = null;
        }
        if (fpsRecyclerView != null) {
            fpsRecyclerView.setLabel("comment_list");
        }
        FpsMonitorFactory.Companion.create("comment_list").startRecyclerView(this.i);
        WrapLinearLayoutManager wrapLinearLayoutManager = new WrapLinearLayoutManager(this.e);
        RecyclerView recyclerView2 = this.i;
        if (recyclerView2 != null) {
            recyclerView2.setLayoutManager(wrapLinearLayoutManager);
        }
        recyclerView.addOnScrollListener(new ASListenerS8S0200000_24(wrapLinearLayoutManager, this, 8));
        A1(this.k.d);
        LJJIJIL(this.k.h, false);
        VM vm = this.a;
        InterfaceC1056560dUZ interfaceC1056560dUZ = new InterfaceC1056560dUZ() { // from class: X.0dFh
            @Override // X.InterfaceC1056560dUZ
            public void onEventReceive(C08TW event) {
                Intrinsics.checkNotNullParameter(event, "event");
                if (event instanceof C1047950dGg) {
                    C1047950dGg c1047950dGg = (C1047950dGg) event;
                    this.LIZ.LJJIJIL(c1047950dGg.LIZ, c1047950dGg.LIZIZ);
                } else {
                    if (!(event instanceof C1047940dGf)) {
                        return;
                    }
                    this.LIZ.A1(((C1047940dGf) event).LIZ);
                }
            }
        };
        vm.getClass();
        vm.e = interfaceC1056560dUZ;
        this.f2848m = new ReplyTreeFetchDataHelper(this.e, this.f, this.l);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new CommentListActionListener(this.e, this.f));
        arrayList.add(new C1037990d0c(this.e, this.f));
        C1046790dEo c1046790dEo = new C1046790dEo(this.e, this.f);
        arrayList.add(c1046790dEo);
        arrayList.add(new C1047350dFi(this.e, this.f));
        arrayList.add(new CommentListOnReplyButtonClickListener(this.e, this.f));
        arrayList.add(new CommentListOnReplyCollapseListener(this.e, this.f));
        arrayList.add(new CommentListOnRetryListener(this.e, this.f, this.j));
        arrayList.add(new CommentListOnLongPressToTriggerSearchListener(this.e, this.f));
        arrayList.add(new C1043630d9i(this.e, this.f));
        arrayList.add(new C1047400dFn(this.f));
        CommentListDiggListener commentListDiggListener = new CommentListDiggListener(this.e, this.f);
        arrayList.add(new CommentListLongPressAndShareListener(this.e, this.f, this.j));
        arrayList.add(new CommentListOnImageAndAvatarClickListener(this.e, this.f, commentListDiggListener, c1046790dEo, this.j));
        arrayList.add(new CommentListOnDeleteListener(this.e, this.f));
        arrayList.add(commentListDiggListener);
        arrayList.add(new CommentListBuryListener(this.e, this.f));
        LJJIIJ().H = new C644350P9a(arrayList);
        new CommentListReplyDataFetchHelper(this.e, this.f);
        new C1045000dBv(this.e, this.f);
        MutableLiveData<CommentRoot<?>> mutableLiveData = LJJIIJ().a;
        C1045850dDI c1045850dDI = this.l;
        if (c1045850dDI != null) {
            commentRoot = c1045850dDI.a;
        } else {
            commentRoot = null;
        }
        mutableLiveData.setValue(commentRoot);
        MutableLiveData<VideoCommentPageParam> mutableLiveData2 = LJJIIJ().b;
        C1045850dDI c1045850dDI2 = this.l;
        if (c1045850dDI2 != null) {
            videoCommentPageParam = c1045850dDI2.b;
        }
        mutableLiveData2.setValue(videoCommentPageParam);
        MutableLiveData<C1044910dBm> mutableLiveData3 = LJJIIJ().e;
        C1044910dBm c1044910dBm = new C1044910dBm();
        if (((CommentColorViewModel) this.h.getValue()).al1()) {
            i = R.color.__res_0x7f060198;
        } else if (((CommentColorViewModel) this.h.getValue()).Zk1()) {
            i = R.color.__res_0x7f060097;
        } else {
            i = R.color.TextReverse3;
        }
        c1044910dBm.LIZ = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.e, i));
        c1044910dBm.LIZIZ = this.e.getString(R.string.__res_0x7f11166d);
        mutableLiveData3.setValue(c1044910dBm);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1047190dFS(C1047690dGG cmtContext, C1039190d2Y vm) {
        super(cmtContext.b, cmtContext.e, vm);
        Intrinsics.checkNotNullParameter(cmtContext, "cmtContext");
        Intrinsics.checkNotNullParameter(vm, "vm");
        this.k = cmtContext;
        this.l = C1042830d8Q.LIZIZ(this.e);
    }
}
