package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.emoji.store.store.BannerViewPager;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vLX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public abstract class AbstractC1742880vLX<T, VH extends RecyclerView.ViewHolder> extends RecyclerView.Adapter<VH> {
    public final List<T> a = new ArrayList();
    public boolean b;
    public BannerViewPager c;

    public abstract C1742860vLV LLLLIL(View view, ViewGroup viewGroup);

    public abstract int LLLLJI();

    public abstract void LLLLL(RecyclerView.ViewHolder viewHolder, Object obj);

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        if (this.b && ((ArrayList) this.a).size() > 1) {
            return LivePhotoEditExperiments.DEFAULT;
        }
        return ((ArrayList) this.a).size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final VH onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), LLLLJI(), parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return LLLLIL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, parent);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(VH holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        int size = ((ArrayList) this.a).size();
        if (size >= 2 && this.b) {
            i %= size;
        }
        Object obj = ((ArrayList) this.a).get(i);
        ((ArrayList) this.a).size();
        LLLLL(holder, obj);
    }
}
