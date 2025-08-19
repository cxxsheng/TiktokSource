package X;

import Y.ACListenerS1S0201000_2;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.model.SearchCommodityAdGraphics;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04ue, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1290904ue extends RecyclerView.Adapter<C1291004uf> {
    public final List<SearchCommodityAdGraphics> a;
    public final Function2<SearchCommodityAdGraphics, Integer, Unit> b;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List<SearchCommodityAdGraphics> list = this.a;
        if (list != null) {
            int size = list.size();
            if (size > 1) {
                return size * 50;
            }
            return size;
        }
        return 0;
    }

    public C1290904ue(List list, Function2 onClick) {
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        this.a = list;
        this.b = onClick;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = View.inflate(parent.getContext(), R.layout.__res_0x7f0d2f46, null);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewInflate, new ViewGroup.LayoutParams(-1, -1));
        Intrinsics.checkNotNull(viewInflate);
        return new C1291004uf(viewInflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int size;
        String coverImgUrl;
        C1291004uf holder = (C1291004uf) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        List<SearchCommodityAdGraphics> list = this.a;
        if (list != null) {
            size = list.size();
        } else {
            size = 0;
        }
        int i2 = i % size;
        List<SearchCommodityAdGraphics> list2 = this.a;
        if (list2 != null) {
            SearchCommodityAdGraphics searchCommodityAdGraphics = list2.get(i2);
            holder.getClass();
            SmartImageView smartImageView = null;
            if (searchCommodityAdGraphics != null) {
                coverImgUrl = searchCommodityAdGraphics.getCoverImgUrl();
            } else {
                coverImgUrl = null;
            }
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load((Object) coverImgUrl);
            lightenImageRequestBuilderLoad.callerId("SearchAdCommodityBrandGoodItemViewHolder");
            View view = holder.a;
            if (view instanceof SmartImageView) {
                smartImageView = (SmartImageView) view;
            }
            lightenImageRequestBuilderLoad.into(smartImageView);
            lightenImageRequestBuilderLoad.display();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.a, new ACListenerS1S0201000_2(i2, this, list2, 15));
        }
    }
}
