package com.bytedance.android.live.liveinteract.plantform.utils;

import X.C02PF;
import X.C0C3E;
import X.C0C3Q;
import X.C0C58;
import X.C0C8C;
import X.C0C8G;
import X.C0C8L;
import X.C0C8M;
import X.C0CBI;
import X.C0CCE;
import X.C0CFL;
import X.C0CFM;
import X.C0CFS;
import X.C0CHK;
import X.C0CI6;
import X.C0CKT;
import X.C0CKV;
import X.C292570BSa;
import X.C307660Buz;
import X.C309360Bxj;
import X.C309430Bxq;
import X.C311630C3i;
import X.C667060PzJ;
import X.InterfaceC1702406ep;
import X.InterfaceC304490Bps;
import X.InterfaceC312270C5u;
import X.InterfaceC313450CAi;
import Y.AConsumerS94S0100000_6;
import android.content.Context;
import android.util.Log;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.api.IMiddlewareBroadcastService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.core.utils.KotlinUtilsKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.LinkWindowLayoutConfig;
import com.bytedance.android.live.liveinteract.plantform.model.IMCUContent;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livelinksdk.model.Config;
import com.bytedance.android.livesdk.chatroom.model.interact.ICrossRoomLinkmicRtcInfo;
import com.bytedance.android.livesdk.config.LIVE_MCU_FALLBACK_PROTECT_TIME;
import com.bytedance.android.livesdk.config.LIVE_MCU_PLAY_FAILED_RETRY_TIMES;
import com.bytedance.android.livesdk.config.LIVE_MCU_TEST_FALL_BACK;
import com.bytedance.android.livesdk.config.LIVE_MULTI_AUDIO_PUB_STREAM_FALL_BACK_PROTECT;
import com.bytedance.android.livesdk.config.LIVE_MULTI_PUB_STREAM_FALL_BACK_PROTECT;
import com.bytedance.android.livesdk.config.LIVE_MULTI_PUB_STREAM_SUCCEED_CODES;
import com.bytedance.android.livesdk.config.LIVE_ROOM_BATTLE_ENABLE_RTC_MCU;
import com.bytedance.android.livesdk.config.LIVE_ROOM_BATTLE_VIDEO_REMOTE_MUTE_FALLBACK;
import com.bytedance.android.livesdk.config.LIVE_SAAS_ROOM_FIGHT_PUBLIC_STREAM_SWITCH_TO_SINGLE_VIEW;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.link.model.bridge.IMultiRtcInfoBridge;
import com.bytedance.android.livesdk.link.model.bridge.IRoomLinkerContentBridge;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.avframework.mixer.VideoMixer;
import com.ss.avframework.opengl.RenderVideoSink;
import com.ss.bytertc.engine.data.VideoFrameInfo;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Predicate;
import io.reactivex.subjects.BehaviorSubject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes52.dex */
public final class LinkRoomFightStreamManager {
    public final IRoom LIZ;
    public final C0CFM LIZIZ;
    public final C0CHK LIZJ;
    public final C0C8C LIZLLL;
    public final String LJ;
    public String LJFF;
    public RenderVideoSink LJI;
    public final BehaviorSubject<PublicStreamPlayState> LJII;
    public final BehaviorSubject<PublicStreamClientMixStrategy> LJIIIIZZ;
    public final SurfaceView LJIIIZ;
    public final SurfaceView LJIIJ;
    public final boolean LJIIJJI;
    public final boolean LJIIL;
    public LinkWindowLayoutConfig LJIILIIL;
    public final CompositeDisposable LJIILJJIL;
    public int LJIILL;

    public final SurfaceView LIZLLL() {
        if (this.LJIIJJI) {
            return this.LJIIJ;
        }
        SurfaceView surfaceView = this.LJIIIZ;
        Intrinsics.checkNotNull(surfaceView);
        return surfaceView;
    }

    public final Integer LIZIZ() {
        PublicStreamClientMixStrategy value = this.LJIIIIZZ.getValue();
        if (value != null) {
            return Integer.valueOf(value.ordinal());
        }
        return null;
    }

    public final Integer LIZJ() {
        PublicStreamPlayState value = this.LJII.getValue();
        if (value != null) {
            return Integer.valueOf(value.ordinal());
        }
        return null;
    }

    public final boolean LJFF() {
        String str;
        C0CBI c0cbiLJ;
        boolean z = this.LJIIL;
        if ((z || ((c0cbiLJ = LJ(z)) != null && c0cbiLJ.LJJ())) && LIVE_ROOM_BATTLE_ENABLE_RTC_MCU.INSTANCE.getValue().booleanValue() && (str = this.LJFF) != null && str.length() > 0) {
            return true;
        }
        return false;
    }

    public final void LJIIJJI() {
        boolean z;
        String rivalsStreamId;
        if (!C311630C3i.LIZJ()) {
            return;
        }
        if (this.LJIIIIZZ.getValue() != PublicStreamClientMixStrategy.Purpose && this.LJIIIIZZ.getValue() != PublicStreamClientMixStrategy.Using) {
            z = false;
        } else {
            z = true;
        }
        LJIILL(z);
        IMCUContent iMCUContent = C0C58.LJIIL().LJIJ;
        if (iMCUContent != null) {
            rivalsStreamId = iMCUContent.getRivalsStreamId();
        } else {
            rivalsStreamId = null;
        }
        this.LJFF = rivalsStreamId;
        LJIILLIIL();
    }

    public final void LJIIL() {
        if (!C311630C3i.LIZJ()) {
            return;
        }
        LJIILJJIL();
        this.LIZIZ.D2(this.LJFF, "stop_rtc");
        this.LJII.onNext(PublicStreamPlayState.End);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#PublicStreamMix# onStopRtcSuccess, publicStreamPlayStateSubject = ");
        sb.append(this.LJII.getValue());
        ALogger.w("link_room_fight", StringBuilderCache.release(sb));
        LJIILIIL();
        UtilityKotlinExtentionsKt.LJIJI(LIZLLL());
    }

    public final void LJIILIIL() {
        if (this.LJI != null) {
            String str = this.LJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#PublicStreamMix# releaseMcuFrameRenderer, stackTrace = ");
            sb.append(Log.getStackTraceString(new Throwable()));
            ALogger.w(str, StringBuilderCache.release(sb));
            RenderVideoSink renderVideoSink = this.LJI;
            if (renderVideoSink != null) {
                renderVideoSink.updateDescription(VideoMixer.VideoMixerDescription.INVISIABLE());
            }
            RenderVideoSink renderVideoSink2 = this.LJI;
            if (renderVideoSink2 != null) {
                renderVideoSink2.release();
            }
            this.LJI = null;
        }
    }

    public final void LJI() {
        Integer numValueOf;
        PublicStreamPlayState value = this.LJII.getValue();
        PublicStreamPlayState publicStreamPlayState = PublicStreamPlayState.Fallback;
        if (value == publicStreamPlayState) {
            ALogger.i("link_room_fight", "already not use mcu, no need to fallback");
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleFallbackToCrossRoomStream: peer size ");
        List<C0CI6> value2 = this.LIZJ.LJI.getValue();
        if (value2 != null) {
            numValueOf = Integer.valueOf(value2.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(", publicStreamClientMixStrategy = ");
        sb.append(this.LJIIIIZZ.getValue());
        ALogger.i("link_room_fight", StringBuilderCache.release(sb));
        if (this.LJIIIIZZ.getValue() == PublicStreamClientMixStrategy.Using && this.LJIIL) {
            this.LJIIIIZZ.onNext(PublicStreamClientMixStrategy.Fallback);
            LJIILIIL();
            this.LIZIZ.LLFFF(true);
        } else {
            UtilityKotlinExtentionsKt.LJIJI(LIZLLL());
        }
        this.LIZIZ.D2(this.LJFF, "fallback");
        this.LJII.onNext(publicStreamPlayState);
    }

    public final void LJII() {
        C0CCE value;
        BehaviorSubject behaviorSubjectLJJIIJ;
        Disposable disposableSubscribe;
        InterfaceC312270C5u value2;
        BehaviorSubject behaviorSubjectLJJIIJ2;
        Disposable disposableSubscribe2;
        if (this.LJIIJJI) {
            InterfaceC1702406ep<InterfaceC312270C5u> interfaceC1702406epLJJ = C309360Bxj.LJFF().LJJ();
            if (interfaceC1702406epLJJ != null && (value2 = interfaceC1702406epLJJ.getValue()) != null && (behaviorSubjectLJJIIJ2 = value2.LJJIIJ()) != null && (disposableSubscribe2 = behaviorSubjectLJJIIJ2.subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 300), 137))) != null) {
                this.LJIILJJIL.add(disposableSubscribe2);
                return;
            }
            return;
        }
        InterfaceC1702406ep<C0CCE> interfaceC1702406epLLIIZ = C309360Bxj.LJFF().LLIIZ();
        if (interfaceC1702406epLLIIZ == null || (value = interfaceC1702406epLLIIZ.getValue()) == null || (behaviorSubjectLJJIIJ = value.LJJIIJ()) == null || (disposableSubscribe = behaviorSubjectLJJIIJ.subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 301), 137))) == null) {
            return;
        }
        this.LJIILJJIL.add(disposableSubscribe);
    }

    public final void LJIILJJIL() {
        Boolean boolValueOf;
        InterfaceC313450CAi interfaceC313450CAiLJJIJIIJI;
        C0CBI c0cbiLJ = LJ(this.LJIIL);
        if (c0cbiLJ == null) {
            return;
        }
        String str = C0C58.LJIIL().LJIIJ;
        String str2 = this.LJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("livecore version ");
        sb.append(((IMiddlewareBroadcastService) ServiceManager.LJIIJ(IMiddlewareBroadcastService.class)).getLiveCoreVersion());
        ALogger.d(str2, StringBuilderCache.release(sb));
        String str3 = this.LJ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("stopForwardStreamCrossRoom isEngineOn: ");
        sb2.append(c0cbiLJ.isEngineOn());
        sb2.append(" isForwardCrossRoom: ");
        InterfaceC313450CAi interfaceC313450CAiLJJIJIIJI2 = c0cbiLJ.LJJIJIIJI();
        if (interfaceC313450CAiLJJIJIIJI2 != null) {
            boolValueOf = Boolean.valueOf(interfaceC313450CAiLJJIJIIJI2.LJJIJLIJ());
        } else {
            boolValueOf = null;
        }
        sb2.append(boolValueOf);
        sb2.append(" localInfo: ");
        sb2.append(str);
        ALogger.d(str3, StringBuilderCache.release(sb2));
        if (c0cbiLJ.isEngineOn() && (interfaceC313450CAiLJJIJIIJI = c0cbiLJ.LJJIJIIJI()) != null && interfaceC313450CAiLJJIJIIJI.LJJIJLIJ()) {
            C0CKV.LIZ.LIZJ(str);
            InterfaceC313450CAi interfaceC313450CAiLJJIJIIJI3 = c0cbiLJ.LJJIJIIJI();
            if (interfaceC313450CAiLJJIJIIJI3 != null) {
                interfaceC313450CAiLJJIJIIJI3.LJFF(str);
            }
            String str4 = this.LJ;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("stopForwardStreamCrossRoom localInfo ");
            sb3.append(str);
            ALogger.d(str4, StringBuilderCache.release(sb3));
        }
    }

    public final void LJIILLIIL() throws JSONException {
        String str = this.LJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#PublicStreamMix# tryStartPlayPublicStream，shouldUseMcu = ");
        sb.append(LJFF());
        sb.append(", publicStreamClientMixStrategy = ");
        sb.append(this.LJIIIIZZ.getValue());
        ALogger.w(str, StringBuilderCache.release(sb));
        if (LJFF()) {
            int i = 0;
            if (this.LJIIIIZZ.getValue() == PublicStreamClientMixStrategy.Purpose && this.LJIIL) {
                this.LJI = this.LIZIZ.l(this.LJFF, true);
                LiveTracingMonitor.EventModule eventModule = C0CFL.LIZ;
                String str2 = this.LJFF;
                if (str2 == null) {
                    str2 = "";
                }
                C0CFL.LJ(0, str2, true);
                this.LJIIIIZZ.onNext(PublicStreamClientMixStrategy.Using);
            } else if (LIVE_SAAS_ROOM_FIGHT_PUBLIC_STREAM_SWITCH_TO_SINGLE_VIEW.INSTANCE.getValue().booleanValue()) {
                this.LJI = this.LIZIZ.l(this.LJFF, true);
                LiveTracingMonitor.EventModule eventModule2 = C0CFL.LIZ;
                String str3 = this.LJFF;
                if (str3 == null) {
                    str3 = "";
                }
                C0CFL.LJ(0, str3, false);
            } else {
                int iT9 = this.LIZIZ.t9(LIZLLL());
                LiveTracingMonitor.EventModule eventModule3 = C0CFL.LIZ;
                String str4 = this.LJFF;
                if (str4 == null) {
                    str4 = "";
                }
                C0CFL.LJ(iT9, str4, false);
            }
            this.LJII.onNext(PublicStreamPlayState.Pulling);
            int iQ6 = -1;
            while (true) {
                if (i <= LIVE_MCU_PLAY_FAILED_RETRY_TIMES.INSTANCE.getValue().intValue()) {
                    if (iQ6 == 0) {
                        break;
                    }
                    iQ6 = this.LIZIZ.Q6(this.LJFF);
                    LiveTracingMonitor.EventModule eventModule4 = C0CFL.LIZ;
                    String str5 = this.LJFF;
                    if (str5 == null) {
                        str5 = "";
                    }
                    if (C0CFL.LIZJ()) {
                        JSONObject jSONObject = new JSONObject();
                        C02PF.LIZ("stream_id", str5, jSONObject);
                        C02PF.LIZ("result", Integer.valueOf(iQ6), jSONObject);
                        C02PF.LIZ("retry_count", Integer.valueOf(i), jSONObject);
                        C0CFL.LIZ(jSONObject);
                        if (iQ6 == 0) {
                            C0CFL.LJ = System.currentTimeMillis();
                        }
                        C0CKT.LJIJJLI(C0CKT.LIZ, LinkMonitorData.PlayPublicStream, jSONObject, C0CFL.LIZ, 0, null, false, null, 120);
                    }
                    i++;
                } else if (iQ6 != 0) {
                    LJI();
                    return;
                }
            }
            if (this.LJIIIIZZ.getValue() != PublicStreamClientMixStrategy.Using) {
                UtilityKotlinExtentionsKt.LJIL(LIZLLL());
                LIZLLL().setZOrderMediaOverlay(true);
            }
            Observable<Long> observableObserveOn = Observable.timer(LIVE_MCU_FALLBACK_PROTECT_TIME.INSTANCE.getValue().intValue(), TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread());
            BehaviorSubject<PublicStreamPlayState> behaviorSubject = this.LJII;
            final AFLambdaS358S0000000_6 aFLambdaS358S0000000_6 = AFLambdaS358S0000000_6.get$arr$(93);
            Disposable disposableSubscribe = observableObserveOn.takeUntil(behaviorSubject.filter(new Predicate(aFLambdaS358S0000000_6) { // from class: X.0CFO
                public final /* synthetic */ Function1 a;

                {
                    Intrinsics.checkNotNullParameter(aFLambdaS358S0000000_6, "function");
                    this.a = aFLambdaS358S0000000_6;
                }

                @Override // io.reactivex.functions.Predicate
                public final /* synthetic */ boolean test(Object obj) {
                    return ((Boolean) this.a.invoke(obj)).booleanValue();
                }
            })).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 303), 137));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            this.LJIILJJIL.add(disposableSubscribe);
            return;
        }
        this.LJIIIIZZ.onNext(PublicStreamClientMixStrategy.None);
    }

    public static C0CBI LJ(boolean z) {
        if (z) {
            InterfaceC304490Bps.O3.getClass();
            InterfaceC304490Bps interfaceC304490BpsLIZ = C0C8L.LIZ();
            if (interfaceC304490BpsLIZ != null) {
                return interfaceC304490BpsLIZ.getAnchorRtcManager();
            }
            return null;
        }
        C0C3Q.Q3.getClass();
        C0C3Q c0c3qLIZ = C0C8M.LIZ();
        if (c0c3qLIZ != null) {
            return c0c3qLIZ.LLZ();
        }
        return null;
    }

    public final void LJIIIIZZ(String str) {
        String strName;
        String str2 = str;
        if (LIVE_MCU_TEST_FALL_BACK.INSTANCE.getValue().booleanValue()) {
            ALogger.d("link_room_fight", "for test, force fall back to cross room stream, no need to send public stream first frame event.");
            return;
        }
        LiveTracingMonitor.EventModule eventModule = C0CFL.LIZ;
        if (str2 == null) {
            str2 = "";
        }
        PublicStreamPlayState value = this.LJII.getValue();
        if (value != null) {
            strName = value.name();
        } else {
            strName = null;
        }
        if (C0CFL.LIZJ()) {
            JSONObject jSONObject = new JSONObject();
            C02PF.LIZ("stream_id", str2, jSONObject);
            C02PF.LIZ("duration", Long.valueOf(System.currentTimeMillis() - C0CFL.LJ), jSONObject);
            if (strName != null) {
                C02PF.LIZ("public_stream_state", strName, jSONObject);
            }
            C0CFL.LIZ(jSONObject);
            C0CKT.LJIJJLI(C0CKT.LIZ, LinkMonitorData.FirstPublicStreamAudioFrameDecoded, jSONObject, C0CFL.LIZ, 0, null, false, null, 120);
        }
        if (LIVE_MULTI_AUDIO_PUB_STREAM_FALL_BACK_PROTECT.INSTANCE.getValue().booleanValue() && this.LJII.getValue() == PublicStreamPlayState.Fallback) {
            ALogger.e("link_room_fight", "public stream onFirstPublicStreamAudioFrame, is already fallback, won't use public stream!!");
            return;
        }
        this.LJII.onNext(PublicStreamPlayState.Playing);
        ALogger.w("link_room_fight", "public stream onFirstPublicStreamAudioFrame, try mute remote video stream");
        List<C0CI6> value2 = this.LIZJ.LJI.getValue();
        if (value2 == null) {
            return;
        }
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(value2, 10));
        Iterator<T> it = value2.iterator();
        while (it.hasNext()) {
            String interactId = ((C0CI6) it.next()).LIZ.getInteractId();
            if (interactId == null) {
                interactId = "";
            }
            LIZ(interactId, "room battle mcu");
            arrayList.add(Unit.INSTANCE);
        }
    }

    public final void LJIIZILJ(LinkWindowLayoutConfig layoutConfig) {
        C667060PzJ c667060PzJ;
        ViewGroup viewGroup;
        C0C8G c0c8g;
        C0CBI c0cbiLJLJLJ;
        Intrinsics.checkNotNullParameter(layoutConfig, "layoutConfig");
        this.LJIILIIL = layoutConfig;
        if (C311630C3i.LJ(layoutConfig.LJIJJ()) && this.LJIIJJI) {
            LinkWindowLayoutConfig linkWindowLayoutConfig = this.LJIILIIL;
            View viewLJJIJIIJIL = null;
            if (linkWindowLayoutConfig != null && (c667060PzJ = linkWindowLayoutConfig.LJIILL) != null) {
                C0CFS c0cfs = c667060PzJ.LIZJ;
                int i = c0cfs.LIZJ;
                int i2 = c0cfs.LIZLLL;
                ViewGroup viewGroupLJIILLIIL = UtilityKotlinExtentionsKt.LJIILLIIL(this.LJIIJ);
                if (viewGroupLJIILLIIL != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroupLJIILLIIL, this.LJIIJ);
                }
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i / 2, i2, 53);
                C0CFS c0cfs2 = c667060PzJ.LIZJ;
                layoutParams.leftMargin = c0cfs2.LIZ;
                layoutParams.topMargin = c0cfs2.LIZIZ;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.LJIIJ, layoutParams);
                if (!C307660Buz.LIZLLL() && (c0c8g = (C0C8G) this.LIZLLL.getScopeServiceOrNullInMultiLinkRoom(C0C8G.class)) != null && (c0cbiLJLJLJ = c0c8g.LJLJLJ()) != null && !c0cbiLJLJLJ.LJJ()) {
                    UtilityKotlinExtentionsKt.LJIJI(this.LJIIJ);
                }
                C0C3E c0c3eLIZ = C292570BSa.LIZ();
                if (c0c3eLIZ != null) {
                    viewLJJIJIIJIL = c0c3eLIZ.LJJIJIIJIL();
                }
                if ((viewLJJIJIIJIL instanceof ViewGroup) && (viewGroup = (ViewGroup) viewLJJIJIIJIL) != null) {
                    viewGroup.addView(this.LJIIJ);
                    UtilityKotlinExtentionsKt.LJIL(viewGroup);
                }
            }
        }
    }

    public final void LJIILL(boolean z) {
        ICrossRoomLinkmicRtcInfo crossRoomLinkmicRtcInfo;
        InterfaceC313450CAi interfaceC313450CAiLJJIJIIJI;
        Map<Long, String> rtcInfoMap;
        Long key;
        String str;
        String string;
        Map.Entry entryLIZIZ;
        ICrossRoomLinkmicRtcInfo crossRoomLinkmicRtcInfo2;
        String str2 = this.LJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("livecore version ");
        sb.append(((IMiddlewareBroadcastService) ServiceManager.LJIIJ(IMiddlewareBroadcastService.class)).getLiveCoreVersion());
        ALogger.d(str2, StringBuilderCache.release(sb));
        String str3 = this.LJ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("startForwardStreamToRooms rtcinfo ");
        IMultiRtcInfoBridge iMultiRtcInfoBridge = C0C58.LJIIL().LJIILIIL;
        Integer numValueOf = null;
        if (iMultiRtcInfoBridge != null) {
            crossRoomLinkmicRtcInfo = iMultiRtcInfoBridge.getCrossRoomLinkmicRtcInfo();
        } else {
            crossRoomLinkmicRtcInfo = null;
        }
        sb2.append(crossRoomLinkmicRtcInfo);
        ALogger.d(str3, StringBuilderCache.release(sb2));
        C0CBI c0cbiLJ = LJ(this.LJIIL);
        if (c0cbiLJ != null && c0cbiLJ.isEngineOn() && (interfaceC313450CAiLJJIJIIJI = c0cbiLJ.LJJIJIIJI()) != null && !interfaceC313450CAiLJJIJIIJI.LJJIJLIJ()) {
            String str4 = C0C58.LJIIL().LJIIJ;
            IMultiRtcInfoBridge iMultiRtcInfoBridge2 = C0C58.LJIIL().LJIILIIL;
            if (iMultiRtcInfoBridge2 != null && (crossRoomLinkmicRtcInfo2 = iMultiRtcInfoBridge2.getCrossRoomLinkmicRtcInfo()) != null) {
                rtcInfoMap = crossRoomLinkmicRtcInfo2.getRtcInfoMap();
            } else {
                rtcInfoMap = null;
            }
            Map.Entry<Long, ? extends IRoomLinkerContentBridge> entry = C0C58.LJIIL().LJIILL;
            if (entry != null) {
                key = entry.getKey();
            } else {
                key = null;
            }
            if (rtcInfoMap != null && (entryLIZIZ = KotlinUtilsKt.LIZIZ(rtcInfoMap)) != null) {
                str = (String) entryLIZIZ.getValue();
            } else {
                str = null;
            }
            String str5 = this.LJ;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("startForwardStreamToRooms roomId ");
            sb3.append(key);
            sb3.append(" localRtc ");
            sb3.append(str4);
            sb3.append(" remoteInfo ");
            sb3.append(str);
            ALogger.d(str5, StringBuilderCache.release(sb3));
            C0CKV c0ckv = C0CKV.LIZ;
            if (key != null) {
                string = key.toString();
            } else {
                string = null;
            }
            c0ckv.LIZIZ(string, str4, str);
            if (key != null && key.longValue() > 0 && str4 != null && str != null) {
                InterfaceC313450CAi interfaceC313450CAiLJJIJIIJI2 = c0cbiLJ.LJJIJIIJI();
                if (interfaceC313450CAiLJJIJIIJI2 != null) {
                    interfaceC313450CAiLJJIJIIJI2.LJJLIIIJJIZ();
                }
                InterfaceC313450CAi interfaceC313450CAiLJJIJIIJI3 = c0cbiLJ.LJJIJIIJI();
                if (interfaceC313450CAiLJJIJIIJI3 != null) {
                    numValueOf = Integer.valueOf(interfaceC313450CAiLJJIJIIJI3.LJJIJIL(key.toString(), str4, str, z));
                }
                String str6 = this.LJ;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("startForwardStreamToRooms result ");
                sb4.append(numValueOf);
                ALogger.d(str6, StringBuilderCache.release(sb4));
            }
        }
    }

    public final void LJIJ(int i) {
        String rivalsStreamId;
        Config.MixStreamType mixStreamType;
        boolean z;
        if (i == 16) {
            if (this.LJIILL != 16) {
                IMCUContent iMCUContent = C0C58.LJIIL().LJIJ;
                Boolean boolValueOf = null;
                if (iMCUContent != null) {
                    rivalsStreamId = iMCUContent.getRivalsStreamId();
                } else {
                    rivalsStreamId = null;
                }
                this.LJFF = rivalsStreamId;
                Disposable disposableSubscribe = RxUtilKt.LJ(this.LIZJ.LJI).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 302), 137));
                Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
                this.LJIILJJIL.add(disposableSubscribe);
                IMCUContent iMCUContent2 = C0C58.LJIIL().LJIJ;
                IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
                if (iInteractService != null) {
                    mixStreamType = iInteractService.getMixStreamType();
                } else {
                    mixStreamType = null;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("window manager start，should use mcu ");
                sb.append(LJFF());
                sb.append(", mcu content ");
                sb.append(iMCUContent2);
                sb.append(" isAnchor ");
                sb.append(this.LJIIL);
                sb.append(" isEngineOn ");
                C0CBI c0cbiLJ = LJ(this.LJIIL);
                if (c0cbiLJ != null) {
                    boolValueOf = Boolean.valueOf(c0cbiLJ.isEngineOn());
                }
                sb.append(boolValueOf);
                sb.append(" currentStreamMixType ");
                sb.append(mixStreamType);
                ALogger.w("link_room_fight", StringBuilderCache.release(sb));
                if (this.LJIIIIZZ.getValue() != PublicStreamClientMixStrategy.Purpose && this.LJIIIIZZ.getValue() != PublicStreamClientMixStrategy.Using) {
                    z = false;
                } else {
                    z = true;
                }
                LJIILL(z);
                RenderVideoSink renderVideoSink = this.LJI;
                if (renderVideoSink != null) {
                    renderVideoSink.updateDescription(VideoMixer.VideoMixerDescription.INVISIABLE());
                }
                UtilityKotlinExtentionsKt.LJIJI(LIZLLL());
                LJIILLIIL();
                Disposable disposableSubscribe2 = this.LJII.subscribe(new AConsumerS94S0100000_6((Function1) AFLambdaS358S0000000_6.get$arr$(92), 137));
                Intrinsics.checkNotNullExpressionValue(disposableSubscribe2, "subscribe(...)");
                this.LJIILJJIL.add(disposableSubscribe2);
            }
        } else if (i != 16 && this.LJIILL == 16) {
            LJIILJJIL();
            this.LIZIZ.D2(this.LJFF, "layout_end");
            this.LJII.onNext(PublicStreamPlayState.End);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("#PublicStreamMix# wm end, publicStreamPlayStateSubject = ");
            sb2.append(this.LJII.getValue());
            ALogger.w("link_room_fight", StringBuilderCache.release(sb2));
            LJIILIIL();
            UtilityKotlinExtentionsKt.LJIJI(LIZLLL());
        }
        this.LJIILL = i;
    }

    public final void LJIIJ(String str, int i) {
        LiveTracingMonitor.EventModule eventModule = C0CFL.LIZ;
        if (str == null) {
            str = "";
        }
        if (C0CFL.LIZJ()) {
            JSONObject jSONObject = new JSONObject();
            C02PF.LIZ("stream_id", str, jSONObject);
            C02PF.LIZ("duration", Long.valueOf(System.currentTimeMillis() - C0CFL.LJ), jSONObject);
            C0CFL.LIZ(jSONObject);
            C0CKT.LJIJJLI(C0CKT.LIZ, LinkMonitorData.PlayPublicStreamResult, jSONObject, C0CFL.LIZ, i, null, false, null, 112);
        }
        LIVE_MULTI_PUB_STREAM_SUCCEED_CODES live_multi_pub_stream_succeed_codes = LIVE_MULTI_PUB_STREAM_SUCCEED_CODES.INSTANCE;
        if (live_multi_pub_stream_succeed_codes.getValue().contains(String.valueOf(i))) {
            ALogger.i("link_room_fight", "on play public stream success.");
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("on play public stream failed. errorCode: ");
        sb.append(i);
        sb.append(", code: ");
        sb.append(live_multi_pub_stream_succeed_codes.getValue());
        ALogger.e("link_room_fight", StringBuilderCache.release(sb));
        LJI();
    }

    public final void LIZ(String str, String str2) {
        boolean z;
        Boolean boolValueOf;
        C0CBI c0cbiLJ;
        C0CBI c0cbiLJ2;
        IRoomLinkerContentBridge value;
        if (this.LJII.getValue() == PublicStreamPlayState.Playing) {
            this.LIZIZ.LJJLIIIJJI(str, true);
            this.LIZIZ.LJIIIZ(str, true, "room battle mcu");
            return;
        }
        if (LIVE_ROOM_BATTLE_VIDEO_REMOTE_MUTE_FALLBACK.INSTANCE.getValue().booleanValue()) {
            this.LIZIZ.LJJLIIIJJI(str, false);
        }
        Map.Entry<Long, ? extends IRoomLinkerContentBridge> entry = C0C58.LJIIL().LJIILL;
        if (entry != null && (value = entry.getValue()) != null && value.getRoomLinkSilenceStatus() == 1) {
            z = true;
        } else {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("remoteSilence ");
        sb.append(z);
        sb.append(" user ");
        sb.append(str);
        sb.append(" silence state ");
        C0CBI c0cbiLJ3 = LJ(this.LJIIL);
        if (c0cbiLJ3 != null) {
            boolValueOf = Boolean.valueOf(c0cbiLJ3.LJJLL(str));
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        sb.append(" reason ");
        sb.append(str2);
        ALogger.w("link_room_fight", StringBuilderCache.release(sb));
        if (z) {
            C0CBI c0cbiLJ4 = LJ(this.LJIIL);
            if (c0cbiLJ4 == null || c0cbiLJ4.LJJLL(str) || (c0cbiLJ2 = LJ(this.LJIIL)) == null) {
                return;
            }
            c0cbiLJ2.LLLLLLZZ(str, true, "room battle cross silence", false);
            return;
        }
        C0CBI c0cbiLJ5 = LJ(this.LJIIL);
        if (c0cbiLJ5 == null || !c0cbiLJ5.LJJLL(str) || (c0cbiLJ = LJ(this.LJIIL)) == null) {
            return;
        }
        c0cbiLJ.LLLLLLZZ(str, false, "room battle cross silence", false);
    }

    public final void LJIIIZ(String str, VideoFrameInfo videoFrameInfo) {
        int i;
        String strName;
        String str2 = str;
        if (LIVE_MCU_TEST_FALL_BACK.INSTANCE.getValue().booleanValue()) {
            ALogger.d("link_room_fight", "for test, force fall back to cross room stream, no need to send public stream first frame event.");
            return;
        }
        LiveTracingMonitor.EventModule eventModule = C0CFL.LIZ;
        if (str2 == null) {
            str2 = "";
        }
        int i2 = 0;
        if (videoFrameInfo != null) {
            i = videoFrameInfo.width;
            i2 = videoFrameInfo.height;
        } else {
            i = 0;
        }
        PublicStreamPlayState value = this.LJII.getValue();
        if (value != null) {
            strName = value.name();
        } else {
            strName = null;
        }
        if (C0CFL.LIZJ()) {
            JSONObject jSONObject = new JSONObject();
            C02PF.LIZ("stream_id", str2, jSONObject);
            C02PF.LIZ("width", Integer.valueOf(i), jSONObject);
            C02PF.LIZ("height", Integer.valueOf(i2), jSONObject);
            if (strName != null) {
                C02PF.LIZ("public_stream_state", strName, jSONObject);
            }
            C02PF.LIZ("duration", Long.valueOf(System.currentTimeMillis() - C0CFL.LJ), jSONObject);
            C0CFL.LIZ(jSONObject);
            C0CKT.LJIJJLI(C0CKT.LIZ, LinkMonitorData.FirstPublicStreamVideoFrameDecoded, jSONObject, C0CFL.LIZ, 0, null, false, null, 120);
        }
        if (LIVE_MULTI_PUB_STREAM_FALL_BACK_PROTECT.INSTANCE.getValue().booleanValue() && this.LJII.getValue() == PublicStreamPlayState.Fallback) {
            ALogger.e("link_room_fight", "public stream onFirstPublicStreamVideoFrameDecoded, is already fallback, won't use public stream!!");
            return;
        }
        this.LJII.onNext(PublicStreamPlayState.Playing);
        ALogger.w("link_room_fight", "public stream onFirstPublicStreamVideoFrameDecoded, try mute remote video stream");
        List<C0CI6> value2 = this.LIZJ.LJI.getValue();
        if (value2 == null) {
            return;
        }
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(value2, 10));
        Iterator<T> it = value2.iterator();
        while (it.hasNext()) {
            String interactId = ((C0CI6) it.next()).LIZ.getInteractId();
            if (interactId == null) {
                interactId = "";
            }
            LIZ(interactId, "room battle mcu");
            arrayList.add(Unit.INSTANCE);
        }
    }

    public LinkRoomFightStreamManager(Context context, ConstraintLayout containerView, IRoom room, C0CFM callBack, C0CHK linkRoomFightDataMergeCenter, C0C8C scopeProvider) {
        String rivalsStreamId;
        int iLJ;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        Intrinsics.checkNotNullParameter(linkRoomFightDataMergeCenter, "linkRoomFightDataMergeCenter");
        Intrinsics.checkNotNullParameter(scopeProvider, "scopeProvider");
        this.LIZ = room;
        this.LIZIZ = callBack;
        this.LIZJ = linkRoomFightDataMergeCenter;
        this.LIZLLL = scopeProvider;
        this.LJ = "link_room_fight";
        IMCUContent iMCUContent = C0C58.LJIIL().LJIJ;
        if (iMCUContent != null) {
            rivalsStreamId = iMCUContent.getRivalsStreamId();
        } else {
            rivalsStreamId = null;
        }
        this.LJFF = rivalsStreamId;
        BehaviorSubject<PublicStreamPlayState> behaviorSubjectCreateDefault = BehaviorSubject.createDefault(PublicStreamPlayState.None);
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault, "createDefault(...)");
        this.LJII = behaviorSubjectCreateDefault;
        BehaviorSubject<PublicStreamClientMixStrategy> behaviorSubjectCreateDefault2 = BehaviorSubject.createDefault(PublicStreamClientMixStrategy.None);
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault2, "createDefault(...)");
        this.LJIIIIZZ = behaviorSubjectCreateDefault2;
        this.LJIIIZ = (SurfaceView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(containerView, R.id.u5e);
        this.LJIIJ = new SurfaceView(context);
        this.LJIIJJI = room.isLiveTypeAudio();
        this.LJIIL = C307660Buz.LIZLLL();
        this.LJIILJJIL = new CompositeDisposable();
        if (new SSettingKey<Boolean>() { // from class: X.0CFP
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue()) {
            iLJ = 0;
        } else {
            iLJ = C309430Bxq.LJ();
        }
        this.LJIILL = iLJ;
    }
}
