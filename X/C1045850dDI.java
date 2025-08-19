package X;

import X.C03B7;
import X.C1060860dbV;
import X.C1060870dbW;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.CommentListModuleState;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.CommentListRecyclerViewModel;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentReplyButtonStruct;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.statistics.SupportedCmtTrackChainEvents;
import com.ss.android.ugc.aweme.experiment.CommentFeatureSettingsForDiggBuryChain;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS298S0300000_24;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dDI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1045850dDI extends ViewModel implements QModel {
    public static final /* synthetic */ int r = 0;
    public CommentRoot<?> a;
    public VideoCommentPageParam b;
    public CommentReplyButtonStruct c;
    public CommentListRecyclerViewModel d;
    public final MutableLiveData<String> e;
    public boolean f;
    public boolean g;
    public Long h;
    public Boolean i;
    public Comment j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public float f2847m;
    public final MutableLiveData<Long> n;
    public final MutableLiveData<String> o;
    public final MutableLiveData<Boolean> p;
    public final MutableLiveData<Boolean> q;

    @Override // com.ss.android.ugc.aweme.kiwi.model.QModel
    public final int modelType() {
        return 0;
    }

    public final boolean Yk1() {
        VideoCommentPageParam videoCommentPageParam = this.b;
        if (videoCommentPageParam != null && videoCommentPageParam.getWithStingType() != null) {
            return true;
        }
        return false;
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        CommentListRecyclerViewModel commentListRecyclerViewModel;
        AbstractC1045160dCB abstractC1045160dCB;
        super.onCleared();
        if (CommentFeatureSettingsForDiggBuryChain.LIZ() && (commentListRecyclerViewModel = this.d) != null && (abstractC1045160dCB = commentListRecyclerViewModel.h) != null) {
            abstractC1045160dCB.LIZLLL();
        }
    }

    public final void Zk1(final VideoCommentPageParam videoCommentPageParam) {
        this.b = videoCommentPageParam;
        if (videoCommentPageParam != null) {
            C1054560dRL.LIZ(videoCommentPageParam, new AbstractC1054570dRM() { // from class: com.ss.android.ugc.aweme.replytree.replylist.viewmodel.ReplyTreeModel$addTrackNode$1
                @Override // X.InterfaceC1051350dMA
                public final void nh(C03B7 params, String eventName) {
                    Intrinsics.checkNotNullParameter(params, "params");
                    Intrinsics.checkNotNullParameter(eventName, "eventName");
                    C1060860dbV c1060860dbVLIZ = C1060870dbW.LIZ(new ALambdaS298S0300000_24(params, this.a, videoCommentPageParam, 29));
                    c1060860dbVLIZ.LIZIZ = eventName;
                    c1060860dbVLIZ.LIZ(SupportedCmtTrackChainEvents.CLOSE_COMMENT);
                }
            });
        }
        CommentListRecyclerViewModel commentListRecyclerViewModel = this.d;
        if (commentListRecyclerViewModel != null) {
            commentListRecyclerViewModel.g.LJIIIIZZ = videoCommentPageParam;
        }
    }

    public C1045850dDI(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.e = new MutableLiveData<>();
        this.i = Boolean.FALSE;
        this.n = new MutableLiveData<>();
        this.o = new MutableLiveData<>();
        this.p = new MutableLiveData<>();
        this.q = new MutableLiveData<>();
        if (!C1044770dBY.LIZ) {
            CommentListModuleState commentListModuleState = new CommentListModuleState(CollectionsKt__CollectionsKt.emptyList());
            commentListModuleState.LJIIIZ = "COMMENT_REPLY_TREE";
            CommentListRecyclerViewModel commentListRecyclerViewModel = new CommentListRecyclerViewModel(commentListModuleState);
            commentListRecyclerViewModel.g.LJIJ = activity;
            this.d = commentListRecyclerViewModel;
        }
    }
}
