package com.bytedance.android.live.liveinteract.api;

import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.livesdkapi.feed.data.FeedViewRoomInfoStore;

/* loaded from: classes52.dex */
public interface IMiddlewareBaseInteractService extends IService {
    int getCurrentScene();

    FeedViewRoomInfoStore getFeedViewRoomInfoStore();

    String getLinkConnectionType();

    ILinkUserInfoCenter<? extends ILinkPlayerInfoBridge> getLinkUserInfoCenter();

    boolean isAnonymousUser(String str);

    boolean isAudienceLinkEngineOn();

    boolean isCPositionOpen();
}
