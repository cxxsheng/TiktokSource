package X;

import Y.ACListenerS3S0400000_4;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.longervideo.landscape.viewmodel.LandscapeActivityVM;
import com.ss.android.ugc.aweme.longervideo.service.LongerVideoProxyService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.099c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C23669099c extends QPresenter {
    public LandscapeFeedItem a;
    public boolean b;

    public C23669099c(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        Intrinsics.checkNotNull(qModel, "null cannot be cast to non-null type com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem");
        this.a = (LandscapeFeedItem) qModel;
        View view = getView();
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.ss.android.ugc.aweme.longervideo.landscape.view.MPItemView");
        AbstractC2228708hW abstractC2228708hW = (AbstractC2228708hW) view;
        LandscapeActivityVM landscapeActivityVM = (LandscapeActivityVM) getQContext().vmOfActivity(LandscapeActivityVM.class);
        C20150213m5 c20150213m5LJFF = LongerVideoProxyService.landscapeService().LJFF();
        boolean zLIZ = c20150213m5LJFF.LIZ();
        this.b = zLIZ;
        abstractC2228708hW.LIZ(zLIZ);
        getQuery().clickListener(new ACListenerS3S0400000_4(c20150213m5LJFF, this, abstractC2228708hW, landscapeActivityVM, 11));
    }
}
