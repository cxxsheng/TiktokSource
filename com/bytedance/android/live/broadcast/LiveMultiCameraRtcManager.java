package com.bytedance.android.live.broadcast;

import X.C04YG;
import X.C0BVO;
import X.C0CB7;
import X.C1606010rmm;
import X.C1621630sBy;
import X.C274870AjC;
import X.C303270Bnu;
import X.C639550Ow2;
import X.C641020OyP;
import X.InterfaceC1702406ep;
import X.InterfaceC303280Bnv;
import X.InterfaceC316300CLh;
import X.InterfaceC639450Ovs;
import android.content.Context;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import com.bytedance.android.live.broadcast.LiveMultiCameraRtcManager;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext;
import com.bytedance.android.livelinksdk.Client;
import com.bytedance.android.livelinksdk.model.Config;
import com.bytedance.android.livesdk.LiveConfigSettingKeysCollection$LIVE_ENABLE_RTC_TEST_ENV;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.config.LIVE_LINK_SDK_VIDEO_FRAME_LOG_FREQUENCY_CONTROL_SIZE;
import com.bytedance.android.livesdk.config.MULTI_LINK_AV_MONITOR_LOG_CONFIG;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.WeakHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class LiveMultiCameraRtcManager implements C0BVO {
    public InterfaceC639450Ovs LIZ;
    public Client LIZJ;
    public String LJFF;
    public boolean LJI;
    public boolean LJII;
    public Long LJIIIIZZ;
    public final TransmitHandler LJIIIZ;
    public final C303270Bnu LJIIJ;
    public final WeakHashMap<String, View> LIZIZ = new WeakHashMap<>();
    public final CopyOnWriteArrayList<InterfaceC303280Bnv> LIZLLL = new CopyOnWriteArrayList<>();
    public String LJ = "";

    @Override // X.C0BVO
    public final String LIZ() {
        return this.LJ;
    }

    @Override // X.C0BVO
    public final Long LIZLLL() {
        return this.LJIIIIZZ;
    }

    @Override // X.C0BVO
    public final String LJIIJJI() {
        return this.LJFF;
    }

    @Override // X.C0BVO
    public final boolean isEngineOn() {
        return this.LJI;
    }

    @Override // X.C0BVO
    public final boolean LJIILIIL() {
        Client client = this.LIZJ;
        if (client != null) {
            return client.LJJZZI();
        }
        return false;
    }

    @Override // X.C0BVO
    public final void LJIIIZ() {
        WeakHashMap<String, View> weakHashMap = this.LIZIZ;
        CollectionsKt__MutableCollectionsKt.removeAll(weakHashMap.entrySet(), new ALambdaS890S0100000_6(this, 9));
        this.LJFF = this.LJ;
    }

    @Override // X.C0BVO
    public final void LIZIZ() {
        this.LJ = "";
        this.LJIIIIZZ = null;
        this.LJI = false;
        Client client = this.LIZJ;
        if (client != null) {
            client.stop();
        }
        Client client2 = this.LIZJ;
        if (client2 != null) {
            client2.dispose();
        }
        this.LJII = true;
        this.LIZLLL.clear();
        this.LIZIZ.clear();
    }

    @Override // X.C0BVO
    public final void LJFF(String str) {
        this.LJFF = str;
    }

    @Override // X.C0BVO
    public final void LJII(boolean z) {
        Client client = this.LIZJ;
        if (client != null) {
            client.LJII(z);
        }
    }

    @Override // X.C0BVO
    public final void LJIIIIZZ(InterfaceC303280Bnv listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZLLL.add(listener);
    }

    @Override // X.C0BVO
    public final boolean LJ(String str) {
        if (C274870AjC.LIZJ(this.LJ) && Intrinsics.areEqual(str, this.LJ)) {
            return true;
        }
        return false;
    }

    @Override // X.C0BVO
    public final boolean LJI(String str) {
        if (C274870AjC.LIZJ(this.LJFF) && Intrinsics.areEqual(str, this.LJFF)) {
            return true;
        }
        return false;
    }

    @Override // X.C0BVO
    public final View LJIIJ(String rtcUid) {
        Intrinsics.checkNotNullParameter(rtcUid, "rtcUid");
        if (this.LIZIZ.isEmpty()) {
            return null;
        }
        return this.LIZIZ.get(rtcUid);
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0Bnu] */
    public LiveMultiCameraRtcManager(InterfaceC639450Ovs interfaceC639450Ovs) {
        this.LIZ = interfaceC639450Ovs;
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "LiveMultiCameraRtcManager_<init>_rtcHandler");
        this.LJIIIZ = transmitHandler;
        this.LJIIJ = new InterfaceC316300CLh() { // from class: X.0Bnu
            @Override // X.InterfaceC316300CLh
            public final void LJJLJLI(Client client, int i, long j, Object... params) {
                Intrinsics.checkNotNullParameter(params, "params");
                LiveMultiCameraRtcManager liveMultiCameraRtcManager = this.a;
                liveMultiCameraRtcManager.LJIIIZ.post(new Runnable(i, params, liveMultiCameraRtcManager, client, j) { // from class: X.0Bnt
                    public CallbackRunnable _d_p;
                    public final /* synthetic */ int a;
                    public final /* synthetic */ Object[] b;
                    public final /* synthetic */ LiveMultiCameraRtcManager c;
                    public final /* synthetic */ Client d;

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC1162704Zy<WeakReference<SurfaceView>> interfaceC1162704ZyUm1;
                        WeakReference<SurfaceView> value;
                        SurfaceView surfaceView;
                        Context context;
                        String[] strArr;
                        int[] iArr;
                        int i2 = this.a;
                        if (i2 != 4) {
                            if (i2 != 5) {
                                if (i2 != 7) {
                                    if (i2 != 8) {
                                        if (i2 != 9) {
                                            if (i2 == 11) {
                                                ALogger.d("LiveMultiCameraRtcManager", "MSG_INFO_FIRST_REMOTE_VIDEO：");
                                                Object[] objArr = this.b;
                                                Object obj = objArr[0];
                                                if (obj instanceof String) {
                                                    Object obj2 = objArr[1];
                                                    if ((obj2 instanceof SurfaceView) || (obj2 instanceof TextureView)) {
                                                        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
                                                        String str = (String) obj;
                                                        Object obj3 = this.b[1];
                                                        Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type android.view.View");
                                                        this.c.LIZIZ.put(str, obj3);
                                                        StringBuilder sb = StringBuilderCache.get();
                                                        sb.append("MSG_INFO_FIRST_REMOTE_VIDEO：addview success");
                                                        sb.append(str);
                                                        ALogger.d("LiveMultiCameraRtcManager", StringBuilderCache.release(sb));
                                                    }
                                                }
                                            }
                                        } else {
                                            Iterator<InterfaceC303280Bnv> it = this.c.LIZLLL.iterator();
                                            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                                            while (it.hasNext()) {
                                                InterfaceC303280Bnv next = it.next();
                                                Object[] objArr2 = this.b;
                                                Object obj4 = objArr2[0];
                                                if (obj4 instanceof String[]) {
                                                    strArr = (String[]) obj4;
                                                } else {
                                                    strArr = null;
                                                }
                                                boolean z = objArr2[1] instanceof boolean[];
                                                Object obj5 = objArr2[2];
                                                if (obj5 instanceof int[]) {
                                                    iArr = (int[]) obj5;
                                                } else {
                                                    iArr = null;
                                                }
                                                next.LIZ(strArr, iArr);
                                            }
                                        }
                                    } else {
                                        ALogger.d("LiveMultiCameraRtcManager", "MSG_INFO_USER_LEAVED：");
                                    }
                                } else {
                                    ALogger.d("LiveMultiCameraRtcManager", "MSG_INFO_USER_JOINED：");
                                }
                            } else {
                                Client client2 = this.d;
                                if (client2 != null) {
                                    client2.LLJZ(null);
                                }
                                LiveMultiCameraRtcManager liveMultiCameraRtcManager2 = this.c;
                                liveMultiCameraRtcManager2.LIZJ = null;
                                liveMultiCameraRtcManager2.LJI = false;
                                liveMultiCameraRtcManager2.LJII = false;
                            }
                        } else {
                            ALogger.d("LiveMultiCameraRtcManager", "MSG_INFO_START_SUCCEED");
                            if (!this.c.LJII && this.d != null) {
                                RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
                                if (roomContextLIZLLL != null && (interfaceC1162704ZyUm1 = roomContextLIZLLL.Um1()) != null && (value = interfaceC1162704ZyUm1.getValue()) != null && (surfaceView = value.get()) != null && (context = surfaceView.getContext()) != null) {
                                    LiveMultiCameraRtcManager liveMultiCameraRtcManager3 = this.c;
                                    liveMultiCameraRtcManager3.LIZIZ.put(liveMultiCameraRtcManager3.LJ, new TextureView(context));
                                }
                                this.c.LJI = true;
                            } else {
                                ALogger.e("LiveMultiCameraRtcManager", "rtc start succeed when engine is stopping or stopped,ignore");
                                return;
                            }
                        }
                        CopyOnWriteArrayList<InterfaceC303280Bnv> copyOnWriteArrayList = this.c.LIZLLL;
                        int i3 = this.a;
                        Object[] objArr3 = this.b;
                        Iterator<InterfaceC303280Bnv> it2 = copyOnWriteArrayList.iterator();
                        while (it2.hasNext()) {
                            it2.next().onInfo(i3, objArr3);
                        }
                    }
                });
            }

            @Override // X.InterfaceC316300CLh
            public final void LJJZ(Client client, int i, long j, Exception exc) {
                String message;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("rtc error");
                if (exc != null) {
                    message = exc.getMessage();
                } else {
                    message = null;
                }
                sb.append(message);
                ALogger.e("LiveMultiCameraRtcManager", StringBuilderCache.release(sb));
                Iterator<InterfaceC303280Bnv> it = this.a.LIZLLL.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (it.hasNext()) {
                    it.next().onError(i);
                }
            }
        };
    }

    @Override // X.C0BVO
    public final void LJIIL(boolean z) {
        Client client = this.LIZJ;
        if (client != null) {
            client.LJLJLJ(z, LiveAudienceAvatarConfig.DEFAULT);
        }
        InterfaceC639450Ovs interfaceC639450Ovs = this.LIZ;
        if (interfaceC639450Ovs != null) {
            if (!HeliosOptimize.shouldSkip(9200014, interfaceC639450Ovs)) {
                Object[] objArr = {Boolean.valueOf(z), LiveAudienceAvatarConfig.DEFAULT};
                if (!HeliosOptimize.shouldSkip(9200014, interfaceC639450Ovs, objArr)) {
                    HeliosApiHook heliosApiHook = new HeliosApiHook();
                    ExtraInfo extraInfo = new ExtraInfo(false, "(ZLjava/lang/String;)V");
                    extraInfo.setHashTokenValue(-1810876350);
                    extraInfo.psm = 0;
                    if (heliosApiHook.preInvoke(9200014, "com/bytedance/android/live/pushstream/ILiveStream", "setAudioMute", interfaceC639450Ovs, objArr, "void", extraInfo).isIntercept()) {
                        return;
                    }
                }
            }
            interfaceC639450Ovs.LJZL(z, LiveAudienceAvatarConfig.DEFAULT);
        }
    }

    public static C641020OyP LJIILJJIL(String str) {
        C641020OyP c641020OyP = new C641020OyP();
        c641020OyP.LIZIZ = C1606010rmm.LIZ;
        c641020OyP.LIZLLL = str;
        c641020OyP.LJJIIZI = 5;
        c641020OyP.LJIIJJI = Config.Character.GUEST;
        c641020OyP.LJ = C1621630sBy.LJJIII(R.string.__res_0x7f11b062);
        c641020OyP.LJIIJ = Config.Type.VIDEO;
        c641020OyP.LJJ = 300;
        c641020OyP.LJI("LiveMultiCameraRtcManager", false);
        c641020OyP.LJI = ((IMiddleWareHostContext) ServiceManager.LJIIJ(IMiddleWareHostContext.class)).getChannel();
        c641020OyP.LJII = String.valueOf(((IMiddleWareHostContext) ServiceManager.LJIIJ(IMiddleWareHostContext.class)).appId());
        c641020OyP.LJIIL = Config.ViewType.TEXTURE_VIEW;
        c641020OyP.LJIIIIZZ = ((IMiddleWareHostContext) ServiceManager.LJIIJ(IMiddleWareHostContext.class)).getVersionCode();
        c641020OyP.LJIIIZ = String.valueOf(((IMiddleWareHostContext) ServiceManager.LJIIJ(IMiddleWareHostContext.class)).getUpdateVersionCode());
        c641020OyP.LJJLIIIJLJLI = true;
        c641020OyP.LJJLIIIJLLLLLLLZ = MULTI_LINK_AV_MONITOR_LOG_CONFIG.INSTANCE.getValue().stackTraceDepth;
        if (((IMiddleWareHostContext) ServiceManager.LJIIJ(IMiddleWareHostContext.class)).isBoe()) {
            c641020OyP.LJJIL = Config.Env.ENV_BOE;
        }
        if (LiveConfigSettingKeysCollection$LIVE_ENABLE_RTC_TEST_ENV.INSTANCE.getValue().booleanValue()) {
            c641020OyP.LJJIL = Config.Env.ENV_TEST;
        }
        c641020OyP.LJJIJIL = false;
        c641020OyP.LJJIJIIJI = Config.MixStreamType.SERVER_MIX;
        c641020OyP.LJJLIIIJJI = 1;
        Integer value = LIVE_LINK_SDK_VIDEO_FRAME_LOG_FREQUENCY_CONTROL_SIZE.INSTANCE.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        c641020OyP.LJJZ = value.intValue();
        c641020OyP.LJJLIIIJ = C639550Ow2.LIZ();
        C0CB7.LJJJJL(false);
        return c641020OyP;
    }

    @Override // X.C0BVO
    public final void LIZJ(DataCenter dataCenter, String rtcExtraInfo, String rtcUid, Long l) {
        Client clientLJLJJL;
        InterfaceC639450Ovs value;
        InterfaceC1702406ep<InterfaceC639450Ovs> liveStream;
        Intrinsics.checkNotNullParameter(rtcExtraInfo, "rtcExtraInfo");
        Intrinsics.checkNotNullParameter(rtcUid, "rtcUid");
        try {
            this.LJ = rtcUid;
            this.LJFF = rtcUid;
            this.LJIIIIZZ = l;
            if (this.LIZ == null) {
                RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, dataCenter, 0L, 2);
                if (roomContextLIZLLL != null && (liveStream = roomContextLIZLLL.getLiveStream()) != null) {
                    value = liveStream.getValue();
                } else {
                    value = null;
                }
                this.LIZ = value;
            }
            InterfaceC639450Ovs interfaceC639450Ovs = this.LIZ;
            if (interfaceC639450Ovs != null && (clientLJLJJL = interfaceC639450Ovs.LJLJJL(LJIILJJIL(rtcExtraInfo))) != null) {
                this.LIZJ = clientLJLJJL;
                clientLJLJJL.LLJZ(this.LJIIJ);
            }
            if (this.LJII) {
                ALogger.e("LiveMultiCameraRtcManager", "rtc start succeed when engine is stopping or stopped,ignore");
                return;
            }
            Client client = this.LIZJ;
            if (client != null) {
                client.start();
            }
            this.LJI = true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.liv678", "jortro", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("rtc start error:");
            sb.append(e);
            ALogger.e("LiveMultiCameraRtcManager", StringBuilderCache.release(sb));
        }
    }
}
