package com.bytedance.android.livesdk.chatroom.widget;

import X.C06Z7;
import X.C06Z9;
import X.C06ZA;
import X.C06ZD;
import X.C1718006hL;
import X.InterfaceC1162204Zt;
import X.InterfaceC1591810rPs;
import X.InterfaceC1616790s4A;
import X.InterfaceC1702406ep;
import X.InterfaceC1715406gv;
import X.InterfaceC1716506h6;
import Y.ACListenerS41S0100000_3;
import Y.AConsumerS91S0100000_3;
import Y.AObjectS143S0100000_3;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.kt.DataContextExtensionKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdk.chatroom.progress.service.IPlayerProgressService;
import com.bytedance.android.livesdk.chatroom.progressbar.IProgressCastService;
import com.bytedance.android.livesdk.chatroom.view.PlayPauseView;
import com.bytedance.android.livesdk.chatroom.widget.PlayerControlWidget;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeHighLight;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.ss.android.ugc.aweme.R;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public abstract class PlayerControlWidget extends LiveRecyclableWidget {
    public static final /* synthetic */ int o = 0;
    public PlayPauseView a;
    public LottieAnimationView b;
    public IPlayerProgressService c;
    public C1718006hL d;
    public boolean f;
    public boolean h;
    public C06ZA j;
    public InterfaceC1715406gv k;
    public IProgressCastService l;

    /* renamed from: m, reason: collision with root package name */
    public InterfaceC1591810rPs f6410m;
    public int e = 1;
    public int g = 1;
    public CompositeDisposable i = new CompositeDisposable();
    public final C06Z9 n = new InterfaceC1716506h6() { // from class: X.06Z9
        @Override // X.InterfaceC1716506h6
        public final void LJIJ() {
        }

        @Override // X.InterfaceC1716506h6
        public final void S() {
        }

        @Override // X.InterfaceC1716506h6
        public final void U() {
        }

        @Override // X.InterfaceC1716506h6
        public final void W() {
        }

        @Override // X.InterfaceC1716506h6
        public final void X() {
        }

        @Override // X.InterfaceC1716506h6
        public final void Y(boolean z) {
        }

        @Override // X.InterfaceC1716506h6
        public final void onRenderStart() {
        }

        @Override // X.InterfaceC1716506h6
        public final void onSeekStart() {
        }

        @Override // X.InterfaceC1716506h6
        public final void LJJIJL() {
            PlayerControlWidget playerControlWidget = this.LIZ;
            C1718006hL c1718006hL = playerControlWidget.d;
            if (c1718006hL != null) {
                c1718006hL.b = Boolean.TRUE;
            }
            if (playerControlWidget.th()) {
                return;
            }
            this.LIZ.Ig(true);
        }

        @Override // X.InterfaceC1716506h6
        public final void onPlayPause() {
            PlayerControlWidget playerControlWidget = this.LIZ;
            C1718006hL c1718006hL = playerControlWidget.d;
            if (c1718006hL != null) {
                c1718006hL.b = Boolean.FALSE;
            }
            if (playerControlWidget.th()) {
                return;
            }
            this.LIZ.Ig(false);
        }

        @Override // X.InterfaceC1716506h6
        public final void LLIILZL() {
            C1718006hL c1718006hL;
            if (!this.LIZ.th() && (c1718006hL = this.LIZ.d) != null && Intrinsics.areEqual(c1718006hL.b, Boolean.FALSE)) {
                this.LIZ.Lg().LIZJ();
            }
        }

        @Override // X.InterfaceC1716506h6
        public final void LLJJIJI(EpisodeHighLight episodeHighLight) {
            Intrinsics.checkNotNullParameter(episodeHighLight, "episodeHighLight");
        }

        @Override // X.InterfaceC1716506h6
        public final void T(EpisodeHighLight episodeHighLight, Pair<Integer, Boolean> pair) {
            C1664706Xa.LIZ(episodeHighLight, pair);
        }

        @Override // X.InterfaceC1716506h6
        public final void V(EpisodeHighLight episodeHighLight, Pair<Integer, Boolean> pair) {
            C1664706Xa.LIZIZ(episodeHighLight, pair);
        }
    };

    public abstract C06ZA Kg();

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d4399;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final ILivePlayerClient Jg() {
        C06ZA c06za = this.j;
        if (c06za != null) {
            return c06za.getLivePlayerClient();
        }
        return null;
    }

    public final PlayPauseView Lg() {
        PlayPauseView playPauseView = this.a;
        if (playPauseView != null) {
            return playPauseView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("ivPlay");
        return null;
    }

    public final boolean th() {
        IProgressCastService iProgressCastService = this.l;
        if (iProgressCastService == null || !iProgressCastService.isByteMatchCasting(this.dataCenter)) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public void onResume() {
        InterfaceC1591810rPs interfaceC1591810rPs;
        InterfaceC1702406ep<C06ZD> interfaceC1702406epVb;
        super.onResume();
        if (!this.f && (interfaceC1591810rPs = this.f6410m) != null && (interfaceC1702406epVb = interfaceC1591810rPs.vb()) != null) {
            interfaceC1702406epVb.LIZ(new ALambdaS887S0100000_3(this, 697));
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public void onUnload() {
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtTa;
        InterfaceC1591810rPs interfaceC1591810rPs = this.f6410m;
        boolean z = false;
        if (interfaceC1591810rPs != null && (interfaceC1162204ZtTa = interfaceC1591810rPs.Ta()) != null && this.g == interfaceC1162204ZtTa.getValue().intValue()) {
            z = true;
        }
        this.h = !z;
        IPlayerProgressService iPlayerProgressService = this.c;
        if (iPlayerProgressService == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressService");
            iPlayerProgressService = null;
        }
        iPlayerProgressService.removeProgressChangeListener(this.n);
        this.i.dispose();
    }

    public final void uh() {
        IRoomEventHub eventHub;
        ILivePlayerClient iLivePlayerClientJg;
        LifecycleOwner lifecycleOwner;
        ILivePlayerClient iLivePlayerClientJg2 = Jg();
        if (iLivePlayerClientJg2 != null && (eventHub = iLivePlayerClientJg2.getEventHub()) != null && (iLivePlayerClientJg = Jg()) != null && (lifecycleOwner = iLivePlayerClientJg.getLifecycleOwner()) != null) {
            if (Intrinsics.areEqual(eventHub.getPlaying().getValue(), Boolean.TRUE)) {
                IPlayerProgressService iPlayerProgressService = this.c;
                if (iPlayerProgressService == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("progressService");
                    iPlayerProgressService = null;
                }
                iPlayerProgressService.handleProgressListener(PlayerControlWidget$registerPlayerEvent$1.INSTANCE);
            }
            eventHub.getPlaying().observe(lifecycleOwner, new AObjectS143S0100000_3(this, 106));
            eventHub.getStopped().observe(lifecycleOwner, new AObjectS143S0100000_3(this, 107));
            eventHub.getPlayResume().observe(lifecycleOwner, new AObjectS143S0100000_3(this, 108));
        }
    }

    public final void resume() {
        long jLongValue;
        ILivePlayerClient iLivePlayerClientJg;
        String strLIZ;
        NextLiveData<Boolean> nextLiveDataLJI;
        InterfaceC1162204Zt<Long> cameraId;
        C1718006hL c1718006hL = this.d;
        if (c1718006hL != null) {
            jLongValue = (c1718006hL.pl1().getValue().longValue() - c1718006hL.bl1().getValue().longValue()) / 1000;
        } else {
            jLongValue = 0;
        }
        C06ZA c06za = this.j;
        if (c06za != null && c06za.LIZLLL(this.dataCenter)) {
            C06ZA c06za2 = this.j;
            if (c06za2 != null && (strLIZ = c06za2.LIZ(this.dataCenter)) != null) {
                C06ZA c06za3 = this.j;
                Long value = null;
                if (c06za3 != null) {
                    nextLiveDataLJI = c06za3.LJI(this.dataCenter);
                } else {
                    nextLiveDataLJI = null;
                }
                C06ZA c06za4 = this.j;
                if (c06za4 != null) {
                    ILivePlayerClient iLivePlayerClientJg2 = Jg();
                    Pair[] pairArr = new Pair[4];
                    String str = "0";
                    pairArr[0] = TuplesKt.to("is_preview", "0");
                    pairArr[1] = TuplesKt.to(MiPushCommandMessage.KEY_REASON, "click_play_button");
                    C06ZA c06za5 = this.j;
                    if (c06za5 != null && c06za5.LJIIIIZZ(this.dataCenter)) {
                        str = ProfileManager.VERSION;
                    }
                    pairArr[2] = TuplesKt.to("view_right", str);
                    InterfaceC1591810rPs interfaceC1591810rPs = this.f6410m;
                    if (interfaceC1591810rPs != null && (cameraId = interfaceC1591810rPs.getCameraId()) != null) {
                        value = cameraId.getValue();
                    }
                    pairArr[3] = TuplesKt.to("current_camera_id", String.valueOf(value));
                    c06za4.LIZIZ(iLivePlayerClientJg2, strLIZ, nextLiveDataLJI, MapsKt__MapsKt.mutableMapOf(pairArr), null);
                }
            }
            ILivePlayerClient iLivePlayerClientJg3 = Jg();
            if (iLivePlayerClientJg3 != null && iLivePlayerClientJg3.getBufferFull() && (iLivePlayerClientJg = Jg()) != null) {
                iLivePlayerClientJg.seekBy((int) jLongValue);
                return;
            }
            return;
        }
        ILivePlayerClient iLivePlayerClientJg4 = Jg();
        if (iLivePlayerClientJg4 != null && iLivePlayerClientJg4.getBufferFull()) {
            ILivePlayerClient iLivePlayerClientJg5 = Jg();
            if (iLivePlayerClientJg5 == null) {
                return;
            }
            iLivePlayerClientJg5.seekBy((int) jLongValue);
            return;
        }
        ILivePlayerClient iLivePlayerClientJg6 = Jg();
        if (iLivePlayerClientJg6 == null) {
            return;
        }
        iLivePlayerClientJg6.resume();
    }

    public final void Ig(boolean z) {
        this.e--;
        if (z) {
            LiveAccessibilityHelper.LIZIZ(Lg(), "暂停", true);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(Lg(), new ACListenerS41S0100000_3(this, 165));
            if (th()) {
                if (!Lg().getPlayStatus()) {
                    Lg().LIZJ();
                    return;
                }
                return;
            } else {
                if (Lg().getPlayStatus() || this.e >= 0) {
                    return;
                }
                Lg().LIZJ();
                return;
            }
        }
        LiveAccessibilityHelper.LIZIZ(Lg(), "播放", true);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(Lg(), new ACListenerS41S0100000_3(this, 166));
        if (th()) {
            if (!Lg().getPlayStatus()) {
                return;
            }
            Lg().LIZIZ();
        } else {
            if (!Lg().getPlayStatus() || this.e >= 0) {
                return;
            }
            Lg().LIZIZ();
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public void onLoad(Object[] objArr) {
        IProgressCastService iProgressCastServiceLJFF;
        InterfaceC1715406gv progressCastStreamShiftService;
        InterfaceC1591810rPs roomDataContext;
        int iIntValue;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLIZLLL;
        Disposable disposableLIZ;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLIZJ;
        Observable<Boolean> observableOnValueChanged;
        Disposable disposableSubscribe;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtCastScreenMode;
        Observable<Boolean> observableOnValueChanged2;
        Disposable disposableSubscribe2;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtCastScreenMode2;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtCastScreenMode3;
        InterfaceC1715406gv interfaceC1715406gv;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLIZJ2;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLIZLLL2;
        IPlayerProgressService iPlayerProgressServiceLLILL;
        InterfaceC1616790s4A<Boolean> interfaceC1616790s4AFl1;
        PublishSubject publishSubjectOnEvent;
        Disposable disposableSubscribe3;
        NextLiveData<Boolean> nextLiveDataLJI;
        NextLiveData<Boolean> nextLiveDataLJ;
        boolean z;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtTa;
        this.i = new CompositeDisposable();
        C06ZA c06zaKg = Kg();
        this.j = c06zaKg;
        IPlayerProgressService iPlayerProgressService = null;
        if (c06zaKg != null) {
            iProgressCastServiceLJFF = c06zaKg.LJFF();
        } else {
            iProgressCastServiceLJFF = null;
        }
        this.l = iProgressCastServiceLJFF;
        if (iProgressCastServiceLJFF != null) {
            progressCastStreamShiftService = iProgressCastServiceLJFF.getProgressCastStreamShiftService();
        } else {
            progressCastStreamShiftService = null;
        }
        this.k = progressCastStreamShiftService;
        IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
        if (iRoomContextService != null) {
            roomDataContext = iRoomContextService.getRoomDataContext(null, 0L);
        } else {
            roomDataContext = null;
        }
        this.f6410m = roomDataContext;
        if (roomDataContext != null && (interfaceC1162204ZtTa = roomDataContext.Ta()) != null) {
            iIntValue = interfaceC1162204ZtTa.getValue().intValue();
        } else {
            iIntValue = 1;
        }
        this.g = iIntValue;
        this.e = 1;
        boolean zBooleanValue = false;
        this.f = false;
        PlayPauseView playPauseView = (PlayPauseView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.o6__res_0x7f0a6502);
        Intrinsics.checkNotNullParameter(playPauseView, "<set-?>");
        this.a = playPauseView;
        LottieAnimationView lottieAnimationView = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.m74);
        Intrinsics.checkNotNullParameter(lottieAnimationView, "<set-?>");
        this.b = lottieAnimationView;
        if (isScreenPortrait()) {
            LayoutParamExtensionsKt.LJIILL(Lg(), UtilityKotlinExtentionsKt.LJIIJ(36));
            LayoutParamExtensionsKt.LJIIJ(Lg(), UtilityKotlinExtentionsKt.LJIIJ(36));
        } else {
            LayoutParamExtensionsKt.LJIILL(Lg(), UtilityKotlinExtentionsKt.LJIIJ(40));
            LayoutParamExtensionsKt.LJIIJ(Lg(), UtilityKotlinExtentionsKt.LJIIJ(40));
        }
        PlayPauseView playPauseViewLg = Lg();
        playPauseViewLg.LIZ();
        playPauseViewLg.setProgress(0.0f);
        playPauseViewLg.f6370m = true;
        C06Z7 c06z7 = (C06Z7) ServiceManager.getService(C06Z7.class);
        if (c06z7 != null && (iPlayerProgressServiceLLILL = c06z7.LLILL(this.dataCenter)) != null) {
            this.c = iPlayerProgressServiceLLILL;
            DataCenter dataCenter = this.dataCenter;
            Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
            C1718006hL c1718006hLProvideContext = iPlayerProgressServiceLLILL.provideContext(dataCenter);
            this.d = c1718006hLProvideContext;
            if (c1718006hLProvideContext != null) {
                ILivePlayerClient iLivePlayerClientJg = Jg();
                if (iLivePlayerClientJg != null && iLivePlayerClientJg.isPlaying()) {
                    z = true;
                } else {
                    z = false;
                }
                c1718006hLProvideContext.b = Boolean.valueOf(z);
            }
            C1718006hL c1718006hL = this.d;
            if (c1718006hL != null && Intrinsics.areEqual(c1718006hL.b, Boolean.FALSE)) {
                PlayPauseView playPauseViewLg2 = Lg();
                playPauseViewLg2.LIZ();
                playPauseViewLg2.setProgress(50.0f);
                playPauseViewLg2.f6370m = false;
                Ig(false);
            } else {
                Ig(true);
            }
            IPlayerProgressService iPlayerProgressService2 = this.c;
            if (iPlayerProgressService2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("progressService");
            } else {
                iPlayerProgressService = iPlayerProgressService2;
            }
            iPlayerProgressService.addProgressChangeListener(this.n);
            C06ZA c06za = this.j;
            if (c06za != null && (nextLiveDataLJ = c06za.LJ(this.dataCenter)) != null) {
                nextLiveDataLJ.observe(this, new AObjectS143S0100000_3(this, 119), true);
            }
            C06ZA c06za2 = this.j;
            if (c06za2 != null && (nextLiveDataLJI = c06za2.LJI(this.dataCenter)) != null) {
                nextLiveDataLJI.observe(this, new AObjectS143S0100000_3(this, 105), true);
            }
            C1718006hL c1718006hL2 = this.d;
            if (c1718006hL2 != null && (interfaceC1616790s4AFl1 = c1718006hL2.fl1()) != null && (publishSubjectOnEvent = interfaceC1616790s4AFl1.onEvent()) != null && (disposableSubscribe3 = publishSubjectOnEvent.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 696), 454))) != null) {
                RxUtilKt.LIZIZ(disposableSubscribe3, this.i);
            }
        }
        IProgressCastService iProgressCastService = this.l;
        if (iProgressCastService != null && (interfaceC1162204ZtCastScreenMode3 = iProgressCastService.castScreenMode(this.dataCenter)) != null && interfaceC1162204ZtCastScreenMode3.getValue().booleanValue()) {
            if (th() && (interfaceC1715406gv = this.k) != null && (interfaceC1162204ZtLIZJ2 = interfaceC1715406gv.LIZJ()) != null && interfaceC1162204ZtLIZJ2.getValue().booleanValue()) {
                InterfaceC1715406gv interfaceC1715406gv2 = this.k;
                if (interfaceC1715406gv2 != null && (interfaceC1162204ZtLIZLLL2 = interfaceC1715406gv2.LIZLLL()) != null && interfaceC1162204ZtLIZLLL2.getValue().booleanValue()) {
                    PlayPauseView playPauseViewLg3 = Lg();
                    playPauseViewLg3.LIZ();
                    playPauseViewLg3.setProgress(0.0f);
                    playPauseViewLg3.f6370m = true;
                } else {
                    PlayPauseView playPauseViewLg4 = Lg();
                    playPauseViewLg4.LIZ();
                    playPauseViewLg4.setProgress(50.0f);
                    playPauseViewLg4.f6370m = false;
                }
                this.contentView.setVisibility(0);
            } else {
                this.contentView.setVisibility(8);
            }
        } else {
            this.contentView.setVisibility(0);
        }
        IProgressCastService iProgressCastService2 = this.l;
        if (iProgressCastService2 != null && (interfaceC1162204ZtCastScreenMode2 = iProgressCastService2.castScreenMode(this.dataCenter)) != null) {
            zBooleanValue = interfaceC1162204ZtCastScreenMode2.getValue().booleanValue();
        }
        vh(zBooleanValue, true);
        IProgressCastService iProgressCastService3 = this.l;
        if (iProgressCastService3 != null && (interfaceC1162204ZtCastScreenMode = iProgressCastService3.castScreenMode(this.dataCenter)) != null && (observableOnValueChanged2 = interfaceC1162204ZtCastScreenMode.onValueChanged()) != null && (disposableSubscribe2 = observableOnValueChanged2.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 698), 454))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe2, this.i);
        }
        InterfaceC1715406gv interfaceC1715406gv3 = this.k;
        if (interfaceC1715406gv3 != null && (interfaceC1162204ZtLIZJ = interfaceC1715406gv3.LIZJ()) != null && (observableOnValueChanged = interfaceC1162204ZtLIZJ.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 699), 454))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.i);
        }
        InterfaceC1715406gv interfaceC1715406gv4 = this.k;
        if (interfaceC1715406gv4 != null && (interfaceC1162204ZtLIZLLL = interfaceC1715406gv4.LIZLLL()) != null && (disposableLIZ = DataContextExtensionKt.LIZ(interfaceC1162204ZtLIZLLL, new ALambdaS887S0100000_3(this, 700))) != null) {
            RxUtilKt.LIZIZ(disposableLIZ, this.i);
        }
    }

    public final void vh(boolean z, boolean z2) {
        InterfaceC1715406gv interfaceC1715406gv;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLIZJ;
        if (z) {
            if (th() && (interfaceC1715406gv = this.k) != null && (interfaceC1162204ZtLIZJ = interfaceC1715406gv.LIZJ()) != null && interfaceC1162204ZtLIZJ.getValue().booleanValue()) {
                this.contentView.setVisibility(0);
                return;
            } else {
                this.contentView.setVisibility(8);
                return;
            }
        }
        this.contentView.setVisibility(0);
        if (z2) {
            return;
        }
        PlayPauseView playPauseViewLg = Lg();
        playPauseViewLg.LIZ();
        playPauseViewLg.setProgress(0.0f);
        playPauseViewLg.f6370m = true;
        Ig(true);
    }
}
