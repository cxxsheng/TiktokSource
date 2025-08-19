package com.bytedance.android.livesdk.chatroom.resolution.tips.stall;

import X.C07H4;
import X.C07YB;
import X.C0ZXJ;
import X.C1946307d4;
import X.C1947507dG;
import X.C1948107dM;
import X.InterfaceC1947907dK;
import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.platformplayer.LivePlatformPlayerManager;
import com.bytedance.android.livesdk.chatroom.resolution.tips.TipsScene;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.android.livesdkapi.strategy.StrategyConvertHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class PlayerStallResolutionTips implements C0ZXJ {
    public static final /* synthetic */ int LIZJ = 0;
    public InterfaceC1947907dK LIZ;
    public long LIZIZ;

    @Override // X.C0ZXJ
    public final void onRoomExit(long j) {
        InterfaceC1947907dK interfaceC1947907dK;
        if (this.LIZIZ == j && (interfaceC1947907dK = this.LIZ) != null) {
            interfaceC1947907dK.LIZLLL();
        }
    }

    @Override // X.C0ZXJ
    public final void onRoomEnter(Context context, LifecycleOwner lifecycleOwner, long j, DataCenter dataCenter) {
        IRoomEventHub eventHub;
        C1947507dG c1947507dG;
        InterfaceC1947907dK gameStallSceneStrategy;
        Intrinsics.checkNotNullParameter(context, "context");
        if (C1948107dM.LIZ.getValue().LIZJ() <= 0) {
            return;
        }
        ILivePlayerClient currentClient = LivePlatformPlayerManager.getCurrentClient();
        if (currentClient != null) {
            eventHub = currentClient.getEventHub();
        } else {
            eventHub = null;
        }
        if (lifecycleOwner != null && eventHub != null) {
            try {
                c1947507dG = (C1947507dG) StrategyConvertHelper.getObjectStrategyValue("live_player_stall_degree_resolution_tips", new C1947507dG(false, false, false, 0L, 0L, 0L, 0L), true, true);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.res11.tip.sta82.pla92", "oroen", "java/lang/Exception", ProfileManager.VERSION);
                c1947507dG = new C1947507dG(false, false, false, 0L, 0L, 0L, 0L);
            }
            ALogger.d("PlayerTipsLog", "PlayerStallResolutionTips onRoomEnter config " + c1947507dG + " valid " + c1947507dG.LJII());
            if (!c1947507dG.LJII()) {
                return;
            }
            TipsScene tipsSceneLIZ = C07H4.LIZ(dataCenter, false, c1947507dG.LIZJ());
            ALogger.d("PlayerTipsLog", "PlayerStallResolutionTips onRoomEnter scene " + tipsSceneLIZ.getDes());
            if (tipsSceneLIZ == TipsScene.NONE) {
                return;
            }
            eventHub.getStallStart().observe(lifecycleOwner, new C07YB(new ALambdaS887S0100000_3(this, 400)));
            eventHub.getStallEnd().observe(lifecycleOwner, new C07YB(new ALambdaS887S0100000_3(this, 401)));
            eventHub.getPlayResume().observe(lifecycleOwner, new C07YB(new ALambdaS887S0100000_3(this, 402)));
            eventHub.getReleased().observe(lifecycleOwner, new C07YB(new ALambdaS887S0100000_3(this, 403)));
            eventHub.getResolutionDegrade().observe(lifecycleOwner, new C07YB(new ALambdaS887S0100000_3(this, 404)));
            this.LIZIZ = j;
            InterfaceC1947907dK.LIZ.getClass();
            int i = C1946307d4.LIZ[tipsSceneLIZ.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        gameStallSceneStrategy = new VSStallSceneStrategy(dataCenter, c1947507dG);
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    gameStallSceneStrategy = new GameStallSceneStrategy(dataCenter, c1947507dG);
                }
            } else {
                gameStallSceneStrategy = new InterfaceC1947907dK() { // from class: X.07dO
                    @Override // X.InterfaceC1947907dK
                    public final void LIZ(Context ctx) {
                        Intrinsics.checkNotNullParameter(ctx, "ctx");
                    }

                    @Override // X.InterfaceC1947907dK
                    public final void LIZIZ(boolean z) {
                    }

                    @Override // X.InterfaceC1947907dK
                    public final void LIZJ() {
                    }

                    @Override // X.InterfaceC1947907dK
                    public final void LIZLLL() {
                    }
                };
            }
            this.LIZ = gameStallSceneStrategy;
            gameStallSceneStrategy.LIZ(context);
        }
    }
}
