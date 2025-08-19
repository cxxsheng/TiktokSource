package com.bytedance.android.livesdk.init;

import X.C2237191CaY;
import com.bytedance.android.live.core.launch.AbsTask;
import com.bytedance.android.live.core.launch.Task;
import com.bytedance.android.livesdkapi.ws.host.LiveHostWsMessageBridge;

@Task(businessInfo = "WTO_TraceFuseInitTask", value = 16)
/* loaded from: classes44.dex */
public final class TraceFuseInitTask extends AbsTask {
    @Override // com.bytedance.android.live.core.launch.AbsTask
    public void run() {
        C2237191CaY c2237191CaY = C2237191CaY.a;
        c2237191CaY.getClass();
        LiveHostWsMessageBridge.LIZ().LIZJ.add(c2237191CaY);
    }
}
