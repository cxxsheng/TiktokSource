package com.bytedance.android.livesdk.chatroom.vsplayer.api;

import X.C06XK;
import X.C18472075f;
import X.InterfaceC1665506Xi;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.utility.ServiceLookup;
import com.bytedance.android.livesdk.chatroom.progress.service.IPlayerProgressService;
import com.bytedance.ies.sdk.widgets.DataCenter;

@ServiceLookup("com.bytedance.android.livesdk.chatroom.vs.player.VSPlayerServiceImpl")
/* loaded from: classes34.dex */
public interface IVSPlayerService extends IService {
    public static final C18472075f Companion = C18472075f.LIZ;

    InterfaceC1665506Xi provideVSPlayerTipService(DataCenter dataCenter);

    C06XK provideVSPlayerViewControlService(DataCenter dataCenter);

    IPlayerProgressService provideVSProgressService(DataCenter dataCenter);

    void releaseService(DataCenter dataCenter);
}
