package X;

import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.shareplatform.root.SharePanelModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15mj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20663815mj extends SharePanelModel {
    @Override // X.C1069070dok
    public final C1069070dok LIZIZ(int i, AbstractC1069140dor channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        return this;
    }

    @Override // X.C1069070dok
    public final C1069070dok LIZJ(C1069070dok item, int i) {
        Intrinsics.checkNotNullParameter(item, "item");
        return this;
    }

    public C20663815mj() {
        super(R.layout.__res_0x7f0d2c38, new QPresenter() { // from class: X.15mo
            @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
            public final void onBind(QModel qModel) {
            }
        }, false, 4);
    }

    public final void LJIIL(SharePanelModel item) {
        Intrinsics.checkNotNullParameter(item, "item");
        super.LIZJ(item, R.id.b66);
    }

    public final void LJIILIIL(SharePanelModel item) {
        Intrinsics.checkNotNullParameter(item, "item");
        super.LIZJ(item, R.id.x5g);
    }
}
