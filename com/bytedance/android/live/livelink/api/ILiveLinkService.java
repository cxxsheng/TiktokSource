package com.bytedance.android.live.livelink.api;

import X.InterfaceC299080Bh9;
import X.InterfaceC313400CAd;
import X.InterfaceC630700Ohl;
import android.content.Context;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.utility.ServiceLookup;
import com.ss.avframework.livestreamv2.core.LiveCore;

@ServiceLookup("com.bytedance.android.live.livelink.LiveLinkService")
/* loaded from: classes52.dex */
public interface ILiveLinkService extends IService {
    InterfaceC299080Bh9 createGuestLinkService(Context context, boolean z);

    InterfaceC630700Ohl createInteractEngine(LiveCore liveCore);

    InterfaceC313400CAd createMultiLinkService(Context context, boolean z);
}
