package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.closefriends.blur.GaussianBlurManager;
import com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mSl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1401400mSl extends MomentSyncPresenter {
    public C1401370mSi n;

    public C1401400mSl() {
        super(0);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    public final void bind(VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        super.bind(videoItemParams);
        Z(false);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    public final void T(VideoItemParams videoItemParams) {
        Fragment fragment;
        FragmentActivity activity;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        super.T(videoItemParams);
        if ((!hasBind() || this.n == null) && (fragment = videoItemParams.fragment) != null && (activity = fragment.getActivity()) != null) {
            this.n = C1401330mSe.LIZ(activity);
        }
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    public final void observeVM(Fragment fragment) {
        MutableLiveData<C1401350mSg> mutableLiveData;
        MutableLiveData<Integer> mutableLiveData2;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.observeVM(fragment);
        C1401370mSi c1401370mSi = this.n;
        if (c1401370mSi != null && (mutableLiveData2 = c1401370mSi.a) != null) {
            mutableLiveData2.observe(fragment, new C508170Jpc(new ALambdaS913S0100000_29(this, 202)));
        }
        C1401370mSi c1401370mSi2 = this.n;
        if (c1401370mSi2 != null && (mutableLiveData = c1401370mSi2.b) != null) {
            mutableLiveData.observe(fragment, new C508170Jpc(new ALambdaS913S0100000_29(this, 203)));
        }
    }

    public final void Z(boolean z) {
        QArchLiveData<Boolean> qArchLiveData;
        String str = GaussianBlurManager.LIZ;
        boolean zLIZLLL = GaussianBlurManager.LIZLLL(this.a.LJI);
        C1401650mTA c1401650mTA = this.a.LIZIZ;
        if (c1401650mTA == null || (qArchLiveData = c1401650mTA.g) == null || !Intrinsics.areEqual(qArchLiveData.getValue(), Boolean.valueOf(zLIZLLL))) {
            C1401650mTA c1401650mTA2 = this.a.LIZIZ;
            if (c1401650mTA2 != null) {
                c1401650mTA2.g.setValue(Boolean.valueOf(zLIZLLL));
            }
            C968603jl c968603jl = this.a.LIZJ;
            if (c968603jl != null) {
                c968603jl.e.setValue(new C969203jr(zLIZLLL, z));
            }
        }
    }
}
