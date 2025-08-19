package X;

import Y.ACListenerS2S0201000_3;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpLoadImageOptions;
import com.bytedance.bdp.serviceapi.hostimpl.ui.BdpImageService;
import com.minigame.merge.miniapp.view.RecommendGameView;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1C7O, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1C7O extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final List<C492110JBm> a;
    public final C06UJ b;
    public final C1C64 c;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View view = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d24a0, parent, false);
        Intrinsics.checkNotNullExpressionValue(view, "view");
        return new C1C7Q(view, this.c);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        C1C7Q c1c7q;
        int iLIZIZ;
        int iLIZIZ2;
        LinearLayout.LayoutParams layoutParams;
        LinearLayout.LayoutParams layoutParams2;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if ((holder instanceof C1C7Q) && (c1c7q = (C1C7Q) holder) != null) {
            C492110JBm info = this.a.get(i);
            Intrinsics.checkNotNullParameter(info, "info");
            c1c7q.c.setText(info.LIZIZ);
            String recommendType = c1c7q.a.getRecommendType();
            Intrinsics.checkNotNullParameter(recommendType, "recommendType");
            float f = 10.0f;
            if (Intrinsics.areEqual(recommendType, "four_style_type")) {
                c1c7q.itemView.getContext();
                iLIZIZ = (int) C496360JRv.LIZIZ(RecommendGameView.g.LIZLLL);
                c1c7q.itemView.getContext();
                iLIZIZ2 = (int) C496360JRv.LIZIZ(RecommendGameView.g.LJ);
                c1c7q.c.setTextSize(2, RecommendGameView.g.LJFF);
            } else if (c1c7q.a.isLandScape()) {
                c1c7q.itemView.getContext();
                iLIZIZ = (int) C496360JRv.LIZIZ(48.0f);
                c1c7q.itemView.getContext();
                iLIZIZ2 = (int) C496360JRv.LIZIZ(56.0f);
                c1c7q.c.setTextSize(2, 9.5f);
            } else {
                c1c7q.itemView.getContext();
                iLIZIZ = (int) C496360JRv.LIZIZ(54.0f);
                c1c7q.itemView.getContext();
                iLIZIZ2 = (int) C496360JRv.LIZIZ(60.0f);
                c1c7q.c.setTextSize(2, 11.0f);
                f = 12.0f;
            }
            BdpLoadImageOptions bdpLoadImageOptions = new BdpLoadImageOptions(info.LIZJ, c1c7q.b);
            c1c7q.itemView.getContext();
            bdpLoadImageOptions.angle(C496360JRv.LIZIZ(f));
            ((BdpImageService) BdpManager.getInst().getService(BdpImageService.class)).loadImage(c1c7q.itemView.getContext(), bdpLoadImageOptions);
            ViewGroup.LayoutParams layoutParams3 = c1c7q.b.getLayoutParams();
            if ((layoutParams3 instanceof LinearLayout.LayoutParams) && (layoutParams2 = (LinearLayout.LayoutParams) layoutParams3) != null) {
                layoutParams2.width = iLIZIZ;
                layoutParams2.height = iLIZIZ;
            }
            ViewGroup.LayoutParams layoutParams4 = c1c7q.c.getLayoutParams();
            if ((layoutParams4 instanceof LinearLayout.LayoutParams) && (layoutParams = (LinearLayout.LayoutParams) layoutParams4) != null) {
                layoutParams.width = iLIZIZ2;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1c7q.itemView, new ACListenerS2S0201000_3(this, i, info, 4));
        }
    }

    public C1C7O(List dataList, C1C7R itemClickListener, RecommendGameView iRecommendView) {
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        Intrinsics.checkNotNullParameter(itemClickListener, "itemClickListener");
        Intrinsics.checkNotNullParameter(iRecommendView, "iRecommendView");
        this.a = dataList;
        this.b = itemClickListener;
        this.c = iRecommendView;
    }
}
