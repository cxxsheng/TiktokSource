package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.ktv.common.model.bean.TuningEffectItem;
import com.bytedance.android.live.ktv.common.ordersong.theme.KtvOrderSongThemeManager;
import com.bytedance.android.live.ktv.common.tuningpanel.tuningeffect.view.TuningEffectViewHolder;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PfS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C654750PfS extends RecyclerView.Adapter<TuningEffectViewHolder> {
    public final InterfaceC654770PfU a;
    public final boolean b;
    public final List<TuningEffectItem> c;
    public final List<TuningEffectItem> d;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.c).size();
    }

    public final int LLLLIL(TuningEffectItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        Iterator it = ((ArrayList) this.c).iterator();
        int i = 0;
        while (it.hasNext()) {
            if (!Intrinsics.areEqual(((TuningEffectItem) it.next()).getName(), item.getName())) {
                i++;
            } else {
                return i;
            }
        }
        return -1;
    }

    public C654750PfS(C654720PfP tuningEffectCallback, boolean z) {
        Intrinsics.checkNotNullParameter(tuningEffectCallback, "tuningEffectCallback");
        this.a = tuningEffectCallback;
        this.b = z;
        this.c = new ArrayList();
        this.d = new ArrayList();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        TextView textView;
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d3cd4, parent, false);
        if (this.b && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._1h6_res_0x7f0ab306)) != null) {
            textView.setTextSize(14.0f);
        }
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "apply(...)");
        return new TuningEffectViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.a);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        float f;
        TuningEffectViewHolder viewHolder2 = (TuningEffectViewHolder) viewHolder;
        Intrinsics.checkNotNullParameter(viewHolder2, "viewHolder");
        TuningEffectItem item = (TuningEffectItem) ((ArrayList) this.c).get(i);
        viewHolder2.getClass();
        Intrinsics.checkNotNullParameter(item, "item");
        viewHolder2.e = item;
        TextView textView = (TextView) viewHolder2.d.getValue();
        if (textView != null) {
            textView.setText(item.getTitle());
        }
        if (item.isSelected()) {
            View view = (View) viewHolder2.b.getValue();
            if (view != null) {
                view.setVisibility(0);
            }
            HSImageView hSImageViewH2 = viewHolder2.h2();
            if (hSImageViewH2 != null) {
                hSImageViewH2.setAlpha(1.0f);
            }
        } else {
            View view2 = (View) viewHolder2.b.getValue();
            if (view2 != null) {
                view2.setVisibility(8);
            }
            HSImageView hSImageViewH22 = viewHolder2.h2();
            if (hSImageViewH22 != null) {
                TuningEffectItem tuningEffectItem = viewHolder2.e;
                if (tuningEffectItem != null && tuningEffectItem.isDummy()) {
                    f = 1.0f;
                } else {
                    f = 0.5f;
                }
                hSImageViewH22.setAlpha(f);
            }
        }
        HSImageView hSImageViewH23 = viewHolder2.h2();
        if (hSImageViewH23 != null) {
            hSImageViewH23.setAlpha(1.0f);
        }
        if (item.isDummy()) {
            ImageLoader.LIZIZ(viewHolder2.h2(), KtvOrderSongThemeManager.LIZ(KtvOrderSongThemeManager.LJIJJ));
        } else {
            ImageLoader.LJFF(viewHolder2.h2(), item.getIcon());
        }
    }
}
