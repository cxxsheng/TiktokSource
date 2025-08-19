package X;

import O.O;
import android.content.Context;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.JsonUtil;
import com.bytedance.android.livelinksdk.Client;
import com.bytedance.android.livesdk.HostAppMonitorService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.avframework.livestreamv2.ILiveStream;
import com.ss.bytertc.engine.RTCEngine;
import com.ss.bytertc.engine.UserInfo;
import com.ss.bytertc.engine.type.MediaStreamType;
import com.ss.bytertc.engine.type.RoomState;
import com.ss.bytertc.engine.type.RoomStateChangeReason;
import com.ss.bytertc.engine.type.StreamRemoveReason;
import io.reactivex.schedulers.Schedulers;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0P9h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C644420P9h extends AbstractC299700Bi9 implements InterfaceC299630Bi2 {
    public InterfaceC313390CAc LIZIZ;
    public Client LIZJ;
    public boolean LIZLLL;
    public C644430P9i LJ;
    public boolean LJFF;
    public boolean LJI;
    public boolean LJII;
    public InterfaceC299510Bhq LJIIIIZZ;
    public InterfaceC299760BiF LJIIIZ;
    public final C644390P9e LJIIJ;
    public final C644400P9f LJIIJJI;
    public final C644380P9d LJIIL;
    public final Lazy LJIILIIL;

    @Override // X.InterfaceC299630Bi2
    public final Client LJIILJJIL() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC299630Bi2
    public final InterfaceC316240CLb LJIJJ() {
        return this.LIZIZ;
    }

    @Override // X.AbstractC299700Bi9, X.InterfaceC299870BiQ
    public final void detach() {
        super.detach();
    }

    @Override // X.InterfaceC299630Bi2
    public final void destroyEngine() {
        Schedulers.io().scheduleDirect(new Runnable() { // from class: X.0P9c
            public CallbackRunnable _d_p;

            public static void LIZ(InterfaceC639450Ovs interfaceC639450Ovs) {
                if (HeliosOptimize.shouldSkip(9200013, interfaceC639450Ovs)) {
                    interfaceC639450Ovs.LJJJJLI("GuestLinkMediaManager#destroyEngine");
                    return;
                }
                Object[] objArr = {"GuestLinkMediaManager#destroyEngine"};
                if (HeliosOptimize.shouldSkip(9200013, interfaceC639450Ovs, objArr)) {
                    interfaceC639450Ovs.LJJJJLI("GuestLinkMediaManager#destroyEngine");
                    return;
                }
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)V");
                extraInfo.setHashTokenValue(-1183706048);
                extraInfo.psm = 0;
                if (heliosApiHook.preInvoke(9200013, "com/bytedance/android/live/pushstream/ILiveStream", "stopAudioCapture", interfaceC639450Ovs, objArr, "void", extraInfo).isIntercept()) {
                    return;
                }
                interfaceC639450Ovs.LJJJJLI("GuestLinkMediaManager#destroyEngine");
            }

            @Override // java.lang.Runnable
            public final void run() {
                InterfaceC639450Ovs liveStream;
                InterfaceC639450Ovs liveStream2;
                ALogger.i("GuestLinkMediaManager", "destroyEngine start");
                C644420P9h c644420P9h = this.a;
                c644420P9h.LJFF = false;
                c644420P9h.LJI = false;
                c644420P9h.LIZLLL = false;
                try {
                    Client client = c644420P9h.LIZJ;
                    if (client != null) {
                        client.stop();
                    }
                    Client client2 = this.a.LIZJ;
                    if (client2 != null) {
                        client2.dispose();
                    }
                    C644420P9h c644420P9h2 = this.a;
                    c644420P9h2.LIZJ = null;
                    InterfaceC313390CAc interfaceC313390CAc = c644420P9h2.LIZIZ;
                    if (interfaceC313390CAc != null && (liveStream2 = interfaceC313390CAc.getLiveStream()) != null) {
                        LIZ(liveStream2);
                    }
                    InterfaceC313390CAc interfaceC313390CAc2 = this.a.LIZIZ;
                    if (interfaceC313390CAc2 != null && (liveStream = interfaceC313390CAc2.getLiveStream()) != null) {
                        liveStream.release();
                    }
                    InterfaceC313390CAc interfaceC313390CAc3 = this.a.LIZIZ;
                    if (interfaceC313390CAc3 != null) {
                        interfaceC313390CAc3.release();
                    }
                    this.a.LIZIZ = null;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.liv92.gue4.med.GuestLinkMediaManager$destroyEngine$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    ALogger.e("GuestLinkMediaManager", O.C("destroyEngine error: ", e.getMessage()));
                }
                ALogger.i("GuestLinkMediaManager", "destroyEngine end");
            }
        });
    }

    @Override // X.InterfaceC299630Bi2
    public final boolean LJJIJ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkRtcRoom, isSelfJoinedRTCRoom: ");
        sb.append(this.LJFF);
        sb.append(", isRemoteJoinedRTCRoom: ");
        sb.append(this.LJI);
        ALogger.i("GuestLinkMediaManager", StringBuilderCache.release(sb));
        if (this.LJFF && this.LJI) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC299630Bi2
    public final void LJII() {
        RTCEngine rtcEngine;
        ALogger.i("GuestLinkMediaManager", "leaveRtcRoom");
        Client client = this.LIZJ;
        if (client != null) {
            client.stop();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("switchAudioCapture, isOpen: ");
        sb.append(false);
        sb.append(", reason: ");
        sb.append("adventure leave rtc room");
        ALogger.i("GuestLinkMediaManager", StringBuilderCache.release(sb));
        Client client2 = this.LIZJ;
        if (client2 != null && (rtcEngine = client2.getRtcEngine()) != null) {
            ALogger.i("GuestLinkMediaManager", "switchAudioCapture call success");
            rtcEngine.stopAudioCapture();
        }
        Lazy<HostAppMonitorService> lazy = HostAppMonitorService.LIZLLL;
        C1887107Ko.LIZ().LIZIZ(this.LJIIJ);
    }

    @Override // X.InterfaceC299630Bi2
    public final void LIZ(C299620Bi1 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LJIIIZ = callback;
    }

    @Override // X.InterfaceC299630Bi2
    public final void LJJII(C299500Bhp callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LJIIIIZZ = callback;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0P9e] */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0P9f] */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0P9d] */
    public C644420P9h(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LJII = true;
        this.LJIIJ = new C18567078w() { // from class: X.0P9e
            @Override // X.C18567078w, X.InterfaceC1269100j1N
            public final void LJ(boolean z, boolean z2) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("appEnterBackground, background: ");
                sb.append(z);
                ALogger.i("GuestLinkMediaManager", StringBuilderCache.release(sb));
                if (z) {
                    C644420P9h c644420P9h = this.a;
                    c644420P9h.getClass();
                    ALogger.i("GuestLinkMediaManager", "pause");
                    if (c644420P9h.LJFF) {
                        ALogger.i("GuestLinkMediaManager", "pause start");
                        Client client = c644420P9h.LIZJ;
                        if (client != null) {
                            client.pause();
                        }
                        InterfaceC299760BiF interfaceC299760BiF = c644420P9h.LJIIIZ;
                        if (interfaceC299760BiF != null) {
                            interfaceC299760BiF.LIZIZ(false);
                            return;
                        }
                        return;
                    }
                    return;
                }
                C644420P9h c644420P9h2 = this.a;
                c644420P9h2.getClass();
                ALogger.i("GuestLinkMediaManager", "resume");
                if (!c644420P9h2.LJFF) {
                    return;
                }
                ALogger.i("GuestLinkMediaManager", "resume start");
                Client client2 = c644420P9h2.LIZJ;
                if (client2 != null) {
                    client2.resume();
                }
                InterfaceC299760BiF interfaceC299760BiF2 = c644420P9h2.LJIIIZ;
                if (interfaceC299760BiF2 == null) {
                    return;
                }
                interfaceC299760BiF2.LIZIZ(true);
            }
        };
        this.LJIIJJI = new ILiveStream.ILiveStreamInfoListener() { // from class: X.0P9f
            @Override // com.ss.avframework.livestreamv2.ILiveStream.ILiveStreamInfoListener
            public final /* synthetic */ void onInfo(int i, int i2, String str) {
                ILiveStream.ILiveStreamInfoListener.CC.$default$onInfo(this, i, i2, str);
            }

            @Override // com.ss.avframework.livestreamv2.ILiveStream.ILiveStreamInfoListener
            public final void onInfo(int i, int i2, int i3) {
                if (i != 8) {
                    if (i != 9) {
                        if (i == 30) {
                            ALogger.i("GuestLinkMediaManager", "MSG_INFO_CAPTURE_FIRST_FRAME");
                            InterfaceC299760BiF interfaceC299760BiF = this.a.LJIIIZ;
                            if (interfaceC299760BiF != null) {
                                interfaceC299760BiF.LJ();
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    ALogger.i("GuestLinkMediaManager", "MSG_INFO_AUDIO_STOPED_CAPTURE");
                    InterfaceC299760BiF interfaceC299760BiF2 = this.a.LJIIIZ;
                    if (interfaceC299760BiF2 == null) {
                        return;
                    }
                    interfaceC299760BiF2.LIZLLL(false);
                    return;
                }
                ALogger.i("GuestLinkMediaManager", "MSG_INFO_AUDIO_STARTED_CAPTURE");
                InterfaceC299760BiF interfaceC299760BiF3 = this.a.LJIIIZ;
                if (interfaceC299760BiF3 == null) {
                    return;
                }
                interfaceC299760BiF3.LIZLLL(true);
            }
        };
        this.LJIIL = new AbstractC641380Oyz() { // from class: X.0P9d
            @Override // X.AbstractC641380Oyz
            public final void LJ() {
                ALogger.i("GuestLinkMediaManager", "onStreamPublishSuccess");
            }

            @Override // X.AbstractC641380Oyz
            public final void LIZIZ(int i) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onError, err: ");
                sb.append(i);
                ALogger.i("GuestLinkMediaManager", StringBuilderCache.release(sb));
            }

            @Override // X.AbstractC641380Oyz
            public final void LIZJ(int i) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onNetworkTypeChanged, type: ");
                sb.append(i);
                ALogger.i("GuestLinkMediaManager", StringBuilderCache.release(sb));
            }

            @Override // X.AbstractC641380Oyz
            public final void LJIIIZ(int i) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onWarning, warn: ");
                sb.append(i);
                ALogger.i("GuestLinkMediaManager", StringBuilderCache.release(sb));
            }

            @Override // X.AbstractC641380Oyz
            public final void LJFF(UserInfo userInfo) {
                InterfaceC299510Bhq interfaceC299510Bhq;
                Intrinsics.checkNotNullParameter(userInfo, "userInfo");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onUserJoined, userInfo: ");
                sb.append(JsonUtil.toJSONString(userInfo));
                sb.append(')');
                ALogger.i("GuestLinkMediaManager", StringBuilderCache.release(sb));
                C644420P9h c644420P9h = this.LIZ;
                c644420P9h.LJI = true;
                InterfaceC299510Bhq interfaceC299510Bhq2 = c644420P9h.LJIIIIZZ;
                if (interfaceC299510Bhq2 != null) {
                    interfaceC299510Bhq2.LIZ(userInfo.uid);
                }
                C644420P9h c644420P9h2 = this.LIZ;
                if (c644420P9h2.LJFF && c644420P9h2.LJI && (interfaceC299510Bhq = c644420P9h2.LJIIIIZZ) != null) {
                    interfaceC299510Bhq.LJIIIZ();
                }
            }

            @Override // X.AbstractC641380Oyz
            public final void LJII(String str, MediaStreamType mediaStreamType) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onUserPublishStream, uid: ");
                sb.append(str);
                sb.append(", type: ");
                sb.append(mediaStreamType);
                ALogger.i("GuestLinkMediaManager", StringBuilderCache.release(sb));
            }

            @Override // X.AbstractC641380Oyz
            public final void LIZ(int i, int i2) {
                InterfaceC299510Bhq interfaceC299510Bhq;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onConnectionStateChanged, state: ");
                sb.append(i);
                sb.append(", reason: ");
                sb.append(i2);
                ALogger.i("GuestLinkMediaManager", StringBuilderCache.release(sb));
                if ((i != 6 && i != 7) || (interfaceC299510Bhq = this.LIZ.LJIIIIZZ) == null) {
                    return;
                }
                interfaceC299510Bhq.LJIJ();
            }

            @Override // X.AbstractC641380Oyz
            public final void LJI(String str, int i) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onUserLeave, uid: ");
                sb.append(str);
                sb.append(", reason: ");
                sb.append(i);
                ALogger.i("GuestLinkMediaManager", StringBuilderCache.release(sb));
                C644420P9h c644420P9h = this.LIZ;
                c644420P9h.LJI = false;
                InterfaceC299510Bhq interfaceC299510Bhq = c644420P9h.LJIIIIZZ;
                if (interfaceC299510Bhq != null) {
                    interfaceC299510Bhq.LJIIZILJ(str, i);
                }
            }

            @Override // X.AbstractC641380Oyz
            public final void LJIIIIZZ(String str, MediaStreamType mediaStreamType, StreamRemoveReason streamRemoveReason) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onUserUnpublishStream, uid: ");
                sb.append(str);
                sb.append(", type: ");
                sb.append(mediaStreamType);
                sb.append(", reason: ");
                sb.append(streamRemoveReason);
                ALogger.i("GuestLinkMediaManager", StringBuilderCache.release(sb));
            }

            @Override // X.AbstractC641380Oyz
            public final void LIZLLL(String str, String str2, RoomState roomState, RoomStateChangeReason roomStateChangeReason) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onRoomStateChanged, roomId: ");
                sb.append(str);
                sb.append(", uid: ");
                sb.append(str);
                sb.append(", state: ");
                sb.append(roomState);
                sb.append(", reason: ");
                sb.append(roomStateChangeReason);
                ALogger.i("GuestLinkMediaManager", StringBuilderCache.release(sb));
                if (roomState == RoomState.LEFT) {
                    ALogger.i("GuestLinkMediaManager", "onLeaveRoom");
                    C644420P9h c644420P9h = this.LIZ;
                    c644420P9h.LJFF = false;
                    InterfaceC299510Bhq interfaceC299510Bhq = c644420P9h.LJIIIIZZ;
                    if (interfaceC299510Bhq != null) {
                        if (str == null) {
                            str = "";
                        }
                        interfaceC299510Bhq.LJIJJ(str);
                    }
                    InterfaceC299760BiF interfaceC299760BiF = this.LIZ.LJIIIZ;
                    if (interfaceC299760BiF != null) {
                        interfaceC299760BiF.LIZIZ(false);
                        return;
                    }
                    return;
                }
                if (roomState == RoomState.JOIN_SUCCESS) {
                    if (roomStateChangeReason != RoomStateChangeReason.JOIN_ROOM || str == null || str2 == null) {
                        return;
                    }
                    ALogger.i("GuestLinkMediaManager", "onJoinRoomSuccess");
                    C644420P9h c644420P9h2 = this.LIZ;
                    c644420P9h2.LJFF = true;
                    InterfaceC299510Bhq interfaceC299510Bhq2 = c644420P9h2.LJIIIIZZ;
                    if (interfaceC299510Bhq2 != null) {
                        interfaceC299510Bhq2.LIZJ(str, str2);
                    }
                    C644420P9h c644420P9h3 = this.LIZ;
                    InterfaceC299760BiF interfaceC299760BiF2 = c644420P9h3.LJIIIZ;
                    if (interfaceC299760BiF2 == null) {
                        return;
                    }
                    interfaceC299760BiF2.LIZIZ(c644420P9h3.LJII);
                    return;
                }
                if (roomState != RoomState.JOIN_FAILED) {
                    return;
                }
                ALogger.i("GuestLinkMediaManager", "onJoinRoomFailed");
                this.LIZ.LJFF = false;
                if (roomStateChangeReason == null) {
                    return;
                }
                int iValue = roomStateChangeReason.value();
                InterfaceC299510Bhq interfaceC299510Bhq3 = this.LIZ.LJIIIIZZ;
                if (interfaceC299510Bhq3 == null) {
                    return;
                }
                if (str == null) {
                    str = "";
                }
                interfaceC299510Bhq3.LJIIL(str, iValue);
            }
        };
        this.LJIILIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 134));
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0132  */
    @Override // X.InterfaceC299630Bi2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJI(java.lang.String r12) {
        /*
            Method dump skipped, instructions count: 565
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C644420P9h.LJJI(java.lang.String):void");
    }
}
