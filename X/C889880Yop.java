package X;

import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.discover.commodity.ISearchCommodityAdapter;
import com.ss.android.ugc.aweme.discover.commodity.holder.lynx.SearchCommodityLynxViewHolder;
import com.ss.android.ugc.aweme.discover.lynx.delegate.BulletWrapperView;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.SearchBackgroundConfig;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "will be remove, use AnnieX")
/* renamed from: X.0Yop, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C889880Yop extends SearchCommodityLynxViewHolder implements InterfaceC872890Y6a {
    public static final /* synthetic */ int Z = 0;
    public final RecyclerView S;
    public final String T;
    public InterfaceC861170Xjc U;
    public SearchBackgroundConfig V;
    public final AbstractC1023460cdB<?, ?> W;

    /* renamed from: X, reason: collision with root package name */
    public final ISearchCommodityAdapter f2636X;

    /* renamed from: Y, reason: collision with root package name */
    public final View f2637Y;

    public C889880Yop() {
        throw null;
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.holder.lynx.SearchCommodityLynxViewHolder, com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolder
    public final boolean LLLLLLZZ(String str) {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.holder.lynx.SearchCommodityLynxViewHolder
    public final RecyclerView A2() {
        return this.S;
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.holder.lynx.SearchCommodityLynxViewHolder, X.InterfaceC888890YnE
    public final InterfaceC861170Xjc E0() {
        return this.U;
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.holder.lynx.SearchCommodityLynxViewHolder, X.InterfaceC892700YtN
    public final AbstractC1023460cdB<?, ?> getModel() {
        return this.W;
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.holder.lynx.SearchCommodityLynxViewHolder, X.InterfaceC892700YtN
    public final SearchBackgroundConfig getSearchBgConfig() {
        return this.V;
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.holder.lynx.SearchCommodityLynxViewHolder
    public final ISearchCommodityAdapter v2() {
        return this.f2636X;
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.holder.lynx.SearchCommodityLynxViewHolder
    public final String x2() {
        return this.T;
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.holder.lynx.SearchCommodityLynxViewHolder
    public final View z2() {
        return this.f2637Y;
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.holder.lynx.SearchCommodityLynxViewHolder
    public final void F2() {
        this.itemView.setTag("need_decoration_for_single_lynx_card");
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.holder.lynx.SearchCommodityLynxViewHolder, X.InterfaceC888890YnE
    public final void LLJILLL(InterfaceC861170Xjc interfaceC861170Xjc) {
        this.U = null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C889880Yop(RecyclerView recyclerView, BulletWrapperView itemView, String str, a0 a0Var, AbstractC1023460cdB abstractC1023460cdB, ISearchCommodityAdapter iSearchCommodityAdapter, View view, Fragment fragment, boolean z) {
        super(recyclerView, itemView, str, null, null, abstractC1023460cdB, iSearchCommodityAdapter, view, fragment, z);
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.S = recyclerView;
        this.T = str;
        this.U = null;
        this.V = null;
        this.W = abstractC1023460cdB;
        this.f2636X = iSearchCommodityAdapter;
        this.f2637Y = view;
        this.C = false;
    }
}
