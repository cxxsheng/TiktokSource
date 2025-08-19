package com.bytedance.android.live.room.enterprocess;

import com.bytedance.android.live.base.IService;

/* loaded from: classes34.dex */
public interface IEnterProcessorService extends IService {
    IFeedBizInterceptor feedBizInterceptor();

    IInteractionBizInterceptor interactionBizInterceptor();

    IRoomBizInterceptor roomBizInterceptor();
}
