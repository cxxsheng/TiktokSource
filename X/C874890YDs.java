package X;

import Y.ACListenerS0S0310000_2;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.model.SearchCommodityAwemeExtra;
import com.ss.android.ugc.aweme.discover.model.SearchCommodityAwemeExtraImage;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YDs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C874890YDs extends RecyclerView.Adapter<C874900YDt> {
    public final List<SearchCommodityAwemeExtra> a = new ArrayList();
    public boolean b;
    public Function1<? super SearchCommodityAwemeExtra, Unit> c;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.a).size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        int i2 = C874900YDt.e;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d317d, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C874900YDt(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int i2;
        SearchCommodityAwemeExtraImage searchCommodityAwemeExtraImage;
        C874900YDt holder = (C874900YDt) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        List<SearchCommodityAwemeExtra> data = this.a;
        ArrayList arrayList = (ArrayList) data;
        boolean z = true;
        if (i != arrayList.size() - 1 || !this.b) {
            z = false;
        }
        Function1<? super SearchCommodityAwemeExtra, Unit> function1 = this.c;
        holder.getClass();
        Intrinsics.checkNotNullParameter(data, "data");
        holder.d = function1;
        SearchCommodityAwemeExtra searchCommodityAwemeExtra = (SearchCommodityAwemeExtra) arrayList.get(i);
        if (searchCommodityAwemeExtra != null) {
            View view = holder.a;
            int i3 = 8;
            if (z) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            view.setVisibility(i2);
            View view2 = holder.b;
            if (z) {
                i3 = 0;
            }
            view2.setVisibility(i3);
            List<SearchCommodityAwemeExtraImage> elasticImages = searchCommodityAwemeExtra.getElasticImages();
            if (elasticImages != null && (searchCommodityAwemeExtraImage = elasticImages.get(0)) != null) {
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new C2226908hE(searchCommodityAwemeExtraImage.getUri(), searchCommodityAwemeExtraImage.getUrlList()));
                int i4 = C874900YDt.e;
                lightenImageRequestBuilderLoad.resize(i4, i4);
                lightenImageRequestBuilderLoad.into(holder.c);
                lightenImageRequestBuilderLoad.display();
            }
            holder.itemView.setContentDescription(searchCommodityAwemeExtra.getTitle());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new ACListenerS0S0310000_2(searchCommodityAwemeExtra, function1, z, arrayList, 2));
        }
    }
}
