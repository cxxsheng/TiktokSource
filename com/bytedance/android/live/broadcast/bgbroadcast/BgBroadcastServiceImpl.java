package com.bytedance.android.live.broadcast.bgbroadcast;

import X.AbstractBinderC1450780nkP;
import X.AbstractC1451100nkv;
import X.AbstractC1451310nlG;
import X.C0B0G;
import X.C0PLU;
import X.C0QJ5;
import X.C0QJA;
import X.C0QJB;
import X.C1448770nhA;
import X.C1450310nje;
import X.C1450940nkf;
import X.C1451060nkr;
import X.C1451240nl9;
import X.C1451290nlE;
import X.C1621630sBy;
import X.C936910aNa;
import X.InterfaceC1448240ngJ;
import X.InterfaceC1450130njM;
import X.InterfaceC1450320njf;
import X.InterfaceC631080OiN;
import X.InterfaceC639450Ovs;
import Y.AConsumerS117S0100000_30;
import android.app.Service;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.media.projection.MediaProjection;
import android.os.Build;
import android.os.Bundle;
import android.view.SurfaceView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.api.monitor.game.CoreLinkTrace;
import com.bytedance.android.live.broadcast.liveprocast.service.LiveProGameByteSinkManager;
import com.bytedance.android.live.core.monitor.BaseMonitor;
import com.bytedance.android.live.pushstream.IPushStreamService;
import com.bytedance.android.live.pushstream.LiveStreamCallback$CC;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostApp;
import com.bytedance.android.livesdk.chatroom.event.LiveEvent;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.broadcastgame.AnchorAction;
import com.bytedance.android.livesdkapi.broadcastgame.Interceptor;
import com.bytedance.android.livesdkapi.broadcastgame.ScreenState;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public class BgBroadcastServiceImpl extends AbstractBinderC1450780nkP implements InterfaceC631080OiN {
    public static MediaProjection sProjection;
    public static Intent sProjectionIntent;
    public static Intent sProjectionIntentForRestart;
    public Disposable liveEventDisposable;
    public Interceptor mInterceptor;
    public final boolean mIsResumeRetryOpen;
    public LiveStatus mLiveStatus;
    public InterfaceC631080OiN mLiveStreamCallback;
    public InterfaceC1450130njM mPushStreamReporter;
    public Room mRoom;
    public AbstractC1451100nkv mStrategy;
    public Service mStub;
    public InterfaceC1450320njf mUiListener;
    public Disposable pauseStateDisposable;
    public volatile AnchorAction mAnchorAction = AnchorAction.NONE;
    public volatile ScreenState mScreenState = ScreenState.NONE;

    public enum LiveStatus {
        IDLE,
        LIVING,
        FINISHED
    }

    @Override // X.InterfaceC631080OiN
    public void onFpsInfo(float f) {
    }

    @Override // X.InterfaceC631080OiN
    public void onNetworkLow() {
    }

    @Override // X.InterfaceC631080OiN
    public /* bridge */ /* synthetic */ void onNetworkStatus(int i) {
        LiveStreamCallback$CC.$default$onNetworkStatus(this, i);
    }

    @Override // X.InterfaceC631080OiN
    public void onReconnect() {
    }

    @Override // X.InterfaceC631080OiN
    public void onReconnected() {
    }

    @Override // X.InterfaceC631080OiN
    public void onStreamEnd(int i, C0QJA c0qja) {
    }

    @Override // X.InterfaceC631080OiN
    public /* bridge */ /* synthetic */ void onStreamEndWithReason(int i, C0QJA c0qja, int i2, String str, int i3) {
        LiveStreamCallback$CC.$default$onStreamEndWithReason(this, i, c0qja, i2, str, i3);
    }

    @Override // X.InterfaceC631080OiN
    public void onStreamStart() {
    }

    @Override // X.InterfaceC631080OiN
    public /* bridge */ /* synthetic */ void reportBroadcastSilent(boolean z) {
        LiveStreamCallback$CC.$default$reportBroadcastSilent(this, z);
    }

    public static MediaProjection getProjection() {
        return sProjection;
    }

    public static Intent getProjectionIntent() {
        return sProjectionIntent;
    }

    public static Intent getProjectionIntentForRestart() {
        return sProjectionIntentForRestart;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0nlE] */
    @Override // X.AbstractBinderC1450780nkP
    public C1451290nlE getNotificationConfig() {
        return new Object() { // from class: X.0nlE
        };
    }

    public void resetLiveStatus() {
        this.mLiveStatus = LiveStatus.IDLE;
    }

    @Override // X.AbstractBinderC1450780nkP
    public void startAudio() {
        this.mStrategy.LJIIJ();
    }

    @Override // X.AbstractBinderC1450780nkP
    public void stopAudio() {
        this.mStrategy.LJIIL();
    }

    public InterfaceC639450Ovs getLiveStream() {
        AbstractC1451100nkv abstractC1451100nkv = this.mStrategy;
        if (abstractC1451100nkv != null) {
            return abstractC1451100nkv.LIZJ();
        }
        return null;
    }

    @Override // X.AbstractBinderC1450780nkP
    public boolean isLiveFinished() {
        if (this.mLiveStatus == LiveStatus.FINISHED) {
            return true;
        }
        return false;
    }

    public void updateInterceptorState() {
        Interceptor interceptor = this.mInterceptor;
        if (interceptor != null) {
            interceptor.LIZ(this.mAnchorAction, this.mScreenState);
        }
    }

    public BgBroadcastServiceImpl() {
        boolean z = AbstractC1451310nlG.LIZIZ;
        this.mIsResumeRetryOpen = AbstractC1451310nlG.LIZIZ;
    }

    private void setScreenCaptureListener() {
        AbstractC1451100nkv abstractC1451100nkv = this.mStrategy;
        if ((abstractC1451100nkv instanceof C1451060nkr) && this.mIsResumeRetryOpen) {
            ((C1451060nkr) abstractC1451100nkv).f3353m = new C1451240nl9(this);
        }
    }

    @Override // X.AbstractBinderC1450780nkP
    public void closeLive() throws JSONException {
        C936910aNa.LJIIIIZZ("ttlive_anchor_screenshot_track", 1012, new JSONObject());
        RxBus.LIZJ().LIZ(new LiveEvent(66));
    }

    private void initPushStreamReporter() {
        if (this.mRoom.getRoomLayout() == 999) {
            this.mPushStreamReporter = null;
        } else {
            this.mPushStreamReporter = ((IPushStreamService) ServiceManager.getService(IPushStreamService.class)).getStreamReporter(this.mRoom, new InterfaceC1448240ngJ() { // from class: X.0nl6
                @Override // X.InterfaceC1448240ngJ
                public final void pJ(int i, boolean z, int i2, Throwable th) {
                    this.a.lambda$initPushStreamReporter$3(i, z, i2, th);
                }
            });
        }
    }

    private boolean isMultiDevice() {
        AbstractC1451100nkv abstractC1451100nkv = this.mStrategy;
        if (abstractC1451100nkv != null && abstractC1451100nkv.LIZJ() != null && this.mStrategy.LIZJ().getLiveCore() != null) {
            CopyOnWriteArrayList<LiveProGameByteSinkManager> copyOnWriteArrayList = LiveProGameByteSinkManager.LJIIJ;
            if (C0PLU.LIZ() && this.mStrategy.LIZJ().getLiveCore().getBuilder().getVideoCaptureDevice() == 4) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // X.AbstractBinderC1450780nkP
    public Intent getNotificationIntent() {
        IHostApp iHostApp = (IHostApp) ServiceManager.getService(IHostApp.class);
        if (iHostApp == null) {
            return null;
        }
        Intent intent = new Intent(this.mStub, (Class<?>) iHostApp.getHostActivity(6));
        intent.addFlags(268435456);
        intent.putExtra("hotsoon.intent.extra.ROOM_CONTINUE", true);
        return intent;
    }

    @Override // X.AbstractBinderC1450780nkP
    public void startBgActivity() {
        if (this.mStub != null) {
            Intent intent = new Intent(this.mStub, (Class<?>) ((IHostApp) ServiceManager.getService(IHostApp.class)).getHostActivity(6));
            intent.addFlags(268435456);
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(C1621630sBy.LJI(), intent);
        }
    }

    @Override // X.AbstractBinderC1450780nkP
    public void onDestroy() throws JSONException {
        C1448770nhA.LJIJI = false;
        JSONObject jSONObject = new JSONObject();
        BaseMonitor.LJIILJJIL(jSONObject, "room_id", C1448770nhA.LJIJJ);
        C1448770nhA.LIZ(jSONObject);
        C936910aNa.LJIIJJI("ttlive_anchor_screenshot_track", 1006, null, jSONObject);
        InterfaceC1450130njM interfaceC1450130njM = this.mPushStreamReporter;
        if (interfaceC1450130njM != null) {
            interfaceC1450130njM.LJ();
        }
        Disposable disposable = this.pauseStateDisposable;
        if (disposable != null) {
            disposable.dispose();
            this.pauseStateDisposable = null;
        }
        Disposable disposable2 = this.liveEventDisposable;
        if (disposable2 != null) {
            disposable2.dispose();
            this.liveEventDisposable = null;
        }
        stopStream(1, true);
        this.mRoom = null;
        if (ServiceManager.getService(IRoomService.class) != null) {
            ((ILiveRoomService) ServiceManager.getService(IRoomService.class)).setCurrentRoom(null);
        }
        this.mPushStreamReporter = null;
        this.mLiveStatus = LiveStatus.IDLE;
        AbstractC1451100nkv abstractC1451100nkv = this.mStrategy;
        if (abstractC1451100nkv != null) {
            abstractC1451100nkv.LJ();
            this.mStrategy = null;
        }
        this.mUiListener = null;
        sProjection = null;
        this.mLiveStreamCallback = null;
    }

    @Override // X.AbstractBinderC1450780nkP
    public void onCreate() {
        if (ServiceManager.getService(IRoomService.class) == null) {
            this.mStub.stopSelf();
            return;
        }
        Room currentRoom = ((ILiveRoomService) ServiceManager.getService(IRoomService.class)).getCurrentRoom();
        this.mRoom = currentRoom;
        if (!Room.isValid(currentRoom)) {
            this.mStub.stopSelf();
            return;
        }
        initPushStreamReporter();
        this.mLiveStatus = LiveStatus.IDLE;
        Room room = this.mRoom;
        if (room.isScreenshot) {
            C1451060nkr c1451060nkr = new C1451060nkr(this.mStub, room);
            this.mStrategy = c1451060nkr;
            sProjection = null;
            c1451060nkr.g = this;
            setScreenCaptureListener();
        } else if (room.getRoomLayout() == 999) {
            C0QJ5 c0qj5 = new C0QJ5(this.mStub, this.mRoom);
            this.mStrategy = c0qj5;
            sProjection = null;
            c0qj5.f = this;
        } else {
            this.mStrategy = new AbstractC1451100nkv() { // from class: X.0nl7
                @Override // X.AbstractC1451100nkv
                public final InterfaceC639450Ovs LIZJ() {
                    return null;
                }

                @Override // X.AbstractC1451100nkv
                public final void LIZLLL(Configuration configuration) {
                }

                @Override // X.AbstractC1451100nkv
                public final void LJ() {
                }

                @Override // X.AbstractC1451100nkv
                public final void LJIIJ() {
                }

                @Override // X.AbstractC1451100nkv
                public final boolean LJIIJJI(boolean z) {
                    return true;
                }

                @Override // X.AbstractC1451100nkv
                public final void LJIIL() {
                }

                @Override // X.AbstractC1451100nkv
                public final boolean LJIILIIL() {
                    return true;
                }
            };
        }
        this.mStrategy.a = new C0QJB(this);
        this.pauseStateDisposable = RxBus.LIZJ().LIZIZ(C1450940nkf.class).subscribe(new AConsumerS117S0100000_30(this, 73));
        this.liveEventDisposable = RxBus.LIZJ().LIZIZ(LiveEvent.class).subscribe(new AConsumerS117S0100000_30(this, 24));
    }

    public static void setProjection(MediaProjection mediaProjection) {
        sProjection = mediaProjection;
    }

    public static void setProjectionIntent(Intent intent) {
        sProjectionIntent = intent;
    }

    @Override // X.AbstractBinderC1450780nkP
    public void bindService(Service service) {
        this.mStub = service;
    }

    @Override // X.AbstractBinderC1450780nkP
    public void setLiveStatusListener(InterfaceC1450320njf interfaceC1450320njf) {
        this.mUiListener = interfaceC1450320njf;
    }

    public void setLiveStreamCallback(InterfaceC631080OiN interfaceC631080OiN) {
        this.mLiveStreamCallback = interfaceC631080OiN;
    }

    @Override // X.AbstractBinderC1450780nkP
    public void unBindService(Service service) {
        this.mStub = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$0(int i) {
        stopStream(i, false);
    }

    @Override // X.InterfaceC631080OiN
    public void onAudioCaptureChanged(ArrayList<Bundle> arrayList) {
        InterfaceC631080OiN interfaceC631080OiN = this.mLiveStreamCallback;
        if (interfaceC631080OiN != null) {
            interfaceC631080OiN.onAudioCaptureChanged(arrayList);
        }
    }

    @Override // X.AbstractBinderC1450780nkP
    public void onConfigurationChanged(Configuration configuration) {
        AbstractC1451100nkv abstractC1451100nkv = this.mStrategy;
        if (abstractC1451100nkv != null) {
            abstractC1451100nkv.LIZLLL(configuration);
        }
    }

    @Override // X.InterfaceC631080OiN
    public void onInfo(float f) {
        InterfaceC631080OiN interfaceC631080OiN = this.mLiveStreamCallback;
        if (interfaceC631080OiN != null) {
            interfaceC631080OiN.onInfo(f);
        }
    }

    @Override // X.InterfaceC631080OiN
    public void onVideoCaptureChanged(ArrayList<Bundle> arrayList) {
        InterfaceC631080OiN interfaceC631080OiN = this.mLiveStreamCallback;
        if (interfaceC631080OiN != null) {
            interfaceC631080OiN.onVideoCaptureChanged(arrayList);
        }
    }

    public void setOnLiveStreamReadyCallback(Runnable runnable) {
        AbstractC1451100nkv abstractC1451100nkv = this.mStrategy;
        if (abstractC1451100nkv != null) {
            abstractC1451100nkv.LJIIIIZZ(runnable);
        }
    }

    @Override // X.AbstractBinderC1450780nkP
    public void stopStream(int i) {
        stopStream(i, false);
    }

    public static void setProjectionIntentForRestart(Intent intent) {
        if (Build.VERSION.SDK_INT <= 33) {
            sProjectionIntentForRestart = intent;
        }
    }

    @Override // X.AbstractBinderC1450780nkP
    public void setInterceptor(Interceptor interceptor) {
        AbstractC1451100nkv abstractC1451100nkv = this.mStrategy;
        if (abstractC1451100nkv != null) {
            abstractC1451100nkv.LJII(interceptor);
            this.mInterceptor = interceptor;
        }
    }

    @Override // X.AbstractBinderC1450780nkP
    public boolean startStream(boolean z) {
        LiveStatus liveStatus = this.mLiveStatus;
        LiveStatus liveStatus2 = LiveStatus.LIVING;
        if (liveStatus == liveStatus2) {
            return true;
        }
        AbstractC1451100nkv abstractC1451100nkv = this.mStrategy;
        if (abstractC1451100nkv == null || !abstractC1451100nkv.LJIIJJI(z)) {
            return false;
        }
        InterfaceC1450130njM interfaceC1450130njM = this.mPushStreamReporter;
        if (interfaceC1450130njM != null) {
            interfaceC1450130njM.onStart();
        }
        this.mLiveStatus = liveStatus2;
        return true;
    }

    /* renamed from: onEvent, reason: merged with bridge method [inline-methods] */
    public void lambda$onCreate$1(C1450940nkf c1450940nkf) {
        InterfaceC1450130njM interfaceC1450130njM;
        if (c1450940nkf == null) {
            return;
        }
        int i = c1450940nkf.LIZ;
        if (i == 0) {
            this.mAnchorAction = AnchorAction.PAUSE;
            InterfaceC1450130njM interfaceC1450130njM2 = this.mPushStreamReporter;
            if (interfaceC1450130njM2 != null) {
                interfaceC1450130njM2.onPause("anchor_pause");
                return;
            }
            return;
        }
        if (i != 1) {
            return;
        }
        this.mAnchorAction = AnchorAction.RESUME;
        updateInterceptorState();
        if ((this.mIsResumeRetryOpen && !AbstractC1451310nlG.LIZIZ() && !isMultiDevice()) || (interfaceC1450130njM = this.mPushStreamReporter) == null) {
            return;
        }
        interfaceC1450130njM.onResume("anchor_resume");
    }

    public void report(int i) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("live_type", "game");
            jSONObject.putOpt("state", Integer.valueOf(i));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.bg.bgb1", "r", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        C0B0G.LIZ(505, jSONObject);
    }

    @Override // X.AbstractBinderC1450780nkP
    public void stopService(String from) throws JSONException {
        Intrinsics.checkNotNullParameter(from, "from");
        C1448770nhA.LJIJI = false;
        JSONObject jSONObject = new JSONObject();
        BaseMonitor.LJIILJJIL(jSONObject, "room_id", C1448770nhA.LJIJJ);
        BaseMonitor.LJIILJJIL(jSONObject, "trigger_from", from);
        C1448770nhA.LIZ(jSONObject);
        C936910aNa.LJIIJJI("ttlive_anchor_screenshot_track", 1007, null, jSONObject);
        this.mStub.stopForeground(true);
        this.mStub.stopSelf();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: onEvent, reason: merged with bridge method [inline-methods] */
    public void lambda$onCreate$2(LiveEvent liveEvent) throws JSONException {
        if (liveEvent == null) {
            return;
        }
        if (liveEvent.getAction() == 44) {
            stopService("finishFromResume");
        }
        if (liveEvent.getAction() == 30) {
            this.mAnchorAction = AnchorAction.PAUSE;
            InterfaceC1450130njM interfaceC1450130njM = this.mPushStreamReporter;
            if (interfaceC1450130njM != null) {
                interfaceC1450130njM.onPause("anchor_pause");
            }
            report(1);
        }
        if (liveEvent.getAction() == 31) {
            this.mAnchorAction = AnchorAction.RESUME;
            updateInterceptorState();
            if (this.mIsResumeRetryOpen && !AbstractC1451310nlG.LIZIZ() && !isMultiDevice()) {
                return;
            }
            InterfaceC1450130njM interfaceC1450130njM2 = this.mPushStreamReporter;
            if (interfaceC1450130njM2 != null) {
                interfaceC1450130njM2.onResume("anchor_resume");
            }
            report(0);
        }
    }

    @Override // X.AbstractBinderC1450780nkP
    public void setSurfaceView(SurfaceView surfaceView, Bitmap bitmap) {
        AbstractC1451100nkv abstractC1451100nkv = this.mStrategy;
        if (abstractC1451100nkv != null) {
            abstractC1451100nkv.LJIIIZ(surfaceView, bitmap);
        }
    }

    @Override // X.AbstractBinderC1450780nkP
    public void setData(Intent intent, boolean z) {
        super.setData(intent, z);
        AbstractC1451100nkv abstractC1451100nkv = this.mStrategy;
        if (abstractC1451100nkv == null) {
            return;
        }
        abstractC1451100nkv.LJFF(intent, z);
    }

    private void stopStream(int i, boolean z) {
        if (this.mLiveStatus != LiveStatus.LIVING) {
            return;
        }
        this.mStrategy.LJIILIIL();
        InterfaceC1450320njf interfaceC1450320njf = this.mUiListener;
        if (interfaceC1450320njf != null) {
            ((C1450310nje) interfaceC1450320njf).LIZ(i);
        }
        InterfaceC1450130njM interfaceC1450130njM = this.mPushStreamReporter;
        if (interfaceC1450130njM != null && !z) {
            interfaceC1450130njM.onStop(i);
        }
        this.mLiveStatus = LiveStatus.FINISHED;
    }

    @Override // X.AbstractBinderC1450780nkP
    public void setData(Intent intent, boolean z, Runnable runnable) {
        super.setData(intent, z, runnable);
        AbstractC1451100nkv abstractC1451100nkv = this.mStrategy;
        if (abstractC1451100nkv == null) {
            return;
        }
        abstractC1451100nkv.LJI(intent, z, runnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initPushStreamReporter$3(int i, boolean z, int i2, Throwable th) {
        if (z) {
            LiveMode liveMode = LiveMode.SCREEN_RECORD;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("code:");
            sb.append(i2);
            CoreLinkTrace.LJIIJ("game_broadcast_core_trace_close_room_state", StringBuilderCache.release(sb), liveMode);
        }
        if (i2 == 30001 || i2 == 50002 || i2 == 30003) {
            stopStream(1, false);
            InterfaceC1450320njf interfaceC1450320njf = this.mUiListener;
            if (interfaceC1450320njf != null) {
                ((C1450310nje) interfaceC1450320njf).LIZ(1);
            }
        }
    }
}
