package com.bytedance.android.live.broadcastgame.api.xplay.basic;

import X.C0PNI;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.utility.ServiceDummyLookup;
import com.bytedance.android.live.utility.ServiceLookup;

@ServiceLookup("com.bytedance.android.live.xplay.basic.XplayBasicService")
@ServiceDummyLookup("com.bytedance.android.live.xplay.basic.XplayBasicServiceDummy")
/* loaded from: classes8.dex */
public interface IMiddlewareXplayBasicGlobalService extends IService {
    C0PNI getXplayGlobalService();
}
