package X;

import android.view.View;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardType;
import com.bytedance.locallife.aweme.groupon.container.api.model.GrouponColumn;
import com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder;
import com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bg4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C986810bg4 extends C986830bg6 {
    @Override // X.C986830bg6, com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
    public final boolean isMeetCondition(C2Model c2Model) {
        if ((c2Model instanceof NearbyC2CardData) && C986890bgC.LIZ((NearbyC2CardData) c2Model) == NearbyC2CardType.DIAMOND_FULL_CARD) {
            return true;
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C986810bg4(C985910bec vhContext, C985670beE sizeConfig) {
        super(vhContext, sizeConfig);
        Intrinsics.checkNotNullParameter(vhContext, "vhContext");
        Intrinsics.checkNotNullParameter(sizeConfig, "sizeConfig");
    }

    @Override // X.C986830bg6, X.AbstractC988210biK
    public final C2ItemViewHolder LIZLLL(View itemView, AbsCard mDisplayListener) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(mDisplayListener, "mDisplayListener");
        return new C986880bgB(mDisplayListener, itemView, this.e, this.f, GrouponColumn.FULL.getValue());
    }
}
