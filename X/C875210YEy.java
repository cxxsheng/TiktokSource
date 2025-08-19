package X;

import Y.ACListenerS16S0200000_2;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.discover.commodity.PriceTextView;
import com.ss.android.ugc.aweme.discover.model.SearchCommodityAwemeExtra;
import com.ss.android.ugc.aweme.discover.model.SearchCommodityAwemeExtraImage;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.search.SearchCommodityTagInfo;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0YEy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public class C875210YEy implements C0YFM {
    public final View LIZ;
    public final SmartImageView LIZIZ;
    public final SmartImageView LIZJ;
    public final DmtTextView LIZLLL;
    public final DmtTextView LJ;
    public final C0YF2 LJFF;

    @Override // X.C0YFM
    public final View getContainer() {
        return this.LIZ;
    }

    public C875210YEy(View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.LIZ = itemView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ejm);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LIZIZ = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.status_icon);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.LIZJ = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ej2);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.LIZLLL = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.qgn);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        PriceTextView priceTextView = (PriceTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.sfp);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        DmtTextView dmtTextView = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        this.LJ = dmtTextView;
        C0YF2 c0yf2 = new C0YF2(itemView, priceTextView, dmtTextView);
        this.LJFF = c0yf2;
        c0yf2.LJFF = 11.0f;
        c0yf2.LJI = 14.0f;
        c0yf2.LJII = 14.0f;
        priceTextView.setPricePadding(1);
    }

    @Override // X.C0YFM
    public void LIZ(Aweme aweme, final SearchCommodityAwemeExtra searchCommodityAwemeExtra, C874810YDk c874810YDk, ItemMobParam itemMobParam, Function2<? super Integer, ? super SearchCommodityAwemeExtra, Unit> onClick, Function3<? super Integer, ? super SearchCommodityAwemeExtra, ? super View, Unit> onBind) {
        C2226908hE c2226908hE;
        SearchCommodityAwemeExtraImage searchCommodityAwemeExtraImage;
        Intrinsics.checkNotNullParameter(itemMobParam, "itemMobParam");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Intrinsics.checkNotNullParameter(onBind, "onBind");
        if (searchCommodityAwemeExtra == null) {
            this.LIZ.setVisibility(8);
        } else {
            this.LIZ.setVisibility(0);
            List<SearchCommodityAwemeExtraImage> elasticImages = searchCommodityAwemeExtra.getElasticImages();
            ViewGroup.LayoutParams layoutParams = null;
            if (elasticImages != null && (searchCommodityAwemeExtraImage = (SearchCommodityAwemeExtraImage) CollectionsKt___CollectionsKt.getOrNull(elasticImages, 0)) != null) {
                c2226908hE = new C2226908hE(searchCommodityAwemeExtraImage.getUri(), searchCommodityAwemeExtraImage.getUrlList());
            } else {
                c2226908hE = null;
            }
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(c2226908hE);
            lightenImageRequestBuilderLoad.callerId("SearchLiveCommodityContainer");
            lightenImageRequestBuilderLoad.into(this.LIZIZ);
            lightenImageRequestBuilderLoad.display();
            SearchCommodityAwemeExtraImage statusIcon = searchCommodityAwemeExtra.getStatusIcon();
            if (statusIcon == null) {
                this.LIZJ.setVisibility(8);
            } else {
                SmartImageView smartImageView = this.LIZJ;
                ViewGroup.LayoutParams layoutParams2 = smartImageView.getLayoutParams();
                if (layoutParams2 != null) {
                    layoutParams2.width = (int) C938603ev.LIZ(statusIcon.getWidth());
                    layoutParams2.height = (int) C938603ev.LIZ(statusIcon.getHeight());
                    layoutParams = layoutParams2;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView, layoutParams);
                this.LIZJ.setVisibility(0);
                LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(new C2226908hE(statusIcon.getUri(), statusIcon.getUrlList()));
                lightenImageRequestBuilderLoad2.callerId("SearchLiveCommodityContainer");
                lightenImageRequestBuilderLoad2.into(this.LIZJ);
                lightenImageRequestBuilderLoad2.display();
            }
            this.LIZLLL.setText(searchCommodityAwemeExtra.getTitle());
            TimonTransmit.android_view_View_post(this.LIZLLL, new Runnable() { // from class: X.0YDw
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    List<SearchCommodityTagInfo> tagInfos = searchCommodityAwemeExtra.getTagInfos();
                    if (tagInfos != null && !tagInfos.isEmpty()) {
                        ArrayList arrayList = new ArrayList();
                        for (SearchCommodityTagInfo searchCommodityTagInfo : tagInfos) {
                            UrlModel urlModel = new UrlModel();
                            urlModel.setUrlList(CollectionsKt__CollectionsKt.mutableListOf(searchCommodityTagInfo.getIcon()));
                            arrayList.add(urlModel);
                        }
                        C834990WiU.LIZIZ(arrayList, searchCommodityAwemeExtra.getTitle(), 13.0f, this.LIZLLL.getWidth(), this.LIZLLL);
                    }
                }
            });
            C0YF2 c0yf2 = this.LJFF;
            TimonTransmit.android_view_View_post(c0yf2.LIZ, new C0YF0(c0yf2, searchCommodityAwemeExtra.getPrice(), searchCommodityAwemeExtra.getDisplayText()));
            onBind.invoke(0, searchCommodityAwemeExtra, this.LIZ);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LIZ, new ACListenerS16S0200000_2(searchCommodityAwemeExtra, (Function2) onClick, 1301));
    }
}
