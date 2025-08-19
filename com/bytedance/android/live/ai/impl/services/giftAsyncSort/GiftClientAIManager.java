package com.bytedance.android.live.ai.impl.services.giftAsyncSort;

import X.C935280aKx;
import X.C935350aL4;
import X.InterfaceC911610Zim;
import com.bytedance.android.live.ai.api.InferResponse;
import com.bytedance.android.live.ai.impl.algomanage.core.CoreStrategy;
import com.bytedance.android.live.ai.impl.services.AlgorithmServiceRegistry;
import com.bytedance.android.live.ai.impl.services.giftAsyncSort.GiftClientAIManager;
import com.bytedance.android.livesdk.utils.ntp.LiveNtpUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class GiftClientAIManager implements InterfaceC911610Zim {
    public static final GiftClientAIManager a = new GiftClientAIManager();

    @Override // X.InterfaceC911610Zim
    public final void LIZ(InferResponse inferResponse) {
    }

    public final void LIZIZ(final JSONObject params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Runnable runnable = new Runnable() { // from class: X.0ZiA
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Map<Class<? extends AbstractC911030Zhq>, CoreStrategy<? extends AbstractC911030Zhq, ? extends InferResponse>> map = AlgorithmServiceRegistry.LIZ;
                AlgorithmServiceRegistry.LIZ(new AbstractC911030Zhq(String.valueOf(LiveNtpUtil.currentTimeMillis()), params) { // from class: X.0Zi9
                    /* JADX WARN: Illegal instructions before constructor call */
                    {
                        GiftClientAIManager callback = GiftClientAIManager.a;
                        Intrinsics.checkNotNullParameter(token, "token");
                        Intrinsics.checkNotNullParameter(params, "params");
                        Intrinsics.checkNotNullParameter(callback, "callback");
                        super(token, callback, "live_gift_panel_rerank", params, false);
                    }
                });
            }
        };
        C935280aKx c935280aKx = C935280aKx.LIZ;
        C935350aL4.LIZ("GiftAsyncSortManager", runnable, new ALambdaS837S0100000_6(runnable, 14));
    }
}
