package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.ktv.common.model.bean.TuningEffectItem;
import com.bytedance.android.live.soloktv.view.SoloKtvTuningViewHolder;
import com.ss.android.ugc.aweme.R;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PoT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C660340PoT extends RecyclerView.Adapter<SoloKtvTuningViewHolder> {
    public List<TuningEffectItem> a;
    public Function1<? super TuningEffectItem, Unit> b;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List<TuningEffectItem> list = this.a;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    public final int LLLLIL(TuningEffectItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        List<TuningEffectItem> list = this.a;
        if (list != null) {
            Iterator<TuningEffectItem> it = list.iterator();
            int i = 0;
            while (it.hasNext()) {
                if (Intrinsics.areEqual(it.next().getName(), item.getName())) {
                    return i;
                }
                i++;
            }
        }
        return -1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d3cd4, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new SoloKtvTuningViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.b);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        TuningEffectItem tuningEffectItem;
        SoloKtvTuningViewHolder holder = (SoloKtvTuningViewHolder) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        List<TuningEffectItem> list = this.a;
        if (list != null && (tuningEffectItem = (TuningEffectItem) CollectionsKt___CollectionsKt.getOrNull(list, i)) != null) {
            holder.getClass();
            holder.e = tuningEffectItem;
            holder.d.setText(tuningEffectItem.getTitle());
            if (tuningEffectItem.isSelected()) {
                holder.b.setVisibility(0);
                holder.d.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FE2C55"));
            } else {
                holder.b.setVisibility(8);
                holder.d.setTextColor(-1);
            }
            if (tuningEffectItem.isDummy()) {
                ImageLoader.LIZIZ(holder.c, R.drawable.__res_0x7f0869f9);
            } else {
                ImageLoader.LJFF(holder.c, tuningEffectItem.getIcon());
            }
        }
    }
}
