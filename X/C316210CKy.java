package X;

import android.util.Log;
import android.view.View;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.api.fulllink.InteractLinkFullLinkMonitor;
import com.bytedance.android.live.liveinteract.multianchor.model.ILinkMicMessage;
import com.bytedance.android.live.liveinteract.plantform.model.IMCUContent;
import com.bytedance.android.live.liveinteract.plantform.permission.model.BaseCheckException;
import com.bytedance.android.live.liveinteract.plantform.permission.model.OperateType;
import com.bytedance.android.live.multilink.internal.api.core.service.IMultiLinkInternalService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livelinksdk.Client;
import com.bytedance.android.livelinksdk.model.Config;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.avframework.livestreamv2.IInputVideoStream;
import com.ss.bytertc.engine.VideoCanvas;
import com.ss.bytertc.engine.data.VideoFrameInfo;
import com.vivo.push.BuildConfig;
import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0CKy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C316210CKy implements InterfaceC313450CAi {
    public static final /* synthetic */ int h = 0;
    public final IRoom a;
    public long b;
    public boolean c;
    public Config.MixStreamType d;
    public final CopyOnWriteArraySet<C0CL2> e = new CopyOnWriteArraySet<>();
    public IInputVideoStream f;
    public Boolean g;

    @Override // X.InterfaceC313450CAi
    public final boolean LJJIJLIJ() {
        return this.c;
    }

    @Override // X.InterfaceC313450CAi
    public final void clearListener() {
        this.e.clear();
    }

    public final C0CBI LIZ() {
        C0C8G multiLinkComponentService;
        IMultiLinkInternalService iMultiLinkInternalService = (IMultiLinkInternalService) ServiceManager.getService(IMultiLinkInternalService.class);
        if (iMultiLinkInternalService != null && (multiLinkComponentService = iMultiLinkInternalService.getMultiLinkComponentService()) != null) {
            return multiLinkComponentService.LJLJLJ();
        }
        return null;
    }

    @Override // X.InterfaceC313450CAi
    public final void LJJLIIIJJIZ() throws JSONException {
        Client client;
        C0CKV.LIZ.LJFF(null);
        InteractLinkFullLinkMonitor.LJJJZ("");
        C0CBI c0cbiLIZ = LIZ();
        if (c0cbiLIZ == null || c0cbiLIZ.getClient() == null) {
            InteractLinkFullLinkMonitor.LJJLIIIJJI("stopForwardStreamToRooms");
        }
        C0CBI c0cbiLIZ2 = LIZ();
        if (c0cbiLIZ2 != null && (client = c0cbiLIZ2.getClient()) != null) {
            client.LJJLIIIJJIZ();
        }
        LIZJ();
    }

    @Override // X.InterfaceC313450CAi
    public final void LJJIJ() throws JSONException {
        Config.MixStreamType mixStreamType;
        Client client;
        Client client2;
        C641020OyP config;
        C0CBI c0cbiLIZ = LIZ();
        if (c0cbiLIZ != null && (client2 = c0cbiLIZ.getClient()) != null && (config = client2.getConfig()) != null) {
            mixStreamType = config.LJJIJIIJI;
        } else {
            mixStreamType = null;
        }
        C0CKV c0ckv = C0CKV.LIZ;
        Config.MixStreamType mixStreamType2 = Config.MixStreamType.SERVER_MIX;
        c0ckv.LJI(mixStreamType, mixStreamType2);
        if (mixStreamType != mixStreamType2) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("now is ");
            sb.append(mixStreamType);
            sb.append(", try switch to server mix，one way switch!!");
            ALogger.d("link_room_fight", StringBuilderCache.release(sb));
            C0CBI c0cbiLIZ2 = LIZ();
            if (c0cbiLIZ2 != null && (client = c0cbiLIZ2.getClient()) != null) {
                client.LLLFZ(mixStreamType2);
            }
        }
    }

    public final void LIZJ() throws JSONException {
        Config.MixStreamType mixStreamType;
        Client client;
        Client client2;
        C641020OyP config;
        if (!((Boolean) C0Q6W.F1.getValue(null, C0Q6W.LIZ[367])).booleanValue()) {
            return;
        }
        C0CBI c0cbiLIZ = LIZ();
        if (c0cbiLIZ != null && (client2 = c0cbiLIZ.getClient()) != null && (config = client2.getConfig()) != null) {
            mixStreamType = config.LJJIJIIJI;
        } else {
            mixStreamType = null;
        }
        C0CKV.LIZ.LJI(mixStreamType, this.d);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#PublicStreamMix# tryRecoverMixType current mix type is ");
        sb.append(mixStreamType);
        sb.append(", before link room fight is ");
        sb.append(this.d);
        ALogger.d("link_room_fight", StringBuilderCache.release(sb));
        Config.MixStreamType mixStreamType2 = this.d;
        if (mixStreamType != mixStreamType2 && mixStreamType2 != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("current mix type is ");
            sb2.append(mixStreamType);
            sb2.append(", before link room fight is ");
            sb2.append(this.d);
            sb2.append(", recover to it");
            ALogger.d("link_room_fight", StringBuilderCache.release(sb2));
            C0CBI c0cbiLIZ2 = LIZ();
            if (c0cbiLIZ2 != null && (client = c0cbiLIZ2.getClient()) != null) {
                client.LLLFZ(this.d);
            }
            this.d = null;
        }
    }

    @Override // X.InterfaceC313450CAi
    public final void LJIILJJIL(C0CL2 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.e.add(listener);
    }

    @Override // X.InterfaceC313450CAi
    public final int LIZIZ(String publicStreamId) {
        Client client;
        Intrinsics.checkNotNullParameter(publicStreamId, "publicStreamId");
        C0CBI c0cbiLIZ = LIZ();
        if (c0cbiLIZ != null && (client = c0cbiLIZ.getClient()) != null) {
            return client.LIZIZ(publicStreamId);
        }
        return -1;
    }

    @Override // X.InterfaceC313450CAi
    public final int LJI(String publicStreamId) {
        Client client;
        Intrinsics.checkNotNullParameter(publicStreamId, "publicStreamId");
        LLFFF(false);
        C0CBI c0cbiLIZ = LIZ();
        if (c0cbiLIZ != null && (client = c0cbiLIZ.getClient()) != null) {
            return client.LJI(publicStreamId);
        }
        return -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0C9R] */
    public C316210CKy(IRoom iRoom) {
        this.a = iRoom;
        C0CBI c0cbiLIZ = LIZ();
        if (c0cbiLIZ != null) {
            c0cbiLIZ.LJIJJ(new C0CLA() { // from class: X.0CL1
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
                public final /* synthetic */ void LLLLLLLZIL() {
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

                @Override // X.InterfaceC316280CLf
                public final void L2(Client client, int i, long j, Object... params) throws JSONException {
                    String str;
                    String str2;
                    VideoFrameInfo videoFrameInfo;
                    String str3;
                    String str4;
                    ByteBuffer byteBuffer;
                    String str5;
                    Intrinsics.checkNotNullParameter(params, "params");
                    if (i != 5) {
                        switch (i) {
                            case 301:
                                this.a.c = false;
                                C0CKV.LIZLLL(params[0], params[1]);
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("on cross room rtc info ");
                                sb.append(params[0]);
                                sb.append(' ');
                                sb.append(params[1]);
                                ALogger.d("link_room_fight", StringBuilderCache.release(sb));
                                break;
                            case 302:
                                C316210CKy c316210CKy = this.a;
                                c316210CKy.c = true;
                                InteractLinkFullLinkMonitor.LJJJJZ(System.currentTimeMillis() - c316210CKy.b, params[0], params[1]);
                                C0CKV.LIZLLL(params[0], params[1]);
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("on cross room rtc info ");
                                sb2.append(params[0]);
                                sb2.append(' ');
                                sb2.append(params[1]);
                                ALogger.d("link_room_fight", StringBuilderCache.release(sb2));
                                break;
                            case 303:
                                C316210CKy c316210CKy2 = this.a;
                                c316210CKy2.c = false;
                                c316210CKy2.b = 0L;
                                InteractLinkFullLinkMonitor.LJJJJLL(String.valueOf(params[0]), String.valueOf(params[1]));
                                C0CKV.LIZLLL(params[0], params[1]);
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("on cross room rtc info ");
                                sb3.append(params[0]);
                                sb3.append(' ');
                                sb3.append(params[1]);
                                ALogger.d("link_room_fight", StringBuilderCache.release(sb3));
                                break;
                            default:
                                ByteBuffer byteBuffer2 = null;
                                switch (i) {
                                    case 501:
                                        StringBuilder sb4 = StringBuilderCache.get();
                                        sb4.append("on push public stream result ");
                                        sb4.append(params[0]);
                                        sb4.append(' ');
                                        sb4.append(params[1]);
                                        ALogger.d("link_room_fight", StringBuilderCache.release(sb4));
                                        break;
                                    case 502:
                                        StringBuilder sb5 = StringBuilderCache.get();
                                        sb5.append("on play public stream result ");
                                        sb5.append(params[0]);
                                        sb5.append(' ');
                                        sb5.append(params[1]);
                                        ALogger.d("link_room_fight", StringBuilderCache.release(sb5));
                                        Iterator<C0CL2> it = this.a.e.iterator();
                                        while (it.hasNext()) {
                                            C0CL2 next = it.next();
                                            if (next != null) {
                                                Object obj = params[0];
                                                if (obj instanceof String) {
                                                    str5 = (String) obj;
                                                } else {
                                                    str5 = null;
                                                }
                                                Object obj2 = params[1];
                                                Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Int");
                                                next.LLLJL(str5, ((Integer) obj2).intValue());
                                            }
                                        }
                                        break;
                                    case 503:
                                        StringBuilder sb6 = StringBuilderCache.get();
                                        sb6.append("on push public stream sei msg ");
                                        sb6.append(params[0]);
                                        sb6.append(' ');
                                        sb6.append(params[1]);
                                        sb6.append(' ');
                                        sb6.append(params[2]);
                                        ALogger.d("link_room_fight", StringBuilderCache.release(sb6));
                                        Iterator<C0CL2> it2 = this.a.e.iterator();
                                        while (it2.hasNext()) {
                                            C0CL2 next2 = it2.next();
                                            if (next2 != null) {
                                                Object obj3 = params[0];
                                                if (obj3 instanceof String) {
                                                    str4 = (String) obj3;
                                                } else {
                                                    str4 = null;
                                                }
                                                Object obj4 = params[1];
                                                if (obj4 instanceof ByteBuffer) {
                                                    byteBuffer = (ByteBuffer) obj4;
                                                } else {
                                                    byteBuffer = null;
                                                }
                                                Object obj5 = params[2];
                                                Intrinsics.checkNotNull(obj5, "null cannot be cast to non-null type kotlin.Int");
                                                next2.LJJJI(str4, byteBuffer, ((Integer) obj5).intValue());
                                            }
                                        }
                                        C0CBI c0cbiLIZ2 = this.a.LIZ();
                                        if (c0cbiLIZ2 != null) {
                                            Object obj6 = params[0];
                                            if (obj6 instanceof String) {
                                                str3 = (String) obj6;
                                            } else {
                                                str3 = null;
                                            }
                                            Object obj7 = params[1];
                                            if (obj7 instanceof ByteBuffer) {
                                                byteBuffer2 = (ByteBuffer) obj7;
                                            }
                                            Object obj8 = params[2];
                                            Intrinsics.checkNotNull(obj8, "null cannot be cast to non-null type kotlin.Int");
                                            c0cbiLIZ2.LJJJI(str3, byteBuffer2, ((Integer) obj8).intValue());
                                            break;
                                        }
                                        break;
                                    case BuildConfig.VERSION_CODE /* 504 */:
                                        StringBuilder sb7 = StringBuilderCache.get();
                                        sb7.append("on push public stream first video frame decode ");
                                        sb7.append(params[0]);
                                        sb7.append(' ');
                                        sb7.append(params[1]);
                                        ALogger.d("link_room_fight", StringBuilderCache.release(sb7));
                                        Iterator<C0CL2> it3 = this.a.e.iterator();
                                        while (it3.hasNext()) {
                                            C0CL2 next3 = it3.next();
                                            if (next3 != null) {
                                                Object obj9 = params[0];
                                                if (obj9 instanceof String) {
                                                    str2 = (String) obj9;
                                                } else {
                                                    str2 = null;
                                                }
                                                Object obj10 = params[1];
                                                if (obj10 instanceof VideoFrameInfo) {
                                                    videoFrameInfo = (VideoFrameInfo) obj10;
                                                } else {
                                                    videoFrameInfo = null;
                                                }
                                                next3.LLLLLLZ(str2, videoFrameInfo);
                                            }
                                        }
                                        break;
                                    case 505:
                                        StringBuilder sb8 = StringBuilderCache.get();
                                        sb8.append("on push public stream first audio frame ");
                                        sb8.append(params[0]);
                                        ALogger.d("link_room_fight", StringBuilderCache.release(sb8));
                                        Iterator<C0CL2> it4 = this.a.e.iterator();
                                        while (it4.hasNext()) {
                                            C0CL2 next4 = it4.next();
                                            if (next4 != null) {
                                                Object obj11 = params[0];
                                                if (obj11 instanceof String) {
                                                    str = (String) obj11;
                                                } else {
                                                    str = null;
                                                }
                                                next4.LLJLL(str);
                                            }
                                        }
                                        break;
                                }
                        }
                        return;
                    }
                    this.a.c = false;
                }
            });
        }
        C0CBI c0cbiLIZ2 = LIZ();
        if (c0cbiLIZ2 != 0) {
            c0cbiLIZ2.LJIL(new C0CLC() { // from class: X.0C9R
                @Override // X.C0CLC
                public final /* synthetic */ Pair LIZIZ() {
                    return C313020C8r.LIZ();
                }

                @Override // X.C0CLC
                public final /* synthetic */ Pair LIZJ(ILinkMicMessageBridge iLinkMicMessageBridge) {
                    return C313020C8r.LJFF(iLinkMicMessageBridge);
                }

                @Override // X.C0CLC
                public final /* synthetic */ Pair LIZLLL(ILinkMicMessage iLinkMicMessage) {
                    return C313020C8r.LIZLLL(iLinkMicMessage);
                }

                @Override // X.C0CLC
                public final /* synthetic */ Pair LJ(ILinkMicMessageBridge iLinkMicMessageBridge) {
                    return C313020C8r.LJII(iLinkMicMessageBridge);
                }

                @Override // X.C0CLC
                public final /* synthetic */ Pair LJFF(ILinkerMessageBridge iLinkerMessageBridge) {
                    return C313020C8r.LJIIL(iLinkerMessageBridge);
                }

                @Override // X.C0CLC
                public final /* synthetic */ Pair LJI() {
                    return C313020C8r.LIZIZ();
                }

                @Override // X.C0CLC
                public final /* synthetic */ Pair LJII() {
                    return C313020C8r.LJ();
                }

                @Override // X.C0CLC
                public final /* synthetic */ Pair LJIIIIZZ(int i, int i2, long j, String str, String str2) {
                    return C313020C8r.LJIIIZ(str, str2);
                }

                @Override // X.C0CLC
                public final /* synthetic */ Pair LJIIIZ() {
                    return C313020C8r.LJIIJJI();
                }

                @Override // X.C0CLC
                public final /* synthetic */ Pair LJIIJ() {
                    return C313020C8r.LJI();
                }

                @Override // X.C0CLC
                public final /* synthetic */ Pair LJIIJJI() {
                    return C313020C8r.LJIIIIZZ();
                }

                @Override // X.C0CLC
                public final /* synthetic */ Pair LJIIL() {
                    return C313020C8r.LIZJ();
                }

                @Override // X.C0CLC
                public final Pair<Boolean, String> LIZ() {
                    String rivalsStreamId;
                    String rivalsStreamId2;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("engine is stoping, fall back to stop play public stream ");
                    IMCUContent iMCUContent = C0C58.LJIIL().LJIJ;
                    if (iMCUContent != null) {
                        rivalsStreamId = iMCUContent.getRivalsStreamId();
                    } else {
                        rivalsStreamId = null;
                    }
                    sb.append(rivalsStreamId);
                    ALogger.i("link_room_fight", StringBuilderCache.release(sb));
                    IMCUContent iMCUContent2 = C0C58.LJIIL().LJIJ;
                    if (iMCUContent2 != null && (rivalsStreamId2 = iMCUContent2.getRivalsStreamId()) != null) {
                        this.LIZ.LJI(rivalsStreamId2);
                    }
                    this.LIZ.LLFFF(false);
                    Boolean bool = Boolean.FALSE;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("link_room_fight");
                    sb2.append(": pre handle before stop rtc engine");
                    return TuplesKt.to(bool, StringBuilderCache.release(sb2));
                }
            });
        }
    }

    @Override // X.InterfaceC313450CAi
    public final void LJFF(String str) throws JSONException {
        Client client;
        Client client2;
        C0CKV.LIZ.LJFF(str);
        InteractLinkFullLinkMonitor.LJJJZ(str);
        if (str == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("stopForward error, localRtcInfo ");
            sb.append(str);
            ALogger.e("link_room_fight", StringBuilderCache.release(sb));
            return;
        }
        C0CBI c0cbiLIZ = LIZ();
        if (c0cbiLIZ != null && (client2 = c0cbiLIZ.getClient()) != null) {
            client2.LJIIIIZZ(str);
        }
        C0CBI c0cbiLIZ2 = LIZ();
        if (c0cbiLIZ2 != null && (client = c0cbiLIZ2.getClient()) != null) {
            client.LJJLIIIJJIZ();
        }
        LIZJ();
    }

    @Override // X.InterfaceC313450CAi
    public final void LLFFF(boolean z) {
        C0CBI c0cbiLIZ;
        C0CL3 c0cl3LJJJJIZL;
        if (this.f != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#PublicStreamMix# recoverMixer lastLiveCoreMixStatus = ");
            sb.append(this.g);
            sb.append(", invalidSei = ");
            sb.append(z);
            sb.append(", stackTrace = ");
            sb.append(Log.getStackTraceString(new Throwable()));
            ALogger.w("link_room_fight", StringBuilderCache.release(sb));
            IInputVideoStream iInputVideoStream = this.f;
            if (iInputVideoStream != null) {
                iInputVideoStream.release();
            }
            this.f = null;
            if (Intrinsics.areEqual(this.g, Boolean.FALSE) && (c0cbiLIZ = LIZ()) != null && (c0cl3LJJJJIZL = c0cbiLIZ.LJJJJIZL()) != null) {
                c0cl3LJJJJIZL.LIZ(false);
            }
            if (z) {
                LJJIJ();
                C0CBI c0cbiLIZ2 = LIZ();
                if (c0cbiLIZ2 != null) {
                    c0cbiLIZ2.LIZLLL();
                }
            }
        }
    }

    @Override // X.InterfaceC313450CAi
    public final int LJJJLL(View view, String publicStreamId) {
        Client client;
        Intrinsics.checkNotNullParameter(publicStreamId, "publicStreamId");
        Intrinsics.checkNotNullParameter(view, "view");
        VideoCanvas videoCanvas = new VideoCanvas();
        videoCanvas.renderView = view;
        videoCanvas.renderMode = 2;
        C0CBI c0cbiLIZ = LIZ();
        if (c0cbiLIZ != null && (client = c0cbiLIZ.getClient()) != null) {
            return client.LLILII(publicStreamId, videoCanvas);
        }
        return -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00fd  */
    @Override // X.InterfaceC313450CAi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.avframework.opengl.RenderVideoSink l(java.lang.String r7, final boolean r8) {
        /*
            r6 = this;
            java.lang.String r0 = "publicStreamId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            X.0CBI r0 = r6.LIZ()
            r4 = 0
            r5 = 0
            if (r0 == 0) goto Lfd
            X.0CL3 r1 = r0.LJJJJIZL()
            if (r1 == 0) goto Lfd
            boolean r0 = X.C0CL3.LIZJ()
            if (r0 == 0) goto Lf3
            X.0Ovs r0 = r1.LIZ
            if (r0 == 0) goto Lfd
            com.ss.avframework.opengl.RenderVideoSink r3 = r0.LLD(r7)
        L21:
            if (r8 == 0) goto Lbf
            X.0CBI r0 = r6.LIZ()
            if (r0 == 0) goto Lf0
            X.0CL3 r1 = r0.LJJJJIZL()
            if (r1 == 0) goto Lf0
            boolean r0 = X.C0CL3.LIZJ()
            if (r0 == 0) goto Le6
            X.0Ovs r0 = r1.LIZ
            if (r0 == 0) goto Lf0
            com.ss.avframework.livestreamv2.IInputVideoStream r0 = r0.createInputVideoStream()
        L3d:
            r6.f = r0
            com.ss.avframework.mixer.VideoMixer$VideoMixerDescription r1 = com.ss.avframework.mixer.VideoMixer.VideoMixerDescription.RIGHT_HALF()
            r0 = -1110651699(0xffffffffbdcccccd, float:-0.1)
            r1.setTop(r0)
            r0 = 10
            r1.setzOrder(r0)
            r2 = 1
            r1.setVisibility(r2)
            r1.setEnableAlphaMode(r5)
            r0 = r1
            r0.setMode(r2)
            com.ss.avframework.livestreamv2.IInputVideoStream r0 = r6.f
            if (r0 == 0) goto L60
            r0.setMixerDescription(r1)
        L60:
            com.ss.avframework.livestreamv2.IInputVideoStream r0 = r6.f
            if (r0 == 0) goto L67
            r0.start()
        L67:
            X.0CBI r0 = r6.LIZ()
            if (r0 == 0) goto Le4
            X.0CL3 r0 = r0.LJJJJIZL()
            if (r0 == 0) goto Le4
            boolean r0 = r0.LIZLLL()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
        L7b:
            r6.g = r0
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "#PublicStreamMix# try enableMixer lastLiveCoreMixStatus = "
            r1.append(r0)
            java.lang.Boolean r0 = r6.g
            r1.append(r0)
            java.lang.String r0 = ", liveStreamWrapper = "
            r1.append(r0)
            X.0CBI r0 = r6.LIZ()
            if (r0 == 0) goto L9a
            X.0CL3 r4 = r0.LJJJJIZL()
        L9a:
            r1.append(r4)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "link_room_fight"
            com.bytedance.android.live.core.log.ALogger.w(r0, r1)
            java.lang.Boolean r1 = r6.g
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto Lbf
            X.0CBI r0 = r6.LIZ()
            if (r0 == 0) goto Lbf
            X.0CL3 r0 = r0.LJJJJIZL()
            if (r0 == 0) goto Lbf
            r0.LIZ(r2)
        Lbf:
            X.0OxA r2 = new X.0OxA
            r2.<init>()
            X.0CBI r0 = r6.LIZ()
            if (r0 == 0) goto Ld5
            com.bytedance.android.livelinksdk.Client r1 = r0.getClient()
            if (r1 == 0) goto Ld5
            com.ss.bytertc.engine.data.VideoPixelFormat r0 = com.ss.bytertc.engine.data.VideoPixelFormat.I420
            r1.LLJILLL(r7, r2, r0)
        Ld5:
            if (r3 == 0) goto Le3
            com.ss.avframework.mixer.VideoMixer$VideoMixerDescription r1 = com.ss.avframework.mixer.VideoMixer.VideoMixerDescription.RIGHT_HALF()
            r0 = 100
            r1.setzOrder(r0)
            r3.updateDescription(r1)
        Le3:
            return r3
        Le4:
            r0 = r4
            goto L7b
        Le6:
            com.ss.avframework.livestreamv2.core.LiveCore r0 = r1.LIZIZ
            if (r0 == 0) goto Lf0
            com.ss.avframework.livestreamv2.IInputVideoStream r0 = r0.createInputVideoStream()
            goto L3d
        Lf0:
            r0 = r4
            goto L3d
        Lf3:
            com.ss.avframework.livestreamv2.core.LiveCore r0 = r1.LIZIZ
            if (r0 == 0) goto Lfd
            com.ss.avframework.opengl.RenderVideoSink r3 = r0.createRenderVideoSink(r7, r5, r5)
            goto L21
        Lfd:
            r3 = r4
            goto L21
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C316210CKy.l(java.lang.String, boolean):com.ss.avframework.opengl.RenderVideoSink");
    }

    @Override // X.InterfaceC313450CAi
    public final int LJJIJIL(String str, String str2, String str3, boolean z) throws JSONException {
        Config.MixStreamType mixStreamType;
        Client client;
        Client client2;
        C641020OyP config;
        Client client3;
        Client client4;
        Client client5;
        C641020OyP config2;
        Client client6;
        C641020OyP config3;
        C0CKV c0ckv = C0CKV.LIZ;
        c0ckv.LJ(str, str2, str3);
        InteractLinkFullLinkMonitor.LJJJJLI(str, str2, str3);
        this.b = System.currentTimeMillis();
        if (str != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#PublicStreamMix# trySwitchMixType, now mixType is ");
            C0CBI c0cbiLIZ = LIZ();
            Config.MixStreamType mixStreamType2 = null;
            if (c0cbiLIZ != null && (client6 = c0cbiLIZ.getClient()) != null && (config3 = client6.getConfig()) != null) {
                mixStreamType = config3.LJJIJIIJI;
            } else {
                mixStreamType = null;
            }
            sb.append(mixStreamType);
            sb.append(", purposeMcuClientMix = ");
            sb.append(z);
            ALogger.w("link_room_fight", StringBuilderCache.release(sb));
            if (z) {
                C0CBI c0cbiLIZ2 = LIZ();
                if (c0cbiLIZ2 != null && (client5 = c0cbiLIZ2.getClient()) != null && (config2 = client5.getConfig()) != null) {
                    mixStreamType2 = config2.LJJIJIIJI;
                }
                this.d = mixStreamType2;
                ALogger.w("link_room_fight", "#PublicStreamMix# purpose to use mcu client mix, no need to switch to server mix.");
            } else if (((Boolean) C0Q6W.F1.getValue(null, C0Q6W.LIZ[367])).booleanValue()) {
                C0CBI c0cbiLIZ3 = LIZ();
                if (c0cbiLIZ3 != null && (client2 = c0cbiLIZ3.getClient()) != null && (config = client2.getConfig()) != null) {
                    mixStreamType2 = config.LJJIJIIJI;
                }
                this.d = mixStreamType2;
                Config.MixStreamType mixStreamType3 = Config.MixStreamType.SERVER_MIX;
                c0ckv.LJI(mixStreamType2, mixStreamType3);
                if (this.d != mixStreamType3) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("now is ");
                    sb2.append(this.d);
                    sb2.append(", try switch to server mix");
                    ALogger.d("link_room_fight", StringBuilderCache.release(sb2));
                    C0CBI c0cbiLIZ4 = LIZ();
                    if (c0cbiLIZ4 != null && (client = c0cbiLIZ4.getClient()) != null) {
                        client.LLLFZ(mixStreamType3);
                    }
                }
            }
            List<C641940Ozt> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new C641940Ozt(str, str3));
            C0CBI c0cbiLIZ5 = LIZ();
            if (c0cbiLIZ5 != null && (client4 = c0cbiLIZ5.getClient()) != null) {
                client4.LJIIIIZZ(str2);
            }
            C0CBI c0cbiLIZ6 = LIZ();
            if (c0cbiLIZ6 == null || (client3 = c0cbiLIZ6.getClient()) == null) {
                return -1;
            }
            return client3.LLJJJJ(listMutableListOf);
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("startForward error, roomId ");
        sb3.append(str);
        sb3.append(" localRtcInfo ");
        sb3.append(str2);
        sb3.append(" remoteRtcInfo ");
        sb3.append(str3);
        ALogger.e("link_room_fight", StringBuilderCache.release(sb3));
        return -1;
    }
}
