package X;

import Y.ACallableS126S0200000_33;
import Y.AObjectS170S0100000_33;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import bolts.Task;
import com.bytedance.android.ug.Log;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent;
import com.ss.android.ugc.aweme.commercialize.ab.AdQuickSlideExpII;
import com.ss.android.ugc.aweme.commercialize.feed.CommonFeedComponentEnum;
import com.ss.android.ugc.aweme.commercialize.pitaya.ab.PTYTaskComponentSelectAB;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tXE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1673250tXE extends BaseAdFeedComponent {
    public FeedItemFragmentVM A;
    public AObjectS170S0100000_33 B;

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent
    public final InterfaceC944310aZW LJJL() {
        return CommonFeedComponentEnum.CommonPTYTaskComponent;
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJJL() {
        super.LJJJJJL();
        if (((Boolean) PTYTaskComponentSelectAB.LIZ.getValue()).booleanValue()) {
            return;
        }
        LJJLIIIJJIZ();
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJL() {
        FeedItemFragmentVM feedItemFragmentVM;
        QArchLiveData<Boolean> qArchLiveData;
        super.LJJJJL();
        AObjectS170S0100000_33 aObjectS170S0100000_33 = this.B;
        if (aObjectS170S0100000_33 != null && (feedItemFragmentVM = this.A) != null && (qArchLiveData = feedItemFragmentVM.C3) != null) {
            qArchLiveData.removeObserver(aObjectS170S0100000_33);
        }
    }

    public final void LJJLIIIJJIZ() {
        IFeedViewHolder iFeedViewHolder;
        VideoItemParams videoItemParams;
        InterfaceC1659530tB6 interfaceC1659530tB6;
        IFeedDataContext iFeedDataContextFeedDataContext;
        if (!AdQuickSlideExpII.LIZ()) {
            return;
        }
        Object objLIZIZ = this.a.LIZIZ();
        if ((objLIZIZ instanceof IFeedViewHolder) && (iFeedViewHolder = (IFeedViewHolder) objLIZIZ) != null && (videoItemParams = iFeedViewHolder.getVideoItemParams()) != null && (interfaceC1659530tB6 = videoItemParams.mFeedContext) != null && (iFeedDataContextFeedDataContext = interfaceC1659530tB6.feedDataContext()) != null) {
            Task.callInBackground(new ACallableS126S0200000_33(iFeedDataContextFeedDataContext, this, 1));
        } else {
            Log.d("BaseAdFeedComponent", "on bind feed context is null");
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJIJLIJ() {
        Fragment fragment;
        FeedItemFragmentVM feedItemFragmentVM;
        QArchLiveData<Boolean> qArchLiveData;
        super.LJJIJLIJ();
        if (((Boolean) PTYTaskComponentSelectAB.LIZ.getValue()).booleanValue() && (fragment = this.a.getFragment()) != null) {
            Fragment fragment2 = this.a.getFragment();
            ActivityResultCaller fragment3 = this.a.getFragment();
            Intrinsics.checkNotNull(fragment3, "null cannot be cast to non-null type com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner");
            ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(fragment2, ((QViewModelOwner) fragment3).getFactory(), true);
            if (viewModelProviderLIZ != null) {
                feedItemFragmentVM = (FeedItemFragmentVM) viewModelProviderLIZ.get(FeedItemFragmentVM.class);
            } else {
                feedItemFragmentVM = null;
            }
            this.A = feedItemFragmentVM;
            AObjectS170S0100000_33 aObjectS170S0100000_33 = new AObjectS170S0100000_33(this, 117);
            this.B = aObjectS170S0100000_33;
            if (feedItemFragmentVM != null && (qArchLiveData = feedItemFragmentVM.C3) != null) {
                qArchLiveData.observe(fragment, aObjectS170S0100000_33);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1673250tXE(C146D provider) {
        super(provider);
        Intrinsics.checkNotNullParameter(provider, "provider");
    }

    public static boolean LJJLIIIJL(int i, List list) {
        boolean z;
        if (i < list.size() && ((Aweme) list.get(i)).isAd() && !((Aweme) list.get(i)).isLive()) {
            z = true;
        } else {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("should predict: index: ");
        sb.append(i);
        sb.append(", should predict: ");
        sb.append(z);
        Log.d("BaseAdFeedComponent", StringBuilderCache.release(sb));
        return z;
    }
}
