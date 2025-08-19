package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolder;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchMobParam;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchParam;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YPV, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YPV extends RecyclerView.ViewHolder implements ICommonSearchViewHolder {
    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolder
    public final void LJLZ(String layoutType, int i, SearchAggregateCommodity commodity) {
        Intrinsics.checkNotNullParameter(commodity, "commodity");
        Intrinsics.checkNotNullParameter(layoutType, "layoutType");
    }

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolder
    public final boolean LLLLLLZZ(String str) {
        return false;
    }

    @Override // X.InterfaceC891790Yru
    public final void onViewAttachedToWindow() {
    }

    @Override // X.InterfaceC891790Yru
    public final void onViewDetachedFromWindow() {
    }

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolder, X.InterfaceC890150YpG
    public final void setMobParam(ECSearchMobParam param, ECSearchParam eCSearchParam) {
        Intrinsics.checkNotNullParameter(param, "param");
    }

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolder
    public final void onAdapterViewRecycled() {
        ICommonSearchViewHolder.DefaultImpls.onAdapterViewRecycled(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0YPV(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
    }
}
