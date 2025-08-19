package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.store.sortbar.HorizonSortItemModule;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NRF, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NRF extends RecyclerView.Adapter<C0NRJ> {
    public final Fragment a;
    public List<C0NR5> b;
    public final boolean c;
    public final int d;
    public final int e;
    public final Function1<C0NR5, Unit> f;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List<C0NR5> list = this.b;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        return super.getItemViewType(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        C0NR5 c0nr5;
        C0NRJ viewHolder2 = (C0NRJ) viewHolder;
        Intrinsics.checkNotNullParameter(viewHolder2, "viewHolder");
        List<C0NR5> list = this.b;
        if (list != null) {
            c0nr5 = list.get(i);
        } else {
            c0nr5 = null;
        }
        Function1<C0NR5, Unit> function1 = this.f;
        if (c0nr5 != null) {
            c0nr5.f = function1;
            viewHolder2.a.bind(HorizonSortItemModule.class, c0nr5);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(parent, "parent");
        ShoppingAsyncInflater.Companion companion = ShoppingAsyncInflater.Companion;
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        View itemView = companion.get(context).getView(R.layout.__res_0x7f0d0f3f, parent, false);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.moe);
        int i2 = this.d;
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setPadding(i2, 0, i2, 0);
        ViewGroup.LayoutParams layoutParams2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.nj4).getLayoutParams();
        if (layoutParams2 != null) {
            int i3 = this.e;
            layoutParams2.width = i3;
            layoutParams2.height = i3;
        }
        if (!this.c && (layoutParams = itemView.getLayoutParams()) != null) {
            Integer numValueOf = Integer.valueOf(getItemCount());
            if (numValueOf.intValue() >= 3) {
                layoutParams.width = parent.getWidth() / numValueOf.intValue();
            }
        }
        int i4 = C0NRJ.b;
        Fragment fragment = this.a;
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        QUIManager qUIManager = new QUIManager();
        HorizonSortItemModule horizonSortItemModule = new HorizonSortItemModule(itemView);
        Context context2 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        C0NO8.LIZ(qUIManager, horizonSortItemModule, context2, fragment);
        return new C0NRJ(qUIManager.rootView(), qUIManager);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0NRF(Fragment fragment, List<C0NR5> list, boolean z, int i, int i2, Function1<? super C0NR5, Unit> function1) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = fragment;
        this.b = list;
        this.c = z;
        this.d = i;
        this.e = i2;
        this.f = function1;
    }
}
