package com.bytedance.android.live.player;

import android.view.View;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.livesdkapi.depend.player.ILivePlatformPlayerProxy;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;

/* loaded from: classes8.dex */
public interface ILivePlatformPlayerManagerAdapter extends IService {
    ILivePlatformPlayerProxy curRoomPlayer();

    ILivePlayerClient getCurrentClient();

    View getCurrentLivePlayerParent();
}
