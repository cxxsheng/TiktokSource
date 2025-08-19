package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.model.HotSearchItem;
import com.ss.android.ugc.aweme.hotspot.viewmodel.HotSpotMainViewModel;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aRU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C939330aRU extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final HotSpotMainViewModel a;
    public List<? extends HotSearchItem> b;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List<? extends HotSearchItem> list = this.b;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    public C939330aRU(HotSpotMainViewModel viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.a = viewModel;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        HotSearchItem hotSearchItem;
        Intrinsics.checkNotNullParameter(holder, "holder");
        C939320aRT c939320aRT = (C939320aRT) holder;
        List<? extends HotSearchItem> list = this.b;
        if (list != null && (hotSearchItem = list.get(i)) != null) {
            c939320aRT.b = hotSearchItem;
            c939320aRT.a.setText(hotSearchItem.getWord());
        } else {
            c939320aRT.getClass();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        int i2 = C939320aRT.c;
        HotSpotMainViewModel viewModel = this.a;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d15d4, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C939320aRT(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, viewModel);
    }
}
