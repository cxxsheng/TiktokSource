package com.bytedance.android.livesdk.chatroom.room.apm;

import X.AbstractC904960ZVj;
import X.C1135404Pl;
import X.C902940ZNp;
import Y.AObjectS160S0100000_22;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.platformplayer.LivePlatformPlayerManager;
import com.bytedance.android.live.platformplayer.api.ILivePlatformPlayer;
import com.bytedance.android.live.platformplayer.widget.ILivePlayerWidget;
import com.bytedance.android.live.room.apm.IBlackScreenMonitor;
import com.bytedance.android.livesdk.player.State;
import com.bytedance.android.livesdkapi.model.LiveStreamType;
import com.bytedance.android.livesdkapi.model.PlayerInnerDrawerConfig;
import com.bytedance.android.livesdkapi.roomplayer.AbsLivePlayerView;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.IPlayerLogger;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.common.profilesdk.ProfileManager;
import kotlin.jvm.internal.ALambdaS547S0200000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class BlackScreenMonitor implements IBlackScreenMonitor {
    public static final /* synthetic */ int LJIIIZ = 0;
    public final LifecycleOwner LIZ;
    public final long LIZIZ;
    public boolean LIZLLL;
    public boolean LJ;
    public ILivePlayerClient LJI;
    public boolean LJII;
    public long LJIIIIZZ;
    public final IBlackScreenMonitor.BlackEventHub LIZJ = new IBlackScreenMonitor.BlackEventHub();
    public boolean LJFF = true;

    @Override // com.bytedance.android.live.room.apm.IBlackScreenMonitor
    public final void reset() {
        this.LJFF = true;
    }

    @Override // com.bytedance.android.live.room.apm.IBlackScreenMonitor
    public final Object getEventHub() {
        return this.LIZJ;
    }

    @Override // com.bytedance.android.live.room.apm.IBlackScreenMonitor
    public final void startObserve() {
        observeViewTree();
    }

    @Override // com.bytedance.android.live.room.apm.IBlackScreenMonitor
    public final void checkViewTree() {
        if (!this.LIZLLL) {
            C902940ZNp.LIZ(ProfileManager.VERSION, this);
        }
    }

    @Override // com.bytedance.android.live.room.apm.IBlackScreenMonitor
    public final void markViewTreeAdded() {
        MutableLiveData<Boolean> viewTreeData;
        IBlackScreenMonitor.BlackEventHub blackEventHub = this.LIZJ;
        if (blackEventHub != null && (viewTreeData = blackEventHub.getViewTreeData()) != null) {
            viewTreeData.setValue(Boolean.TRUE);
        }
    }

    @Override // com.bytedance.android.live.room.apm.IBlackScreenMonitor
    public final void observeViewTree() {
        LifecycleOwner lifecycleOwner = this.LIZ;
        if (lifecycleOwner == null) {
            return;
        }
        this.LIZJ.getViewTreeData().observe(lifecycleOwner, new AObjectS160S0100000_22(this, 63));
    }

    @Override // com.bytedance.android.live.room.apm.IBlackScreenMonitor
    public final void updateVisibility(boolean z) {
        this.LJII = z;
        if (z) {
            this.LJIIIIZZ = System.currentTimeMillis();
        }
    }

    @Override // com.bytedance.android.live.room.apm.IBlackScreenMonitor
    public final void bindPlayer(Object obj) {
        ILivePlayerClient iLivePlayerClient;
        IRoomEventHub eventHub;
        MutableLiveData<Boolean> released;
        IRoomEventHub eventHub2;
        MutableLiveData<Boolean> stopped;
        MutableLiveData<Boolean> startPullStream;
        if ((obj instanceof ILivePlayerClient) && (iLivePlayerClient = (ILivePlayerClient) obj) != null) {
            this.LJI = iLivePlayerClient;
            LifecycleOwner lifecycleOwner = this.LIZ;
            if (lifecycleOwner == null) {
                return;
            }
            IRoomEventHub eventHub3 = iLivePlayerClient.getEventHub();
            if (eventHub3 != null && (startPullStream = eventHub3.getStartPullStream()) != null) {
                startPullStream.observe(lifecycleOwner, new AObjectS160S0100000_22(this, 60));
            }
            ILivePlayerClient iLivePlayerClient2 = this.LJI;
            if (iLivePlayerClient2 != null && (eventHub2 = iLivePlayerClient2.getEventHub()) != null && (stopped = eventHub2.getStopped()) != null) {
                stopped.observe(lifecycleOwner, new AObjectS160S0100000_22(this, 61));
            }
            ILivePlayerClient iLivePlayerClient3 = this.LJI;
            if (iLivePlayerClient3 != null && (eventHub = iLivePlayerClient3.getEventHub()) != null && (released = eventHub.getReleased()) != null) {
                released.observe(lifecycleOwner, new AObjectS160S0100000_22(this, 62));
            }
        }
    }

    public BlackScreenMonitor(LifecycleOwner lifecycleOwner, long j) {
        this.LIZ = lifecycleOwner;
        this.LIZIZ = j;
    }

    @Override // com.bytedance.android.live.room.apm.IBlackScreenMonitor
    public final void tryFixBlackScreen(AbstractC904960ZVj abstractC904960ZVj, Object obj) {
        AbsLivePlayerView absLivePlayerView;
        ViewGroup viewGroup;
        IPlayerLogger iPlayerLoggerLogger;
        if (abstractC904960ZVj == null || !(obj instanceof AbsLivePlayerView) || (absLivePlayerView = (AbsLivePlayerView) obj) == null || !LivePlatformPlayerManager.getPlayerConfig().getFixExBlackScreen()) {
            return;
        }
        ILivePlatformPlayer iLivePlatformPlayerCurRoomPlayer = LivePlatformPlayerManager.curRoomPlayer(abstractC904960ZVj.LJIIL, abstractC904960ZVj.LJJLIIIIJ);
        if (iLivePlatformPlayerCurRoomPlayer.player() == null) {
            iLivePlatformPlayerCurRoomPlayer.LJJLIIIJJIZ(abstractC904960ZVj.LJIJJLI);
            ILivePlayerClient iLivePlayerClientPlayer = iLivePlatformPlayerCurRoomPlayer.player();
            if (iLivePlayerClientPlayer != null && (iPlayerLoggerLogger = iLivePlayerClientPlayer.logger()) != null) {
                iPlayerLoggerLogger.logLifeCycle("try to fix black screen!", null, true);
            }
            abstractC904960ZVj.LJ.LJJIII.setValue(Boolean.FALSE);
            View selfView = absLivePlayerView.getRenderView().getSelfView();
            if (!Intrinsics.areEqual(selfView.getParent(), absLivePlayerView)) {
                ViewParent parent = selfView.getParent();
                if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, selfView);
                }
                absLivePlayerView.addView(selfView);
            }
            if (absLivePlayerView.getRenderView().getVisibility() == 8) {
                absLivePlayerView.getRenderView().setVisibility(0);
            }
        }
        PlayerInnerDrawerConfig value = C1135404Pl.LIZ.getValue();
        if (!iLivePlatformPlayerCurRoomPlayer.LJJZZI() && absLivePlayerView.getRenderView().getVisibility() == 8 && value.getLivePlayerSearchResumeBlackScreenFix()) {
            absLivePlayerView.getRenderView().setVisibility(0);
        }
    }

    @Override // com.bytedance.android.live.room.apm.IBlackScreenMonitor
    public final void tryCheckPlayerSurface(Object obj, View view, View view2) {
        ILivePlayerClient iLivePlayerClient;
        MutableLiveData<Boolean> playPrepared;
        MutableLiveData<Boolean> playing;
        Object liveMode;
        Object liveMode2 = null;
        if (!(obj instanceof ILivePlayerClient) || (iLivePlayerClient = (ILivePlayerClient) obj) == null || iLivePlayerClient.getLifecycleOwner() == null) {
            return;
        }
        IRoomEventHub eventHub = iLivePlayerClient.getEventHub();
        if (!(eventHub instanceof IRoomEventHub)) {
            eventHub = null;
        }
        if (eventHub != null && (playing = eventHub.getPlaying()) != null && Intrinsics.areEqual(playing.getValue(), Boolean.TRUE) && ((view2 != null && view2.getVisibility() == 0) || (view != null && view.getVisibility() == 0))) {
            ILivePlayerClient iLivePlayerClient2 = this.LJI;
            if (iLivePlayerClient2 != null) {
                liveMode = iLivePlayerClient2.getLiveMode();
            } else {
                liveMode = null;
            }
            if (liveMode != LiveStreamType.AUDIO) {
                ILivePlayerClient iLivePlayerClient3 = this.LJI;
                if (iLivePlayerClient3 != null) {
                    liveMode2 = iLivePlayerClient3.getLiveMode();
                }
                if (liveMode2 != LiveStreamType.UNDEFINED) {
                    C902940ZNp.LIZ("3", this);
                }
            }
        }
        IRoomEventHub eventHub2 = iLivePlayerClient.getEventHub();
        if ((eventHub2 instanceof IRoomEventHub) && eventHub2 != null && (playPrepared = eventHub2.getPlayPrepared()) != null && Intrinsics.areEqual(playPrepared.getValue(), Boolean.TRUE)) {
            UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS547S0200000_22(this, iLivePlayerClient, 92));
        }
    }

    @Override // com.bytedance.android.live.room.apm.IBlackScreenMonitor
    public final void tryCheckOnLeave(Object obj, Object obj2, View view, View view2) {
        ILivePlayerClient iLivePlayerClient;
        ILivePlayerWidget iLivePlayerWidget;
        IRoomEventHub eventHub;
        MutableLiveData<Boolean> playPrepared;
        IRenderView renderView;
        State currentState;
        ViewParent parent = null;
        if (!(obj instanceof ILivePlayerClient) || (iLivePlayerClient = (ILivePlayerClient) obj) == null || !(obj2 instanceof ILivePlayerWidget) || (iLivePlayerWidget = (ILivePlayerWidget) obj2) == null || !this.LJFF || !Intrinsics.areEqual(iLivePlayerClient, iLivePlayerClient) || !this.LJII || System.currentTimeMillis() - this.LJIIIIZZ < 1500 || !Intrinsics.areEqual(iLivePlayerClient.context().LIZJ.LIZ(), "inner_draw")) {
            return;
        }
        this.LJFF = false;
        if (!this.LJ) {
            ILivePlayerClient iLivePlayerClient2 = this.LJI;
            if (iLivePlayerClient2 != null) {
                currentState = iLivePlayerClient2.getCurrentState();
            } else {
                currentState = null;
            }
            if ((currentState instanceof State.Stopped) || (currentState instanceof State.Released)) {
                C902940ZNp.LIZ("4", this);
            }
        } else {
            ILivePlayerClient iLivePlayerClient3 = this.LJI;
            if (iLivePlayerClient3 != null) {
                eventHub = iLivePlayerClient3.getEventHub();
            } else {
                eventHub = null;
            }
            if ((eventHub instanceof IRoomEventHub) && eventHub != null && (playPrepared = eventHub.getPlayPrepared()) != null && Intrinsics.areEqual(playPrepared.getValue(), Boolean.FALSE)) {
                C902940ZNp.LIZ("5", this);
            }
        }
        if (iLivePlayerWidget.getPlayerView() != null && (renderView = iLivePlayerClient.getRenderView()) != null && renderView.getParent() != null) {
            IRenderView renderView2 = iLivePlayerClient.getRenderView();
            if (renderView2 != null) {
                parent = renderView2.getParent();
            }
            if (!Intrinsics.areEqual(parent, iLivePlayerWidget.getPlayerView())) {
                C902940ZNp.LIZ("2", this);
            }
        }
        tryCheckPlayerSurface(iLivePlayerClient, view, view2);
    }
}
