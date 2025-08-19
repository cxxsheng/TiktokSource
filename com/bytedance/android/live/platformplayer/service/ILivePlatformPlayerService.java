package com.bytedance.android.live.platformplayer.service;

import X.C0ZKL;
import X.C902960ZNr;
import android.content.Context;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.platformplayer.api.ILivePlatformPlayer;
import com.bytedance.android.live.platformplayer.api.ILivePlatformPlayerPhoneStateReceiver;
import com.bytedance.android.live.platformplayer.effect.IPlayerEffectHelper;
import com.bytedance.android.live.platformplayer.effect.VrEffectDownloader;
import com.bytedance.android.live.platformplayer.layout.ILivePlayerLayoutManager;
import com.bytedance.android.live.platformplayer.layout.ILivePlayerPosition;
import com.bytedance.android.live.platformplayer.layout.LayoutContextCollect;
import com.bytedance.android.live.platformplayer.layout.LivePlayerLayoutContext;
import com.bytedance.android.live.platformplayer.room.ILivePlatformPlayerRoomService;
import com.bytedance.android.live.platformplayer.widget.ILivePlayerWidget;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.ies.sdk.widgets.Widget;

/* loaded from: classes16.dex */
public interface ILivePlatformPlayerService extends IService {
    void LJJZZI();

    void LJLJLJ(ILivePlayerClient iLivePlayerClient);

    void LLIILII(ILivePlayerClient iLivePlayerClient);

    ILivePlatformPlayerPhoneStateReceiver createPhoneStateReceiver(ILivePlatformPlayerPhoneStateReceiver.OnPhoneStateListener onPhoneStateListener, Context context);

    ILivePlatformPlayer createPlatformPlayer(long j);

    ILivePlatformPlayerRoomService createPlatformPlayerRoomService();

    Widget createPlayerProgressWidget();

    ILivePlayerWidget createPlayerWidget(C0ZKL c0zkl);

    IPlayerEffectHelper effectHelper();

    LivePlayerLayoutContext getLivePlayerLayoutContext(LayoutContextCollect layoutContextCollect);

    ILivePlayerLayoutManager getLivePlayerLayoutManager();

    ILivePlayerPosition getLivePlayerPosition(IRenderView iRenderView);

    C902960ZNr o0();

    VrEffectDownloader q();

    IStreamAutoAdapterService streamAutoAdapterService();
}
