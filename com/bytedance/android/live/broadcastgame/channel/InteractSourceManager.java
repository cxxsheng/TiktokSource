package com.bytedance.android.live.broadcastgame.channel;

import com.bytedance.android.live.broadcastgame.api.interactgame.IInteractSourceManager;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.gecko.ILiveGeckoClient;
import com.bytedance.android.livesdk.gecko.TC21GeckoClient;
import io.reactivex.Observable;

/* loaded from: classes26.dex */
public class InteractSourceManager implements IInteractSourceManager {
    public TC21GeckoClient client;

    public InteractSourceManager() {
        ServiceManager.registerService(IInteractSourceManager.class, this);
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IInteractSourceManager
    public void setTC21GeckoClient(TC21GeckoClient tC21GeckoClient) {
        this.client = tC21GeckoClient;
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IInteractSourceManager
    public Observable<ILiveGeckoClient.DownloadEntry> updateOpenPlatformJsSdk(String str, String str2, String str3, String str4) {
        TC21GeckoClient.GeckoArgs geckoArgs = new TC21GeckoClient.GeckoArgs(str, str2, str3, str4);
        TC21GeckoClient tC21GeckoClient = this.client;
        if (tC21GeckoClient != null) {
            return tC21GeckoClient.downloadGeckoSource(geckoArgs, false);
        }
        return null;
    }
}
