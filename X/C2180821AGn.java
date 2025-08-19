package X;

import android.content.Context;
import android.text.TextUtils;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.ies.ugc.aweme.hangout.feed.config.FeedScene;
import com.bytedance.ies.ugc.aweme.learning.experiment.LearningFeedVideoCardExperiment;
import com.bytedance.ies.ugc.aweme.learning.feed.card.rvmanager.UnFocusableLayoutManager;
import com.bytedance.ies.ugc.aweme.learning.fragment.LearningBaseFeedFragment;
import com.bytedance.ies.ugc.aweme.learning.fragment.LearningFragmentDouyinV2;
import com.bytedance.ies.ugc.aweme.learning.model.FeedLearningResponse;
import com.bytedance.ies.ugc.aweme.learning.utils.mob.ILearningLaunchStatistics;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.event.DeleteAwemeEvent;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* renamed from: X.1AGn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2180821AGn extends C10FX {
    public final LearningBaseFeedFragment b;
    public final int c;
    public final C1AHP d;
    public RecyclerView e;
    public C1AGZ<FeedLearningResponse, C1AHU> f;
    public InterfaceC2180701AGb g;
    public final AtomicInteger h;
    public final Lazy i;
    public final Lazy j;
    public final Set<String> k;
    public C1AH3 l;

    /* renamed from: m, reason: collision with root package name */
    public final FeedScene f4559m;
    public final Lazy n;
    public final Lazy o;

    public final C1AGZ<FeedLearningResponse, C1AHU> a0() {
        C1AGZ<FeedLearningResponse, C1AHU> c1agz = this.f;
        if (c1agz != null) {
            return c1agz;
        }
        Intrinsics.throwUninitializedPropertyAccessException("feedPresenter");
        return null;
    }

    public final ILearningLaunchStatistics b0() {
        return (ILearningLaunchStatistics) this.i.getValue();
    }

    public final C1AHQ c0() {
        return (C1AHQ) this.j.getValue();
    }

    public final RecyclerView getRecyclerView() {
        RecyclerView recyclerView = this.e;
        if (recyclerView != null) {
            return recyclerView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
        return null;
    }

    @Override // X.C10FX, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        EventBusWrapper.unregister(this);
        super.onUnBind();
        this.k.clear();
    }

    @Override // X.C10FX
    public final void W() {
        RecyclerView recyclerView = (RecyclerView) getQuery().find(R.id.omc).view();
        Intrinsics.checkNotNullParameter(recyclerView, "<set-?>");
        this.e = recyclerView;
        Context context = null;
        getRecyclerView().setItemAnimator(null);
        RecyclerView recyclerView2 = getRecyclerView();
        Context context2 = new C1AKZ(getQContext().context()).LIZ;
        if (context2 != null) {
            context = context2;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("whiteThemedContext");
        }
        recyclerView2.setBackground(ContextCompat.getDrawable(context, R.drawable.__res_0x7f0841bc));
        getRecyclerView().setLayoutManager(new UnFocusableLayoutManager());
    }

    @Override // X.C10FX
    public final void X() {
        EventBusWrapper.register(this);
        this.d.c.observe(getFragment(), new C1882470yyg(new ALambdaS930S0100000_46(this, 39)));
        this.d.f4561t.observe(getFragment(), new C1882470yyg(new ALambdaS930S0100000_46(this, 37)));
        this.d.f4560m.observe(getFragment(), new C1882470yyg(new ALambdaS930S0100000_46(this, 40)));
        if ((!((ArrayList) c0().d).isEmpty()) && LearningFeedVideoCardExperiment.LIZ()) {
            getRecyclerView().addOnScrollListener((RecyclerView.OnScrollListener) this.o.getValue());
        }
        b0().LIZ();
    }

    public final void Z(Aweme aweme) {
        C1AFW<Aweme, FeedLearningResponse, C1AHU> c1afwLLLLLLZZ;
        if (this.f == null || (c1afwLLLLLLZZ = a0().LLLLLLZZ()) == null) {
            return;
        }
        C1AF4<Aweme> c1af4BeginTransaction = c1afwLLLLLLZZ.beginTransaction();
        c1af4BeginTransaction.LIZ(aweme);
        c1af4BeginTransaction.LIZJ(null);
    }

    @Subscribe
    public final void onDeleteAwemeEvent(DeleteAwemeEvent event) {
        Aweme aweme;
        Intrinsics.checkNotNullParameter(event, "event");
        if (!hasBind() || !TextUtils.equals(this.f4559m.LIZIZ, event.LIZIZ) || (aweme = event.LIZ) == null) {
            return;
        }
        if (!LearningFeedVideoCardExperiment.LIZ()) {
            Z(aweme);
        }
        int i = aweme.learningCardType;
        if (i == 0) {
            Set<String> set = this.k;
            String aid = aweme.getAid();
            if (aid == null) {
                aid = "";
            }
            set.add(aid);
            String str = this.f4559m.LIZIZ;
            String str2 = event.LIZIZ;
            Intrinsics.checkNotNullExpressionValue(str2, "getEventType(...)");
            EventBusWrapper.post(new C1327790kY2(aweme, str, str2));
            return;
        }
        if (i == 1) {
            Z(aweme);
        } else if (i == 2) {
            c0().c.postValue(aweme);
        } else {
            Z(aweme);
        }
    }

    public C2180821AGn(LearningFragmentDouyinV2 parentFragment, C1AHP viewModel) {
        Intrinsics.checkNotNullParameter(parentFragment, "parentFragment");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.b = parentFragment;
        this.c = 0;
        this.d = viewModel;
        this.h = new AtomicInteger(-1);
        this.i = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(38));
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.j = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS877S0100000_46(this, 86));
        this.k = C778850Ua8.LIZ;
        C14MB c14mb = new C14MB(FeedScene.ID.LEARNING);
        c14mb.LIZIZ = "homepage_learn";
        c14mb.LIZJ = 31;
        this.f4559m = c14mb.LIZ();
        this.n = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS877S0100000_46(this, 84));
        this.o = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS877S0100000_46(this, 85));
    }
}
