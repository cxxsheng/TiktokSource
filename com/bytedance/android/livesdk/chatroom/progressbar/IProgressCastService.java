package com.bytedance.android.livesdk.chatroom.progressbar;

import X.InterfaceC1162204Zt;
import X.InterfaceC1715406gv;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.utility.ServiceLookup;
import com.bytedance.ies.sdk.widgets.DataCenter;

@ServiceLookup("com.bytedance.android.livesdk.chatroom.playback4live.LivePlaybackCastService")
/* loaded from: classes34.dex */
public interface IProgressCastService extends IService {
    InterfaceC1162204Zt<Boolean> castScreenMode(DataCenter dataCenter);

    InterfaceC1715406gv getProgressCastStreamShiftService();

    boolean isByteMatchCasting(DataCenter dataCenter);

    void liveGoRealTime();

    void pause();

    void resume();

    void seekTo(long j);
}
