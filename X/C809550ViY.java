package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.ALambdaS293S0300000_19;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* renamed from: X.0ViY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C809550ViY extends FeedKtAsyncPresenter {
    public View q;
    public TextView r;
    public TextView s;

    /* renamed from: t, reason: collision with root package name */
    public View f2341t;
    public RecyclerView u;
    public View v;
    public C793040Ux1 w;
    public final List<C793050Ux2> x;
    public final C08F0 y;

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJ() {
        EventBusWrapper.unregister(this);
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.08F0] */
    public C809550ViY() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C793050Ux2(R.drawable.__res_0x7f081523, R.drawable.__res_0x7f081524, "好评", "5"));
        arrayList.add(new C793050Ux2(R.drawable.__res_0x7f081525, R.drawable.__res_0x7f081526, "中评", "3"));
        arrayList.add(new C793050Ux2(R.drawable.__res_0x7f081521, R.drawable.__res_0x7f081522, "差评", ProfileManager.VERSION));
        this.x = arrayList;
        this.y = new AnimatorListenerAdapter() { // from class: X.08F0
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                String aid;
                Intrinsics.checkNotNullParameter(animation, "animation");
                if (!this.a.LJJIZ().feedItemFragment.isDetached()) {
                    QContext qContext = this.a.getQContext();
                    C1025120cfr feedItemFragment = this.a.LJJIZ().feedItemFragment;
                    Intrinsics.checkNotNullExpressionValue(feedItemFragment, "feedItemFragment");
                    QLiveData<String> qLiveData = ((FeedItemFragmentVM) qContext.vmOfFragment(FeedItemFragmentVM.class, feedItemFragment)).P2;
                    Aweme awemeLJJIJLIJ = this.a.LJJIJLIJ();
                    if (awemeLJJIJLIJ == null || (aid = awemeLJJIJLIJ.getAid()) == null) {
                        aid = "";
                    }
                    qLiveData.setValue(aid);
                }
            }
        };
    }

    public final void LJJJJLI() {
        String aid;
        FragmentActivity activity = LJJIZ().feedItemFragment.getActivity();
        if (activity == null) {
            return;
        }
        Aweme aweme = ((C20168413p1) ViewModelProviders.of(activity).get(C20168413p1.class)).b;
        String aid2 = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        if (awemeLJJIJLIJ != null) {
            aid2 = awemeLJJIJLIJ.getAid();
        }
        if (!Intrinsics.areEqual(aid, aid2)) {
            return;
        }
        getQuery().LJJ(new ALambdaS850S0100000_19(this, 477));
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJI(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        QContext qContext = getQContext();
        C1025120cfr feedItemFragment = LJJIZ().feedItemFragment;
        Intrinsics.checkNotNullExpressionValue(feedItemFragment, "feedItemFragment");
        QLiveData<Boolean> qLiveData = ((FeedItemFragmentVM) qContext.vmOfFragment(FeedItemFragmentVM.class, feedItemFragment)).y2;
        C1025120cfr feedItemFragment2 = LJJIZ().feedItemFragment;
        Intrinsics.checkNotNullExpressionValue(feedItemFragment2, "feedItemFragment");
        qLiveData.observe(feedItemFragment2, new AbstractC1321470kNq<Boolean>() { // from class: X.0ViZ
            @Override // X.AbstractC1321470kNq
            public final void LIZ(Boolean bool) {
                if (bool.booleanValue()) {
                    C809550ViY c809550ViY = this.a;
                    c809550ViY.getQuery().LJJ(new ALambdaS850S0100000_19(c809550ViY, 478));
                }
            }
        });
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onCommentPostEvent(C318790CUw c318790CUw) {
        String str;
        String strLIZ = C405210Fnw.LIZ(LJJIJLIJ());
        if (strLIZ != null && strLIZ.length() > 0 && c318790CUw != null && (str = c318790CUw.LIZ) != null && str.equals(strLIZ)) {
            LJJJJLI();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJIL(View view, QModel qModel) {
        Intrinsics.checkNotNullParameter(view, "view");
        EventBusWrapper.register(this);
        FragmentActivity activity = LJJIZ().feedItemFragment.getActivity();
        if (activity == null) {
            return;
        }
        getQuery().LJJ(new ALambdaS293S0300000_19(this, qModel, activity, 10));
    }
}
