package X;

import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.im.sdk.searchshare.adapter.SearchShareListAdapter;
import com.ss.android.ugc.aweme.im.sdk.searchshare.viewholder.VipShareViewHolder;
import com.ss.android.ugc.aweme.im.sdk.searchshare.viewmodel.SearchShareListViewModel;
import com.ss.android.ugc.aweme.im.sdk.searchshare.viewmodel.VipSearchShareFragment;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS282S0300000_8;
import kotlin.jvm.internal.ALambdaS644S0200000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* renamed from: X.0xx2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1843010xx2 extends SearchShareListAdapter {
    public final Lazy P;
    public final Function3<? super Integer, ? super Integer, ? super View, Unit> Q;

    @Override // com.ss.android.ugc.aweme.im.sdk.searchshare.adapter.SearchShareListAdapter
    public final Function3<Integer, Integer, View, Unit> LLLZLZ() {
        return this.Q;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.searchshare.adapter.SearchShareListAdapter
    public final SearchShareListViewModel LLLZZ() {
        return (SearchShareListViewModel) this.P.getValue();
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.BaseAdapter, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemCount() {
        return this.x.LIZ() + LLLLZIL();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.searchshare.adapter.SearchShareListAdapter, X.AbstractC1842950xww, X.AbstractC1843740xyD, X.AbstractC1334170kiK, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.x.LIZ() + LLLLZIL() + (this.mShowFooter ? 1 : 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1843010xx2(VipSearchShareFragment owner) {
        super(owner);
        Intrinsics.checkNotNullParameter(owner, "owner");
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(C1843290xxU.class);
        this.P = LazyKt__LazyJVMKt.lazy(new ALambdaS282S0300000_8(owner, orCreateKotlinClass, orCreateKotlinClass, 26));
        this.Q = new ALambdaS644S0200000_36(this, (LifecycleOwner) owner, 8);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.searchshare.adapter.SearchShareListAdapter, X.AbstractC1842950xww
    public final AbstractC1843000xx1 LLLZIIL(ViewGroup parent, LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(owner, "owner");
        return new VipShareViewHolder(owner, parent);
    }
}
