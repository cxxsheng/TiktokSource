package com.bytedance.android.live.platformplayer.service;

import X.C0QCH;
import X.C0ZKL;
import X.C0ZM4;
import X.C0ZNO;
import X.C0ZOV;
import X.C453760Hk3;
import X.C902960ZNr;
import android.content.Context;
import com.bytedance.android.live.platformplayer.LivePlatformPlayer;
import com.bytedance.android.live.platformplayer.api.ILivePlatformPlayer;
import com.bytedance.android.live.platformplayer.api.ILivePlatformPlayerPhoneStateReceiver;
import com.bytedance.android.live.platformplayer.effect.IPlayerEffectHelper;
import com.bytedance.android.live.platformplayer.effect.VrEffectDownloader;
import com.bytedance.android.live.platformplayer.init.LivePlayerHostServiceImpl;
import com.bytedance.android.live.platformplayer.layout.ILivePlayerLayoutManager;
import com.bytedance.android.live.platformplayer.layout.ILivePlayerPosition;
import com.bytedance.android.live.platformplayer.layout.LayoutContextCollect;
import com.bytedance.android.live.platformplayer.layout.LivePlayerLayoutContext;
import com.bytedance.android.live.platformplayer.layout.LivePlayerWidget;
import com.bytedance.android.live.platformplayer.panel.StreamAutoAdapterService;
import com.bytedance.android.live.platformplayer.playback.LiveProgressBarWidget;
import com.bytedance.android.live.platformplayer.room.ILivePlatformPlayerRoomService;
import com.bytedance.android.live.platformplayer.room.IPullStreamTask;
import com.bytedance.android.live.platformplayer.room.PullStreamTask;
import com.bytedance.android.live.platformplayer.room.RoomPlayerObserver;
import com.bytedance.android.live.platformplayer.widget.ILivePlayerWidget;
import com.bytedance.android.live.player.api.LivePlayer;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.player.layout.LivePlayerLayoutContextObserver;
import com.bytedance.android.livesdk.room.api.IRoomEngine;
import com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.IPlayerLogger;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class LivePlatformPlayerService implements ILivePlatformPlayerService {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(400));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(401));

    @Override // com.bytedance.android.live.platformplayer.service.ILivePlatformPlayerService
    public final void LJJZZI() {
    }

    @Override // com.bytedance.android.live.platformplayer.service.ILivePlatformPlayerService
    public final IStreamAutoAdapterService streamAutoAdapterService() {
        return StreamAutoAdapterService.a;
    }

    @Override // com.bytedance.android.live.platformplayer.service.ILivePlatformPlayerService
    public final ILivePlatformPlayerRoomService createPlatformPlayerRoomService() {
        return new ILivePlatformPlayerRoomService() { // from class: X.0ZNP
            @Override // com.bytedance.android.live.platformplayer.room.ILivePlatformPlayerRoomService
            public final IPullStreamTask createPullStreamTask(AbstractC904960ZVj session) {
                Intrinsics.checkNotNullParameter(session, "session");
                return new PullStreamTask(session);
            }

            @Override // com.bytedance.android.live.platformplayer.room.ILivePlatformPlayerRoomService
            public final IRoomLifecycleObserver createRoomPlayerObserver(IRoomEngine roomEngine, AbstractC904960ZVj session) {
                Intrinsics.checkNotNullParameter(roomEngine, "roomEngine");
                Intrinsics.checkNotNullParameter(session, "session");
                return new RoomPlayerObserver(roomEngine, session);
            }
        };
    }

    @Override // com.bytedance.android.live.platformplayer.service.ILivePlatformPlayerService
    public final Widget createPlayerProgressWidget() {
        return new LiveProgressBarWidget();
    }

    @Override // com.bytedance.android.live.platformplayer.service.ILivePlatformPlayerService
    public final C902960ZNr o0() {
        return new C902960ZNr();
    }

    @Override // com.bytedance.android.live.platformplayer.service.ILivePlatformPlayerService
    public final IPlayerEffectHelper effectHelper() {
        return (IPlayerEffectHelper) this.a.getValue();
    }

    @Override // com.bytedance.android.live.platformplayer.service.ILivePlatformPlayerService
    public final ILivePlayerLayoutManager getLivePlayerLayoutManager() {
        return new C0ZOV(C0QCH.LIZ());
    }

    @Override // com.bytedance.android.live.platformplayer.service.ILivePlatformPlayerService
    public final VrEffectDownloader q() {
        return (VrEffectDownloader) this.b.getValue();
    }

    public LivePlatformPlayerService() {
        ServiceManager.registerService(ILivePlatformPlayerService.class, this);
        LivePlayer.playerService().inject(new LivePlayerHostServiceImpl(), true);
        StreamAutoAdapterService.a.init();
    }

    @Override // com.bytedance.android.live.platformplayer.service.ILivePlatformPlayerService
    public final ILivePlatformPlayer createPlatformPlayer(long j) {
        return new LivePlatformPlayer(j);
    }

    @Override // com.bytedance.android.live.platformplayer.service.ILivePlatformPlayerService
    public final ILivePlayerWidget createPlayerWidget(C0ZKL session) {
        Intrinsics.checkNotNullParameter(session, "session");
        return new LivePlayerWidget(session);
    }

    @Override // com.bytedance.android.live.platformplayer.service.ILivePlatformPlayerService
    public final LivePlayerLayoutContext getLivePlayerLayoutContext(LayoutContextCollect layoutContextCollect) {
        if (layoutContextCollect == null) {
            return null;
        }
        return LivePlayerLayoutContextObserver.LIZ(layoutContextCollect);
    }

    @Override // com.bytedance.android.live.platformplayer.service.ILivePlatformPlayerService
    public final ILivePlayerPosition getLivePlayerPosition(IRenderView iRenderView) {
        if (iRenderView == null) {
            return null;
        }
        return new C0ZM4(iRenderView);
    }

    @Override // com.bytedance.android.live.platformplayer.service.ILivePlatformPlayerService
    public final void LJLJLJ(ILivePlayerClient iLivePlayerClient) {
        if (iLivePlayerClient != null && C0ZNO.LIZ.getValue().enterOpt) {
            boolean zForceDrawOnceWhenSwitchSurface = iLivePlayerClient.forceDrawOnceWhenSwitchSurface(true);
            IPlayerLogger iPlayerLoggerLogger = iLivePlayerClient.logger();
            if (iPlayerLoggerLogger != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("forceDrawOnce enter ");
                sb.append(zForceDrawOnceWhenSwitchSurface);
                iPlayerLoggerLogger.logPlayerClient(StringBuilderCache.release(sb), null, true, "");
            }
        }
    }

    @Override // com.bytedance.android.live.platformplayer.service.ILivePlatformPlayerService
    public final void LLIILII(ILivePlayerClient iLivePlayerClient) {
        if (iLivePlayerClient != null && C0ZNO.LIZ.getValue().leaveOpt) {
            boolean zForceDrawOnceWhenSwitchSurface = iLivePlayerClient.forceDrawOnceWhenSwitchSurface(true);
            IPlayerLogger iPlayerLoggerLogger = iLivePlayerClient.logger();
            if (iPlayerLoggerLogger != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("forceDrawOnce leave ");
                sb.append(zForceDrawOnceWhenSwitchSurface);
                iPlayerLoggerLogger.logPlayerClient(StringBuilderCache.release(sb), null, true, "");
            }
        }
    }

    @Override // com.bytedance.android.live.platformplayer.service.ILivePlatformPlayerService
    public final ILivePlatformPlayerPhoneStateReceiver createPhoneStateReceiver(ILivePlatformPlayerPhoneStateReceiver.OnPhoneStateListener listen, Context context) {
        Intrinsics.checkNotNullParameter(listen, "listen");
        Intrinsics.checkNotNullParameter(context, "context");
        return new C453760Hk3(listen, context);
    }
}
