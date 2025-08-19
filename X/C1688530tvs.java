package X;

import android.view.View;
import androidx.appcompat.widget.AppCompatSeekBar;
import androidx.fragment.app.Fragment;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.projectscreen_api.api.ICastService;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tvs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1688530tvs extends LandscapeFragmentBasePresenter {
    public AppCompatSeekBar u;
    public LandscapeFeedItem v;
    public final C094F w;
    public final ICastService x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1688530tvs(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        ICastService.Companion companion = ICastService.LIZ;
        this.w = companion.getInstance().getViewModel();
        this.x = companion.getInstance();
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
    public final void LLLFZ(View view, QModel qModel) {
        C094F c094f;
        C20848816bT c20848816bTLJIIJ;
        Intrinsics.checkNotNullParameter(view, "view");
        LandscapeFeedItem landscapeFeedItemLLFZ = LLFZ();
        if (landscapeFeedItemLLFZ == null) {
            return;
        }
        this.v = landscapeFeedItemLLFZ;
        AppCompatSeekBar appCompatSeekBar = (AppCompatSeekBar) view;
        this.u = appCompatSeekBar;
        LandscapeFeedItem landscapeFeedItem = null;
        appCompatSeekBar.setThumb(null);
        AppCompatSeekBar appCompatSeekBar2 = this.u;
        if (appCompatSeekBar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("seekBar");
            appCompatSeekBar2 = null;
        }
        AhaUtil.Companion.getClass();
        appCompatSeekBar2.setProgressDrawable(C829940WaL.LIZIZ(getQContext().context(), R.drawable.__res_0x7f08446f));
        LLJZIJLIL().b.observe(getQContext().lifecycleOwner(), new C509930JsS(new ALambdaS917S0100000_33(this, 351)));
        LLJZIJLIL().P0.observe(getQContext().lifecycleOwner(), new C509930JsS(new ALambdaS917S0100000_33(this, 352)));
        LLJZIJLIL().r.observe(getQContext().lifecycleOwner(), new C509930JsS(new ALambdaS917S0100000_33(this, 353)));
        ICastService iCastService = this.x;
        LandscapeFeedItem landscapeFeedItem2 = this.v;
        if (landscapeFeedItem2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("feedModel");
        } else {
            landscapeFeedItem = landscapeFeedItem2;
        }
        if (iCastService.LJIIJ(landscapeFeedItem.getAweme(), LLJZ().y1, true) && (c094f = this.w) != null && (c20848816bTLJIIJ = c094f.LJIIJ()) != null) {
            c20848816bTLJIIJ.observe(getQContext().lifecycleOwner(), new C509930JsS(new ALambdaS917S0100000_33(this, 354)));
        }
    }
}
