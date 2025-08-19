package X;

import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.commentfeed.CommentFeedFragment;
import com.ss.android.ugc.aweme.commentfeed.uimodule.fragment.CommentFeedMaskUIModule;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cxN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1035980cxN extends AbstractC1035410cwS implements InterfaceC1036400cy3 {
    @Override // X.AbstractC1035870cxC
    public final boolean Y() {
        return true;
    }

    @Override // X.AbstractC1035870cxC
    public final Class<? extends QUIModule> U() {
        return CommentFeedMaskUIModule.class;
    }

    @Override // X.InterfaceC1036400cy3
    public final int LJII() {
        MutableLiveData<Integer> mutableLiveData;
        Integer value;
        C1036530cyG c1036530cyGV = V();
        if (c1036530cyGV != null && (mutableLiveData = c1036530cyGV.u) != null && (value = mutableLiveData.getValue()) != null) {
            return value.intValue();
        }
        return 0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1035980cxN(CommentFeedFragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    public static boolean e0(String repoName) {
        C1061010dbk c1061010dbk = new C1061010dbk();
        Intrinsics.checkNotNullParameter(repoName, "repoName");
        c1061010dbk.LIZ = repoName;
        c1061010dbk.LIZJ(1);
        C1061020dbl.LIZ(c1061010dbk.LIZIZ());
        return C1061020dbl.LJII(repoName);
    }

    @Override // X.AbstractC1035410cwS, X.AbstractC1035870cxC, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        super.onBind(qModel);
        C1035830cx8 c1035830cx8 = this.d;
        if (c1035830cx8 != null && !c1035830cx8.LJIL) {
            return;
        }
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("guide_in_image_inflow_", 1);
        int i = kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.getInt("show_frequency", 0);
        if (i % 3 == 0) {
            MapModeKtxKt.runOnUiThread(this, 120L, new ALambdaS855S0100000_24(this, 409));
        }
        if (i > 9998) {
            kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeInt("show_frequency", 0);
        } else {
            kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeInt("show_frequency", i + 1);
        }
    }
}
