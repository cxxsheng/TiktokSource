package com.bytedance.android.live.misc;

import com.bytedance.android.live.pushstream.IPushStreamService;
import com.bytedance.android.live.pushstream.PushStreamService;
import com.bytedance.android.live.utility.ServiceManager;

/* loaded from: classes8.dex */
public class LiveService$$livepushstreamimpl {
    public static void registerService() {
        ServiceManager.registerService(IPushStreamService.class, new PushStreamService());
    }
}
