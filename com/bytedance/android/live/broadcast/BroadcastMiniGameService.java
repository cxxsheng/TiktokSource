package com.bytedance.android.live.broadcast;

import X.C1454900nr3;
import X.C1455550ns6;
import android.content.Context;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.minigame.AuthorizeCallback;
import com.bytedance.android.livesdkapi.minigame.CanStartLiveCallback;
import com.bytedance.android.livesdkapi.minigame.IAudienceModule;
import com.bytedance.android.livesdkapi.minigame.IBroadcastMiniGameService;
import com.bytedance.android.livesdkapi.minigame.IMessageModule;
import com.bytedance.android.livesdkapi.minigame.IPushStream;
import com.bytedance.android.livesdkapi.minigame.InitLiveSDKCallback;
import com.bytedance.android.livesdkapi.minigame.TwoElementAuthCallback;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public class BroadcastMiniGameService implements IBroadcastMiniGameService {
    public static final C1454900nr3 b;
    public static volatile BroadcastMiniGameService c;
    public IBroadcastMiniGameService a;

    public static BroadcastMiniGameService LIZIZ() {
        if (c == null) {
            synchronized (BroadcastMiniGameService.class) {
                if (c == null) {
                    c = new BroadcastMiniGameService();
                }
            }
        }
        return c;
    }

    @Override // com.bytedance.android.livesdkapi.minigame.IBroadcastMiniGameService
    public final void onDestroy() {
        LIZJ().onDestroy();
    }

    static {
        C1454900nr3 c1454900nr3LIZ = C1455550ns6.LIZ();
        Intrinsics.checkNotNullExpressionValue(c1454900nr3LIZ, "create(...)");
        b = c1454900nr3LIZ;
    }

    public final IBroadcastMiniGameService LIZJ() {
        IBroadcastMiniGameService iBroadcastMiniGameService = this.a;
        if (iBroadcastMiniGameService != null) {
            return iBroadcastMiniGameService;
        }
        Intrinsics.throwUninitializedPropertyAccessException("delegate");
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.minigame.IBroadcastMiniGameService
    public final IAudienceModule getAudienceModule() {
        return LIZJ().getAudienceModule();
    }

    @Override // com.bytedance.android.livesdkapi.minigame.IBroadcastMiniGameService
    public final IMessageModule getMessageModule() {
        return LIZJ().getMessageModule();
    }

    @Override // com.bytedance.android.livesdkapi.minigame.IBroadcastMiniGameService
    public final IPushStream getPushStream() {
        return LIZJ().getPushStream();
    }

    public BroadcastMiniGameService() {
        C1454900nr3 c1454900nr3 = b;
        c1454900nr3.getClass();
        this.a = c1454900nr3.LIZ.LJIJ.get();
        ServiceManager.registerService(IBroadcastMiniGameService.class, this);
    }

    @Override // com.bytedance.android.livesdkapi.minigame.IBroadcastMiniGameService
    public final void canStartLive(CanStartLiveCallback cb) {
        Intrinsics.checkNotNullParameter(cb, "cb");
        LIZJ().canStartLive(cb);
    }

    @Override // com.bytedance.android.livesdkapi.minigame.IBroadcastMiniGameService
    public final void initTTLiveSDK(InitLiveSDKCallback cb) {
        Intrinsics.checkNotNullParameter(cb, "cb");
        LIZJ().initTTLiveSDK(cb);
    }

    @Override // com.bytedance.android.livesdkapi.minigame.IBroadcastMiniGameService
    public final void twoElementAuth(TwoElementAuthCallback cb) {
        Intrinsics.checkNotNullParameter(cb, "cb");
        LIZJ().twoElementAuth(cb);
    }

    @Override // com.bytedance.android.livesdkapi.minigame.IBroadcastMiniGameService
    public final void authorize(Context appContext, AuthorizeCallback cb) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(cb, "cb");
        LIZJ().authorize(appContext, cb);
    }
}
