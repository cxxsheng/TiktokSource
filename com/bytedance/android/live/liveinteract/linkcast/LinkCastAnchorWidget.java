package com.bytedance.android.live.liveinteract.linkcast;

import X.C0C23;
import X.C0C24;
import X.C0C26;
import X.C0C2A;
import X.C0C2Q;
import X.C0C3L;
import X.C0CAV;
import X.C0CAX;
import X.C0CBI;
import X.C0CHC;
import X.C0CIP;
import X.C0CKT;
import X.C0CMI;
import X.C0POG;
import X.C0Q6W;
import X.C1394005Qx;
import X.C1566205xx;
import X.C1627510sLS;
import X.C1630906Ka;
import X.C1631206Kd;
import X.C183P;
import X.C183Q;
import X.C274780Aj3;
import X.C309360Bxj;
import X.C313420CAf;
import X.C314530CEm;
import X.C314540CEn;
import X.C314580CEr;
import X.C639140OvN;
import X.C639220OvV;
import X.C641020OyP;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import X.InterfaceC1162704Zy;
import X.InterfaceC1477200oR1;
import X.InterfaceC1641440shv;
import X.InterfaceC1702406ep;
import X.InterfaceC309910Byc;
import X.InterfaceC639290Ovc;
import X.InterfaceC639450Ovs;
import Y.AConsumerS94S0100000_6;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.view.Surface;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.api.IMiddlewareBroadcastService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.GlobalHandler;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.gift.IRoomStateService;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData;
import com.bytedance.android.live.liveinteract.linkpanel.api.LinkAnchorApi;
import com.bytedance.android.live.liveinteract.linkpanel.model.InteractiveScreenCastOpenResponse;
import com.bytedance.android.live.liveinteract.model.LinkScreenCastType;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.CommonMultiLinkWindowManager;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livelinksdk.Client;
import com.bytedance.android.livelinksdk.model.Config;
import com.bytedance.android.livesdk.chatroom.event.HideShortTouchAreaEvent;
import com.bytedance.android.livesdk.chatroom.interact.IVideoTalkLayoutConfig;
import com.bytedance.android.livesdk.chatroom.model.interact.ILinkScreenCastInfo;
import com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.message.model.ILinkScreenCastOpenContent;
import com.bytedance.android.livesdk.message.model.ILinkmicProfitMessage;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.avframework.livestreamv2.IInputVideoStream;
import com.ss.avframework.livestreamv2.core.LiveCore;
import com.ss.avframework.mixer.VideoMixer;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS23S0200100_6;
import kotlin.jvm.internal.ALambdaS3S1200100_6;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.ALambdaS943S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes52.dex */
public final class LinkCastAnchorWidget extends MiddlewareRoomWidget implements C0C3L, InterfaceC1641440shv, OnMessageListener {
    public final C0CBI a;
    public final IRoom b;
    public boolean c;
    public String d;
    public String e;
    public Bitmap f;
    public final CompositeDisposable g;
    public boolean h;
    public boolean i;
    public boolean j;
    public LinkScreenCastType k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public String f5887m;
    public int n;
    public int o;
    public InteractiveScreenCastOpenResponse p;
    public C314580CEr q;
    public long r;

    @Override // X.C0C3L
    public final void W6(boolean z) {
        throw null;
    }

    @Override // X.C0C3L
    public final boolean isLinkCasting() {
        throw null;
    }

    @Override // X.C0C3L
    public final boolean o8() {
        throw null;
    }

    @Override // X.InterfaceC1641440shv
    public final void onEnterRoom() {
    }

    @Override // X.InterfaceC1641440shv
    public final void onExitRoom() {
        this.c = true;
    }

    @Override // com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.C0C3L
    public final C639220OvV h5() {
        C314580CEr c314580CEr = this.q;
        if (c314580CEr != null) {
            return c314580CEr.LIZ();
        }
        return null;
    }

    @Override // X.C0C3L
    public final void onProgramFrameErr() {
        b3(this.k, this.l, "onProgramFrameErr", false);
    }

    @Override // X.C0C3L
    public final void onProgramHide() {
        GlobalHandler.LIZIZ().post(new Runnable() { // from class: X.0CEq
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                IMiddlewareBroadcastService iMiddlewareBroadcastService = (IMiddlewareBroadcastService) C1566205xx.LIZ.LIZIZ(IMiddlewareBroadcastService.class);
                if (iMiddlewareBroadcastService != null) {
                    iMiddlewareBroadcastService.minimizeCast();
                }
                ALogger.i("LinkCastAnchorWidget", "onProgramHide");
                this.a.Kg(false);
            }
        });
    }

    @Override // X.C0C3L
    public final void onProgramShow() {
        GlobalHandler.LIZIZ().post(new Runnable() { // from class: X.0CEp
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                IMiddlewareBroadcastService iMiddlewareBroadcastService = (IMiddlewareBroadcastService) C1566205xx.LIZ.LIZIZ(IMiddlewareBroadcastService.class);
                if (iMiddlewareBroadcastService != null) {
                    iMiddlewareBroadcastService.resumeCast(0);
                }
                ALogger.i("LinkCastAnchorWidget", "onProgramShow");
                this.a.Kg(true);
            }
        });
    }

    @Override // X.C0C3L
    public final void onProgramStop() {
        b3(this.k, this.l, "onProgramStop", false);
    }

    @Override // X.C0C3L
    public final C0POG N4() {
        C0CMI c0cmiLIZJ;
        C0POG c0pog;
        C314580CEr c314580CEr = this.q;
        if (c314580CEr == null || (c0cmiLIZJ = c314580CEr.LIZJ()) == null || (c0pog = c0cmiLIZJ.LJIJ) == null) {
            return null;
        }
        return c0pog;
    }

    @Override // X.C0C3L
    public final boolean isSupportLinkCastMiniApp() {
        return ((Boolean) C0Q6W.j3.getValue(null, C0Q6W.LIZ[448])).booleanValue();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        InterfaceC1702406ep<IMessageManager> interfaceC1702406epLJIIL;
        super.onCreate();
        C0CIP c0cipLIZIZ = C309360Bxj.LIZIZ();
        if (c0cipLIZIZ != null && (interfaceC1702406epLJIIL = c0cipLIZIZ.LJIIL()) != null) {
            interfaceC1702406epLJIIL.LIZ(new ALambdaS890S0100000_6(this, 168));
        }
        Pair pairLIZ = C183P.LIZ(LinkCastAnchorWidget$onCreate$pair$1.INSTANCE);
        C183Q.LIZ(C0C2A.class, (C1627510sLS) pairLIZ.getFirst());
        this.g.add((Disposable) pairLIZ.getSecond());
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        InterfaceC1702406ep<IMessageManager> interfaceC1702406epLJIIL;
        super.onDestroy();
        C0CIP c0cipLIZIZ = C309360Bxj.LIZIZ();
        if (c0cipLIZIZ != null && (interfaceC1702406epLJIIL = c0cipLIZIZ.LJIIL()) != null) {
            interfaceC1702406epLJIIL.LIZ(new ALambdaS890S0100000_6(this, 169));
        }
        if (this.h) {
            Jg("closeRoom", false);
        }
        if (this.c) {
            C314530CEm.LIZ();
        }
        this.g.clear();
        this.q = null;
        this.c = false;
        ((IRoomStateService) ServiceManager.LJIIJ(IRoomStateService.class)).unregistRoomStateListner(this);
    }

    public final void Ig() {
        String str;
        boolean z;
        C0CMI c0cmiLIZJ;
        C0CAV c0cavLJJIJIIJI;
        IVideoTalkLayoutConfig iVideoTalkLayoutConfigLLLLLZL;
        C0CAX c0cax;
        int size;
        ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserInfoCenter;
        List<T> onlineUserList;
        IRoom value;
        ALogger.i("LinkCastAnchorWidget", "realStartLinkCast");
        this.r = System.currentTimeMillis();
        String str2 = this.l;
        String str3 = this.f5887m;
        int typeValue = this.k.getTypeValue();
        String openSource = this.d;
        Intrinsics.checkNotNullParameter(openSource, "openSource");
        HashMap map = new HashMap();
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null && (value = room.getValue()) != null && value.isLiveTypeAudio()) {
            str = "voice_live";
        } else {
            str = "video_live";
        }
        map.put("live_type", str);
        TalkRoomLogUtils.LJLIIL(Integer.valueOf(TalkRoomLogUtils.LJIILL()), null, map);
        if (str2 == null) {
            str2 = "";
        }
        map.put("content_id", str2);
        if (str3 == null) {
            str3 = "";
        }
        map.put("content_name", str3);
        map.put("source", C0C2Q.LIZIZ(typeValue));
        map.put("open_source", openSource);
        LinkScreenCastType linkScreenCastType = LinkScreenCastType.CAST_TYPE_MINI_APP;
        if (typeValue == linkScreenCastType.getTypeValue()) {
            map.put("_param_for_special", "micro_app");
        }
        MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_game_screen_share_success", map, IRoom.class, C274780Aj3.class);
        final C314580CEr c314580CEr = this.q;
        if (c314580CEr != null) {
            Context context = this.context;
            Intrinsics.checkNotNullExpressionValue(context, "context");
            C0CBI rtcManager = this.a;
            int i = this.n;
            int i2 = this.o;
            final LinkScreenCastType linkScreenCastType2 = this.k;
            String programName = this.f5887m;
            final String appId = this.l;
            Bitmap bitmap = this.f;
            String str4 = this.e;
            ALambdaS943S0100000_6 aLambdaS943S0100000_6 = new ALambdaS943S0100000_6(this, 2);
            Intrinsics.checkNotNullParameter(rtcManager, "rtcManager");
            Intrinsics.checkNotNullParameter(linkScreenCastType2, "linkScreenCastType");
            Intrinsics.checkNotNullParameter(programName, "programName");
            Intrinsics.checkNotNullParameter(appId, "appId");
            LinkScreenCastType linkScreenCastType3 = LinkScreenCastType.CAST_TYPE_GAME;
            if (linkScreenCastType2 == linkScreenCastType3 || linkScreenCastType2 == linkScreenCastType) {
                C639220OvV c639220OvVLIZ = c314580CEr.LIZ();
                if (c639220OvVLIZ != null) {
                    c639220OvVLIZ.LIZ = linkScreenCastType2.getTypeValue();
                    c639220OvVLIZ.LIZJ = appId;
                    if (linkScreenCastType2 == linkScreenCastType3) {
                        if (bitmap != null) {
                            new Canvas(bitmap).drawColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f06214e));
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("小玩法：");
                        sb.append(programName);
                        c639220OvVLIZ.LIZLLL = StringBuilderCache.release(sb);
                        c639220OvVLIZ.LJIIJ = bitmap;
                    } else {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("小程序：");
                        sb2.append(programName);
                        c639220OvVLIZ.LIZLLL = StringBuilderCache.release(sb2);
                    }
                    c639220OvVLIZ.LJII = i;
                    c639220OvVLIZ.LJI = i2;
                    c639220OvVLIZ.LJIIIIZZ = context;
                    c639220OvVLIZ.LJ = c314580CEr.LIZIZ();
                    c639220OvVLIZ.LJIIJJI = str4;
                    InterfaceC309910Byc.n2.getClass();
                    InterfaceC309910Byc interfaceC309910BycLIZ = C313420CAf.LIZ();
                    if (interfaceC309910BycLIZ != null) {
                        c0cavLJJIJIIJI = interfaceC309910BycLIZ.LJJIJIIJI();
                    } else {
                        c0cavLJJIJIIJI = null;
                    }
                    InterfaceC309910Byc interfaceC309910BycLIZ2 = C313420CAf.LIZ();
                    if (interfaceC309910BycLIZ2 != null) {
                        iVideoTalkLayoutConfigLLLLLZL = interfaceC309910BycLIZ2.LLLLLZL();
                    } else {
                        iVideoTalkLayoutConfigLLLLLZL = null;
                    }
                    if ((c0cavLJJIJIIJI instanceof CommonMultiLinkWindowManager) && (iVideoTalkLayoutConfigLLLLLZL instanceof C0CAX) && (c0cax = (C0CAX) iVideoTalkLayoutConfigLLLLLZL) != null && c0cax.LIZIZ == 7) {
                        int i3 = c639220OvVLIZ.LIZ;
                        c0cavLJJIJIIJI.getClass();
                        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
                        if (iInteractService != null && (linkUserInfoCenter = iInteractService.getLinkUserInfoCenter()) != null && (onlineUserList = linkUserInfoCenter.getOnlineUserList()) != 0) {
                            size = onlineUserList.size();
                        } else {
                            size = 0;
                        }
                        c639220OvVLIZ.LJIIL = C314530CEm.LJIIJJI(size, i3);
                    } else {
                        C1394005Qx c1394005QxLJ = C314530CEm.LJ();
                        if (c1394005QxLJ != null) {
                            c1394005QxLJ.LIZ = true;
                            c1394005QxLJ.LJFF = false;
                        } else {
                            c1394005QxLJ = null;
                        }
                        c639220OvVLIZ.LJIIL = c1394005QxLJ;
                    }
                    c639220OvVLIZ.LJIIIZ = new InterfaceC639290Ovc() { // from class: X.0CEl
                        @Override // X.InterfaceC639290Ovc
                        public final void LIZLLL(String str5) {
                        }

                        @Override // X.InterfaceC639290Ovc
                        public final void LIZIZ() {
                            ALogger.i("LinkCastManager", "MultiCast onStartCast");
                        }

                        @Override // X.InterfaceC639290Ovc
                        public final void LJFF() {
                            ALogger.i("LinkCastManager", "MultiCast onResumeCast");
                        }

                        @Override // X.InterfaceC639290Ovc
                        public final void LJI() {
                            ALogger.i("LinkCastManager", "MultiCast onMinimizeCast");
                        }

                        @Override // X.InterfaceC639290Ovc
                        public final void LIZJ() {
                            ALogger.i("LinkCastManager", "MultiCast onBackCast");
                            C0CHC.LIZIZ(linkScreenCastType2, appId);
                        }

                        /* JADX WARN: Removed duplicated region for block: B:16:0x0037  */
                        @Override // X.InterfaceC639290Ovc
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final void LJ() {
                            /*
                                r5 = this;
                                java.lang.String r1 = "LinkCastManager"
                                java.lang.String r0 = "MultiCast onStopCast"
                                com.bytedance.android.live.core.log.ALogger.i(r1, r0)
                                java.lang.Class<com.bytedance.android.live.liveinteract.api.IInteractService> r0 = com.bytedance.android.live.liveinteract.api.IInteractService.class
                                com.bytedance.android.live.base.IService r4 = com.bytedance.android.live.utility.ServiceManager.LJIIJ(r0)
                                com.bytedance.android.live.liveinteract.api.IInteractService r4 = (com.bytedance.android.live.liveinteract.api.IInteractService) r4
                                X.0CEr r0 = r2
                                X.0OvV r3 = r0.LIZ()
                                r2 = 0
                                r1 = 1
                                if (r3 == 0) goto L37
                                int r0 = r3.LIZ
                                if (r0 != r1) goto L2f
                                com.bytedance.android.live.liveinteract.model.LinkScreenCastType r1 = com.bytedance.android.live.liveinteract.model.LinkScreenCastType.CAST_TYPE_GAME
                            L1f:
                                X.0CEr r0 = r2
                                X.0OvV r0 = r0.LIZ()
                                if (r0 == 0) goto L2d
                                java.lang.String r0 = r0.LIZJ
                            L29:
                                r4.stopLinkCast(r1, r0, r2)
                                return
                            L2d:
                                r0 = 0
                                goto L29
                            L2f:
                                int r1 = r3.LIZ
                                r0 = 2
                                if (r1 != r0) goto L37
                                com.bytedance.android.live.liveinteract.model.LinkScreenCastType r1 = com.bytedance.android.live.liveinteract.model.LinkScreenCastType.CAST_TYPE_MINI_APP
                                goto L1f
                            L37:
                                com.bytedance.android.live.liveinteract.model.LinkScreenCastType r1 = com.bytedance.android.live.liveinteract.model.LinkScreenCastType.CAST_TYPE_UNKNOWN
                                goto L1f
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C314520CEl.LJ():void");
                        }

                        @Override // X.InterfaceC639290Ovc
                        public final void LIZ(IInputVideoStream stream) {
                            Intrinsics.checkNotNullParameter(stream, "stream");
                        }

                        @Override // X.InterfaceC639290Ovc
                        public final void setSurface(Surface surface) {
                            ALogger.i("LinkCastManager", "MultiCast setSurface");
                            C0CHC.LIZJ(linkScreenCastType2, surface, C314530CEm.LIZIZ(Integer.valueOf(linkScreenCastType2.getTypeValue())), true);
                        }

                        @Override // X.InterfaceC639290Ovc
                        public final void onFrameAvailable(int i4, int i5, int i6, long j) {
                            ALogger.i("LinkCastManager", "MultiCast onFrameAvailable");
                        }
                    };
                }
                if (!C314530CEm.LJI() && (c0cmiLIZJ = c314580CEr.LIZJ()) != null) {
                    c0cmiLIZJ.LIZLLL = new WeakReference<>(context);
                    c0cmiLIZJ.LIZJ = new WeakReference<>(rtcManager);
                    c0cmiLIZJ.LJIIL = i;
                    c0cmiLIZJ.LJIILIIL = i2;
                    c0cmiLIZJ.LJFF = linkScreenCastType2;
                    c0cmiLIZJ.LIZIZ = programName;
                    c0cmiLIZJ.LIZ = aLambdaS943S0100000_6;
                }
                ((IMiddlewareBroadcastService) C1566205xx.LIZ.LIZIZ(IMiddlewareBroadcastService.class)).startCast(c314580CEr.LIZ());
            }
            z = true;
        } else {
            z = true;
        }
        Kg(z);
        int i4 = C314540CEn.LIZ[this.k.ordinal()];
        if (i4 != z) {
            if (i4 != 2) {
                ToastUtil.centerToast(R.string.__res_0x7f119f69);
                return;
            }
            return;
        }
        ToastUtil.centerToast(R.string.__res_0x7f119f65);
    }

    public final void Kg(boolean z) {
        C1631206Kd c1631206KdLIZ;
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null && (c1631206KdLIZ = C1630906Ka.LIZ(Integer.valueOf(dataCenter.hashCode()))) != null) {
            c1631206KdLIZ.LIZIZ(new HideShortTouchAreaEvent(z));
        }
    }

    @Override // X.C0C3L
    public final void Mc(C1394005Qx c1394005Qx) {
        C639140OvN c639140OvN;
        C314580CEr c314580CEr = this.q;
        if (c314580CEr != null) {
            InterfaceC1477200oR1 interfaceC1477200oR1LIZIZ = c314580CEr.LIZIZ();
            if ((interfaceC1477200oR1LIZIZ instanceof C639140OvN) && (c639140OvN = (C639140OvN) interfaceC1477200oR1LIZIZ) != null) {
                c639140OvN.LJFF(c1394005Qx);
            }
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        InterfaceC1162704Zy<ILinkScreenCastInfo> interfaceC1162704ZyZk1;
        InterfaceC1162704Zy<ILinkScreenCastInfo> interfaceC1162704ZyZk12;
        if (iMessage != null && (iMessage instanceof ILinkmicProfitMessage)) {
            ILinkmicProfitMessage iLinkmicProfitMessage = (ILinkmicProfitMessage) iMessage;
            int msgType = iLinkmicProfitMessage.getMsgType();
            ILinkScreenCastInfo screenCastInfo = null;
            if (msgType == ILinkmicProfitMessage.LinkmicProfitMessageType.TypeProfit_InteractiveScreenCastOpen.getValue()) {
                ILinkScreenCastOpenContent interactScreenCastInfoOpenContent = iLinkmicProfitMessage.getInteractScreenCastInfoOpenContent();
                if (interactScreenCastInfoOpenContent != null) {
                    screenCastInfo = interactScreenCastInfoOpenContent.getScreenCastInfo();
                }
                C0C24.d.getClass();
                C0C24 c0c24LIZ = C0C26.LIZ();
                if (c0c24LIZ != null && (interfaceC1162704ZyZk12 = c0c24LIZ.Zk1()) != null) {
                    interfaceC1162704ZyZk12.setValue(screenCastInfo);
                    return;
                }
                return;
            }
            if (msgType != ILinkmicProfitMessage.LinkmicProfitMessageType.TypeProfit_InteractiveScreenCastClose.getValue()) {
                return;
            }
            C0C24.d.getClass();
            C0C24 c0c24LIZ2 = C0C26.LIZ();
            if (c0c24LIZ2 == null || (interfaceC1162704ZyZk1 = c0c24LIZ2.Zk1()) == null) {
                return;
            }
            interfaceC1162704ZyZk1.setValue(null);
        }
    }

    public LinkCastAnchorWidget(C0CBI rtcManager, IRoom room) {
        Intrinsics.checkNotNullParameter(rtcManager, "rtcManager");
        Intrinsics.checkNotNullParameter(room, "room");
        this.a = rtcManager;
        this.b = room;
        this.d = "";
        this.g = new CompositeDisposable();
        this.k = LinkScreenCastType.CAST_TYPE_UNKNOWN;
        this.l = "";
        this.f5887m = "";
        this.q = new C314580CEr();
    }

    public final void Jg(String source, boolean z) {
        String str;
        C0CMI c0cmiLIZJ;
        C641020OyP config;
        Config.MixStreamType mixStreamType;
        String strName;
        IRoom value;
        long jCurrentTimeMillis = System.currentTimeMillis() - this.r;
        String str2 = this.l;
        String str3 = this.f5887m;
        int typeValue = this.k.getTypeValue();
        HashMap map = new HashMap();
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null && (value = room.getValue()) != null && value.isLiveTypeAudio()) {
            str = "voice_live";
        } else {
            str = "video_live";
        }
        map.put("live_type", str);
        TalkRoomLogUtils.LJLIIL(Integer.valueOf(TalkRoomLogUtils.LJIILL()), null, map);
        String str4 = "";
        if (str2 == null) {
            str2 = "";
        }
        map.put("content_id", str2);
        if (str3 == null) {
            str3 = "";
        }
        map.put("content_name", str3);
        map.put("source", C0C2Q.LIZIZ(typeValue));
        map.put("duration", String.valueOf(jCurrentTimeMillis));
        MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_game_screen_share_duration", map, IRoom.class, C274780Aj3.class);
        this.r = 0L;
        int typeValue2 = this.k.getTypeValue();
        String programName = this.f5887m;
        Client client = this.a.getClient();
        if (client != null && (config = client.getConfig()) != null && (mixStreamType = config.LJJIJIIJI) != null && (strName = mixStreamType.name()) != null) {
            str4 = strName;
        }
        Intrinsics.checkNotNullParameter(programName, "programName");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("program_type", String.valueOf(typeValue2));
        jSONObject.put("program_name", programName);
        jSONObject.put("mix_type", str4);
        C0CKT.LJIJJ(LinkMonitorData.LinkCastRealStop, jSONObject, 0, null, false, 28);
        C314580CEr c314580CEr = this.q;
        if (c314580CEr != null) {
            LinkScreenCastType linkScreenCastType = this.k;
            Intrinsics.checkNotNullParameter(linkScreenCastType, "linkScreenCastType");
            Intrinsics.checkNotNullParameter(source, "source");
            if (!C314530CEm.LJI() && (c0cmiLIZJ = c314580CEr.LIZJ()) != null) {
                c0cmiLIZJ.LJFF = linkScreenCastType;
                c0cmiLIZJ.LJ = source;
            }
            ((IMiddlewareBroadcastService) C1566205xx.LIZ.LIZIZ(IMiddlewareBroadcastService.class)).stopCast(0);
            C0CHC.LIZLLL(linkScreenCastType, true, source, false);
        }
        Kg(false);
        if (!z) {
            ToastUtil.centerToast(R.string.__res_0x7f119f64);
        }
    }

    @Override // X.C0C3L
    public final void logMiniAppShareIconClick(String str, String str2, boolean z) {
        String str3;
        String str4;
        IRoom value;
        HashMap map = new HashMap();
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null && (value = room.getValue()) != null && value.isLiveTypeAudio()) {
            str3 = "voice_live";
        } else {
            str3 = "video_live";
        }
        map.put("live_type", str3);
        TalkRoomLogUtils.LJLIIL(Integer.valueOf(TalkRoomLogUtils.LJIILL()), null, map);
        if (str == null) {
            str = "";
        }
        map.put("content_id", str);
        if (str2 == null) {
            str2 = "";
        }
        map.put("content_name", str2);
        map.put("source", "program");
        if (z) {
            str4 = "cancel";
        } else {
            str4 = "share";
        }
        map.put("button_type", str4);
        MiddlewareLiveLogger.inst().sendLog("livesdk_game_screen_share_icon_click", map, IRoom.class);
    }

    @Override // X.C0C3L
    public final void logMiniAppShareIconShow(String str, String str2, boolean z) {
        String str3;
        String str4;
        IRoom value;
        HashMap map = new HashMap();
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null && (value = room.getValue()) != null && value.isLiveTypeAudio()) {
            str3 = "voice_live";
        } else {
            str3 = "video_live";
        }
        map.put("live_type", str3);
        TalkRoomLogUtils.LJLIIL(Integer.valueOf(TalkRoomLogUtils.LJIILL()), null, map);
        if (str == null) {
            str = "";
        }
        map.put("content_id", str);
        if (str2 == null) {
            str2 = "";
        }
        map.put("content_name", str2);
        map.put("source", "program");
        if (z) {
            str4 = "cancel";
        } else {
            str4 = "share";
        }
        map.put("button_type", str4);
        MiddlewareLiveLogger.inst().sendLog("livesdk_game_screen_share_icon_show", map, IRoom.class);
    }

    @Override // X.C0C3L
    public final void b3(LinkScreenCastType type, String appId, String source, boolean z) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(source, "source");
        if (!this.h) {
            return;
        }
        ALogger.i("LinkCastAnchorWidget", "stopLinkCast");
        this.j = false;
        this.h = false;
        this.i = false;
        if (!z && !this.c) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            ((LinkAnchorApi) LiveClient.get().getService(LinkAnchorApi.class)).stopLinkCast(this.b.getRoomId(), appId, type.getTypeValue()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS3S1200100_6(source, type, this, jCurrentTimeMillis, 2), 91), new AConsumerS94S0100000_6((Function1) new ALambdaS3S1200100_6(this, source, type, jCurrentTimeMillis, 3), 91));
        } else {
            Jg(source, z);
        }
    }

    @Override // X.C0C3L
    public final void p5(LinkScreenCastType linkScreenCastType, String appId, int i, int i2, Bitmap bitmap, String str, String openSource) {
        String str2;
        InterfaceC1162304Zu interfaceC1162304Zu;
        float f;
        float f2;
        InterfaceC639450Ovs value;
        LiveCore liveCore;
        IInputVideoStream originInputVideoStream;
        Intrinsics.checkNotNullParameter(linkScreenCastType, "linkScreenCastType");
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(openSource, "openSource");
        if (this.h) {
            return;
        }
        ALogger.i("LinkCastAnchorWidget", "startLinkCast");
        ((IRoomStateService) ServiceManager.LJIIJ(IRoomStateService.class)).registRoomStateListner(this);
        InterfaceC1702406ep<InterfaceC639450Ovs> liveStream = C309360Bxj.LJIIJJI(this).getLiveStream();
        VideoMixer.VideoMixerDescription mixerDescription = null;
        if (liveStream != null && (value = liveStream.getValue()) != null && (liveCore = value.getLiveCore()) != null && (originInputVideoStream = liveCore.getOriginInputVideoStream()) != null) {
            mixerDescription = originInputVideoStream.getMixerDescription();
        }
        C314580CEr c314580CEr = this.q;
        if (c314580CEr != null) {
            float f3 = 0.0f;
            if (mixerDescription != null) {
                f = mixerDescription.left;
                f3 = mixerDescription.top;
            } else {
                f = 0.0f;
            }
            float f4 = 1.0f;
            if (mixerDescription != null) {
                f2 = mixerDescription.right;
                f4 = mixerDescription.bottom;
            } else {
                f2 = 1.0f;
            }
            C0CMI c0cmiLIZJ = c314580CEr.LIZJ();
            if (c0cmiLIZJ != null) {
                c0cmiLIZJ.LJIJI = f;
                c0cmiLIZJ.LJIJJ = f3;
                c0cmiLIZJ.LJIJJLI = f2;
                c0cmiLIZJ.LJIL = f4;
            }
        }
        this.j = false;
        this.h = true;
        this.f = bitmap;
        this.e = str;
        this.d = openSource;
        this.k = linkScreenCastType;
        C0C24.d.getClass();
        C0C24 c0c24LIZ = C0C26.LIZ();
        if (c0c24LIZ != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) c0c24LIZ.c.LIZ(c0c24LIZ, C0C24.e[1])) != null) {
            interfaceC1162304Zu.setValue(linkScreenCastType);
        }
        this.l = appId;
        C0C23 c0c23LIZ = C0CHC.LIZ(this.k, appId);
        if (c0c23LIZ == null || (str2 = c0c23LIZ.LIZJ) == null) {
            str2 = "";
        }
        this.f5887m = str2;
        this.n = i;
        this.o = i2;
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.g.add(((LinkAnchorApi) LiveClient.get().getService(LinkAnchorApi.class)).startLinkCast(this.b.getRoomId(), appId, linkScreenCastType.getTypeValue(), C314530CEm.LIZJ(Integer.valueOf(linkScreenCastType.getTypeValue()))).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS23S0200100_6(linkScreenCastType, this, jCurrentTimeMillis, 1), 91), new AConsumerS94S0100000_6((Function1) new ALambdaS23S0200100_6(this, linkScreenCastType, jCurrentTimeMillis, 2), 91)));
    }
}
