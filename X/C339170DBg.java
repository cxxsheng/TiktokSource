package X;

import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.model.order.IOrderSchema;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.shopping.anchorv3.utils.purchaseV2.Business;
import com.bytedance.android.shopping.anchorv3.utils.purchaseV2.Location;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DBg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C339170DBg {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(final int i) {
        if (C339210DBk.LIZ()) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newCachedThreadPool().execute(new Runnable() { // from class: X.0DBl
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Business business;
                try {
                    if (i > 0) {
                        business = Business.VIDEO_ULTIMATE_BUY;
                    } else {
                        business = Business.VIDEO_SKU;
                    }
                    String value = business.getValue();
                    if (C339210DBk.LIZJ()) {
                        C339170DBg.LIZJ(Location.GOOD_FEED_PRODUCT_CARD.getValue(), value, "", "");
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.ut.pur.ECVideoPurchaseSchemaReport$multiSKUSchemaReportIfEmpty$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    ECLogService.INSTANCE.tag("ECVideoPurchaseSchemaReport").e("report multiSKUSchemaReportIfEmpty:", e);
                }
            }
        });
    }

    public static String LIZIZ(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            Uri uri = Uri.parse(str);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(C280700Asb.LIZJ(uri));
            if (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString == null) {
                return "";
            }
            return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.ut.pur.ecv8", "paurturi", "java/lang/Exception", ProfileManager.VERSION);
            ECLogService.INSTANCE.tag("ECVideoPurchaseSchemaReport").e("ECVideoPurchaseSchemaReport:", e);
            return "";
        }
    }

    public static void LIZLLL(final IOrderSchema iOrderSchema, final String oldOrderUrl, final String newServerOrderUrl) {
        Intrinsics.checkNotNullParameter(oldOrderUrl, "oldOrderUrl");
        Intrinsics.checkNotNullParameter(newServerOrderUrl, "newServerOrderUrl");
        if (C339210DBk.LIZ()) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newCachedThreadPool().execute(new Runnable() { // from class: X.0DBj
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String toUrl;
                try {
                    IOrderSchema iOrderSchema2 = iOrderSchema;
                    if (iOrderSchema2 == null || (toUrl = iOrderSchema2.formatToUrl()) == null) {
                        toUrl = "";
                    }
                    String strLIZIZ = C339170DBg.LIZIZ(toUrl);
                    if (C339210DBk.LIZJ()) {
                        C339170DBg.LIZJ(Location.GOOD_FEED_PRODUCT_CARD.getValue(), Business.VIDEO_SUBMIT_ORDER.getValue(), C339170DBg.LIZIZ(newServerOrderUrl), strLIZIZ);
                    }
                    if (C339210DBk.LIZLLL() && !TextUtils.isEmpty(newServerOrderUrl)) {
                        C339170DBg.LIZJ(Location.GOOD_FEED_PRODUCT_CARD_REFACTOR.getValue(), Business.VIDEO_SUBMIT_ORDER.getValue(), C339170DBg.LIZIZ(oldOrderUrl), strLIZIZ);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.ut.pur.ECVideoPurchaseSchemaReport$singleSKUSchemaReport$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    ECLogService.INSTANCE.tag("ECVideoPurchaseSchemaReport").e("report SingleSKUSchemaReport:", e);
                }
            }
        });
    }

    public static void LIZJ(String location, String business, String str, String str2) {
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(business, "business");
        new C0DAB(location, business, str, str2).post(null, null);
    }
}
