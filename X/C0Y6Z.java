package X;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Y6Z, reason: invalid class name */
/* loaded from: classes15.dex */
public abstract class C0Y6Z extends RecyclerView.ViewHolder implements InterfaceC877010YLw, InterfaceC869950Xxm, View.OnAttachStateChangeListener, InterfaceC872890Y6a {
    public ItemMobParam a;
    public Aweme b;
    public SearchResultParam c;

    @Override // X.InterfaceC877010YLw
    public final void LJJIL() {
    }

    @Override // X.InterfaceC877010YLw
    public final View getItemView() {
        return null;
    }

    public abstract void h2(SearchAggregateCommodity searchAggregateCommodity, int i);

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
    }

    @Override // X.InterfaceC869950Xxm
    public final ItemMobParam LJJJIL() {
        ItemMobParam itemMobParam = this.a;
        if (itemMobParam == null) {
            ItemMobParam.LJLIL.getClass();
            return new ItemMobParam();
        }
        return itemMobParam;
    }

    public final Context getContext() {
        Context context = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return context;
    }

    @Override // X.InterfaceC869950Xxm
    public final void LJJII(ItemMobParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        this.a = param;
    }

    @Override // X.InterfaceC877010YLw
    public final void LLIILII(SearchResultParam searchResultParam) {
        Intrinsics.checkNotNullParameter(searchResultParam, "searchResultParam");
        this.c = searchResultParam;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0Y6Z(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        itemView.addOnAttachStateChangeListener(this);
    }

    @Override // X.InterfaceC877010YLw
    public final void LJLZ(String str, int i, SearchAggregateCommodity searchAggregateCommodity) {
        Intrinsics.checkNotNullParameter(searchAggregateCommodity, "searchAggregateCommodity");
        this.b = searchAggregateCommodity.getAweme();
        h2(searchAggregateCommodity, i);
    }
}
