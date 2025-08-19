package X;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.service.model.BdpPoiInfo;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08OM, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08OM extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final Function1<? super BdpPoiInfo, Unit> a;
    public final int b;
    public final int c;
    public boolean d;
    public String e;
    public BdpPoiInfo f;
    public List<? extends BdpPoiInfo> g;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        if (this.d) {
            return 1;
        }
        return this.g.size();
    }

    public C08OM(Function1<? super BdpPoiInfo, Unit> selectPoiChangeListener) {
        Intrinsics.checkNotNullParameter(selectPoiChangeListener, "selectPoiChangeListener");
        this.a = selectPoiChangeListener;
        this.b = 3;
        this.c = 4;
        this.e = "";
        this.g = new ArrayList();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        if (this.d) {
            return this.c;
        }
        if (i < this.g.size()) {
            return this.b;
        }
        return this.c;
    }

    public final void setPoiInfoList(List<? extends BdpPoiInfo> value) {
        boolean z;
        Intrinsics.checkNotNullParameter(value, "value");
        this.g = value;
        if (value.isEmpty() && !TextUtils.isEmpty(this.e)) {
            z = true;
        } else {
            z = false;
        }
        this.d = z;
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(final ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i == this.b) {
            return new C08OL(this, parent);
        }
        if (i == this.c) {
            return new RecyclerView.ViewHolder(parent) { // from class: X.08ON
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d257b, parent, false));
                    Intrinsics.checkNotNullParameter(parent, "parent");
                }
            };
        }
        return new RecyclerView.ViewHolder(parent) { // from class: X.08ON
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d257b, parent, false));
                Intrinsics.checkNotNullParameter(parent, "parent");
            }
        };
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof C08OL) {
            C08OL c08ol = (C08OL) holder;
            BdpPoiInfo bdpPoiInfo = this.g.get(i);
            c08ol.a = bdpPoiInfo;
            if (bdpPoiInfo != null) {
                C08OM c08om = c08ol.b;
                View view = c08ol.itemView;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nk8).setVisibility(8);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nk7).setVisibility(8);
                ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nk9)).setVisibility(4);
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nk__res_0x7f0a5b3f);
                String poiName = bdpPoiInfo.poiName;
                Intrinsics.checkNotNullExpressionValue(poiName, "poiName");
                textView.setText(C08OL.h2(poiName, c08om.e));
                TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nk6);
                String poiAddress = bdpPoiInfo.poiAddress;
                Intrinsics.checkNotNullExpressionValue(poiAddress, "poiAddress");
                textView2.setText(C08OL.h2(poiAddress, c08om.e));
            }
        }
    }
}
