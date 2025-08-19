package X;

import Y.AConsumerS111S0100000_24;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.base.api.exceptions.server.TwiceVerifyApiServerException;
import com.ss.android.ugc.aweme.comment.commentlist.CanDismissRecommendGifTouchArea;
import com.ss.android.ugc.aweme.comment.input.InputContent;
import com.ss.android.ugc.aweme.comment.model.AudioCommentPlayStateModel;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentEvaluateData;
import com.ss.android.ugc.aweme.comment.model.CommentItemViewState;
import com.ss.android.ugc.aweme.comment.model.CommentResponse;
import com.ss.android.ugc.aweme.comment.model.GifEmoji;
import com.ss.android.ugc.aweme.comment.model.MultiReplyCommentResp;
import com.ss.android.ugc.aweme.comment.param.CommentPublishParameters;
import com.ss.android.ugc.aweme.comment.presenter.CommentBuryPresenter;
import com.ss.android.ugc.aweme.comment.presenter.CommentDeletePresenter;
import com.ss.android.ugc.aweme.comment.presenter.CommentDiggPresenter;
import com.ss.android.ugc.aweme.comment.presenter.CommentPublishPresenter;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.services.CommentDependService;
import com.ss.android.ugc.aweme.services.CommentDependServiceImpl;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS27S0310000_24;
import kotlin.jvm.internal.ALambdaS497S0200000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0dKc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1050390dKc extends ViewModel {
    public static final /* synthetic */ int x = 0;
    public CommentPublishPresenter a;
    public CommentDiggPresenter b;
    public CommentBuryPresenter c;
    public CommentDeletePresenter d;
    public InterfaceC1050410dKe e;
    public InterfaceC1052390dNq f;
    public InterfaceC1050870dLO g;
    public InterfaceC1052380dNp h;
    public Pair<? extends Comment, Integer> j;
    public final MutableLiveData<Pair<String, Integer>> n;
    public final MutableLiveData<Integer> o;
    public final MutableLiveData<C1053400dPT> p;
    public final MutableLiveData<Pair<Integer, CommentItemViewState>> q;
    public final MutableLiveData<Boolean> r;
    public final MutableLiveData<Boolean> s;

    /* renamed from: t, reason: collision with root package name */
    public final NextLiveData<Boolean> f2857t;
    public final Map<String, C2352671GwQ<GifEmoji>> u;
    public boolean v;
    public final Map<String, Set<String>> w;
    public final MutableLiveData<Pair<Comment, Integer>> i = new MutableLiveData<>();
    public final MutableLiveData<AudioCommentPlayStateModel> k = new MutableLiveData<>();
    public final C1069040doh<Boolean> l = new C1069040doh<>();

    /* renamed from: m, reason: collision with root package name */
    public final NextLiveData<Boolean> f2856m = new NextLiveData<>();

    public C1050390dKc() {
        new MutableLiveData();
        new MutableLiveData();
        this.n = new MutableLiveData<>();
        new MutableLiveData();
        new MutableLiveData();
        this.o = new MutableLiveData<>();
        this.p = new MutableLiveData<>();
        this.q = new MutableLiveData<>();
        this.r = new MutableLiveData<>();
        this.s = new MutableLiveData<>();
        this.f2857t = new NextLiveData<>();
        this.u = new LinkedHashMap();
        new MutableLiveData(-1);
        this.w = new LinkedHashMap();
        CanDismissRecommendGifTouchArea canDismissRecommendGifTouchArea = CanDismissRecommendGifTouchArea.CANNOT_DISMISS;
        new Pair(0, 0);
        new LinkedHashMap();
    }

    public final void Yk1(String aid) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("clear aweme emoji list ");
        sb.append(aid);
        ALog.d("gif_recommend_panel_show", StringBuilderCache.release(sb));
        this.u.remove(aid);
    }

    public final void Zk1(Comment comment, Integer num) {
        this.i.setValue(new Pair<>(comment, num));
        this.j = this.i.getValue();
    }

    public final void al1(final FragmentActivity activity, final CommentPublishParameters param, final boolean z, InterfaceC1050410dKe interfaceC1050410dKe) {
        boolean z2;
        InputContent inputContent;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(param, "param");
        if (!NetworkUtils.isNetworkAvailable(activity)) {
            C1052230dNa.LIZ("publish network not available");
            if (interfaceC1050410dKe != null) {
                interfaceC1050410dKe.LIZ(new IllegalStateException(activity.getString(R.string.network_unavailable)));
                return;
            }
            return;
        }
        String str = param.a;
        if (str != null && str.length() > 100) {
            if (interfaceC1050410dKe != null) {
                interfaceC1050410dKe.LIZ(new IllegalArgumentException(activity.getString(R.string.__res_0x7f110d33)));
                return;
            }
            return;
        }
        int i = 1;
        if (param.u && (inputContent = param.y) != null && inputContent.LJ != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (TextUtils.isEmpty(StringsKt__StringsKt.trim((CharSequence) String.valueOf(str)).toString()) && !z2) {
            if (interfaceC1050410dKe != null) {
                interfaceC1050410dKe.LIZ(new IllegalArgumentException(activity.getString(R.string.__res_0x7f1115f5)));
                return;
            }
            return;
        }
        this.e = interfaceC1050410dKe;
        CommentPublishPresenter commentPublishPresenter = this.a;
        if (commentPublishPresenter == null) {
            commentPublishPresenter = new CommentPublishPresenter();
            this.a = commentPublishPresenter;
            commentPublishPresenter.LJJ(new InterfaceC1049770dJc(this) { // from class: X.0dKd
                public final /* synthetic */ C1050390dKc b;

                @Override // X.InterfaceC1049770dJc
                public final /* synthetic */ void By0(Exception exc, Map map) {
                }

                @Override // X.InterfaceC1049770dJc
                public final /* synthetic */ void JA0(Map map) {
                }

                @Override // X.InterfaceC1049770dJc
                public final /* synthetic */ void LLJJLIIIJLLLLLLLZ(int i2, String str2) {
                }

                @Override // X.InterfaceC1049770dJc
                public final /* synthetic */ void Zd1(CommentEvaluateData commentEvaluateData) {
                }

                @Override // X.InterfaceC1049770dJc
                public final /* synthetic */ void o8(long j) {
                }

                @Override // X.InterfaceC1049770dJc
                public final /* synthetic */ void qu0(MultiReplyCommentResp multiReplyCommentResp, CommentPublishParameters commentPublishParameters) {
                }

                @Override // X.InterfaceC1049770dJc
                public final /* synthetic */ void tI0(List list) {
                }

                @Override // X.InterfaceC1049770dJc
                public final void Sg0(Comment comment) {
                    InterfaceC1050410dKe interfaceC1050410dKe2 = this.b.e;
                    if (interfaceC1050410dKe2 != null) {
                        interfaceC1050410dKe2.LIZJ();
                    }
                }

                @Override // X.InterfaceC1049770dJc
                public final void dG(CommentResponse commentResponse) {
                    Comment comment = commentResponse.comment;
                    InterfaceC1050410dKe interfaceC1050410dKe2 = this.b.e;
                    if (interfaceC1050410dKe2 != null) {
                        interfaceC1050410dKe2.LIZIZ();
                    }
                    if (comment != null) {
                        EventBusWrapper.post(new C1051100dLl(3, new Object[]{comment.getAwemeId(), comment.m814clone()}));
                    }
                    this.b.Zk1(comment, null);
                }

                @Override // X.InterfaceC1049770dJc
                public final void lf1(CommentResponse commentResponse, CommentPublishParameters commentPublishParameters) {
                    Comment comment;
                    CommentRoot<?> commentRoot;
                    if (commentResponse != null && (comment = commentResponse.comment) != null) {
                        if (commentPublishParameters != null) {
                            commentRoot = commentPublishParameters.w;
                        } else {
                            commentRoot = null;
                        }
                        new C1045480dCh(comment, commentRoot, 4);
                    }
                }

                @Override // X.InterfaceC1049770dJc
                public final void XZ(Comment comment, Exception exc) {
                    if (exc instanceof TwiceVerifyApiServerException) {
                        CommentDependService.Companion.getClass();
                        CommentDependService commentDependServiceCreateCommentDependServicebyMonsterPlugin = CommentDependServiceImpl.createCommentDependServicebyMonsterPlugin(false);
                        FragmentActivity fragmentActivity = activity;
                        String decisionConfig = ((TwiceVerifyApiServerException) exc).getDecisionConfig();
                        if (decisionConfig == null) {
                            decisionConfig = "";
                        }
                        commentDependServiceCreateCommentDependServicebyMonsterPlugin.openDoubleCheck(fragmentActivity, decisionConfig).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS111S0100000_24(new ALambdaS27S0310000_24(this.b, activity, param, z, 1), 22), new AConsumerS111S0100000_24(new ALambdaS497S0200000_24(this.b, comment, 64), 22));
                        return;
                    }
                    InterfaceC1050410dKe interfaceC1050410dKe2 = this.b.e;
                    if (interfaceC1050410dKe2 == null) {
                        return;
                    }
                    interfaceC1050410dKe2.LIZ(exc);
                }

                {
                    this.b = this;
                }
            });
        }
        if (z) {
            i = 2;
        }
        commentPublishPresenter.e = i;
        commentPublishPresenter.LJJJJLL(param);
    }
}
