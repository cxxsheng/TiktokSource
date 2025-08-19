package X;

import com.ss.android.ugc.aweme.discover.commodity.holder.anniex.ECCommodityDynamicCard;
import com.ss.android.ugc.aweme.search.common.bean.ECViewHolderParam;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicCardContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Yor, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C889900Yor extends ECCommodityDynamicCard {
    public static final /* synthetic */ int r = 0;

    @Override // com.ss.android.ugc.aweme.discover.commodity.holder.anniex.ECCommodityDynamicCard, com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolder
    public final boolean LLLLLLZZ(String str) {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.holder.anniex.ECCommodityDynamicCard
    public final void x2() {
        this.itemView.setTag("need_decoration_for_single_lynx_card");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C889900Yor(DynamicCardContext cardContext, ECViewHolderParam eCViewHolderParam) {
        super(cardContext, eCViewHolderParam);
        Intrinsics.checkNotNullParameter(cardContext, "cardContext");
    }
}
