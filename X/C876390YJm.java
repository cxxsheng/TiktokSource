package X;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.common.api.entranceinfo.IEntranceInfoService;
import com.bytedance.android.ec.hybrid.card.util.UriUtilKt;
import com.bytedance.android.ec.model.entranceinfo.EntranceInfoScene;
import com.bytedance.android.ec.model.entranceinfo.IEntranceInfo;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.commodity.holder.optimize.CommodityContentRecommendListener;
import com.ss.android.ugc.aweme.discover.model.Commodity;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService;
import com.ss.android.ugc.aweme.search.common.impl.SearchBcmServiceDelegate;
import com.ss.android.ugc.aweme.search.ecommerce.api.SearchBcmService;
import com.ss.android.ugc.aweme.search.mob.SchemaReportMobEvent;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.settings.EcomSearchEntranceInfoSettings;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.jvm.internal.ALambdaS197S1100000_21;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0YJm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public class C876390YJm extends C0YJO {
    public static final /* synthetic */ int D = 0;
    public final Lazy A;
    public final C876410YJo B;
    public SearchAggregateCommodity C;
    public final ViewGroup w;
    public final SmartImageView x;
    public final View y;
    public final C0YJM z;

    @Override // X.C0YJO, X.InterfaceC877010YLw
    public final void LJJIL() {
        this.z.LJIIIZ();
    }

    public final Map<String, Object> J2() {
        String level;
        PageFinder pageFinderVia;
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        SearchAggregateCommodity searchAggregateCommodity = this.p;
        if (searchAggregateCommodity != null) {
            level = searchAggregateCommodity.getLevel();
        } else {
            level = null;
        }
        String strK2 = K2(!Intrinsics.areEqual(level, "nature_result"));
        String str = this.f2580m;
        if (str != null && str.length() != 0) {
            pageFinderVia = PageFinder.via(this.f2580m);
        } else {
            pageFinderVia = PageFinder.via(this.itemView);
        }
        Intrinsics.checkNotNull(pageFinderVia);
        return btmSDK.createReportParams(strK2, pageFinderVia);
    }

    private final String K2(boolean z) {
        String str;
        if (z) {
            str = "c2666.d754988";
        } else {
            str = "c6098.d9357";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("_i");
        sb.append(this.r + 1);
        return StringBuilderCache.release(sb);
    }

    public final void L2(String str) {
        String gid;
        String entranceInfoString;
        IEntranceInfo iEntranceInfoInitEntranceInfo;
        Commodity commodity;
        Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
        String str2 = LJJJIL().LJIIL;
        SearchAggregateCommodity searchAggregateCommodity = this.C;
        if (searchAggregateCommodity == null || (commodity = searchAggregateCommodity.getCommodity()) == null || (gid = commodity.getGid()) == null) {
            gid = "";
        }
        JSONObject jSONObjectLIZ = C0YJS.LIZ(null, str2, null, gid, null, null, null, null, null, null, 2037);
        builderBuildUpon.appendQueryParameter("source_page", C0YNF.LIZLLL(getContext())).appendQueryParameter("carrier_source", C0YNF.LIZLLL(getContext())).appendQueryParameter("search_keyword", LJJJIL().LJFF).appendQueryParameter("search_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLIZ)).appendQueryParameter("search_id", LJJJIL().LJIIL);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("carrier_source", C0YNF.LIZLLL(getContext()));
        jSONObject.put("source_method", "product_card");
        jSONObject.put("source_page", C0YNF.LIZLLL(getContext()));
        jSONObject.put("search_id", C1176270gbe.LIZLLL());
        jSONObject.put("search_params", jSONObjectLIZ);
        String level = null;
        if (EcomSearchEntranceInfoSettings.isOpen()) {
            IEntranceInfoService iEntranceInfoService = (IEntranceInfoService) ECSdk.INSTANCE.getService(IEntranceInfoService.class);
            if (iEntranceInfoService != null && (iEntranceInfoInitEntranceInfo = iEntranceInfoService.initEntranceInfo(new EntranceInfoScene("search", "enter_supermarket_pop"), null)) != null) {
                iEntranceInfoInitEntranceInfo.putAll(TuplesKt.to("carrier_source", C0YNF.LIZLLL(getContext())), TuplesKt.to("source_method", "product_card"), TuplesKt.to("source_page", C0YNF.LIZLLL(getContext())), TuplesKt.to("search_id", C1176270gbe.LIZLLL()), TuplesKt.to("search_params", jSONObjectLIZ));
                entranceInfoString = iEntranceInfoInitEntranceInfo.getEntranceInfoString();
            } else {
                entranceInfoString = null;
            }
            builderBuildUpon.appendQueryParameter("entrance_info", entranceInfoString);
        } else {
            builderBuildUpon.appendQueryParameter("entrance_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        }
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        SearchAggregateCommodity searchAggregateCommodity2 = this.p;
        if (searchAggregateCommodity2 != null) {
            level = searchAggregateCommodity2.getLevel();
        }
        String strK2 = K2(!Intrinsics.areEqual(level, "nature_result"));
        PageFinder pageFinderVia = PageFinder.via(this.itemView);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        BcmParams bcmParams = new BcmParams();
        bcmParams.put("bst_group_type", "product");
        bcmParams.put("search_params", jSONObjectLIZ);
        SearchBcmService searchBcmServiceLIZJ = SearchBcmServiceDelegate.LIZJ();
        if (searchBcmServiceLIZJ != null) {
            searchBcmServiceLIZJ.appendStandardBcmParams(bcmParams, jSONObjectLIZ);
        }
        builderBuildUpon.appendQueryParameter("source_btm_token", btmSDK.createJumpSourceBtmToken(strK2, pageFinderVia, bcmParams));
        if (EcomSearchEntranceInfoSettings.isOpen()) {
            SchemaReportMobEvent schemaReportMobEvent = new SchemaReportMobEvent();
            schemaReportMobEvent.LJJIFFI = "enter_supermarket_pop";
            Uri uri = Uri.parse(builderBuildUpon.toString());
            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
            schemaReportMobEvent.LJJIII = UriUtilKt.getQueryMap(uri);
            schemaReportMobEvent.post();
        }
        SmartRouter.buildRoute(this.itemView.getContext(), builderBuildUpon.toString()).open();
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x02eb  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x02ee  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x02f4  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x02f7  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x02fa  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01e7  */
    @Override // X.C0YJO
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void s2(com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity r20, int r21) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 765
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C876390YJm.s2(com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity, int):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C876390YJm(Integer num, String str, View itemView) {
        super(itemView, str, 126);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.container);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.w = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.cover);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.x = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._4f__res_0x7f0ac5a7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.y = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        Context context = getContext();
        ISearchBusinessService.LIZ.getClass();
        ISearchBusinessService iSearchBusinessServiceLIZIZ = C877210YMq.LIZIZ();
        SearchEnterParam searchEnterParamLJJJZ = null;
        if (iSearchBusinessServiceLIZIZ != null) {
            Context context2 = itemView.getContext();
            searchEnterParamLJJJZ = iSearchBusinessServiceLIZIZ.LJJJZ(context2 instanceof FragmentActivity ? context2 : null);
        }
        this.z = new C0YJM(context, searchEnterParamLJJJZ);
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS197S1100000_21(this, str, 8));
        this.A = lazy;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.b6v);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.B = new C876410YJo((ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, (CommodityContentRecommendListener) lazy.getValue(), num);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setOutlineProvider(new C10838045p((int) UIUtils.dip2Px(AppContextManager.INSTANCE.getApplicationContext(), 8.0f)));
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setClipToOutline(true);
    }
}
