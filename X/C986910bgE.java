package X;

import android.view.View;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardType;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.UiConfig;
import com.ss.android.ugc.aweme.bizmodule.c2feed.feed.presenter.NearbyC2ActivityLivePresenter;
import com.ss.android.ugc.aweme.bizmodule.c2feed.feed.presenter.NearbyC2LiveCommonPresenter;
import com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder;
import com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bgE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C986910bgE extends AbstractC988190biI {
    public final C985910bec e;

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
    @Deprecated(message = "Use presenter")
    public final void onBindData(C2Model c2Model, C2ItemViewHolder c2ItemViewHolder) {
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
    public final int layoutId() {
        Integer activityLiveCardStyle;
        C787670UoM.LIZ.getClass();
        UiConfig uiConfigLIZ = C787670UoM.LIZ();
        if (uiConfigLIZ != null && (activityLiveCardStyle = uiConfigLIZ.getActivityLiveCardStyle()) != null) {
            if (activityLiveCardStyle.intValue() == 1) {
                return R.layout.__res_0x7f0d267b;
            }
            if (activityLiveCardStyle.intValue() == 2) {
                return R.layout.__res_0x7f0d267d;
            }
            return R.layout.__res_0x7f0d267c;
        }
        return R.layout.__res_0x7f0d267c;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C986910bgE(C985910bec vhContext) {
        super(vhContext.LIZJ, vhContext.LIZLLL);
        Intrinsics.checkNotNullParameter(vhContext, "vhContext");
        this.e = vhContext;
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
    public final boolean isMeetCondition(C2Model c2Model) {
        if ((c2Model instanceof NearbyC2CardData) && C986890bgC.LIZ((NearbyC2CardData) c2Model) == NearbyC2CardType.LIVE_ACTIVITY_CARD) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC988210biK
    public final C2ItemViewHolder LIZLLL(final View itemView, final AbsCard mDisplayListener) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(mDisplayListener, "mDisplayListener");
        final C985910bec c985910bec = this.e;
        return new AbstractC996870bwI(itemView, c985910bec, mDisplayListener) { // from class: X.0bwQ
            @Override // X.AbstractC996870bwI, X.AbstractC988070bi6
            public final void o2(C988080bi7 group) {
                Intrinsics.checkNotNullParameter(group, "group");
                super.o2(group);
                group.LIZLLL(new NearbyC2ActivityLivePresenter(this));
                NearbyC2LiveCommonPresenter nearbyC2LiveCommonPresenter = new NearbyC2LiveCommonPresenter(this, this);
                this.r = nearbyC2LiveCommonPresenter;
                group.LIZLLL(nearbyC2LiveCommonPresenter);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(itemView, c985910bec, mDisplayListener);
                Intrinsics.checkNotNullParameter(c985910bec, "vhContext");
                Intrinsics.checkNotNullParameter(mDisplayListener, "displayListener");
                Intrinsics.checkNotNullParameter(itemView, "itemView");
            }
        };
    }
}
