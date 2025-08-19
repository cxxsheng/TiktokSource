package com.bytedance.android.live.xplay.basic;

import X.C0PNI;
import X.C1477600oRf;
import com.bytedance.android.live.broadcastgame.api.xplay.basic.IMiddlewareXplayBasicGlobalService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.live.xplay.basic.api.IXplayBasicService;

/* loaded from: classes8.dex */
public class XplayBasicService implements IXplayBasicService {
    @Override // com.bytedance.android.live.broadcastgame.api.xplay.basic.IMiddlewareXplayBasicGlobalService
    public C0PNI getXplayGlobalService() {
        return C1477600oRf.LIZ;
    }

    public XplayBasicService() {
        ServiceManager.registerService(IXplayBasicService.class, this);
        ServiceManager.registerService(IMiddlewareXplayBasicGlobalService.class, this);
    }
}
