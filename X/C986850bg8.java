package X;

import android.view.View;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardType;
import com.bytedance.locallife.aweme.groupon.container.api.model.GrouponColumn;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder;
import com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bg8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public class C986850bg8 extends AbstractC988190biI {
    public final C985910bec e;

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
    public final int layoutId() {
        return R.layout.__res_0x7f0d2699;
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
    public final void onBindData(C2Model c2Model, C2ItemViewHolder c2ItemViewHolder) {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C986850bg8(C985910bec vhContext) {
        super(vhContext.LIZJ, vhContext.LIZLLL);
        Intrinsics.checkNotNullParameter(vhContext, "vhContext");
        this.e = vhContext;
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
    public boolean isMeetCondition(C2Model c2Model) {
        if ((c2Model instanceof NearbyC2CardData) && C986890bgC.LIZ((NearbyC2CardData) c2Model) == NearbyC2CardType.LYNX_CARD) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC988210biK
    public C2ItemViewHolder LIZLLL(View itemView, AbsCard mDisplayListener) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(mDisplayListener, "mDisplayListener");
        return new C991940boL(mDisplayListener, itemView, this.e, GrouponColumn.DUAL.getValue());
    }
}
