package X;

import Y.ACListenerS10S0101000_6;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.pdp.headimage.vo.ItemInfoType;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cVO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1018630cVO extends RecyclerView.Adapter<AbstractC1018640cVP> {
    public List<C1018670cVS> a;
    public C1018590cVK b;
    public C0B6A c;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        return this.a.get(i).LJFF();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
        AbstractC1018640cVP holder = (AbstractC1018640cVP) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        holder.onViewAttachedToWindow();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder viewHolder) {
        AbstractC1018640cVP holder = (AbstractC1018640cVP) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewDetachedFromWindow(holder);
        holder.onDetachedFromWindow();
    }

    public C1018630cVO(int i) {
        List<C1018670cVS> itemInfoList = CollectionsKt__CollectionsKt.emptyList();
        Intrinsics.checkNotNullParameter(itemInfoList, "itemInfoList");
        this.a = itemInfoList;
        this.b = null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        AbstractC1018640cVP holder = (AbstractC1018640cVP) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        C1018670cVS c1018670cVS = this.a.get(i);
        C1018590cVK c1018590cVK = this.b;
        if (c1018590cVK == null) {
            c1018590cVK = new C1018590cVK();
        }
        holder.h2(c1018670cVS, c1018590cVK);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new ACListenerS10S0101000_6(this, i, 14));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i == ItemInfoType.RATE.getType()) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2199, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "from(parent.context).inf…rate_item, parent, false)");
            return new C1018560cVH(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.b);
        }
        if (i == ItemInfoType.VIDEO.getType()) {
            final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d219e, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "from(parent.context).inf…ideo_item, parent, false)");
            return new AbstractC1018640cVP(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2) { // from class: X.0cVL
                public final SmartImageView a;
                public final SmartImageView b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
                    Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "itemView");
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, R.id.image_view);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "itemView.findViewById(R.id.image_view)");
                    SmartImageView smartImageView = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                    this.a = smartImageView;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, R.id.icon);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "itemView.findViewById(R.id.icon)");
                    this.b = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                    ViewGroup.LayoutParams layoutParams = smartImageView.getLayoutParams();
                    layoutParams.height = C305480BrT.LIZJ();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView, layoutParams);
                }

                @Override // X.AbstractC1018640cVP
                public final void h2(C1018670cVS itemInfo, C1018590cVK contextData) {
                    String strLIZ;
                    Intrinsics.checkNotNullParameter(itemInfo, "itemInfo");
                    Intrinsics.checkNotNullParameter(contextData, "contextData");
                    C409080FuB c409080FuBLIZIZ = itemInfo.LIZIZ().LIZIZ();
                    if (c409080FuBLIZIZ != null) {
                        strLIZ = c409080FuBLIZIZ.LIZ();
                    } else {
                        strLIZ = null;
                    }
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load((Object) strLIZ);
                    lightenImageRequestBuilderLoad.intoImageView(this.a);
                    lightenImageRequestBuilderLoad.display();
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load("https://lf3-static.bytednsdoc.com/obj/eden-cn/zljybvzly_lcpahu_lmps_shjvs/ljhwZthlaukjlkulzlp/img/video_play_anchor.png");
                    lightenImageRequestBuilderLoad2.intoImageView(this.b);
                    lightenImageRequestBuilderLoad2.display();
                }
            };
        }
        final View onCreateViewHolder$lambda$0 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2198, parent, false);
        Integer num = (Integer) HostServiceUtilsKt.LJIJJ().LIZJ("goodsdetail_head_image_fmp_invalid", Integer.TYPE, 0);
        if (num != null && num.intValue() == 2) {
            Intrinsics.checkNotNullExpressionValue(onCreateViewHolder$lambda$0, "onCreateViewHolder$lambda$0");
            onCreateViewHolder$lambda$0.setTag(C1907580zdB.LIZIZ, Boolean.TRUE);
        }
        Intrinsics.checkNotNullExpressionValue(onCreateViewHolder$lambda$0, "from(parent.context).inf…  }\n                    }");
        return new AbstractC1018640cVP(onCreateViewHolder$lambda$0) { // from class: X.0cVM
            public final SmartImageView a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(onCreateViewHolder$lambda$0);
                Intrinsics.checkNotNullParameter(onCreateViewHolder$lambda$0, "itemView");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(onCreateViewHolder$lambda$0, R.id.image_view);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "itemView.findViewById(R.id.image_view)");
                this.a = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            }

            @Override // X.AbstractC1018640cVP
            public final void h2(C1018670cVS itemInfo, C1018590cVK contextData) {
                String strLIZIZ;
                Intrinsics.checkNotNullParameter(itemInfo, "itemInfo");
                Intrinsics.checkNotNullParameter(contextData, "contextData");
                int iLIZ = C1018620cVN.LIZ(itemInfo, contextData);
                SmartImageView smartImageView = this.a;
                ViewGroup.LayoutParams layoutParams = smartImageView.getLayoutParams();
                layoutParams.height = iLIZ;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView, layoutParams);
                C408910Ftu c408910FtuLIZ = itemInfo.LIZIZ().LIZ();
                if (c408910FtuLIZ != null) {
                    strLIZIZ = c408910FtuLIZ.LIZIZ();
                } else {
                    strLIZIZ = null;
                }
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load((Object) strLIZIZ);
                lightenImageRequestBuilderLoad.intoImageView(this.a);
                lightenImageRequestBuilderLoad.display();
            }
        };
    }
}
