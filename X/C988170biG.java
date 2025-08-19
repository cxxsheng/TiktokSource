package X;

import android.util.Range;
import android.view.View;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardType;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.bizmodule.c2feed.feed.presenter.NearbyC2LiveCommonPresenter;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder;
import com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0biG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C988170biG extends AbstractC988200biJ {
    public final C985910bec d;

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
    public final int layoutId() {
        return R.layout.__res_0x7f0d2682;
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
    public final void onBindData(C2Model c2Model, C2ItemViewHolder c2ItemViewHolder) {
    }

    public C988170biG(C985910bec vhContext) {
        Intrinsics.checkNotNullParameter(vhContext, "vhContext");
        this.d = vhContext;
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
    public final boolean isMeetCondition(C2Model c2Model) {
        if ((c2Model instanceof NearbyC2CardData) && C986890bgC.LIZ((NearbyC2CardData) c2Model) == NearbyC2CardType.FULL_LIVE_CARD) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC988210biK
    public final C2ItemViewHolder LIZLLL(final View itemView, final AbsCard mDisplayListener) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(mDisplayListener, "mDisplayListener");
        final C985910bec c985910bec = this.d;
        return new AbstractC996870bwI(itemView, c985910bec, mDisplayListener) { // from class: X.0bwG
            @Override // X.AbstractC996870bwI, X.AbstractC988070bi6
            public final void o2(C988080bi7 group) {
                Intrinsics.checkNotNullParameter(group, "group");
                super.o2(group);
                group.LIZLLL(new C996840bwF(this));
                NearbyC2LiveCommonPresenter nearbyC2LiveCommonPresenter = new NearbyC2LiveCommonPresenter(this, this);
                this.r = nearbyC2LiveCommonPresenter;
                group.LIZLLL(nearbyC2LiveCommonPresenter);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(itemView, c985910bec, mDisplayListener);
                Intrinsics.checkNotNullParameter(mDisplayListener, "displayListener");
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                Intrinsics.checkNotNullParameter(c985910bec, "vhContext");
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard, com.ss.android.ugc.aweme.o.c2feed.core.callback.IC2DisplayListener
    public final void onCardDisplayRange(Range<Float> range, C2ItemViewHolder holder) {
        InterfaceC997150bwk interfaceC997150bwkLLJILJILJ;
        Intrinsics.checkNotNullParameter(range, "range");
        Intrinsics.checkNotNullParameter(holder, "holder");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCardDisplayRange : ");
        sb.append(range);
        sb.append(" ; position: ");
        sb.append(holder.getAdapterPosition());
        CrashlyticsWrapper.log("FullNearbyC2Card", StringBuilderCache.release(sb));
        if ((holder instanceof AbstractC988070bi6) && (interfaceC997150bwkLLJILJILJ = ((AbstractC988070bi6) holder).LLJILJILJ()) != null) {
            this.d.LIZJ.LIZJ(interfaceC997150bwkLLJILJILJ, range);
        }
    }
}
