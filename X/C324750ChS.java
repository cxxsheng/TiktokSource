package X;

import Y.ACListenerS16S0200000_2;
import android.content.Context;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.ECFrescoHelper;
import com.bytedance.android.shopping.anchorv3.guessulike.model.FeedbackItem;
import com.bytedance.android.shopping.anchorv3.guessulike.model.ItemStyle;
import com.bytedance.android.shopping.anchorv3.view.AnchorV3GuessULikeFeedbackView$initFeedbackRV$itemClickCB$1;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ChS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C324750ChS extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final Context a;
    public List<FeedbackItem> b;
    public final Function3<String, Integer, String, Unit> c;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.b.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new C324760ChT(PluginResourcesKt.inflate(PluginResourcesKt.pluginContext(this.a, true), R.layout.__res_0x7f0d0d2f, parent, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        C324760ChT c324760ChT;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if ((holder instanceof C324760ChT) && (c324760ChT = (C324760ChT) holder) != null) {
            FeedbackItem vo = this.b.get(i);
            Function3<String, Integer, String, Unit> itemClickCB = this.c;
            Intrinsics.checkNotNullParameter(vo, "vo");
            Intrinsics.checkNotNullParameter(itemClickCB, "itemClickCB");
            ItemStyle itemStyle = vo.getItemStyle();
            if (itemStyle != null) {
                int i2 = C324770ChU.LIZ[itemStyle.ordinal()];
                if (i2 != 1) {
                    if (i2 != 2) {
                        if (i2 == 3) {
                            c324760ChT.a.setVisibility(8);
                            c324760ChT.b.setVisibility(8);
                            c324760ChT.c.setVisibility(8);
                            c324760ChT.d.setVisibility(0);
                            c324760ChT.e.setVisibility(8);
                            c324760ChT.d.setText(vo.getText());
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c324760ChT.itemView, new ACListenerS16S0200000_2(itemClickCB, vo, OpenOptimizeTakePhotoMaxH.OPTION_H));
                            return;
                        }
                        return;
                    }
                    c324760ChT.b.setVisibility(0);
                    c324760ChT.c.setVisibility(0);
                    c324760ChT.d.setVisibility(8);
                    c324760ChT.a.setActualImageResource(R.drawable.__res_0x7f08194f);
                    c324760ChT.a.setVisibility(0);
                    c324760ChT.e.setVisibility(0);
                    c324760ChT.b.setText(C333640Cvn.LIZJ(R.string.__res_0x7f112776));
                    c324760ChT.c.setText(vo.getText());
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c324760ChT.itemView, new ACListenerS16S0200000_2(itemClickCB, vo, 1279));
                    return;
                }
                c324760ChT.a.setVisibility(0);
                c324760ChT.b.setVisibility(0);
                c324760ChT.c.setVisibility(8);
                c324760ChT.d.setVisibility(8);
                c324760ChT.e.setVisibility(8);
                ECFrescoHelper.bindImage(c324760ChT.a, vo.getIcon());
                c324760ChT.b.setText(vo.getText());
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c324760ChT.itemView, new ACListenerS16S0200000_2(itemClickCB, vo, 1278));
            }
        }
    }

    public C324750ChS(Context context, List data, AnchorV3GuessULikeFeedbackView$initFeedbackRV$itemClickCB$1 itemClickCB) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(itemClickCB, "itemClickCB");
        this.a = context;
        this.b = data;
        this.c = itemClickCB;
    }
}
