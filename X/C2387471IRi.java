package X;

import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.bizmodule.ugcfeed.widget.numindicator.NearbyUgcDetailNumIndicatorView;
import com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext;
import com.ss.android.ugc.aweme.detail.extensions.ui.DetailAwemeQModel;
import com.ss.android.ugc.aweme.detail.param.DetailFeedParam;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.poi.model.NearbyHotRankAwemeExtension;
import com.ss.android.ugc.aweme.poi.model.NearbyHotRankPoiStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IRi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2387471IRi extends C0M0N implements C0M2M {
    public NearbyUgcDetailNumIndicatorView b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2387471IRi(IDetailFeedContext<DetailFeedParam> detailFeedContext) {
        super(detailFeedContext);
        Intrinsics.checkNotNullParameter(detailFeedContext, "detailFeedContext");
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedQPresenter
    public final void onFirstBind(QModel qModel) {
        super.onFirstBind(qModel);
        this.b = (NearbyUgcDetailNumIndicatorView) getQuery().find(R.id._3qt_res_0x7f0ac103).viewNullable();
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedQPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        DetailAwemeQModel detailAwemeQModel;
        Aweme aweme;
        int iIntValue;
        Integer awemeIndexInHot;
        Integer awemeTotalInHot;
        NearbyUgcDetailNumIndicatorView nearbyUgcDetailNumIndicatorView;
        Integer totalIndex;
        NearbyHotRankPoiStruct nearbyHotRankPoiStructLIZIZ;
        super.onBind(qModel);
        NearbyHotRankAwemeExtension awemeExtension = null;
        if ((qModel instanceof DetailAwemeQModel) && (detailAwemeQModel = (DetailAwemeQModel) qModel) != null && (aweme = detailAwemeQModel.getAweme()) != null) {
            NearbyUgcDetailNumIndicatorView nearbyUgcDetailNumIndicatorView2 = this.b;
            if (nearbyUgcDetailNumIndicatorView2 != null) {
                nearbyUgcDetailNumIndicatorView2.setVisibility(8);
            }
            int i = C1ACX.LIZ[C161B.LIZLLL(getFeedParam()).ordinal()];
            int iIntValue2 = 1;
            if (i != 1 && i != 2) {
                return;
            }
            NearbyHotRankPoiStruct nearbyHotRankPoiStructLIZIZ2 = C161B.LIZIZ(aweme);
            if (nearbyHotRankPoiStructLIZIZ2 != null) {
                awemeExtension = nearbyHotRankPoiStructLIZIZ2.getAwemeExtension();
            }
            NearbyHotRankPoiStruct nearbyHotRankPoiStructLIZIZ3 = C161B.LIZIZ(aweme);
            if ((nearbyHotRankPoiStructLIZIZ3 == null || nearbyHotRankPoiStructLIZIZ3.getCurrentIndex() == null || (nearbyHotRankPoiStructLIZIZ = C161B.LIZIZ(aweme)) == null || nearbyHotRankPoiStructLIZIZ.getTotalIndex() == null) && (awemeExtension == null || awemeExtension.getAwemeIndexInHot() == null || awemeExtension == null || awemeExtension.getAwemeTotalInHot() == null)) {
                return;
            }
            NearbyUgcDetailNumIndicatorView nearbyUgcDetailNumIndicatorView3 = this.b;
            if (nearbyUgcDetailNumIndicatorView3 != null) {
                nearbyUgcDetailNumIndicatorView3.setVisibility(0);
            }
            NearbyHotRankPoiStruct nearbyHotRankPoiStructLIZIZ4 = C161B.LIZIZ(aweme);
            if ((nearbyHotRankPoiStructLIZIZ4 != null && (awemeIndexInHot = nearbyHotRankPoiStructLIZIZ4.getCurrentIndex()) != null) || (awemeExtension != null && (awemeIndexInHot = awemeExtension.getAwemeIndexInHot()) != null)) {
                iIntValue = awemeIndexInHot.intValue();
            } else {
                iIntValue = 1;
            }
            NearbyHotRankPoiStruct nearbyHotRankPoiStructLIZIZ5 = C161B.LIZIZ(aweme);
            if (nearbyHotRankPoiStructLIZIZ5 != null && (totalIndex = nearbyHotRankPoiStructLIZIZ5.getTotalIndex()) != null) {
                iIntValue2 = totalIndex.intValue();
            } else if (awemeExtension != null && (awemeTotalInHot = awemeExtension.getAwemeTotalInHot()) != null) {
                iIntValue2 = awemeTotalInHot.intValue();
            }
            if (T() || (nearbyUgcDetailNumIndicatorView = this.b) == null) {
                return;
            }
            nearbyUgcDetailNumIndicatorView.LIZIZ(iIntValue, iIntValue2);
        }
    }
}
