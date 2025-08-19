package X;

import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder;
import com.ss.android.ugc.aweme.discover.commodity.PriceTextView;
import com.ss.android.ugc.aweme.discover.model.Commodity;
import com.ss.android.ugc.aweme.search.common.impl.SearchBcmServiceDelegate;
import com.ss.android.ugc.aweme.search.ecommerce.api.SearchBcmService;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.widget.PriceWithExtraInfoTextView;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0YHI, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YHI extends AbsSearchViewHolder implements C0YHL {
    public static final /* synthetic */ int p = 0;
    public final String h;
    public final SmartImageView i;
    public final PriceWithExtraInfoTextView j;
    public final View k;
    public final SmartImageView l;

    /* renamed from: m, reason: collision with root package name */
    public C875640YGp f2574m;
    public final int n;
    public String o;

    @Override // X.C0YHL
    public final View getItemView() {
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        return itemView;
    }

    @Override // X.C0YHL
    public final Pair<Integer, Integer> LLJLIL() {
        return new Pair<>(-2, -2);
    }

    public final String w2() {
        this.itemView.getContext();
        ItemMobParam itemMobParam = LJJJIL();
        Intrinsics.checkNotNullParameter(itemMobParam, "itemMobParam");
        return itemMobParam.LJII;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String x2() throws org.json.JSONException {
        /*
            r6 = this;
            java.lang.String r3 = X.C1176270gbe.LIZLLL()
            X.0YGp r0 = r6.f2574m
            if (r0 == 0) goto L1b
            boolean r1 = r0.LJFF
            r0 = 1
            if (r1 != r0) goto L1b
        Ld:
            java.lang.String r5 = ""
            if (r0 == 0) goto L1d
            com.ss.android.ugc.aweme.search.mob.ItemMobParam r0 = r6.LJJJIL()
            java.lang.String r3 = r0.LJIILJJIL
            if (r3 != 0) goto L1d
            r3 = r5
            goto L1d
        L1b:
            r0 = 0
            goto Ld
        L1d:
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch: java.lang.Exception -> L3c
            r2.<init>()     // Catch: java.lang.Exception -> L3c
            java.lang.String r0 = "impr_id"
            r2.put(r0, r3)     // Catch: java.lang.Exception -> L3c
            java.lang.String r1 = "search_keyword"
            com.ss.android.ugc.aweme.search.mob.ItemMobParam r0 = r6.LJJJIL()     // Catch: java.lang.Exception -> L3c
            java.lang.String r0 = r0.LJFF     // Catch: java.lang.Exception -> L3c
            r2.put(r1, r0)     // Catch: java.lang.Exception -> L3c
            java.lang.String r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r2)     // Catch: java.lang.Exception -> L3c
            java.lang.String r0 = "toString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)     // Catch: java.lang.Exception -> L3c
            return r1
        L3c:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.d.com5.hol.opt.us.com.pro186.pro187"
            java.lang.String r2 = "genti"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0YHI.x2():java.lang.String");
    }

    public final JSONObject t2(Commodity commodity) {
        return C0YJS.LIZ(null, LJJJIL().LJIIL, null, LJJJIL().LJIL.invoke(null), commodity.getGid(), null, null, null, null, null, 2021);
    }

    public final String v2(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("c70791.d02042_i");
        sb.append(LJJJIL().LJIIZILJ + 1);
        sb.append("_i");
        sb.append(i + 1);
        return StringBuilderCache.release(sb);
    }

    @Override // X.C0YHL
    public final void w1(Pair<Integer, Integer> size) {
        Intrinsics.checkNotNullParameter(size, "size");
        View itemView = getItemView();
        ViewGroup.LayoutParams layoutParams = itemView.getLayoutParams();
        layoutParams.width = size.getFirst().intValue();
        layoutParams.height = size.getSecond().intValue();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(itemView, layoutParams);
    }

    public final void s2(Commodity commodity, C1027860ckH c1027860ckH) {
        Object obj;
        String string;
        if (c1027860ckH.LIZIZ == null) {
            c1027860ckH.LIZIZ = MapsKt__MapsKt.emptyMap();
        }
        Map<String, String> map = c1027860ckH.LIZIZ;
        Intrinsics.checkNotNull(map);
        Map<String, String> mutableMap = MapsKt__MapsKt.toMutableMap(map);
        Map<String, Object> extraInfoMap = commodity.getExtraInfoMap();
        if (extraInfoMap != null && (obj = extraInfoMap.get("from_algorithm")) != null && (string = obj.toString()) != null) {
            mutableMap.put("from_algorithm", string);
        }
        String str = this.o;
        if (str != null) {
            mutableMap.put("price_info", str);
        }
        c1027860ckH.LIZIZ = mutableMap;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0YHI(View itemView, String str) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.h = str;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.c1__res_0x7f0a17fb);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.i = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ejx);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.j = (PriceWithExtraInfoTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.sgp);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.k = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ejx);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        PriceTextView priceTextView = (PriceTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.l = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ejv);
        this.n = (int) C938603ev.LIZ(2);
        float fLIZ = C938603ev.LIZ(1);
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#40000000");
        priceTextView.setPricePadding(1);
        priceTextView.LIZJ(fLIZ, fLIZ, iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
    }

    public final String u2(JSONObject jSONObject, int i, Commodity commodity) {
        JSONObject jSONObject2;
        Map<String, String> bcmParams = commodity.getBcmParams();
        if (bcmParams == null || (jSONObject2 = FormatExtensionKtKt.toJSONObject(bcmParams)) == null) {
            jSONObject2 = new JSONObject();
        }
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        String strV2 = v2(i);
        PageFinder pageFinderVia = PageFinder.via(this.itemView);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        BcmParams bcmParams2 = new BcmParams();
        bcmParams2.put("bst_group_type", "product");
        bcmParams2.put("search_params", jSONObject);
        SearchBcmService searchBcmServiceLIZJ = SearchBcmServiceDelegate.LIZJ();
        if (searchBcmServiceLIZJ != null) {
            searchBcmServiceLIZJ.appendStandardBcmParams(bcmParams2, jSONObject2);
        }
        return btmSDK.createJumpSourceBtmToken(strV2, pageFinderVia, bcmParams2);
    }
}
