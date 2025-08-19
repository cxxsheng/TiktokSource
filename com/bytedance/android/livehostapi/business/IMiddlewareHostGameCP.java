package com.bytedance.android.livehostapi.business;

import com.bytedance.android.live.base.IService;
import com.bytedance.android.livehostapi.business.depend.gamecp.IGameCpLiveService;

/* loaded from: classes23.dex */
public interface IMiddlewareHostGameCP extends IService {
    IGameCpLiveService getGameCpLiveService();
}
