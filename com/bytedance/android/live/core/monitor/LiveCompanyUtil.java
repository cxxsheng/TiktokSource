package com.bytedance.android.live.core.monitor;

import X.C937400aON;
import X.InterfaceC936960aNf;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class LiveCompanyUtil {
    public static final LiveCompanyUtil INSTANCE = new LiveCompanyUtil();

    public static void LIZ(String info) {
        Intrinsics.checkNotNullParameter(info, "info");
        InterfaceC936960aNf interfaceC936960aNf = (InterfaceC936960aNf) C937400aON.LIZ(InterfaceC936960aNf.class);
        if (interfaceC936960aNf != null) {
            interfaceC936960aNf.LLLJ(info);
        }
    }

    public final void enterRoom(String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enterRoom, from:");
        sb.append(from);
        ALogger.i("ttlive_live_company", StringBuilderCache.release(sb));
        LIZ("MTS:setScene:102/60/com.ss.android.ugc.aweme.live.LivePlayActivity/single-live-player-thread/computingPrefer/CPU");
    }

    public final void exitRoom(String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("exitRoom, from:");
        sb.append(from);
        ALogger.i("ttlive_live_company", StringBuilderCache.release(sb));
        LIZ("MTS:setScene:103/60/com.ss.android.ugc.aweme.live.LivePlayActivity/single-live-player-thread/computingPrefer/CPU");
    }
}
