package com.bytedance.android.live.broadcastgame.api.interactgame;

import X.C0CHE;
import X.C0CHF;
import X.InterfaceC1465670o8Q;
import android.view.Surface;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.model.message.IBaseLiveMessage;
import com.bytedance.android.live.broadcastgame.api.model.InteractID;

/* loaded from: classes52.dex */
public interface IMiddlewareInteractGameService extends IService {
    public static final C0CHF Companion = new Object() { // from class: X.0CHF
    };

    void anchorLaunchGame(String str);

    void audienceLaunchGame();

    void cacheOpenPlatformMessage(String str, IBaseLiveMessage iBaseLiveMessage);

    C0CHE fetchGameIconInfo(String str, boolean z);

    int getCurrentPlayingGameId();

    int getEntranceVisibility(String str);

    InterfaceC1465670o8Q getXplayGlobalService();

    boolean isPlayingGame();

    boolean isPlayingGame(InteractID interactID);

    void notifyStartLinkCastResult(boolean z, Surface surface, int i);

    void notifyStopLinkCastResult(boolean z);

    void stopRunningPlugin(String str);
}
