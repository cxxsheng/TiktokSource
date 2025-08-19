package X;

import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.comment.adapter.BaseCommentAdapter;
import com.ss.android.ugc.aweme.comment.api.ICommentItem;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.CommentListRecyclerViewModel;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentFoldTipsStruct;
import com.ss.android.ugc.aweme.comment.model.CommentListRearGuideModel;
import com.ss.android.ugc.aweme.comment.model.CommentReplyButtonStruct;
import com.ss.android.ugc.aweme.comment.model.CommentZeroPanelInfo;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.presenter.CommentFetchPresenter;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.ui.CommentViewDelegate;
import com.ss.android.ugc.aweme.comment.ui.commentlist.CommentListVM$setListRearGuideToFeedData$1;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import t.TimonTransmit;

/* renamed from: X.0d9u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1043750d9u extends ViewModel {
    public static final /* synthetic */ int L0 = 0;
    public CommentFetchPresenter C;
    public C1318760kJT D;
    public boolean E;
    public CommentViewDelegate F;
    public InterfaceC1049520dJD G;
    public C644350P9a H;
    public int H0;
    public InterfaceC2238708j8<C21629419e5> I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f2841J;
    public Comment K;
    public Comment M;

    /* renamed from: O, reason: collision with root package name */
    public int f2842O;
    public boolean P;
    public Exception Q;
    public boolean S;
    public Boolean T;
    public long U;
    public CommentZeroPanelInfo V;
    public Integer W;

    /* renamed from: X, reason: collision with root package name */
    public String f2843X;
    public Integer Z;
    public final MutableLiveData<CommentRoot<?>> a = new MutableLiveData<>();
    public final MutableLiveData<VideoCommentPageParam> b = new MutableLiveData<>();
    public final MutableLiveData<String> c = new MutableLiveData<>();
    public final MutableLiveData<C1043270d98> d = new MutableLiveData<>();
    public final MutableLiveData<C1044910dBm> e = new MutableLiveData<>();
    public final MutableLiveData<Boolean> f = new MutableLiveData<>();
    public final MutableLiveData<Boolean> g = new MutableLiveData<>();
    public final MutableLiveData<Comment> h = new MutableLiveData<>();
    public final MutableLiveData<C1040310d4M> i = new MutableLiveData<>();
    public final MutableLiveData<Comment> j = new MutableLiveData<>();
    public final MutableLiveData<Pair<CommentReplyButtonStruct, InterfaceC1045940dDR>> k = new MutableLiveData<>();
    public final MutableLiveData<CommentReplyButtonStruct> l = new MutableLiveData<>();

    /* renamed from: m, reason: collision with root package name */
    public final MutableLiveData<CommentReplyButtonStruct> f2845m = new MutableLiveData<>();
    public final MutableLiveData<Pair<CommentReplyButtonStruct, InterfaceC1045940dDR>> n = new MutableLiveData<>();
    public final MutableLiveData<Pair<CommentFoldTipsStruct, InterfaceC1043230d94>> o = new MutableLiveData<>();
    public final MutableLiveData<Integer> p = new MutableLiveData<>();
    public final MutableLiveData<Integer> q = new MutableLiveData<>();
    public final MutableLiveData<Integer> r = new MutableLiveData<>();
    public final MutableLiveData<Boolean> s = new MutableLiveData<>();

    /* renamed from: t, reason: collision with root package name */
    public final MutableLiveData<Boolean> f2846t = new MutableLiveData<>();
    public final MutableLiveData<Integer> u = new MutableLiveData<>();
    public final MutableLiveData<Integer> v = new MutableLiveData<>();
    public final MutableLiveData<Boolean> w = new MutableLiveData<>();
    public final MutableLiveData<Boolean> x = new MutableLiveData<>();
    public final MutableLiveData<Boolean> y = new MutableLiveData<>();
    public final MutableLiveData<Boolean> z = new MutableLiveData<>();
    public final MutableLiveData<Integer> A = new MutableLiveData<>();
    public final MutableLiveData<Boolean> B = new MutableLiveData<>();
    public String L = "";
    public Long N = 0L;
    public final List<String> R = new ArrayList();

    /* renamed from: Y, reason: collision with root package name */
    public final MutableStateFlow<CommentListRearGuideModel> f2844Y = StateFlowKt.MutableStateFlow(null);

    public final void bl1() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new CommentListVM$setListRearGuideToFeedData$1(this, null, null), 3, null);
    }

    public final ICommentItem Yk1(LifecycleOwner lifecycleOwner, String str) {
        CommentListRecyclerViewModel commentListRecyclerViewModel;
        if (C1044770dBY.LIZ) {
            InterfaceC1043310d9C.F2.getClass();
            InterfaceC1043310d9C interfaceC1043310d9CLIZIZ = C1043210d92.LIZIZ(lifecycleOwner);
            if (interfaceC1043310d9CLIZIZ != null) {
                return interfaceC1043310d9CLIZIZ.fw(str);
            }
            return null;
        }
        CommentViewDelegate commentViewDelegate = this.F;
        if (commentViewDelegate != null && (commentListRecyclerViewModel = commentViewDelegate.d) != null) {
            return commentListRecyclerViewModel.fw(str);
        }
        return null;
    }

    public final void Zk1(String str, Function3<Object, ? super RecyclerView.ViewHolder, ? super Integer, Unit> updateAction, LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(updateAction, "updateAction");
        al1(str, new C1032790csE(updateAction, 1), lifecycleOwner);
    }

    public final void al1(String str, final C1032790csE payLoadParam, LifecycleOwner lifecycleOwner) {
        CommentListRecyclerViewModel commentListRecyclerViewModel;
        Integer numValueOf;
        CommentViewDelegate commentViewDelegate;
        Integer numValueOf2;
        Intrinsics.checkNotNullParameter(payLoadParam, "payLoadParam");
        if (C1044770dBY.LIZ) {
            InterfaceC1043310d9C.F2.getClass();
            InterfaceC1043310d9C interfaceC1043310d9CLIZIZ = C1043210d92.LIZIZ(lifecycleOwner);
            if (interfaceC1043310d9CLIZIZ != null && (numValueOf2 = Integer.valueOf(interfaceC1043310d9CLIZIZ.L21(str))) != null) {
                InterfaceC1044810dBc.J2.getClass();
                InterfaceC1044810dBc interfaceC1044810dBc = (InterfaceC1044810dBc) C1056400dUJ.LIZ(InterfaceC1044810dBc.class, lifecycleOwner);
                if (interfaceC1044810dBc != null) {
                    interfaceC1044810dBc.Cq(numValueOf2.intValue(), payLoadParam);
                    return;
                }
                return;
            }
            return;
        }
        CommentViewDelegate commentViewDelegate2 = this.F;
        if (commentViewDelegate2 == null || (commentListRecyclerViewModel = commentViewDelegate2.d) == null || (numValueOf = Integer.valueOf(commentListRecyclerViewModel.L21(str))) == null || (commentViewDelegate = this.F) == null) {
            return;
        }
        final int iIntValue = numValueOf.intValue();
        final BaseCommentAdapter<ICommentItem> baseCommentAdapterLIZIZ = commentViewDelegate.LIZIZ();
        RecyclerView recyclerView = commentViewDelegate.c;
        if (recyclerView != null && recyclerView.isComputingLayout()) {
            TimonTransmit.android_view_View_post(commentViewDelegate.c, new Runnable() { // from class: X.0d9v
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    BaseCommentAdapter<ICommentItem> baseCommentAdapter = baseCommentAdapterLIZIZ;
                    if (baseCommentAdapter != null) {
                        baseCommentAdapter.notifyItemChanged(iIntValue, payLoadParam);
                    }
                }
            });
        } else {
            if (baseCommentAdapterLIZIZ == null) {
                return;
            }
            baseCommentAdapterLIZIZ.notifyItemChanged(iIntValue, payLoadParam);
        }
    }
}
