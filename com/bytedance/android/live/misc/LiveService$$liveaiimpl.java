package com.bytedance.android.live.misc;

import X.C911510Zic;
import X.InterfaceC912270Zjq;
import com.bytedance.android.live.ai.api.IAiService;
import com.bytedance.android.live.ai.impl.AiService;
import com.bytedance.android.live.utility.ServiceManager;

/* loaded from: classes16.dex */
public class LiveService$$liveaiimpl {
    public static boolean enable = C911510Zic.LIZ.getValue().getEnable();

    public static void registerService() {
        if (enable) {
            ServiceManager.registerService(InterfaceC912270Zjq.class, new AiService());
            ServiceManager.registerService(IAiService.class, new AiService());
        }
    }
}
