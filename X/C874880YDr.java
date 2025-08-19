package X;

import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.utils.ScreenUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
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
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YDr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public class C874880YDr {
    public static final int LJI = (int) UIUtils.dip2Px(AppContextManager.INSTANCE.getApplicationContext(), 36.0f);
    public final ViewGroup LIZ;
    public final SmartImageView LIZIZ;
    public final DmtTextView LIZJ;
    public final PriceTextView LIZLLL;
    public final DmtTextView LJ;
    public final View LJFF;

    public C874880YDr(ViewGroup commodityContainer) {
        Intrinsics.checkNotNullParameter(commodityContainer, "commodityContainer");
        this.LIZ = commodityContainer;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(commodityContainer, R.id.ejm);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LIZIZ = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(commodityContainer, R.id.ejn);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.LIZJ = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(commodityContainer, R.id.ejx);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        PriceTextView priceTextView = (PriceTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.LIZLLL = priceTextView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(commodityContainer, R.id.wrt);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.LJ = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(commodityContainer, R.id.blv);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.LJFF = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        priceTextView.setPricePadding(2);
    }

    public void LIZ(Aweme aweme, SearchCommodityAwemeExtra searchCommodityAwemeExtra, ItemMobParam itemMobParam) {
        SearchCommodityAwemeExtraImage searchCommodityAwemeExtraImage;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(itemMobParam, "itemMobParam");
        if (searchCommodityAwemeExtra == null) {
            this.LIZ.setVisibility(8);
            return;
        }
        this.LIZ.setVisibility(0);
        List<SearchCommodityAwemeExtraImage> elasticImages = searchCommodityAwemeExtra.getElasticImages();
        if (elasticImages != null && (searchCommodityAwemeExtraImage = elasticImages.get(0)) != null) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new C2226908hE(searchCommodityAwemeExtraImage.getUri(), searchCommodityAwemeExtraImage.getUrlList()));
            int i = LJI;
            lightenImageRequestBuilderLoad.resize(i, i);
            lightenImageRequestBuilderLoad.into(this.LIZIZ);
            lightenImageRequestBuilderLoad.display();
        }
        if (searchCommodityAwemeExtra.getPrice() != null) {
            PriceTextView priceTextView = this.LIZLLL;
            Integer price = searchCommodityAwemeExtra.getPrice();
            Intrinsics.checkNotNull(price);
            priceTextView.LIZLLL(11.0f, 15.0f, 15.0f, price.intValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.LIZLLL.getResources(), R.color.__res_0x7f060156));
            this.LIZLLL.setVisibility(0);
        } else {
            this.LIZLLL.setVisibility(4);
        }
        this.LIZJ.setText(searchCommodityAwemeExtra.getTitle());
        List<SearchCommodityTagInfo> tagInfos = searchCommodityAwemeExtra.getTagInfos();
        if (tagInfos != null && !tagInfos.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            for (SearchCommodityTagInfo searchCommodityTagInfo : tagInfos) {
                UrlModel urlModel = new UrlModel();
                urlModel.setUrlList(CollectionsKt__CollectionsKt.mutableListOf(searchCommodityTagInfo.getIcon()));
                arrayList.add(urlModel);
            }
            C834990WiU.LIZIZ(arrayList, searchCommodityAwemeExtra.getTitle(), 14.0f, ScreenUtils.getScreenWidth(this.LIZ.getContext()) - C938603ev.LIZ(96), this.LIZJ);
        }
        this.LJ.setText(searchCommodityAwemeExtra.getDisplayText());
    }
}
