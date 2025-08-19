package com.bytedance.android.ad.rewarded.lynx.event;

import X.AbstractC20343414c9;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.rewarded.lynx.event.BroadcastJsEventCenter;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public final class BroadcastJsEventCenter {
    public static final BroadcastJsEventCenter INSTANCE = new BroadcastJsEventCenter();
    public static final CopyOnWriteArrayList<AbstractC20343414c9> LIZ = new CopyOnWriteArrayList<>();
    public static final ExecutorService LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor();

    public final void onEvent(final String event, final JSONObject jSONObject, final List<String> list) {
        Intrinsics.checkNotNullParameter(event, "event");
        LIZIZ.submit(new Runnable() { // from class: X.14c8
            @Override // java.lang.Runnable
            public final void run() {
                List list2 = list;
                String event2 = event;
                JSONObject jSONObject2 = jSONObject;
                BroadcastJsEventCenter broadcastJsEventCenter = BroadcastJsEventCenter.INSTANCE;
                Intrinsics.checkNotNullParameter(event2, "$event");
                Iterator<AbstractC20343414c9> it = BroadcastJsEventCenter.LIZ.iterator();
                while (it.hasNext()) {
                    AbstractC20343414c9 next = it.next();
                    if (list2 == null || list2.contains(next.LIZ)) {
                        next.onEvent(event2, jSONObject2);
                    }
                }
            }
        });
    }
}
