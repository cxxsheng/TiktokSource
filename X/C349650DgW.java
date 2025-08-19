package X;

import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.model.BuyNowMonitorContext;
import com.bytedance.android.ec.model.order.IOrderSchema;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.shopping.buynow.tracker.BuyNowLog;
import com.bytedance.android.shopping.data.api.ChainPoint;
import com.bytedance.android.shopping.data.api.IChainMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0DgW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C349650DgW implements IChainMonitor {
    public static final C349850Dgq LIZLLL = new Object() { // from class: X.0Dgq
    };
    public static C349650DgW LJ;
    public final BuyNowMonitorContext LIZ;
    public final HashMap<ChainPoint, Long> LIZIZ = new HashMap<>();
    public boolean LIZJ;

    public final boolean LIZ() {
        Long l = this.LIZIZ.get(ChainPoint.AUTO_COUPON_END);
        Long l2 = this.LIZIZ.get(ChainPoint.AUTO_COUPON_START);
        if (l != null && l2 != null) {
            return true;
        }
        return false;
    }

    public final boolean LIZIZ() {
        Long l = this.LIZIZ.get(ChainPoint.DELAY_END);
        Long l2 = this.LIZIZ.get(ChainPoint.DELAY_START);
        if (l != null && l2 != null) {
            return true;
        }
        return false;
    }

    public final boolean LIZJ() {
        Long l = this.LIZIZ.get(ChainPoint.SKU_CHECK_END);
        Long l2 = this.LIZIZ.get(ChainPoint.SKU_CHECK_START);
        if (l != null && l2 != null) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.shopping.data.api.IChainMonitor
    public final HashMap<ChainPoint, Long> getCheckedChainPointMap() {
        long jLongValue;
        if (!this.LIZJ) {
            if (!LIZIZ()) {
                HashMap<ChainPoint, Long> map = this.LIZIZ;
                ChainPoint chainPoint = ChainPoint.DELAY_START;
                ChainPoint chainPoint2 = ChainPoint.CREATE_SCHEMA_END;
                map.put(chainPoint, map.get(chainPoint2));
                HashMap<ChainPoint, Long> map2 = this.LIZIZ;
                map2.put(ChainPoint.DELAY_END, map2.get(chainPoint2));
            }
            if (!LIZJ()) {
                HashMap<ChainPoint, Long> map3 = this.LIZIZ;
                ChainPoint chainPoint3 = ChainPoint.SKU_CHECK_START;
                ChainPoint chainPoint4 = ChainPoint.PAGE_INIT;
                map3.put(chainPoint3, map3.get(chainPoint4));
                HashMap<ChainPoint, Long> map4 = this.LIZIZ;
                map4.put(ChainPoint.SKU_CHECK_END, map4.get(chainPoint4));
            }
            if (!LIZ()) {
                HashMap<ChainPoint, Long> map5 = this.LIZIZ;
                ChainPoint chainPoint5 = ChainPoint.AUTO_COUPON_START;
                ChainPoint chainPoint6 = ChainPoint.PAGE_INIT;
                map5.put(chainPoint5, map5.get(chainPoint6));
                HashMap<ChainPoint, Long> map6 = this.LIZIZ;
                map6.put(ChainPoint.AUTO_COUPON_END, map6.get(chainPoint6));
            }
            for (Pair pair : CollectionsKt__CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to(ChainPoint.AUTO_COUPON_START, ChainPoint.AUTO_COUPON_END), TuplesKt.to(ChainPoint.SKU_CHECK_START, ChainPoint.SKU_CHECK_END), TuplesKt.to(ChainPoint.CREATE_SCHEMA_START, ChainPoint.CREATE_SCHEMA_END), TuplesKt.to(ChainPoint.DELAY_START, ChainPoint.DELAY_END)})) {
                Long l = this.LIZIZ.get(pair.getSecond());
                Long l2 = this.LIZIZ.get(pair.getFirst());
                if (l != null && l2 != null) {
                    Long l3 = this.LIZIZ.get(pair.getSecond());
                    long jLongValue2 = 0;
                    if (l3 != null) {
                        jLongValue = l3.longValue();
                    } else {
                        jLongValue = 0;
                    }
                    Long l4 = this.LIZIZ.get(pair.getFirst());
                    if (l4 != null) {
                        jLongValue2 = l4.longValue();
                    }
                    Lazy lazy = BuyNowLog.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append((char) 12304);
                    sb.append(pair.getSecond());
                    sb.append("】-【");
                    sb.append(pair.getFirst());
                    sb.append("】: ");
                    sb.append(jLongValue - jLongValue2);
                    BuyNowLog.LIZ("BuyNowChainMonitor", StringBuilderCache.release(sb));
                }
            }
        }
        return this.LIZIZ;
    }

    public C349650DgW(BuyNowMonitorContext buyNowMonitorContext) {
        this.LIZ = buyNowMonitorContext;
    }

    @Override // com.bytedance.android.shopping.data.api.IChainMonitor
    public final void checkSchema(IOrderSchema orderSchema) throws JSONException {
        boolean z;
        Intrinsics.checkNotNullParameter(orderSchema, "orderSchema");
        Lazy lazy = BuyNowLog.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkSchema isNative:");
        if (LJ != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        BuyNowLog.LIZ("BuyNowChainMonitor", StringBuilderCache.release(sb));
        if (!LIZIZ()) {
            HashMap<ChainPoint, Long> map = this.LIZIZ;
            ChainPoint chainPoint = ChainPoint.DELAY_START;
            ChainPoint chainPoint2 = ChainPoint.CREATE_SCHEMA_END;
            map.put(chainPoint, map.get(chainPoint2));
            HashMap<ChainPoint, Long> map2 = this.LIZIZ;
            map2.put(ChainPoint.DELAY_END, map2.get(chainPoint2));
        }
        if (!LIZJ()) {
            HashMap<ChainPoint, Long> map3 = this.LIZIZ;
            ChainPoint chainPoint3 = ChainPoint.SKU_CHECK_START;
            ChainPoint chainPoint4 = ChainPoint.PAGE_INIT;
            map3.put(chainPoint3, map3.get(chainPoint4));
            HashMap<ChainPoint, Long> map4 = this.LIZIZ;
            map4.put(ChainPoint.SKU_CHECK_END, map4.get(chainPoint4));
        }
        if (!LIZ()) {
            HashMap<ChainPoint, Long> map5 = this.LIZIZ;
            ChainPoint chainPoint5 = ChainPoint.AUTO_COUPON_START;
            ChainPoint chainPoint6 = ChainPoint.PAGE_INIT;
            map5.put(chainPoint5, map5.get(chainPoint6));
            HashMap<ChainPoint, Long> map6 = this.LIZIZ;
            map6.put(ChainPoint.AUTO_COUPON_END, map6.get(chainPoint6));
        }
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry<ChainPoint, Long> entry : this.LIZIZ.entrySet()) {
            ChainPoint key = entry.getKey();
            jSONObject.put(key.getValue(), entry.getValue());
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        if (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString != null) {
            orderSchema.replaceOrAppendParam("buynow_time", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        }
        if (!orderSchema.isNativeBuyNow()) {
            LJ = null;
        }
    }

    @Override // com.bytedance.android.shopping.data.api.IChainMonitor
    public final String checkSchema(String schema) throws JSONException {
        boolean z;
        Intrinsics.checkNotNullParameter(schema, "schema");
        Lazy lazy = BuyNowLog.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkSchema isNative:");
        if (LJ != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        BuyNowLog.LIZ("BuyNowChainMonitor", StringBuilderCache.release(sb));
        if (!LIZIZ()) {
            HashMap<ChainPoint, Long> map = this.LIZIZ;
            ChainPoint chainPoint = ChainPoint.DELAY_START;
            ChainPoint chainPoint2 = ChainPoint.CREATE_SCHEMA_END;
            map.put(chainPoint, map.get(chainPoint2));
            HashMap<ChainPoint, Long> map2 = this.LIZIZ;
            map2.put(ChainPoint.DELAY_END, map2.get(chainPoint2));
        }
        if (!LIZJ()) {
            HashMap<ChainPoint, Long> map3 = this.LIZIZ;
            ChainPoint chainPoint3 = ChainPoint.SKU_CHECK_START;
            ChainPoint chainPoint4 = ChainPoint.PAGE_INIT;
            map3.put(chainPoint3, map3.get(chainPoint4));
            HashMap<ChainPoint, Long> map4 = this.LIZIZ;
            map4.put(ChainPoint.SKU_CHECK_END, map4.get(chainPoint4));
        }
        if (!LIZ()) {
            HashMap<ChainPoint, Long> map5 = this.LIZIZ;
            ChainPoint chainPoint5 = ChainPoint.AUTO_COUPON_START;
            ChainPoint chainPoint6 = ChainPoint.PAGE_INIT;
            map5.put(chainPoint5, map5.get(chainPoint6));
            HashMap<ChainPoint, Long> map6 = this.LIZIZ;
            map6.put(ChainPoint.AUTO_COUPON_END, map6.get(chainPoint6));
        }
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry<ChainPoint, Long> entry : this.LIZIZ.entrySet()) {
            ChainPoint key = entry.getKey();
            jSONObject.put(key.getValue(), entry.getValue());
        }
        Uri uri = Uri.parse(schema);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        Uri uri2 = C5804027z.LIZJ(uri, "buynow_time", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        Intrinsics.checkNotNullParameter(uri2, "uri");
        if (!Intrinsics.areEqual(uri2.getHost(), "buy_now")) {
            LJ = null;
        }
        String string = uri2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @Override // com.bytedance.android.shopping.data.api.IChainMonitor
    public final void addPoint(ChainPoint chainPoint, Long l) {
        long jCurrentTimeMillis;
        Intrinsics.checkNotNullParameter(chainPoint, "chainPoint");
        if (this.LIZJ) {
            return;
        }
        if (this.LIZIZ.get(chainPoint) != null) {
            this.LIZJ = true;
            Lazy lazy = BuyNowLog.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("重复上报");
            sb.append(chainPoint);
            BuyNowLog.LIZ("BuyNowChainMonitor", StringBuilderCache.release(sb));
            return;
        }
        ECAppInfoService eCAppInfoService = ECAppInfoService.INSTANCE;
        if (eCAppInfoService.isDebug() && eCAppInfoService.isLocalTest()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("add point:");
            sb2.append(chainPoint);
            StringBuilder sb3 = new StringBuilder(StringBuilderCache.release(sb2));
            while (sb3.length() < 40) {
                sb3.append(" ");
            }
            String strValueOf = String.valueOf(System.currentTimeMillis());
            String strSubstring = strValueOf.substring(strValueOf.length() - 6, strValueOf.length());
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            Lazy lazy2 = BuyNowLog.LIZ;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append((Object) sb3);
            sb4.append(' ');
            sb4.append(strSubstring);
            BuyNowLog.LIZ("BuyNowChainMonitor", StringBuilderCache.release(sb4));
        }
        HashMap<ChainPoint, Long> map = this.LIZIZ;
        if (l != null) {
            jCurrentTimeMillis = l.longValue();
        } else {
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        map.put(chainPoint, Long.valueOf(jCurrentTimeMillis));
    }
}
