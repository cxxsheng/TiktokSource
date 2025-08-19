package X;

import Y.AConsumerS102S0100000_15;
import android.view.SurfaceView;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.stream.CaptureAudioUploadController;
import com.bytedance.android.live.broadcastgame.api.InteractGameContext;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.LiveInfraSettingKeys;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livelinksdk.Client;
import com.bytedance.android.livesdk.chatroom.api.RoomRetrofitApi;
import com.bytedance.android.livesdk.chatroom.event.LinkCrossRoomEvent;
import com.bytedance.android.livesdk.chatroom.interact.LiveVideoClient$CC;
import com.bytedance.android.livesdk.chatroom.interact.LiveVideoClientFactory$CC;
import com.bytedance.android.livesdk.config.LIVE_AUDIO_RESOLUTION_OPT;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.avframework.livestreamv2.core.LiveCore;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.io.File;
import java.util.HashMap;
import java.util.List;

/* renamed from: X.0QHt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C672100QHt extends C0QI5 implements InterfaceC672270QIk, InterfaceC316240CLb, C0C8Q, Observer<KVData> {
    public Room g;
    public boolean h;
    public HandlerThreadC672160QHz i;
    public C672120QHv j;
    public AbstractC659440Pn1 k;
    public InterfaceC672830QKo l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f2015m;
    public Disposable n;
    public boolean o;
    public C672110QHu p;
    public LinkCrossRoomEvent q;
    public CaptureAudioUploadController r;
    public InterfaceC1450420njp s;

    /* renamed from: t, reason: collision with root package name */
    public C0QCN f2016t;

    @Override // X.C0C8Q
    public final /* synthetic */ void F8(String str, String str2) {
        LiveVideoClient$CC.$default$onRadioEffectChange(this, str, str2);
    }

    @Override // X.InterfaceC316240CLb
    public final /* synthetic */ InterfaceC639450Ovs getLiveStream() {
        return LiveVideoClientFactory$CC.$default$getLiveStream(this);
    }

    @Override // X.C0QI5, X.C0QI6, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.C0C8Q
    public final void pause() {
    }

    @Override // X.C0C8Q
    public final /* synthetic */ void r7(String str, String str2) {
        LiveVideoClient$CC.$default$onSpeaking(this, str, str2);
    }

    @Override // X.InterfaceC316240CLb
    public final void release() {
    }

    @Override // X.C0C8Q
    public final void resume() {
    }

    @Override // X.C0C8Q
    public final void F() {
        HandlerThreadC672160QHz handlerThreadC672160QHz = this.i;
        if (handlerThreadC672160QHz != null) {
            handlerThreadC672160QHz.LJII();
        }
    }

    @Override // X.InterfaceC316240CLb
    public final LiveCore getLiveCore() {
        return this.b.getLiveCore();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onPause() {
        super.onPause();
        InterfaceC1450420njp interfaceC1450420njp = this.s;
        if ((interfaceC1450420njp == null || !interfaceC1450420njp.broadcastFloatWindowManager().LIZIZ(this.g)) && !((IInteractService) ServiceManager.getService(IInteractService.class)).enableCaptureAudioOnBackground(true)) {
            InteractGameContext.o.getClass();
            if (InteractGameContext.Companion.LIZ()) {
                this.h = false;
                this.b.pause("live pause");
                return;
            }
        }
        this.h = true;
    }

    public final void Ig() {
        Room currentRoomFromRoomContext = ((ILiveRoomService) ServiceManager.getService(IRoomService.class)).getCurrentRoomFromRoomContext();
        if (currentRoomFromRoomContext != null && (System.currentTimeMillis() / 1000) - currentRoomFromRoomContext.getCreateTime() > new SSettingKey<Long>() { // from class: X.04U3
        }.getValue().longValue()) {
            HashMap<String, String> map = new HashMap<>();
            map.put("room_id", String.valueOf(currentRoomFromRoomContext.getId()));
            ((InterfaceC918970Zue) ((RoomRetrofitApi) LiveClient.get().getService(RoomRetrofitApi.class)).fetchRoom(map).observeOn(AndroidSchedulers.mainThread()).as(autoDispose())).LIZJ(new AConsumerS102S0100000_15(this, 37), new AConsumerS102S0100000_15(this, 39));
        }
    }

    @Override // X.C0QI6
    public final void LLIILII() {
        String str;
        this.a = false;
        if (LivePluginProperties.LIVE_GEN_PLAY_SHOW.LIZ().booleanValue()) {
            HashMap map = new HashMap();
            if (LivePluginProperties.LIVE_GEN_PLAY_OPEN.LIZ().booleanValue()) {
                str = "use";
            } else {
                str = "unuse";
            }
            map.put("user_status", str);
            Room room = this.g;
            if (room != null) {
                map.put("room_id", String.valueOf(room.getIdStr()));
                map.put("anchor_id", String.valueOf(this.g.getOwnerUserIdString()));
            }
            Room room2 = this.g;
            if (room2 != null && room2.hasCommerceGoods()) {
                map.put("is_ecom", ProfileManager.VERSION);
            } else {
                map.put("is_ecom", "0");
            }
            C2359291HGy.LIZLLL().sendLog("livesdk_live_replay_use", map, new C274780Aj3(), Room.class);
        }
    }

    @Override // X.C0QI6, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        HandlerThreadC672160QHz handlerThreadC672160QHz = this.i;
        if (handlerThreadC672160QHz != null) {
            handlerThreadC672160QHz.quitSafely();
            this.i = null;
        }
        CaptureAudioUploadController captureAudioUploadController = this.r;
        if (captureAudioUploadController != null) {
            ALogger.d("CaptureAudioUploadController", "stop");
            if (!((CompositeDisposable) captureAudioUploadController.LIZJ.getValue()).isDisposed()) {
                ((CompositeDisposable) captureAudioUploadController.LIZJ.getValue()).dispose();
            }
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(new File((String) captureAudioUploadController.LIZIZ.getValue()));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.l.bro.str7.cap8", "sto", "java/lang/Throwable", ProfileManager.VERSION);
                ALogger.e("CaptureAudioUploadController", th);
            }
            this.r = null;
        }
        this.dataCenter.removeObserver(this);
        this.k.LIZJ();
        LiveEffectContextFactoryDelegate$Type liveEffectContextFactoryDelegate$Type = LiveEffectContextFactoryDelegate$Type.DEFAULT;
        List<String> list = LiveEffectContext.LJII;
        C1435400nLb.LIZ(liveEffectContextFactoryDelegate$Type).LIZ().release(false);
        Disposable disposable = this.n;
        if (disposable != null && !disposable.isDisposed()) {
            this.n.dispose();
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onResume() {
        super.onResume();
        if (!this.h) {
            InterfaceC639450Ovs interfaceC639450Ovs = this.b;
            if (!HeliosOptimize.shouldSkip(9200004, interfaceC639450Ovs)) {
                Object[] objArr = {"live resume"};
                if (!HeliosOptimize.shouldSkip(9200004, interfaceC639450Ovs, objArr)) {
                    HeliosApiHook heliosApiHook = new HeliosApiHook();
                    ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)V");
                    extraInfo.setHashTokenValue(799487087);
                    extraInfo.psm = 0;
                    if (heliosApiHook.preInvoke(9200004, "com/bytedance/android/live/pushstream/ILiveStream", "resume", interfaceC639450Ovs, objArr, "void", extraInfo).isIntercept()) {
                        return;
                    }
                }
            }
            interfaceC639450Ovs.resume("live resume");
        }
    }

    @Override // X.InterfaceC672270QIk
    public final void p2() {
        int iY;
        int iD0;
        InterfaceC639450Ovs interfaceC639450Ovs = this.b;
        SurfaceView surfaceView = this.e;
        DataCenter dataCenter = this.dataCenter;
        if (interfaceC639450Ovs != null && surfaceView != null) {
            surfaceView.setVisibility(0);
            if (LIVE_AUDIO_RESOLUTION_OPT.INSTANCE.getValue().mEnable) {
                if (interfaceC639450Ovs.y() > 0) {
                    iY = interfaceC639450Ovs.y();
                } else {
                    iY = 480;
                }
                if (interfaceC639450Ovs.d0() > 0) {
                    iD0 = interfaceC639450Ovs.d0();
                } else {
                    iD0 = 864;
                }
                if (dataCenter != null) {
                    dataCenter.lambda$put$1("data_is_need_wait_encoder_format_changed_msg", Boolean.TRUE);
                    dataCenter.lambda$put$1("cdm_video_encoder_format_changed", Boolean.FALSE);
                }
                interfaceC639450Ovs.LLFF(iY, iD0);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0149  */
    @Override // X.C0QI5, X.C0QI6, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate() {
        /*
            Method dump skipped, instructions count: 403
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C672100QHt.onCreate():void");
    }

    @Override // X.InterfaceC316240CLb
    public final Client LJLJJL(C641020OyP c641020OyP) {
        return this.b.LJLJJL(c641020OyP);
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        KVData kVData = (KVData) obj;
        if (kVData != null && kVData.getKey().equals("cmd_reset_audio_widget_surface_view")) {
            ViewParent parent = this.e.getParent();
            if (parent instanceof ViewGroup) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, this.e);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.e, new FrameLayout.LayoutParams(-1, -1));
            this.containerView.addView(this.e);
            C631130OiS.LIZ(this.e, this.b);
        }
    }

    @Override // X.InterfaceC672270QIk
    public final void J2(C672130QHw c672130QHw) {
        if (c672130QHw.LIZ) {
            InterfaceC639450Ovs interfaceC639450Ovs = this.b;
            DataCenter dataCenter = this.dataCenter;
            int iY = c672130QHw.LIZIZ;
            int iD0 = c672130QHw.LIZJ;
            if (interfaceC639450Ovs != null && dataCenter != null && LIVE_AUDIO_RESOLUTION_OPT.INSTANCE.getValue().mEnable) {
                if (iY <= 0) {
                    if (interfaceC639450Ovs.y() > 0) {
                        iY = interfaceC639450Ovs.y();
                    } else {
                        iY = 480;
                    }
                }
                if (iD0 <= 0) {
                    if (interfaceC639450Ovs.d0() > 0) {
                        iD0 = interfaceC639450Ovs.d0();
                    } else {
                        iD0 = 864;
                    }
                }
                dataCenter.lambda$put$1("data_is_need_wait_encoder_format_changed_msg", Boolean.TRUE);
                dataCenter.lambda$put$1("cdm_video_encoder_format_changed", Boolean.FALSE);
                interfaceC639450Ovs.LLFF(iY, iD0);
                return;
            }
            return;
        }
        C631130OiS.LIZ(this.e, this.b);
    }

    @Override // X.InterfaceC672270QIk
    public final void T2(C672110QHu c672110QHu) {
        C672110QHu c672110QHu2 = this.p;
        if (c672110QHu2 != null && c672110QHu != null && c672110QHu2.LJ == c672110QHu.LJ && c672110QHu2.LIZ == c672110QHu.LIZ && c672110QHu2.LIZIZ == c672110QHu.LIZIZ && c672110QHu2.LIZJ == c672110QHu.LIZJ && c672110QHu2.LIZLLL == c672110QHu.LIZLLL && c672110QHu2.LJFF == c672110QHu.LJFF && c672110QHu2.LJI == c672110QHu.LJI && c672110QHu2.LJII == c672110QHu.LJII && c672110QHu2.LJIIJ == c672110QHu.LJIIJ && c672110QHu2.LJIIJJI == c672110QHu.LJIIJJI && c672110QHu2.LJIIL == c672110QHu.LJIIL && c672110QHu2.LJIILIIL == c672110QHu.LJIILIIL && c672110QHu2.LJIILJJIL == c672110QHu.LJIILJJIL && C672110QHu.LIZ(c672110QHu2.LJIIIIZZ, c672110QHu.LJIIIIZZ) && C672110QHu.LIZ(c672110QHu2.LJIIIZ, c672110QHu.LJIIIZ)) {
            return;
        }
        int i = c672110QHu.LJ;
        if (i == 1) {
            ViewParent parent = this.e.getParent();
            if ((parent instanceof ViewGroup) && parent != this.containerView) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, this.e);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.e, new FrameLayout.LayoutParams(-1, -1));
                this.containerView.addView(this.e);
            }
            HandlerThreadC672160QHz handlerThreadC672160QHz = this.i;
            if (handlerThreadC672160QHz != null) {
                handlerThreadC672160QHz.quit();
                this.i = null;
            }
            HandlerThreadC672160QHz handlerThreadC672160QHz2 = new HandlerThreadC672160QHz(this, this.b.getLiveCore(), this.j, this.g);
            this.i = handlerThreadC672160QHz2;
            if (c672110QHu.LJIIL == 2) {
                handlerThreadC672160QHz2.q = true;
            } else {
                handlerThreadC672160QHz2.q = false;
            }
            ThreadMethodProxy.start(handlerThreadC672160QHz2);
            if (!this.o) {
                Ig();
            }
            if (LiveInfraSettingKeys.LIVE_PK_AUDIO_EFFECT_OPT.getValue().booleanValue()) {
                LiveEffectContextFactoryDelegate$Type liveEffectContextFactoryDelegate$Type = LiveEffectContextFactoryDelegate$Type.DEFAULT;
                List<String> list = LiveEffectContext.LJII;
                C1435400nLb.LIZ(liveEffectContextFactoryDelegate$Type).LIZ().removeCurrentPanelSticker(C1431860nFt.LIZJ, "");
            }
        } else if (i == 2) {
            C631130OiS.LIZ(this.e, this.b);
            HandlerThreadC672160QHz handlerThreadC672160QHz3 = this.i;
            if (handlerThreadC672160QHz3 != null) {
                handlerThreadC672160QHz3.quitSafely();
                this.i = null;
            }
        }
        this.p = c672110QHu;
    }

    @Override // X.InterfaceC672270QIk
    public final void onPkStateChanged(LinkCrossRoomEvent linkCrossRoomEvent) {
        boolean zEquals;
        LinkCrossRoomEvent linkCrossRoomEvent2 = this.q;
        if (linkCrossRoomEvent2 != null && linkCrossRoomEvent != null && linkCrossRoomEvent2.LIZ == linkCrossRoomEvent.LIZ && linkCrossRoomEvent2.LIZJ == linkCrossRoomEvent.LIZJ) {
            FrameLayout.LayoutParams layoutParams = linkCrossRoomEvent2.LIZLLL;
            FrameLayout.LayoutParams layoutParams2 = linkCrossRoomEvent.LIZLLL;
            if (layoutParams != null ? !(layoutParams2 == null || layoutParams.width != layoutParams2.width || layoutParams.height != layoutParams2.height || layoutParams.leftMargin != layoutParams2.leftMargin || layoutParams.topMargin != layoutParams2.topMargin || layoutParams.rightMargin != layoutParams2.rightMargin || layoutParams.bottomMargin != layoutParams2.bottomMargin) : layoutParams2 == null) {
                if (linkCrossRoomEvent2.LJ == linkCrossRoomEvent.LJ && linkCrossRoomEvent2.isSingleViewOpt == linkCrossRoomEvent.isSingleViewOpt && linkCrossRoomEvent2.LJFF == linkCrossRoomEvent.LJFF && linkCrossRoomEvent2.isSwitchToMultiAnchor == linkCrossRoomEvent.isSwitchToMultiAnchor && linkCrossRoomEvent2.LJI == linkCrossRoomEvent.LJI && linkCrossRoomEvent2.streamBottom == linkCrossRoomEvent.streamBottom && linkCrossRoomEvent2.referMultiAnchor == linkCrossRoomEvent.referMultiAnchor) {
                    Object obj = linkCrossRoomEvent2.LIZIZ;
                    Object obj2 = linkCrossRoomEvent.LIZIZ;
                    if (obj == null) {
                        if (obj2 == null) {
                            return;
                        }
                    } else if (obj2 != null && obj.getClass() == obj2.getClass()) {
                        if (!(obj instanceof String) && !(obj instanceof Integer) && !(obj instanceof Long) && !(obj instanceof Boolean) && !(obj instanceof Float) && (obj instanceof Double)) {
                            zEquals = obj.equals(obj2);
                        } else {
                            zEquals = obj.equals(obj2);
                        }
                        if (zEquals) {
                            return;
                        }
                    }
                }
            }
        }
        int i = linkCrossRoomEvent.LIZ;
        if (i == 0) {
            ViewParent parent = this.e.getParent();
            if ((parent instanceof ViewGroup) && parent != this.containerView) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, this.e);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.e, new FrameLayout.LayoutParams(-1, -1));
                this.containerView.addView(this.e);
            }
            HandlerThreadC672160QHz handlerThreadC672160QHz = this.i;
            if (handlerThreadC672160QHz != null) {
                handlerThreadC672160QHz.quit();
                this.i = null;
            }
            HandlerThreadC672160QHz handlerThreadC672160QHz2 = new HandlerThreadC672160QHz(this, this.b.getLiveCore(), this.j, this.g);
            this.i = handlerThreadC672160QHz2;
            ThreadMethodProxy.start(handlerThreadC672160QHz2);
            if (!this.o) {
                Ig();
            }
            if (LiveInfraSettingKeys.LIVE_PK_AUDIO_EFFECT_OPT.getValue().booleanValue()) {
                LiveEffectContextFactoryDelegate$Type liveEffectContextFactoryDelegate$Type = LiveEffectContextFactoryDelegate$Type.DEFAULT;
                List<String> list = LiveEffectContext.LJII;
                C1435400nLb.LIZ(liveEffectContextFactoryDelegate$Type).LIZ().removeCurrentPanelSticker(C1431860nFt.LIZJ, "");
            }
        } else if (i == 1) {
            Object obj3 = linkCrossRoomEvent.LIZIZ;
            if (!(obj3 instanceof Boolean) || !((Boolean) obj3).booleanValue()) {
                C631130OiS.LIZ(this.e, this.b);
            }
            HandlerThreadC672160QHz handlerThreadC672160QHz3 = this.i;
            if (handlerThreadC672160QHz3 != null) {
                handlerThreadC672160QHz3.quitSafely();
                this.i = null;
            }
        }
        this.q = linkCrossRoomEvent;
    }

    public C672100QHt(C657130PjI c657130PjI, InterfaceC639450Ovs interfaceC639450Ovs) {
        super(c657130PjI, interfaceC639450Ovs);
    }

    @Override // X.InterfaceC316240CLb
    public final void LJZL(boolean z, String str) {
        InterfaceC639450Ovs interfaceC639450Ovs = this.b;
        if (!HeliosOptimize.shouldSkip(9200014, interfaceC639450Ovs)) {
            Object[] objArr = {Boolean.valueOf(z), str};
            if (!HeliosOptimize.shouldSkip(9200014, interfaceC639450Ovs, objArr)) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(ZLjava/lang/String;)V");
                extraInfo.setHashTokenValue(1693614308);
                extraInfo.psm = 0;
                if (heliosApiHook.preInvoke(9200014, "com/bytedance/android/live/pushstream/ILiveStream", "setAudioMute", interfaceC639450Ovs, objArr, "void", extraInfo).isIntercept()) {
                    return;
                }
            }
        }
        interfaceC639450Ovs.LJZL(z, str);
    }
}
