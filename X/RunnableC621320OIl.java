package X;

import android.view.View;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OIl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class RunnableC621320OIl implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C621260OIf a;
    public final /* synthetic */ String b;

    public RunnableC621320OIl(C621260OIf c621260OIf, String str) {
        this.a = c621260OIf;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        String str2;
        String str3;
        String productId;
        String str4;
        Integer numValueOf;
        String str5;
        String str6;
        String str7;
        String str8;
        try {
            BtmSDK btmSDK = BtmSDK.INSTANCE;
            PageFinder pageFinderVia = PageFinder.via((View) this.a.getParentView());
            Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
            Map<String, Object> mapCreateReportParams = btmSDK.createReportParams("a1128.b00907.c9204.d4334_i1", pageFinderVia);
            C621260OIf c621260OIf = this.a;
            for (Map.Entry<String, Object> entry : mapCreateReportParams.entrySet()) {
                c621260OIf.getMap().put(entry.getKey(), String.valueOf(entry.getValue()));
            }
            HashMap<String, String> map = this.a.getMap();
            ItemMobParam searchParam = this.a.getSearchParam();
            String str9 = "";
            if (searchParam == null || (str = searchParam.LJIILLIIL) == null) {
                str = "";
            }
            map.put("log_pb", str);
            HashMap<String, String> map2 = this.a.getMap();
            ItemMobParam searchParam2 = this.a.getSearchParam();
            if (searchParam2 == null || (str2 = searchParam2.LJIILJJIL) == null) {
                str2 = "";
            }
            map2.put("impr_id", str2);
            HashMap<String, String> map3 = this.a.getMap();
            ItemMobParam searchParam3 = this.a.getSearchParam();
            if (searchParam3 == null || (str3 = searchParam3.LJIIL) == null) {
                str3 = "";
            }
            map3.put("search_id", str3);
            HashMap<String, String> map4 = this.a.getMap();
            C0OP6 mUIPromotion = this.a.getMUIPromotion();
            if (mUIPromotion == null || (productId = mUIPromotion.getProductId()) == null) {
                productId = "";
            }
            map4.put("search_result_id", productId);
            HashMap<String, String> map5 = this.a.getMap();
            ItemMobParam searchParam4 = this.a.getSearchParam();
            if (searchParam4 == null || (str4 = searchParam4.LJFF) == null) {
                str4 = "";
            }
            map5.put("search_keyword", str4);
            HashMap<String, String> map6 = this.a.getMap();
            ItemMobParam searchParam5 = this.a.getSearchParam();
            if (searchParam5 != null) {
                numValueOf = Integer.valueOf(searchParam5.LJIIZILJ);
            } else {
                numValueOf = null;
            }
            map6.put("rank", String.valueOf(numValueOf));
            HashMap<String, String> map7 = this.a.getMap();
            ItemMobParam searchParam6 = this.a.getSearchParam();
            if (searchParam6 == null || (str5 = searchParam6.LJJLI) == null) {
                str5 = "";
            }
            map7.put("is_aladdin", str5);
            HashMap<String, String> map8 = this.a.getMap();
            ItemMobParam searchParam7 = this.a.getSearchParam();
            if (searchParam7 == null || (str6 = searchParam7.LJJIIZI) == null) {
                str6 = "";
            }
            map8.put("token_type", str6);
            HashMap<String, String> map9 = this.a.getMap();
            ItemMobParam searchParam8 = this.a.getSearchParam();
            if (searchParam8 == null || (str7 = searchParam8.LJJLIIIIJ) == null) {
                str7 = "";
            }
            map9.put("result_source", str7);
            HashMap<String, String> map10 = this.a.getMap();
            ItemMobParam searchParam9 = this.a.getSearchParam();
            if (searchParam9 != null && (str8 = searchParam9.LJII) != null) {
                str9 = str8;
            }
            map10.put("enter_from", str9);
            TrackerAttributionWrapper.LIZJ(this.b, "com.ss.android.ugc.aweme.commerce.sdk.search.PhotoSearchPromotionListItem", "com.ss.android.ugc.aweme.commerce.sdk.search.PhotoSearchPromotionListItem$mob$mobJob$1", "run", "()V", "0", this.a.getMap());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.sea.PhotoSearchPromotionListItem$mob$mobJob$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }
}
