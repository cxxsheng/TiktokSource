package com.bytedance.android.livesdk.init;

import X.C09T1;
import com.bytedance.android.live.core.launch.AbsTask;
import com.bytedance.android.live.core.launch.Task;

@Task(businessInfo = "WTO_ProtoDecoderInjectTask", value = 7)
/* loaded from: classes47.dex */
public class ProtoDecoderInjectTask extends AbsTask {
    public static boolean hasInjected;
    public static final Object lock = new Object();

    @Override // com.bytedance.android.live.core.launch.AbsTask
    public void run() {
        synchronized (lock) {
            if (hasInjected) {
                return;
            }
            hasInjected = true;
            C09T1.LIZ();
        }
    }
}
