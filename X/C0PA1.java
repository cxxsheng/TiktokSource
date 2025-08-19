package X;

import com.bytedance.android.livelinksdk.Client;
import com.bytedance.android.livelinksdk.model.Config;
import com.bytedance.android.livesdk.revenue.service.livecore.IConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.bytertc.engine.RTCEngine;
import com.ss.bytertc.engine.data.RemoteStreamKey;
import com.ss.bytertc.engine.data.StreamIndex;
import com.ss.bytertc.engine.data.VideoSuperResolutionMode;
import com.ss.bytertc.engine.type.MessageConfig;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PA1, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PA1 implements InterfaceC20991516yU, InterfaceC645110PBy {
    public final Client a;

    @Override // X.InterfaceC20991516yU, X.InterfaceC406280Fpf
    public Client LIZIZ() {
        return this.a;
    }

    @Override // X.InterfaceC20991516yU
    public void LIZLLL() {
        LIZIZ().LIZLLL();
    }

    @Override // X.InterfaceC20991516yU
    public void LJFF() {
        LIZIZ().LJFF();
    }

    @Override // X.InterfaceC20991516yU
    public void LJJLIIIJILLIZJL() {
        LIZIZ().LJJLIIIJILLIZJL();
    }

    @Override // X.InterfaceC20991516yU
    public void LJJLIIIJJIZ() {
        LIZIZ().LJJLIIIJJIZ();
    }

    @Override // X.InterfaceC20991516yU
    public void LJJLIIIJLJLI() {
        LIZIZ().LJJLIIIJLJLI();
    }

    @Override // X.InterfaceC20991516yU
    public void LJJLIIIJLLLLLLLZ() {
        LIZIZ().LJJLIIIJLLLLLLLZ();
    }

    @Override // X.InterfaceC20991516yU
    public void LJJLIIJ() {
        LIZIZ().LJJLIIJ();
    }

    @Override // X.InterfaceC20991516yU
    public void LJLIIIL() {
        LIZIZ().LJLIIIL();
    }

    @Override // X.InterfaceC20991516yU
    public void LJLL() {
        LIZIZ().LJLL();
    }

    @Override // X.InterfaceC20991516yU
    public void LJLLILLLL() {
        LIZIZ().LJLLILLLL();
    }

    @Override // X.InterfaceC20991516yU
    public void LJLLJ() {
        LIZIZ().LJLLJ();
    }

    @Override // X.InterfaceC645110PBy
    public void disableRemoteOrientation() {
        LIZIZ().disableRemoteOrientation();
    }

    @Override // X.InterfaceC20991516yU
    public void dispose() {
        LIZIZ().dispose();
    }

    @Override // X.InterfaceC20991516yU
    public void start() {
        LIZIZ().start();
    }

    @Override // X.InterfaceC20991516yU
    public boolean LJJZZI() {
        return LIZIZ().LJJZZI();
    }

    @Override // X.InterfaceC20991516yU
    public boolean LJZI() {
        return LIZIZ().LJZI();
    }

    @Override // X.InterfaceC20991516yU
    public String getRtcRoomId() {
        return LIZIZ().getRtcRoomId();
    }

    @Override // X.InterfaceC20991516yU
    public C0P7W LLI() {
        C641990Ozy c641990OzyLLI = LIZIZ().LLI();
        if (c641990OzyLLI != null) {
            return new C0P6Q(c641990OzyLLI);
        }
        return null;
    }

    @Override // X.InterfaceC20991516yU
    public IConfig getConfig() {
        C641020OyP config = LIZIZ().getConfig();
        if (config != null) {
            return new C0P63(config);
        }
        return null;
    }

    @Override // X.InterfaceC20991516yU
    public InterfaceC20993416yn getRtcEngine() {
        final RTCEngine rtcEngine = LIZIZ().getRtcEngine();
        if (rtcEngine != null) {
            return new InterfaceC20993416yn(rtcEngine) { // from class: X.0PA3
                public final RTCEngine LIZ;

                @Override // X.InterfaceC20993416yn
                public final void logout() {
                    this.LIZ.logout();
                }

                {
                    Intrinsics.checkNotNullParameter(rtcEngine, "real");
                    this.LIZ = rtcEngine;
                }

                @Override // X.InterfaceC20993416yn
                public final long LIZIZ(String token, String userId) {
                    Intrinsics.checkNotNullParameter(token, "token");
                    Intrinsics.checkNotNullParameter(userId, "userId");
                    return this.LIZ.login(token, userId);
                }

                @Override // X.InterfaceC20993416yn
                public final void LIZJ(int i, String str, String uid) {
                    Intrinsics.checkNotNullParameter(uid, "uid");
                    this.LIZ.setRemoteAudioPlaybackVolume(new RemoteStreamKey(str, uid, StreamIndex.STREAM_INDEX_MAIN), i);
                }

                @Override // X.InterfaceC20993416yn
                public final long LIZ(String uid, String message, C0P7G messageConfig) {
                    MessageConfig messageConfig2;
                    Intrinsics.checkNotNullParameter(uid, "uid");
                    Intrinsics.checkNotNullParameter(message, "message");
                    Intrinsics.checkNotNullParameter(messageConfig, "messageConfig");
                    RTCEngine rTCEngine = this.LIZ;
                    Object objLIZIZ = messageConfig.LIZIZ();
                    if (objLIZIZ instanceof MessageConfig) {
                        messageConfig2 = (MessageConfig) objLIZIZ;
                    } else {
                        messageConfig2 = null;
                    }
                    return rTCEngine.sendUserMessageOutsideRoom(uid, message, messageConfig2);
                }
            };
        }
        return null;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MainClient{roomId=");
        sb.append(getRtcRoomId());
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC645110PBy
    public void LIZJ(boolean z) {
        LIZIZ().LIZJ(z);
    }

    @Override // X.InterfaceC20991516yU
    public void LJII(boolean z) {
        LIZIZ().LJII(z);
    }

    @Override // X.InterfaceC20991516yU
    public void LJLI(boolean z) {
        LIZIZ().LJLI(z);
    }

    @Override // X.InterfaceC20991516yU
    public void LJLZ(boolean z) {
        LIZIZ().LJLZ(z);
    }

    @Override // X.InterfaceC20991516yU
    public void LLII(boolean z) {
        LIZIZ().LLII(z);
    }

    @Override // X.InterfaceC20991516yU
    public void stop(boolean z) {
        LIZIZ().stop(z);
    }

    public C0PA1(Client real) {
        Intrinsics.checkNotNullParameter(real, "real");
        this.a = real;
    }

    @Override // X.InterfaceC20991516yU
    public void LJIIIIZZ(String rtcExtInfo) {
        Intrinsics.checkNotNullParameter(rtcExtInfo, "rtcExtInfo");
        LIZIZ().LJIIIIZZ(rtcExtInfo);
    }

    @Override // X.InterfaceC20991516yU
    public void LJIIJJI(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        LIZIZ().LJIIJJI(value);
    }

    @Override // X.InterfaceC20991516yU
    public void LJJI(boolean z) {
        LIZIZ().LLIIJI(z, "revenue switch audio");
    }

    @Override // X.InterfaceC20991516yU
    public void LJJLIIIJL(String waterMarkId) {
        Intrinsics.checkNotNullParameter(waterMarkId, "waterMarkId");
        LIZIZ().LJJLIIIJL(waterMarkId);
    }

    @Override // X.InterfaceC20991516yU
    public void LLJI(boolean z) {
        LIZIZ().LLILLJJLI(z, "revenue switch audio");
    }

    @Override // X.InterfaceC20991516yU
    public void sendSdkControlMsg(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        LIZIZ().sendSdkControlMsg(message);
    }

    @Override // X.InterfaceC20991516yU
    public void updateSdkParams(String liveCoreExtInfo) {
        Intrinsics.checkNotNullParameter(liveCoreExtInfo, "liveCoreExtInfo");
        LIZIZ().updateSdkParams(liveCoreExtInfo);
    }

    @Override // X.InterfaceC20991516yU
    public void LJJIJLIJ(C0P7C c0p7c) {
        Object objLIZIZ;
        Config.MixStreamType mixStreamType = null;
        if (c0p7c != null) {
            objLIZIZ = c0p7c.LIZIZ();
        } else {
            objLIZIZ = null;
        }
        if (objLIZIZ instanceof Config.MixStreamType) {
            mixStreamType = (Config.MixStreamType) objLIZIZ;
        }
        LIZIZ().LLLFZ(mixStreamType);
    }

    @Override // X.InterfaceC645110PBy
    public void LJJJJJ(C0P7N c0p7n) {
        Object objLIZIZ;
        C641840Ozj c641840Ozj = null;
        if (c0p7n != null) {
            objLIZIZ = c0p7n.LIZIZ();
        } else {
            objLIZIZ = null;
        }
        if (objLIZIZ instanceof C641840Ozj) {
            c641840Ozj = (C641840Ozj) objLIZIZ;
        }
        LIZIZ().LLJJIJIIJIL(c641840Ozj);
    }

    @Override // X.InterfaceC20991516yU
    public void LJJLIIIIJ(C0P70 c0p70) {
        Object objLIZIZ;
        Client clientLIZIZ = LIZIZ();
        InterfaceC316300CLh interfaceC316300CLh = null;
        if (c0p70 != null) {
            objLIZIZ = c0p70.LIZIZ();
        } else {
            objLIZIZ = null;
        }
        if (objLIZIZ instanceof InterfaceC316300CLh) {
            interfaceC316300CLh = (InterfaceC316300CLh) objLIZIZ;
        }
        clientLIZIZ.LLJZ(interfaceC316300CLh);
    }

    @Override // X.InterfaceC20991516yU
    public void LJLJJI(C0P7B interactMode) {
        Config.InteractMode interactMode2;
        Intrinsics.checkNotNullParameter(interactMode, "interactMode");
        Object objLIZIZ = interactMode.LIZIZ();
        if ((objLIZIZ instanceof Config.InteractMode) && (interactMode2 = (Config.InteractMode) objLIZIZ) != null) {
            LIZIZ().LJIIJ(interactMode2);
        }
    }

    @Override // X.InterfaceC20991516yU
    public int LJJJJL(ArrayList<C0PA4> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        Client clientLIZIZ = LIZIZ();
        ArrayList arrayList = new ArrayList();
        Iterator<C0PA4> it = list.iterator();
        while (it.hasNext()) {
            Object objLIZIZ = it.next().LIZIZ();
            if ((objLIZIZ instanceof C641940Ozt) && objLIZIZ != null) {
                arrayList.add(objLIZIZ);
            }
        }
        return clientLIZIZ.LLLIIII(arrayList);
    }

    @Override // X.InterfaceC20991516yU
    public int LLJIJIL(ArrayList<C0PA4> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        Client clientLIZIZ = LIZIZ();
        ArrayList arrayList = new ArrayList();
        Iterator<C0PA4> it = list.iterator();
        while (it.hasNext()) {
            Object objLIZIZ = it.next().LIZIZ();
            if ((objLIZIZ instanceof C641940Ozt) && objLIZIZ != null) {
                arrayList.add(objLIZIZ);
            }
        }
        return clientLIZIZ.LLJJJJ(arrayList);
    }

    @Override // X.InterfaceC20991516yU
    public void LLIL(boolean z, boolean z2) {
        LIZIZ().LLIL(z, z2);
    }

    @Override // X.InterfaceC20991516yU
    public void LJJLIIIJJI(String interactId, boolean z) {
        Intrinsics.checkNotNullParameter(interactId, "interactId");
        LIZIZ().LJJLIIIJJI(interactId, z);
    }

    @Override // X.InterfaceC20991516yU
    public void LJLJLJ(boolean z, String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        LIZIZ().LJLJLJ(z, reason);
    }

    @Override // X.InterfaceC20991516yU
    public void LL(String interactId, boolean z) {
        Intrinsics.checkNotNullParameter(interactId, "interactId");
        LIZIZ().LL(interactId, z);
    }

    @Override // X.InterfaceC645110PBy
    public void LJJLJ(C0P7H streamIndexMain, boolean z) {
        Intrinsics.checkNotNullParameter(streamIndexMain, "streamIndexMain");
        boolean z2 = streamIndexMain.LIZIZ() instanceof Client.RTCStreamIndex;
        LIZIZ().LLLII(z);
    }

    @Override // X.InterfaceC645110PBy
    public void LJLIL(String uid, C0P7N posInfo) {
        C641840Ozj c641840Ozj;
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(posInfo, "posInfo");
        Object objLIZIZ = posInfo.LIZIZ();
        if (objLIZIZ instanceof C641840Ozj) {
            c641840Ozj = (C641840Ozj) objLIZIZ;
        } else {
            c641840Ozj = null;
        }
        LIZIZ().LLJLLIL(uid, c641840Ozj);
    }

    @Override // X.InterfaceC20991516yU
    public void LLFFF(String roomId, String token) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(token, "token");
        LIZIZ().LLFFF(roomId, token);
    }

    @Override // X.InterfaceC20991516yU
    public void LLIIIL(String interactId, C0P76 c0p76) {
        Object objLIZIZ;
        Intrinsics.checkNotNullParameter(interactId, "interactId");
        Client clientLIZIZ = LIZIZ();
        InterfaceC640360OxL interfaceC640360OxL = null;
        if (c0p76 != null) {
            objLIZIZ = c0p76.LIZIZ();
        } else {
            objLIZIZ = null;
        }
        if (objLIZIZ instanceof InterfaceC640360OxL) {
            interfaceC640360OxL = (InterfaceC640360OxL) objLIZIZ;
        }
        clientLIZIZ.LLJ(interactId, interfaceC640360OxL);
    }

    @Override // X.InterfaceC645110PBy
    public void LLIIJLIL(C0P7U rtcRemoteStreamInfo, boolean z) {
        C641890Ozo c641890Ozo;
        VideoSuperResolutionMode videoSuperResolutionMode;
        Intrinsics.checkNotNullParameter(rtcRemoteStreamInfo, "rtcRemoteStreamInfo");
        Object objLIZIZ = rtcRemoteStreamInfo.LIZIZ();
        if (objLIZIZ instanceof C641890Ozo) {
            c641890Ozo = (C641890Ozo) objLIZIZ;
        } else {
            c641890Ozo = null;
        }
        Client clientLIZIZ = LIZIZ();
        if (z) {
            videoSuperResolutionMode = VideoSuperResolutionMode.SCALE_AUTO;
        } else {
            videoSuperResolutionMode = VideoSuperResolutionMode.OFF;
        }
        clientLIZIZ.LLLIIL(c641890Ozo, videoSuperResolutionMode);
    }

    @Override // X.InterfaceC20991516yU
    public int LLD(ArrayList<C0PA4> list, String roomGroupId) {
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(roomGroupId, "roomGroupId");
        Client clientLIZIZ = LIZIZ();
        ArrayList arrayList = new ArrayList();
        Iterator<C0PA4> it = list.iterator();
        while (it.hasNext()) {
            Object objLIZIZ = it.next().LIZIZ();
            if ((objLIZIZ instanceof C641940Ozt) && objLIZIZ != null) {
                arrayList.add(objLIZIZ);
            }
        }
        return clientLIZIZ.LJLLL(arrayList, roomGroupId);
    }

    @Override // X.InterfaceC20991516yU
    public int LLJLIL(ArrayList<C0PA4> list, String roomGroupId) {
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(roomGroupId, "roomGroupId");
        Client clientLIZIZ = LIZIZ();
        ArrayList arrayList = new ArrayList();
        Iterator<C0PA4> it = list.iterator();
        while (it.hasNext()) {
            Object objLIZIZ = it.next().LIZIZ();
            if ((objLIZIZ instanceof C641940Ozt) && objLIZIZ != null) {
                arrayList.add(objLIZIZ);
            }
        }
        return clientLIZIZ.LLIIIJ(arrayList, roomGroupId);
    }

    @Override // X.InterfaceC20991516yU
    public void LJIIIZ(String interactId, boolean z, String reason) {
        Intrinsics.checkNotNullParameter(interactId, "interactId");
        Intrinsics.checkNotNullParameter(reason, "reason");
        LIZIZ().LJIIIZ(interactId, z, reason);
    }

    @Override // X.InterfaceC20991516yU
    public void LJLJI(String interactId, int i, String reason) {
        Intrinsics.checkNotNullParameter(interactId, "interactId");
        Intrinsics.checkNotNullParameter(reason, "reason");
        LIZIZ().LJLJI(interactId, i, reason);
    }

    @Override // X.InterfaceC20991516yU
    public void LLJILJIL(String waterMarkId, C170S region, long j) {
        Client.RTCWaterMarkRegion rTCWaterMarkRegion;
        Intrinsics.checkNotNullParameter(waterMarkId, "waterMarkId");
        Intrinsics.checkNotNullParameter(region, "region");
        Object objLIZIZ = region.LIZIZ();
        if (objLIZIZ instanceof Client.RTCWaterMarkRegion) {
            rTCWaterMarkRegion = (Client.RTCWaterMarkRegion) objLIZIZ;
        } else {
            rTCWaterMarkRegion = null;
        }
        LIZIZ().LLJJLIIIJLLLLLLLZ(waterMarkId, rTCWaterMarkRegion, j);
    }
}
