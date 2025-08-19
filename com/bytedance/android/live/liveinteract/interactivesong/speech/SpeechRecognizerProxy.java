package com.bytedance.android.live.liveinteract.interactivesong.speech;

import X.C0C62;
import X.C0C8C;
import X.C0C8G;
import X.C0C93;
import X.C0CBI;
import X.C0CID;
import X.C0CIM;
import X.C0CLA;
import X.C0CLR;
import X.C0PBE;
import X.C12M5;
import X.C1E4B;
import X.C299920BiV;
import X.C306630BtK;
import X.C309430Bxq;
import X.C313670CBe;
import X.C315370CHs;
import X.C315380CHt;
import X.C644890PBc;
import X.C668970Q5s;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC1702406ep;
import X.InterfaceC312270C5u;
import X.InterfaceC313400CAd;
import X.InterfaceC314510CEk;
import X.InterfaceC316240CLb;
import X.InterfaceC639450Ovs;
import X.InterfaceC644870PBa;
import X.InterfaceC670430QBi;
import Y.AConsumerS94S0100000_6;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.interactivesong.impl.InteractiveSongContext;
import com.bytedance.android.live.liveinteract.interactivesong.speech.SpeechRecognizerProxy;
import com.bytedance.android.live.liveinteract.multianchor.model.ILinkMicMessage;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.permission.model.BaseCheckException;
import com.bytedance.android.live.liveinteract.plantform.permission.model.OperateType;
import com.bytedance.android.live.liveinteract.revenue.fight.TeamFightContext;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livelinksdk.Client;
import com.bytedance.android.livesdk.chatroom.model.interact.SubtitleEventType;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.google.gson.JsonObject;
import com.ss.bytertc.engine.data.RemoteStreamKey;
import com.ss.bytertc.engine.data.StreamSycnInfoConfig;
import com.ss.bytertc.engine.data.VideoFrameInfo;
import com.ss.bytertc.engine.type.NetworkDetectionLinkType;
import com.ss.bytertc.engine.type.NetworkQualityStats;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.BehaviorSubject;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class SpeechRecognizerProxy {
    public static final /* synthetic */ int LJIIJJI = 0;
    public final IRoom LIZ;
    public final boolean LIZIZ;
    public final InterfaceC644870PBa LIZJ;
    public final C0C8C LIZLLL;
    public boolean LJ;
    public C644890PBc LJFF;
    public final Map<String, C644890PBc> LJI;
    public final CompositeDisposable LJII;
    public long LJIIIIZZ;
    public boolean LJIIIZ;
    public final Lazy LJIIJ;

    public final C0C8G LIZIZ() {
        return (C0C8G) this.LIZLLL.getScopeServiceOrNullInMultiLinkRoom(C0C8G.class);
    }

    public static String LIZ() {
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        String currentUserIdStr;
        IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
        if (iMiddlewareUserService == null || (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) == null || (currentUserIdStr = iMiddlewareUserCenterUser.getCurrentUserIdStr()) == null) {
            return "";
        }
        return currentUserIdStr;
    }

    public final boolean LIZJ() {
        InterfaceC644870PBa interfaceC644870PBa = this.LIZJ;
        if (interfaceC644870PBa != null && interfaceC644870PBa.LIZJ()) {
            return true;
        }
        InterfaceC644870PBa interfaceC644870PBa2 = this.LIZJ;
        if (interfaceC644870PBa2 != null && interfaceC644870PBa2.LIZ()) {
            return true;
        }
        return false;
    }

    public final void LJ() {
        String str;
        long jCurrentTimeMillis = (System.currentTimeMillis() - this.LJIIIIZZ) / 1000;
        if (jCurrentTimeMillis > C668970Q5s.LJIJ().LIZJ()) {
            HashMap map = new HashMap();
            if (this.LJIIIZ) {
                str = ProfileManager.VERSION;
            } else {
                str = "2";
            }
            map.put("is_recognition_success", str);
            map.put("aed_duration", String.valueOf(jCurrentTimeMillis));
            MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_ai_lyric_one_song_recognition", map, IRoom.class);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0PBb] */
    public final void LJII() {
        InterfaceC644870PBa interfaceC644870PBa;
        C0CBI c0cbiLJLJLJ;
        C0CBI c0cbiLJLJLJ2;
        Client client;
        if (this.LJ) {
            C0C8G c0c8gLIZIZ = LIZIZ();
            if (c0c8gLIZIZ != null && (c0cbiLJLJLJ = c0c8gLIZIZ.LJLJLJ()) != null && c0cbiLJLJLJ.LJJ() && (!this.LIZIZ || !((Boolean) this.LJIIJ.getValue()).booleanValue())) {
                int iLIZIZ = C668970Q5s.LJIJ().LIZIZ();
                C0C8G c0c8gLIZIZ2 = LIZIZ();
                if (c0c8gLIZIZ2 != null && (c0cbiLJLJLJ2 = c0c8gLIZIZ2.LJLJLJ()) != null && (client = c0cbiLJLJLJ2.getClient()) != null) {
                    client.LJLIL(iLIZIZ);
                }
            }
            if (this.LIZIZ && (interfaceC644870PBa = this.LIZJ) != null) {
                interfaceC644870PBa.initEngine();
            }
            InterfaceC644870PBa interfaceC644870PBa2 = this.LIZJ;
            if (interfaceC644870PBa2 != 0) {
                interfaceC644870PBa2.LJ(new InterfaceC670430QBi() { // from class: X.0PBb
                    @Override // X.InterfaceC670430QBi
                    public final void LIZ() {
                        this.LIZ.LJI(false);
                    }

                    @Override // X.InterfaceC670430QBi
                    public final void LIZIZ() {
                        this.LIZ.LJI(true);
                    }
                });
            }
        }
    }

    public final void LJFF() {
        InterfaceC1702406ep<InterfaceC312270C5u> interfaceC1702406epLJJ;
        InterfaceC312270C5u value;
        BehaviorSubject behaviorSubjectLJJIIJ;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtAl1;
        Observable<Integer> observableOnValueChanged;
        Disposable disposableSubscribe;
        InterfaceC313400CAd interfaceC313400CAdMw;
        C0C8G c0c8gLIZIZ = LIZIZ();
        if (c0c8gLIZIZ != null && (interfaceC313400CAdMw = c0c8gLIZIZ.mw()) != null) {
            interfaceC313400CAdMw.LJIJJ(new C0CLA() { // from class: com.bytedance.android.live.liveinteract.interactivesong.speech.SpeechRecognizerProxy$observeRtcState$1
                @Override // X.C0CA4
                public final /* synthetic */ void A2() {
                }

                @Override // X.C0CLA
                public final void A3(ILinkerMessageBridge msg) {
                    Intrinsics.checkNotNullParameter(msg, "msg");
                }

                @Override // X.C0CLA
                public final /* synthetic */ void B() {
                }

                @Override // X.InterfaceC316060CKj
                public final void C2(long j, Throwable throwable) {
                    Intrinsics.checkNotNullParameter(throwable, "throwable");
                }

                @Override // X.InterfaceC313320C9v
                public final void Fb(long j, Throwable throwable) {
                    Intrinsics.checkNotNullParameter(throwable, "throwable");
                }

                @Override // X.C0CLA
                public final void K9(ILinkMicMessage msg) {
                    Intrinsics.checkNotNullParameter(msg, "msg");
                }

                @Override // X.InterfaceC316280CLf
                public final void L2(Client client, int i, long j, Object... params) {
                    Intrinsics.checkNotNullParameter(params, "params");
                }

                @Override // X.C0CLA
                public final /* synthetic */ void LJJJJ() {
                }

                @Override // X.InterfaceC316050CKi
                public final void LLFII(long j, Throwable throwable) {
                    Intrinsics.checkNotNullParameter(throwable, "throwable");
                }

                @Override // X.C0CLA
                public final void LLIIII(ILinkMicMessageBridge msg) {
                    Intrinsics.checkNotNullParameter(msg, "msg");
                }

                @Override // X.InterfaceC299950BiY
                public final /* synthetic */ void LLLLL(long j, OperateType operateType, BaseCheckException baseCheckException) {
                    C299920BiV.LIZ(operateType, baseCheckException);
                }

                @Override // X.InterfaceC299950BiY
                public final void LLLLLLLLL(long j, OperateType operationType) {
                    Intrinsics.checkNotNullParameter(operationType, "operationType");
                }

                @Override // X.C0CLA
                public final void LLLZIL(ILinkMicMessageBridge msg) {
                    Intrinsics.checkNotNullParameter(msg, "msg");
                }

                @Override // X.C0CLA
                public final void LLZLL(C0CLR error) {
                    Intrinsics.checkNotNullParameter(error, "error");
                }

                @Override // X.InterfaceC316050CKi
                public final void LLZZ(long j, C12M5 response) {
                    Intrinsics.checkNotNullParameter(response, "response");
                }

                @Override // X.InterfaceC316350CLm
                public final void T8(int i, int i2, Exception exception) {
                    Intrinsics.checkNotNullParameter(exception, "exception");
                }

                @Override // X.C0CLA
                public final void W2(ILinkMicMessageBridge msg) {
                    Intrinsics.checkNotNullParameter(msg, "msg");
                }

                @Override // X.C0CA3
                public final /* synthetic */ void W4() {
                }

                @Override // X.InterfaceC313320C9v
                public final InterfaceC316240CLb Xa(String liveCoreSetting) {
                    Intrinsics.checkNotNullParameter(liveCoreSetting, "liveCoreSetting");
                    return null;
                }

                @Override // X.InterfaceC316070CKk
                public final void Z1(long j, C12M5 response) {
                    Intrinsics.checkNotNullParameter(response, "response");
                }

                @Override // X.InterfaceC316070CKk
                public final void Z6(long j, Throwable throwable) {
                    Intrinsics.checkNotNullParameter(throwable, "throwable");
                }

                @Override // X.InterfaceC316080CKl
                public final void ab(long j, C12M5 response) {
                    Intrinsics.checkNotNullParameter(response, "response");
                }

                @Override // X.InterfaceC313320C9v
                public final void cb(long j, InterfaceC316240CLb client) {
                    Intrinsics.checkNotNullParameter(client, "client");
                }

                @Override // X.InterfaceC316060CKj
                public final void e5(long j, C12M5 response) {
                    Intrinsics.checkNotNullParameter(response, "response");
                }

                @Override // X.InterfaceC316260CLd
                public final /* synthetic */ void g1(Client client, String str) {
                    C0C93.LIZIZ(client, str);
                }

                @Override // X.InterfaceC316350CLm
                public final /* synthetic */ void ha(int i, int i2, int i3) {
                }

                @Override // X.InterfaceC316040CKh
                public final void ja(long j, Throwable throwable) {
                    Intrinsics.checkNotNullParameter(throwable, "throwable");
                }

                @Override // X.InterfaceC316260CLd
                public final /* synthetic */ void mg(InterfaceC316240CLb interfaceC316240CLb, String str) {
                    C0C93.LIZ(interfaceC316240CLb, str);
                }

                @Override // X.InterfaceC316040CKh
                public final void n7(long j, C12M5 response) {
                    Intrinsics.checkNotNullParameter(response, "response");
                }

                @Override // X.InterfaceC316260CLd
                public final /* synthetic */ void o0() {
                }

                @Override // X.InterfaceC316080CKl
                public final void oe(long j, Throwable throwable) {
                    Intrinsics.checkNotNullParameter(throwable, "throwable");
                }

                @Override // X.InterfaceC316290CLg
                public final void p3(long j, Throwable throwable) {
                    Intrinsics.checkNotNullParameter(throwable, "throwable");
                }

                @Override // X.InterfaceC316260CLd
                public final /* synthetic */ void q0() {
                }

                @Override // X.InterfaceC316290CLg
                public final void q1(long j, Client client) {
                    Intrinsics.checkNotNullParameter(client, "client");
                }

                @Override // X.C0CLA
                public final /* synthetic */ void q9() {
                }

                @Override // X.C0CLA
                public final void u(ILinkMicMessageBridge msg) {
                    Intrinsics.checkNotNullParameter(msg, "msg");
                }

                @Override // X.InterfaceC316280CLf
                public final /* synthetic */ void ue(Client client, int i, long j, Exception exc) {
                }

                @Override // X.C0CLA
                public final void LLLLLLLZIL() {
                    InterfaceC1162704Zy interfaceC1162704Zy;
                    Observable observableOnValueChanged2;
                    InterfaceC1162704Zy interfaceC1162704Zy2;
                    Observable observableOnValueChanged3;
                    C0CBI c0cbiLJLJLJ;
                    this.a.LJII();
                    final SpeechRecognizerProxy speechRecognizerProxy = this.a;
                    C0C8G c0c8gLIZIZ2 = speechRecognizerProxy.LIZIZ();
                    if (c0c8gLIZIZ2 != null && (c0cbiLJLJLJ = c0c8gLIZIZ2.LJLJLJ()) != null) {
                        c0cbiLJLJLJ.LJIILJJIL(new C0CIM() { // from class: X.0PBB
                            @Override // X.C0CIM, X.C0CL2
                            public /* bridge */ /* synthetic */ void C7() {
                            }

                            @Override // X.C0CIM, X.C0CL2
                            public /* bridge */ /* synthetic */ void Ed(int i, int i2) {
                            }

                            @Override // X.C0CIM, X.C0CL2, X.C0CL8
                            public /* bridge */ /* synthetic */ void LJJJI(String str, ByteBuffer byteBuffer, int i) {
                            }

                            @Override // X.C0CIM, X.C0CL2
                            public /* bridge */ /* synthetic */ void LLIZLLLIL(String str, String str2) {
                                C0PAR.LIZIZ(str, str2);
                            }

                            @Override // X.C0CIM, X.C0CL2, X.C0CL8
                            public /* bridge */ /* synthetic */ void LLJLL(String str) {
                            }

                            @Override // X.C0CIM, X.C0CL2
                            public /* bridge */ /* synthetic */ void LLLI(String str, String str2) {
                                C0PAR.LIZ(str, str2);
                            }

                            @Override // X.C0CIM, X.C0CL2, X.C0CL8
                            public /* bridge */ /* synthetic */ void LLLJL(String str, int i) {
                            }

                            @Override // X.C0CIM, X.C0CL2, X.C0CL8
                            public /* bridge */ /* synthetic */ void LLLLLLZ(String str, VideoFrameInfo videoFrameInfo) {
                            }

                            @Override // X.C0CIM, X.C0CL2
                            public /* bridge */ /* synthetic */ void LLLLLZ(String str, String str2) {
                                C0PAR.LIZJ(str, str2);
                            }

                            @Override // X.C0CIM, X.C0CL2
                            public void Nb(int i, String deviceId, int i2) {
                                Intrinsics.checkNotNullParameter(deviceId, "deviceId");
                            }

                            @Override // X.C0CIM, X.C0CL2
                            public /* bridge */ /* synthetic */ void U5(RemoteStreamKey remoteStreamKey, StreamSycnInfoConfig.SyncInfoStreamType syncInfoStreamType, ByteBuffer byteBuffer) {
                                C0PAR.LJ(remoteStreamKey, syncInfoStreamType, byteBuffer);
                            }

                            @Override // X.C0CIM, X.C0CL2
                            public void Yd(int i, int i2, String taskId) {
                                Intrinsics.checkNotNullParameter(taskId, "taskId");
                            }

                            @Override // X.C0CIM, X.C0CL2
                            public void eg(NetworkDetectionLinkType type, int i, int i2, double d, int i3, int i4) {
                                Intrinsics.checkNotNullParameter(type, "type");
                            }

                            @Override // X.C0CIM, X.C0CL2
                            public /* bridge */ /* synthetic */ void i4() {
                                C0C8Z.LJIJI(this);
                            }

                            @Override // X.C0CIM, X.C0CL2
                            /* renamed from: if */
                            public /* bridge */ /* synthetic */ void mo7if(NetworkQualityStats networkQualityStats, NetworkQualityStats[] networkQualityStatsArr) {
                                C0PAR.LIZLLL(networkQualityStats, networkQualityStatsArr);
                            }

                            @Override // X.C0CIM, X.C0CL2
                            public void n6(String interactId, int i) {
                                Intrinsics.checkNotNullParameter(interactId, "interactId");
                            }

                            @Override // X.C0CIM, X.C0CL2
                            public void E7(int i) throws JSONException {
                                String strY;
                                C0CBI c0cbiLJLJLJ2;
                                Client client;
                                ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserInfoCenter;
                                ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserInfoCenter2;
                                String strY2;
                                ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserInfoCenter3;
                                SpeechRecognizerProxy speechRecognizerProxy2 = speechRecognizerProxy;
                                String strY3 = null;
                                if (speechRecognizerProxy2.LIZIZ) {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("handleSelfAedStateChanged, AED state: ");
                                    sb.append(i);
                                    ALogger.i("SpeechRecognitionProxy", StringBuilderCache.release(sb));
                                    if (speechRecognizerProxy2.LJFF.LIZ(i)) {
                                        if (speechRecognizerProxy2.LJFF.LIZIZ()) {
                                            if (!speechRecognizerProxy2.LIZJ()) {
                                                IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
                                                if (iInteractService == null || (linkUserInfoCenter3 = iInteractService.getLinkUserInfoCenter()) == null || (strY2 = linkUserInfoCenter3.y(SpeechRecognizerProxy.LIZ())) == null) {
                                                    strY2 = "";
                                                }
                                                speechRecognizerProxy2.LJIIIIZZ(strY2, true);
                                                return;
                                            }
                                            return;
                                        }
                                        if (speechRecognizerProxy2.LIZLLL(SpeechRecognizerProxy.LIZ())) {
                                            return;
                                        }
                                        InterfaceC644870PBa interfaceC644870PBa = speechRecognizerProxy2.LIZJ;
                                        if (interfaceC644870PBa != null) {
                                            interfaceC644870PBa.LIZLLL();
                                        }
                                        speechRecognizerProxy2.LJ();
                                        return;
                                    }
                                    return;
                                }
                                IInteractService iInteractService2 = (IInteractService) ServiceManager.getService(IInteractService.class);
                                if (iInteractService2 != null && (linkUserInfoCenter2 = iInteractService2.getLinkUserInfoCenter()) != null) {
                                    strY = linkUserInfoCenter2.y(SpeechRecognizerProxy.LIZ());
                                } else {
                                    strY = null;
                                }
                                JSONObject jSONObject = new JSONObject();
                                jSONObject.put("aed_state", i);
                                jSONObject.put("send_user_id", SpeechRecognizerProxy.LIZ());
                                jSONObject.put("send_interact_id", strY);
                                JSONObject jSONObject2 = new JSONObject();
                                jSONObject2.put("aed_report", jSONObject);
                                IInteractService iInteractService3 = (IInteractService) ServiceManager.getService(IInteractService.class);
                                if (iInteractService3 != null && (linkUserInfoCenter = iInteractService3.getLinkUserInfoCenter()) != null) {
                                    IRoom iRoom = speechRecognizerProxy2.LIZ;
                                    if (iRoom != null) {
                                        strY3 = iRoom.getOwnerUserIdString();
                                    }
                                    strY3 = linkUserInfoCenter.y(strY3);
                                }
                                C0C8G c0c8gLIZIZ3 = speechRecognizerProxy2.LIZIZ();
                                if (c0c8gLIZIZ3 == null || (c0cbiLJLJLJ2 = c0c8gLIZIZ3.LJLJLJ()) == null || (client = c0cbiLJLJLJ2.getClient()) == null) {
                                    return;
                                }
                                client.LLIIJLIL(strY3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
                            }

                            @Override // X.C0CIM, X.C0CL2, X.C0CL8
                            public void LJJIL(String str, long j) {
                                Boolean boolValueOf;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("onUserLeaved songRecognition, id: ");
                                sb.append(str);
                                ALogger.i("SpeechRecognitionProxy", StringBuilderCache.release(sb));
                                if (speechRecognizerProxy.LIZIZ && str != null && !StringsKt__StringsKt.isBlank(str)) {
                                    C644890PBc c644890PBc = (C644890PBc) ((LinkedHashMap) speechRecognizerProxy.LJI).get(str);
                                    if (!speechRecognizerProxy.LIZLLL(str) && c644890PBc != null && c644890PBc.LIZIZ()) {
                                        InterfaceC644870PBa interfaceC644870PBa = speechRecognizerProxy.LIZJ;
                                        if (interfaceC644870PBa != null) {
                                            interfaceC644870PBa.LIZLLL();
                                        }
                                        speechRecognizerProxy.LJ();
                                    }
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("onUserLeaved, linkId: ");
                                    sb2.append(str);
                                    sb2.append(", is play music: ");
                                    if (c644890PBc != null) {
                                        boolValueOf = Boolean.valueOf(c644890PBc.LIZIZ());
                                    } else {
                                        boolValueOf = null;
                                    }
                                    sb2.append(boolValueOf);
                                    ALogger.i("SpeechRecognitionProxy", StringBuilderCache.release(sb2));
                                    speechRecognizerProxy.LJI.remove(str);
                                }
                            }
                        });
                    }
                    if (this.a.LIZIZ) {
                        C315380CHt.h.getClass();
                        C315380CHt c315380CHtLIZ = C315370CHs.LIZ();
                        if (c315380CHtLIZ != null && (interfaceC1162704Zy2 = (InterfaceC1162704Zy) c315380CHtLIZ.f.LIZ(c315380CHtLIZ, C315380CHt.i[3])) != null && (observableOnValueChanged3 = interfaceC1162704Zy2.onValueChanged()) != null) {
                            observableOnValueChanged3.subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS899S0100000_15(this.a, BuildConfig.VERSION_CODE), 89));
                            return;
                        }
                        return;
                    }
                    C315380CHt.h.getClass();
                    C315380CHt c315380CHtLIZ2 = C315370CHs.LIZ();
                    if (c315380CHtLIZ2 == null || (interfaceC1162704Zy = (InterfaceC1162704Zy) c315380CHtLIZ2.g.LIZ(c315380CHtLIZ2, C315380CHt.i[4])) == null || (observableOnValueChanged2 = interfaceC1162704Zy.onValueChanged()) == null) {
                        return;
                    }
                    observableOnValueChanged2.subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this.a, 156), 89));
                }
            }, false);
        }
        if (this.LIZIZ) {
            TeamFightContext.j.getClass();
            TeamFightContext teamFightContextLIZJ = C306630BtK.LIZJ();
            if (teamFightContextLIZJ != null && (interfaceC1162204ZtAl1 = teamFightContextLIZJ.al1()) != null && (observableOnValueChanged = interfaceC1162204ZtAl1.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS899S0100000_15(this, 191), 89))) != null) {
                RxUtilKt.LIZIZ(disposableSubscribe, this.LJII);
            }
            this.LJII.add(RxBus.LIZJ().LIZIZ(C0PBE.class).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS899S0100000_15(this, 192), 89)));
            C0C62 c0c62LIZJ = C313670CBe.LIZJ();
            if (c0c62LIZJ != null && (interfaceC1702406epLJJ = c0c62LIZJ.LJJ()) != null && (value = interfaceC1702406epLJJ.getValue()) != null && (behaviorSubjectLJJIIJ = value.LJJIIJ()) != null) {
                behaviorSubjectLJJIIJ.subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS899S0100000_15(this, 193), 89));
            }
        }
    }

    public final boolean LIZLLL(String str) {
        C644890PBc c644890PBc;
        for (Map.Entry entry : ((LinkedHashMap) this.LJI).entrySet()) {
            if (!Intrinsics.areEqual(entry.getKey(), str) && (c644890PBc = (C644890PBc) entry.getValue()) != null && c644890PBc.LIZIZ()) {
                return true;
            }
        }
        return false;
    }

    public final void LJI(boolean z) {
        InterfaceC314510CEk interfaceC314510CEkDynamicService;
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("type", Integer.valueOf(SubtitleEventType.SHOW_LYRICS.ordinal()));
        jsonObject.addProperty("show_recognition_lyrics", Boolean.valueOf(z));
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null && (interfaceC314510CEkDynamicService = iInteractService.dynamicService()) != null) {
            interfaceC314510CEkDynamicService.X3("audiochat_stage", jsonObject, "subtitle", false);
        }
        if (z) {
            this.LJIIIZ = true;
        }
    }

    public final void LJIIIZ(boolean z) {
        C0CBI c0cbiLJLJLJ;
        Client client;
        C0C8G c0c8gLIZIZ = LIZIZ();
        if (c0c8gLIZIZ != null && (c0cbiLJLJLJ = c0c8gLIZIZ.LJLJLJ()) != null && (client = c0cbiLJLJLJ.getClient()) != null) {
            client.LLD();
        }
        ((LinkedHashMap) this.LJI).clear();
        this.LJFF = new C644890PBc(0, 0);
        InterfaceC644870PBa interfaceC644870PBa = this.LIZJ;
        if (interfaceC644870PBa != null) {
            interfaceC644870PBa.destroyEngine();
        }
        if (z) {
            this.LJII.clear();
        }
    }

    public final void LJIIIIZZ(String str, boolean z) {
        Integer numLJI;
        C0CBI c0cbiLJLJLJ;
        Client client;
        TeamFightContext.j.getClass();
        if (!C306630BtK.LJIIIIZZ()) {
            IKtvService iKtvService = (IKtvService) ServiceManager.getService(IKtvService.class);
            if (iKtvService != null && iKtvService.isKtvIsSingingState()) {
                return;
            }
            InteractiveSongContext.x.getClass();
            if (!C0CID.LJFF()) {
                return;
            }
            Integer numLJI2 = C309430Bxq.LJI();
            if ((numLJI2 == null || numLJI2.intValue() != 27) && ((numLJI = C309430Bxq.LJI()) == null || numLJI.intValue() != 30)) {
                return;
            }
            this.LJIIIIZZ = System.currentTimeMillis();
            this.LJIIIZ = false;
            C0C8G c0c8gLIZIZ = LIZIZ();
            InterfaceC639450Ovs interfaceC639450OvsLJIIIZ = null;
            if (c0c8gLIZIZ != null) {
                c0cbiLJLJLJ = c0c8gLIZIZ.LJLJLJ();
            } else {
                c0cbiLJLJLJ = null;
            }
            InterfaceC644870PBa interfaceC644870PBa = this.LIZJ;
            if (interfaceC644870PBa == null) {
                return;
            }
            if (c0cbiLJLJLJ != null) {
                client = c0cbiLJLJLJ.getClient();
                interfaceC639450OvsLJIIIZ = c0cbiLJLJLJ.LJIIIZ();
            } else {
                client = null;
            }
            interfaceC644870PBa.LJI(client, interfaceC639450OvsLJIIIZ, new C1E4B(null, false, 0L, str, z, 6));
        }
    }

    public SpeechRecognizerProxy(IRoom iRoom, boolean z, InterfaceC644870PBa interfaceC644870PBa, C0C8C outerScopeProvider) {
        Intrinsics.checkNotNullParameter(outerScopeProvider, "outerScopeProvider");
        this.LIZ = iRoom;
        this.LIZIZ = z;
        this.LIZJ = interfaceC644870PBa;
        this.LIZLLL = outerScopeProvider;
        this.LJFF = new C644890PBc(0, 0);
        this.LJI = new LinkedHashMap();
        this.LJII = new CompositeDisposable();
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS312S0000000_15.get$arr$(79));
    }
}
