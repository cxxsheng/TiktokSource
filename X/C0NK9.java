package X;

import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONObject;

/* renamed from: X.0NK9, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NK9 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(C0NK1 c0nk1, boolean z) {
        if (c0nk1 != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("is_current_show", z);
                c0nk1.LIZJ("ecom.shop_feed.card_show", jSONObject);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.sto.shopfeed.ShopFeedJsEvent", "sendShowEvent", "java/lang/Exception", ProfileManager.VERSION);
                ECLogService.INSTANCE.tag("ShopFeedJsEvent").e("sendShowEvent", e);
            }
        }
    }
}
