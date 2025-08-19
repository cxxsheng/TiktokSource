package X;

import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.data.NearbyFeedLifeRankBean;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.data.NearbyFeedLifeRankBeans;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0c7g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class RunnableC1003930c7g implements Runnable {
    public static final RunnableC1003930c7g a = new RunnableC1003930c7g();
    public CallbackRunnable _d_p;

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList = new ArrayList();
        synchronized (C1003910c7e.LIZJ) {
            if (C1003910c7e.LIZJ.isEmpty()) {
                C1003910c7e.LIZIZ.storeString("key_feed_bar_not_click_list", "");
            }
            for (Map.Entry<String, Long> entry : C1003910c7e.LIZJ.entrySet()) {
                Long value = entry.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "<get-value>(...)");
                long jLongValue = value.longValue();
                String key = entry.getKey();
                Intrinsics.checkNotNullExpressionValue(key, "<get-key>(...)");
                arrayList.add(new NearbyFeedLifeRankBean(jLongValue, key));
            }
        }
        C1003910c7e.LIZIZ.storeString("key_feed_bar_not_click_list", GsonProtectorUtils.toJson(C09E0.LIZ(), new NearbyFeedLifeRankBeans(arrayList)));
    }
}
