package X;

import android.content.res.Configuration;
import android.view.View;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolder;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchMobParam;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchParam;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YLZ, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YLZ extends AbsSearchViewHolder implements C0YHP, ICommonSearchViewHolder {
    public static final /* synthetic */ int h = 0;

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolder
    public final void LJLZ(String layoutType, int i, SearchAggregateCommodity commodity) {
        Intrinsics.checkNotNullParameter(commodity, "commodity");
        Intrinsics.checkNotNullParameter(layoutType, "layoutType");
    }

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolder
    public final boolean LLLLLLZZ(String str) {
        return false;
    }

    @Override // X.C0YHP, android.content.ComponentCallbacks
    public final /* synthetic */ void onLowMemory() {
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
    public C0YLZ(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        UIUtils.getScreenWidth(itemView.getContext());
        C0YHO.d.LIZ(this);
    }

    @Override // X.C0YHP, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        C0YHO.d.getClass();
        C0YHO c0yho = C0YHO.d;
        this.itemView.setVisibility(8);
    }
}
