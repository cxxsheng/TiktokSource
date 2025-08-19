package X;

import android.view.View;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardType;
import com.bytedance.locallife.aweme.groupon.container.api.model.GrouponColumn;
import com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder;
import com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bg7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C986840bg7 extends C986850bg8 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C986840bg7(C985910bec vhContext) {
        super(vhContext);
        Intrinsics.checkNotNullParameter(vhContext, "vhContext");
    }

    @Override // X.C986850bg8, com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
    public final boolean isMeetCondition(C2Model c2Model) {
        if ((c2Model instanceof NearbyC2CardData) && C986890bgC.LIZ((NearbyC2CardData) c2Model) == NearbyC2CardType.LYNX_FULL_CARD) {
            return true;
        }
        return false;
    }

    @Override // X.C986850bg8, X.AbstractC988210biK
    public final C2ItemViewHolder LIZLLL(View itemView, AbsCard mDisplayListener) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(mDisplayListener, "mDisplayListener");
        return new C991940boL(mDisplayListener, itemView, this.e, GrouponColumn.FULL.getValue());
    }
}
