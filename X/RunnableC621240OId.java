package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;

/* renamed from: X.0OId, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class RunnableC621240OId implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C621270OIg a;
    public final /* synthetic */ String b;

    public RunnableC621240OId(C621270OIg c621270OIg, String str) {
        this.a = c621270OIg;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String productId;
        try {
            C621270OIg c621270OIg = this.a;
            HashMap<String, String> map = c621270OIg.h;
            C0OP6 c0op6 = c621270OIg.e;
            if (c0op6 == null || (productId = c0op6.getProductId()) == null) {
                productId = "";
            }
            map.put("search_result_id", productId);
            TrackerAttributionWrapper.LIZJ(this.b, "com.ss.android.ugc.aweme.commerce.sdk.search.PromotionListItemHolder", "com.ss.android.ugc.aweme.commerce.sdk.search.PromotionListItemHolder$mob$mobJob$1", "run", "()V", "0", this.a.h);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.sea.PromotionListItemHolder$mob$mobJob$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }
}
