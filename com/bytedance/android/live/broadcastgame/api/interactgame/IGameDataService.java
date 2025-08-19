package com.bytedance.android.live.broadcastgame.api.interactgame;

import X.C0CHH;
import X.C1460750o0U;
import X.InterfaceC1162204Zt;
import com.bytedance.android.live.base.IService;

/* loaded from: classes52.dex */
public interface IGameDataService extends IService {
    InterfaceC1162204Zt<Boolean> getClearScreen();

    C0CHH getGameOpenInfo();

    C1460750o0U getOpenPlatformAppInfo();

    InterfaceC1162204Zt<Boolean> getXplayRunning();

    boolean isAnchorPlayingGame();

    boolean isGameFullPanelShowing();

    InterfaceC1162204Zt<Boolean> isPlayingGame();

    boolean isRunningPlugin();

    String isRunningPluginName();
}
