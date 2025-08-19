package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.dependence.beauty.utils.ImageUrlModel;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0csL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1032860csL extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final List<C1032870csM> a;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.a).size();
    }

    public C1032860csL(List models) {
        Intrinsics.checkNotNullParameter(models, "models");
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        arrayList.addAll(models);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d35f8, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C1032830csI(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        int i2;
        float f;
        Intrinsics.checkNotNullParameter(holder, "holder");
        C1032870csM c1032870csM = (C1032870csM) ((ArrayList) this.a).get(i);
        C1032830csI c1032830csI = (C1032830csI) holder;
        SmartImageView smartImageView = c1032830csI.a;
        ImageUrlModel imageUrlModel = c1032870csM.c;
        if (imageUrlModel != null) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(imageUrlModel);
            lightenImageRequestBuilderLoad.placeholder(c1032870csM.b);
            lightenImageRequestBuilderLoad.into(smartImageView);
            lightenImageRequestBuilderLoad.display();
        } else {
            smartImageView.setImageResource(c1032870csM.b);
        }
        if (c1032870csM.d) {
            i2 = 255;
        } else {
            i2 = NitaOptAB.OPEN_ALL;
        }
        smartImageView.setImageAlpha(i2);
        TextView textView = c1032830csI.b;
        View itemView = holder.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        if (c1032870csM.d) {
            f = 1.0f;
        } else {
            f = 0.49803922f;
        }
        textView.setAlpha(f);
        if (c1032870csM.g <= 0) {
            textView.setVisibility(8);
            itemView.setContentDescription(null);
        } else {
            textView.setVisibility(0);
            textView.setText(c1032870csM.g);
            itemView.setContentDescription(itemView.getContext().getText(c1032870csM.g));
        }
    }
}
