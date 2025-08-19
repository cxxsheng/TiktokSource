package com.bytedance.android.live.broadcastgame.api.dummy;

import com.bytedance.android.live.broadcastgame.api.interactgame.IInteractSourceManager;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.gecko.ILiveGeckoClient;
import com.bytedance.android.livesdk.gecko.TC21GeckoClient;
import io.reactivex.Observable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class InteractSourceManagerDummy implements IInteractSourceManager {
    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IInteractSourceManager
    public void setTC21GeckoClient(TC21GeckoClient tC21GeckoClient) {
    }

    public InteractSourceManagerDummy() {
        ServiceManager.registerService(IInteractSourceManager.class, this);
    }

    @Override // com.bytedance.android.live.broadcastgame.api.interactgame.IInteractSourceManager
    public Observable<ILiveGeckoClient.DownloadEntry> updateOpenPlatformJsSdk(String accessKey, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(accessKey, "accessKey");
        Observable<ILiveGeckoClient.DownloadEntry> observableError = Observable.error(new Throwable("can't create downloader"));
        Intrinsics.checkNotNullExpressionValue(observableError, "error(...)");
        return observableError;
    }
}
