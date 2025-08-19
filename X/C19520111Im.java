package X;

import android.content.Context;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.minigame.AuthorizeCallback;
import com.bytedance.android.livesdkapi.minigame.CanStartLiveCallback;
import com.bytedance.android.livesdkapi.minigame.IAudienceModule;
import com.bytedance.android.livesdkapi.minigame.IBroadcastMiniGameService;
import com.bytedance.android.livesdkapi.minigame.IMessageModule;
import com.bytedance.android.livesdkapi.minigame.IPushStream;
import com.bytedance.android.livesdkapi.minigame.InitLiveSDKCallback;
import com.bytedance.android.livesdkapi.minigame.TwoElementAuthCallback;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.android.xrtc.api.proxy.IXrtcProxyService;
import com.bytedance.android.xrtc.proxy.XrtcProxyServiceImpl;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.minigame.live.api.IActionCallback;
import com.bytedance.minigame.merge.app.minigame.live.api.IBdpLiveSDKService;
import com.bytedance.minigame.merge.app.minigame.live.api.audience.ILiveAudience;
import com.bytedance.minigame.merge.app.minigame.live.api.msg.ILiveMessage;
import com.bytedance.minigame.merge.app.minigame.live.api.stream.ILivePushStream;
import com.minigame.merge.miniapp.game.live.IBdpLiveAuthService;
import com.ss.android.ugc.aweme.minigame.merge.bdp.service.live.LiveAudienceProxyImpl;
import com.ss.android.ugc.aweme.minigame.merge.bdp.service.live.LiveMessageProxyImpl;
import com.ss.android.ugc.aweme.minigame.merge.bdp.service.live.LiveStreamProxyImpl;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapphost.AppBrandLogger;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11Im, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19520111Im implements IBdpLiveSDKService, IBdpLiveAuthService {
    public final IBroadcastMiniGameService a;
    public final IXrtcProxyService b;
    public volatile LiveStreamProxyImpl c;
    public volatile LiveAudienceProxyImpl d;
    public volatile LiveMessageProxyImpl e;

    public C19520111Im() {
        IBroadcastMiniGameService broadcastMiniGameService;
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService != null) {
            broadcastMiniGameService = liveService.getBroadcastMiniGameService();
        } else {
            broadcastMiniGameService = null;
        }
        this.a = broadcastMiniGameService;
        this.b = XrtcProxyServiceImpl.LJJIJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BdpLiveHostServiceImpl: liveService=");
        sb.append(broadcastMiniGameService);
        AppBrandLogger.i("GLive.host.service", StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.minigame.merge.app.minigame.live.api.IBdpLiveSDKService
    public final void destroy() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("call destroy service=");
        sb.append(this.a);
        AppBrandLogger.i("GLive.host.service", StringBuilderCache.release(sb));
        this.c = null;
        this.d = null;
        this.e = null;
        IBroadcastMiniGameService iBroadcastMiniGameService = this.a;
        if (iBroadcastMiniGameService != null) {
            iBroadcastMiniGameService.onDestroy();
        }
    }

    @Override // com.bytedance.minigame.merge.app.minigame.live.api.IBdpLiveSDKService
    public final ILiveAudience getAudienceModule() {
        LiveAudienceProxyImpl liveAudienceProxyImpl = this.d;
        IAudienceModule audienceModule = null;
        if (liveAudienceProxyImpl != null && liveAudienceProxyImpl.LIZ != null) {
            return liveAudienceProxyImpl;
        }
        synchronized (this) {
            LiveAudienceProxyImpl liveAudienceProxyImpl2 = this.d;
            if (liveAudienceProxyImpl2 != null && liveAudienceProxyImpl2.LIZ != null) {
                return liveAudienceProxyImpl2;
            }
            IBroadcastMiniGameService iBroadcastMiniGameService = this.a;
            if (iBroadcastMiniGameService != null) {
                audienceModule = iBroadcastMiniGameService.getAudienceModule();
            }
            LiveAudienceProxyImpl liveAudienceProxyImpl3 = new LiveAudienceProxyImpl(audienceModule);
            this.d = liveAudienceProxyImpl3;
            return liveAudienceProxyImpl3;
        }
    }

    @Override // com.bytedance.minigame.merge.app.minigame.live.api.IBdpLiveSDKService
    public final ILiveMessage getMessageModule() {
        LiveMessageProxyImpl liveMessageProxyImpl = this.e;
        IMessageModule messageModule = null;
        if (liveMessageProxyImpl != null && liveMessageProxyImpl.LIZ != null) {
            return liveMessageProxyImpl;
        }
        synchronized (this) {
            LiveMessageProxyImpl liveMessageProxyImpl2 = this.e;
            if (liveMessageProxyImpl2 != null && liveMessageProxyImpl2.LIZ != null) {
                return liveMessageProxyImpl2;
            }
            IBroadcastMiniGameService iBroadcastMiniGameService = this.a;
            if (iBroadcastMiniGameService != null) {
                messageModule = iBroadcastMiniGameService.getMessageModule();
            }
            LiveMessageProxyImpl liveMessageProxyImpl3 = new LiveMessageProxyImpl(messageModule);
            this.e = liveMessageProxyImpl3;
            return liveMessageProxyImpl3;
        }
    }

    @Override // com.bytedance.minigame.merge.app.minigame.live.api.IBdpLiveSDKService
    public final ILivePushStream getPushStream() {
        LiveStreamProxyImpl liveStreamProxyImpl = this.c;
        IPushStream pushStream = null;
        if (liveStreamProxyImpl != null && liveStreamProxyImpl.LIZ != null) {
            return liveStreamProxyImpl;
        }
        synchronized (this) {
            LiveStreamProxyImpl liveStreamProxyImpl2 = this.c;
            if (liveStreamProxyImpl2 != null && liveStreamProxyImpl2.LIZ != null) {
                return liveStreamProxyImpl2;
            }
            IBroadcastMiniGameService iBroadcastMiniGameService = this.a;
            if (iBroadcastMiniGameService != null) {
                pushStream = iBroadcastMiniGameService.getPushStream();
            }
            LiveStreamProxyImpl liveStreamProxyImpl3 = new LiveStreamProxyImpl(pushStream);
            this.c = liveStreamProxyImpl3;
            return liveStreamProxyImpl3;
        }
    }

    @Override // com.bytedance.minigame.merge.app.minigame.live.api.IBdpLiveSDKService
    public final void canStartLive(final IActionCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        C0J9U.LIZLLL(new Runnable() { // from class: X.11Ik
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("canStartLive, liveService=");
                sb.append(this.a);
                AppBrandLogger.i("GLive.host.service", StringBuilderCache.release(sb));
                if (this.b.isInAvCall()) {
                    AppBrandLogger.i("GLive.host.service", "canStartLive return result=7");
                    callback.onResult(7);
                    return;
                }
                final C19520111Im c19520111Im = this;
                IBroadcastMiniGameService iBroadcastMiniGameService = c19520111Im.a;
                if (iBroadcastMiniGameService != null) {
                    final IActionCallback iActionCallback = callback;
                    iBroadcastMiniGameService.canStartLive(new CanStartLiveCallback() { // from class: X.11Ij
                        @Override // com.bytedance.android.livesdkapi.minigame.CanStartLiveCallback
                        public final void onResult(final int i) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("canStartLive return result=");
                            sb2.append(i);
                            AppBrandLogger.i("GLive.host.service", StringBuilderCache.release(sb2));
                            if (i == 0) {
                                final C19520111Im c19520111Im2 = c19520111Im;
                                final IActionCallback iActionCallback2 = iActionCallback;
                                C0J9U.LIZLLL(new Runnable() { // from class: X.11Il
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        c19520111Im2.getPushStream();
                                        iActionCallback2.onResult(i);
                                    }
                                }, true);
                                return;
                            }
                            iActionCallback.onResult(i);
                        }
                    });
                } else {
                    callback.onResult(-255);
                }
            }
        }, true);
    }

    @Override // com.bytedance.minigame.merge.app.minigame.live.api.IBdpLiveSDKService
    public final void initTTLiveSDK(final IActionCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        C0J9U.LIZLLL(new Runnable() { // from class: X.11Ih
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("initTTLiveSDK, liveService=");
                sb.append(this.a);
                AppBrandLogger.i("GLive.host.service", StringBuilderCache.release(sb));
                IBroadcastMiniGameService iBroadcastMiniGameService = this.a;
                if (iBroadcastMiniGameService != null) {
                    final IActionCallback iActionCallback = callback;
                    iBroadcastMiniGameService.initTTLiveSDK(new InitLiveSDKCallback() { // from class: X.11Ii
                        @Override // com.bytedance.android.livesdkapi.minigame.InitLiveSDKCallback
                        public final void onResult(boolean z) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("initTTLiveSDK return result=");
                            sb2.append(z);
                            String strRelease = StringBuilderCache.release(sb2);
                            int i = 0;
                            AppBrandLogger.i("GLive.host.service", strRelease);
                            IActionCallback iActionCallback2 = iActionCallback;
                            if (!z) {
                                i = -255;
                            }
                            iActionCallback2.onResult(i);
                        }
                    });
                } else {
                    callback.onResult(-255);
                }
            }
        }, true);
    }

    @Override // com.minigame.merge.miniapp.game.live.IBdpLiveAuthService
    public final void authorize(final Boolean bool, final Context context, final Function1<? super Integer, Unit> onAuthResult) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onAuthResult, "onAuthResult");
        C0J9U.LIZLLL(new Runnable() { // from class: X.11Ie
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (Intrinsics.areEqual(Boolean.TRUE, bool)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("authorize 1->sync 2->auth. service=");
                    sb.append(this.a);
                    AppBrandLogger.i("GLive.host.service", StringBuilderCache.release(sb));
                    final C19520111Im c19520111Im = this;
                    IBroadcastMiniGameService iBroadcastMiniGameService = c19520111Im.a;
                    if (iBroadcastMiniGameService != null) {
                        final Context context2 = context;
                        final Function1<Integer, Unit> function1 = onAuthResult;
                        iBroadcastMiniGameService.twoElementAuth(new TwoElementAuthCallback() { // from class: X.11Id
                            @Override // com.bytedance.android.livesdkapi.minigame.TwoElementAuthCallback
                            public final void onResult(boolean z) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("authorize 1 return result=");
                                sb2.append(z);
                                sb2.append(" isUi=");
                                sb2.append(C0J9U.LIZ());
                                AppBrandLogger.i("GLive.host.service", StringBuilderCache.release(sb2));
                                final C19520111Im c19520111Im2 = c19520111Im;
                                IBroadcastMiniGameService iBroadcastMiniGameService2 = c19520111Im2.a;
                                Context context3 = context2;
                                final Function1<Integer, Unit> function12 = function1;
                                iBroadcastMiniGameService2.authorize(context3, new AuthorizeCallback() { // from class: X.11Ib
                                    @Override // com.bytedance.android.livesdkapi.minigame.AuthorizeCallback
                                    public final void onResult(boolean z2) {
                                        StringBuilder sb3 = StringBuilderCache.get();
                                        sb3.append("authorize 2 return service=");
                                        sb3.append(c19520111Im2.a);
                                        int i = 0;
                                        AppBrandLogger.i("GLive.host.service", StringBuilderCache.release(sb3));
                                        Function1<Integer, Unit> function13 = function12;
                                        if (!z2) {
                                            i = -255;
                                        }
                                        function13.invoke(Integer.valueOf(i));
                                    }
                                });
                            }
                        });
                        return;
                    }
                    onAuthResult.invoke(-255);
                    return;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("authorize only auth. service=");
                sb2.append(this.a);
                AppBrandLogger.i("GLive.host.service", StringBuilderCache.release(sb2));
                final C19520111Im c19520111Im2 = this;
                IBroadcastMiniGameService iBroadcastMiniGameService2 = c19520111Im2.a;
                if (iBroadcastMiniGameService2 != null) {
                    Context context3 = context;
                    final Function1<Integer, Unit> function12 = onAuthResult;
                    iBroadcastMiniGameService2.authorize(context3, new AuthorizeCallback() { // from class: X.11Ic
                        @Override // com.bytedance.android.livesdkapi.minigame.AuthorizeCallback
                        public final void onResult(boolean z) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("authorize auth return service=");
                            sb3.append(c19520111Im2.a);
                            int i = 0;
                            AppBrandLogger.i("GLive.host.service", StringBuilderCache.release(sb3));
                            Function1<Integer, Unit> function13 = function12;
                            if (!z) {
                                i = -255;
                            }
                            function13.invoke(Integer.valueOf(i));
                        }
                    });
                    return;
                }
                onAuthResult.invoke(-255);
            }
        }, true);
    }
}
