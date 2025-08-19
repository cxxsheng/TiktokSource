package com.bytedance.android.live.platformplayer.service;

import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.platformplayer.model.LivePanelEvent;
import com.bytedance.android.live.platformplayer.model.LivePanelType;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import com.bytedance.ies.sdk.widgets.DataCenter;

/* loaded from: classes16.dex */
public interface IStreamAutoAdapterService extends IService {
    void handlePanelScroll(LivePanelType livePanelType, float f);

    void l1(long j, DataCenter dataCenter);

    void notifyPanelEvent(LivePanelEvent livePanelEvent);

    void onRoomEnter(DataCenter dataCenter, LivePlayerView livePlayerView);
}
