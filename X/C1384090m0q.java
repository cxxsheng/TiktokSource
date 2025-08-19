package X;

import Y.AObjectS166S0100000_29;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.closefriends.browse.NewMomentBrowseRecordGuideKeva;
import com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0m0q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1384090m0q extends MomentSyncPresenter {
    public InterfaceC1402090mTs n;
    public final AObjectS166S0100000_29 o;

    public C1384090m0q() {
        AObjectS166S0100000_29 aObjectS166S0100000_29;
        super(0);
        Lazy lazy = NewMomentBrowseRecordGuideKeva.LIZ;
        String curUserId = AccountProxyService.userService().getCurUserId();
        Intrinsics.checkNotNullExpressionValue(curUserId, "getCurUserId(...)");
        if (((Keva) NewMomentBrowseRecordGuideKeva.LIZ.getValue()).getBoolean(curUserId, false)) {
            aObjectS166S0100000_29 = null;
        } else {
            aObjectS166S0100000_29 = new AObjectS166S0100000_29(this, 73);
        }
        this.o = aObjectS166S0100000_29;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    public final void bind(VideoItemParams videoItemParams) {
        AObjectS166S0100000_29 aObjectS166S0100000_29;
        C1401650mTA c1401650mTA;
        QArchLiveData<Boolean> qArchLiveData;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        super.bind(videoItemParams);
        Fragment fragment = videoItemParams.fragment;
        if (fragment != null && (aObjectS166S0100000_29 = this.o) != null && (c1401650mTA = this.a.LIZIZ) != null && (qArchLiveData = c1401650mTA.a) != null) {
            qArchLiveData.observe(fragment, aObjectS166S0100000_29);
        }
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    public final void observeVM(Fragment fragment) {
        InterfaceC1402090mTs interfaceC1402090mTsLJ;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.observeVM(fragment);
        FragmentActivity activity = fragment.getActivity();
        if (activity != null) {
            interfaceC1402090mTsLJ = C114G.LIZIZ.LJ(activity);
        } else {
            interfaceC1402090mTsLJ = null;
        }
        this.n = interfaceC1402090mTsLJ;
    }
}
