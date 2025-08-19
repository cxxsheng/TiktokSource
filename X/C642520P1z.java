package X;

import com.bytedance.android.livelinksdk.Client;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.avframework.utils.MiscUtils;
import com.ss.bytertc.engine.data.AudioRoute;
import com.ss.bytertc.engine.data.LocalAudioPropertiesInfo;
import com.ss.bytertc.engine.data.RemoteAudioPropertiesInfo;
import com.ss.bytertc.engine.data.RemoteStreamKey;
import com.ss.bytertc.engine.data.StreamIndex;
import com.ss.bytertc.engine.data.StreamKey;
import com.ss.bytertc.engine.data.StreamSycnInfoConfig;
import com.ss.bytertc.engine.data.VideoFrameInfo;
import com.ss.bytertc.engine.handler.IRTCEngineEventHandler;
import com.ss.bytertc.engine.type.AudioDeviceType;
import com.ss.bytertc.engine.type.LocalAudioStats;
import com.ss.bytertc.engine.type.LocalStreamStats;
import com.ss.bytertc.engine.type.PublicStreamErrorCode;
import com.ss.bytertc.engine.type.RemoteStreamStats;
import com.ss.bytertc.engine.type.SourceWantedData;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0P1z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C642520P1z {
    public final InterfaceC642470P1u LIZ;
    public Client LIZIZ;
    public InterfaceC316300CLh LIZJ;
    public AbstractC641380Oyz LIZLLL;
    public IRTCEngineEventHandler LJ;

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void LIZ(C0P2L event) {
        InterfaceC316300CLh interfaceC316300CLh;
        InterfaceC316300CLh interfaceC316300CLh2;
        InterfaceC316300CLh interfaceC316300CLh3;
        C0P1O c0p1oLJFF;
        ConcurrentHashMap<String, C642180P0r> concurrentHashMap;
        Integer num;
        Integer num2;
        InterfaceC316300CLh interfaceC316300CLh4;
        InterfaceC316300CLh interfaceC316300CLh5;
        Integer num3;
        PublicStreamErrorCode publicStreamErrorCode;
        Integer num4;
        Integer num5;
        Intrinsics.checkNotNullParameter(event, "event");
        String str = event.LIZIZ.LIZ;
        numValueOf = null;
        Integer numValueOf = null;
        switch (str.hashCode()) {
            case -1980217886:
                if (str.equals("onUserMessageReceivedOutsideRoom")) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("ON_USER_MESSAGE_RECEIVED_OUTSIDE_ROOM ");
                    sb.append(event.LIZJ);
                    C0P9S.LIZ("RTCEngineEventHandler", StringBuilderCache.release(sb));
                    InterfaceC316300CLh interfaceC316300CLh6 = this.LIZJ;
                    if (interfaceC316300CLh6 != null) {
                        Client client = this.LIZIZ;
                        Object[] objArr = new Object[2];
                        HashMap<String, Object> map = event.LIZJ;
                        objArr[0] = map != null ? map.get("uid") : null;
                        HashMap<String, Object> map2 = event.LIZJ;
                        objArr[1] = map2 != null ? map2.get("message") : null;
                        interfaceC316300CLh6.LJJLJLI(client, 507, 0L, objArr);
                        break;
                    }
                }
                break;
            case -1834241859:
                if (str.equals("onWarning")) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("ON_WARNING ");
                    sb2.append(event.LIZJ);
                    C0P9S.LIZ("RTCEngineEventHandler", StringBuilderCache.release(sb2));
                    HashMap<String, Object> map3 = event.LIZJ;
                    Object obj = map3 != null ? map3.get("warn") : null;
                    if ((obj instanceof Integer) && (num5 = (Integer) obj) != null) {
                        int iIntValue = num5.intValue();
                        AbstractC641380Oyz abstractC641380Oyz = this.LIZLLL;
                        if (abstractC641380Oyz != null) {
                            abstractC641380Oyz.LJIIIZ(iIntValue);
                        }
                        IRTCEngineEventHandler iRTCEngineEventHandler = this.LJ;
                        if (iRTCEngineEventHandler != null) {
                            iRTCEngineEventHandler.onWarning(iIntValue);
                        }
                        InterfaceC316300CLh interfaceC316300CLh7 = this.LIZJ;
                        if (interfaceC316300CLh7 != null) {
                            Client client2 = this.LIZIZ;
                            long jIntValue = num5.intValue();
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("onWarning, code: ");
                            sb3.append(num5);
                            interfaceC316300CLh7.LJJLJLI(client2, 6, jIntValue, StringBuilderCache.release(sb3));
                            break;
                        }
                    }
                }
                break;
            case -1736430773:
                if (str.equals("onNetworkTypeChanged")) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("ON_NETWORK_TYPE_CHANGED ");
                    sb4.append(event.LIZJ);
                    C0P9S.LIZ("RTCEngineEventHandler", StringBuilderCache.release(sb4));
                    HashMap<String, Object> map4 = event.LIZJ;
                    Object obj2 = map4 != null ? map4.get("type") : null;
                    if ((obj2 instanceof Integer) && (num4 = (Integer) obj2) != null) {
                        int iIntValue2 = num4.intValue();
                        AbstractC641380Oyz abstractC641380Oyz2 = this.LIZLLL;
                        if (abstractC641380Oyz2 != null) {
                            abstractC641380Oyz2.LIZJ(iIntValue2);
                            break;
                        }
                    }
                }
                break;
            case -1648018509:
                if (str.equals("onNetworkDetectionResult")) {
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("ON_NETWORK_DETECTION_RESULT ");
                    sb5.append(event.LIZJ);
                    C0P9S.LIZ("RTCEngineEventHandler", StringBuilderCache.release(sb5));
                    InterfaceC316300CLh interfaceC316300CLh8 = this.LIZJ;
                    if (interfaceC316300CLh8 != null) {
                        Client client3 = this.LIZIZ;
                        Object[] objArr2 = new Object[6];
                        HashMap<String, Object> map5 = event.LIZJ;
                        objArr2[0] = map5 != null ? map5.get("type") : null;
                        HashMap<String, Object> map6 = event.LIZJ;
                        objArr2[1] = map6 != null ? map6.get("quality") : null;
                        HashMap<String, Object> map7 = event.LIZJ;
                        objArr2[2] = map7 != null ? map7.get("rtt") : null;
                        HashMap<String, Object> map8 = event.LIZJ;
                        objArr2[3] = map8 != null ? map8.get("lostRate") : null;
                        HashMap<String, Object> map9 = event.LIZJ;
                        objArr2[4] = map9 != null ? map9.get("bitrate") : null;
                        HashMap<String, Object> map10 = event.LIZJ;
                        objArr2[5] = map10 != null ? map10.get("jitter") : null;
                        interfaceC316300CLh8.LJJLJLI(client3, 30, 0L, objArr2);
                        break;
                    }
                }
                break;
            case -1417685448:
                if (str.equals("onRemoteAudioPropertiesReport")) {
                    HashMap<String, Object> map11 = event.LIZJ;
                    Object obj3 = map11 != null ? map11.get("audioPropertiesInfos") : null;
                    Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.Array<com.ss.bytertc.engine.data.RemoteAudioPropertiesInfo>");
                    RemoteAudioPropertiesInfo[] remoteAudioPropertiesInfoArr = (RemoteAudioPropertiesInfo[]) obj3;
                    HashMap<String, Object> map12 = event.LIZJ;
                    Object obj4 = map12 != null ? map12.get("totalRemoteVolume") : null;
                    Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type kotlin.Int");
                    int iIntValue3 = ((Integer) obj4).intValue();
                    IRTCEngineEventHandler iRTCEngineEventHandler2 = this.LJ;
                    if (iRTCEngineEventHandler2 != null) {
                        iRTCEngineEventHandler2.onRemoteAudioPropertiesReport(remoteAudioPropertiesInfoArr, iIntValue3);
                        break;
                    }
                }
                break;
            case -1406391185:
                if (str.equals("onAudioDeviceWarning")) {
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("ON_AUDIO_DEVICE_WARNING ");
                    sb6.append(event.LIZJ);
                    C0P9S.LIZ("RTCEngineEventHandler", StringBuilderCache.release(sb6));
                    HashMap<String, Object> map13 = event.LIZJ;
                    Object obj5 = map13 != null ? map13.get("deviceID") : null;
                    Intrinsics.checkNotNull(obj5, "null cannot be cast to non-null type kotlin.String");
                    HashMap<String, Object> map14 = event.LIZJ;
                    Object obj6 = map14 != null ? map14.get("deviceType") : null;
                    Intrinsics.checkNotNull(obj6, "null cannot be cast to non-null type com.ss.bytertc.engine.type.AudioDeviceType");
                    AudioDeviceType audioDeviceType = (AudioDeviceType) obj6;
                    HashMap<String, Object> map15 = event.LIZJ;
                    Object obj7 = map15 != null ? map15.get("deviceWarning") : null;
                    Intrinsics.checkNotNull(obj7, "null cannot be cast to non-null type kotlin.Int");
                    int iIntValue4 = ((Integer) obj7).intValue();
                    InterfaceC316300CLh interfaceC316300CLh9 = this.LIZJ;
                    if (interfaceC316300CLh9 != null) {
                        interfaceC316300CLh9.LJJLJLI(this.LIZIZ, 32, 0L, Integer.valueOf(audioDeviceType.value()), obj5, Integer.valueOf(iIntValue4));
                        break;
                    }
                }
                break;
            case -1395120577:
                if (str.equals("onPushPublicStreamResult")) {
                    StringBuilder sb7 = StringBuilderCache.get();
                    sb7.append("ON_PUSH_PUBLIC_STREAM_RESULT ");
                    sb7.append(event.LIZJ);
                    C0P9S.LIZ("RTCEngineEventHandler", StringBuilderCache.release(sb7));
                    InterfaceC316300CLh interfaceC316300CLh10 = this.LIZJ;
                    if (interfaceC316300CLh10 != null) {
                        Client client4 = this.LIZIZ;
                        Object[] objArr3 = new Object[2];
                        HashMap<String, Object> map16 = event.LIZJ;
                        objArr3[0] = map16 != null ? map16.get("publicStreamId") : null;
                        HashMap<String, Object> map17 = event.LIZJ;
                        Object obj8 = map17 != null ? map17.get("errorCode") : null;
                        if ((obj8 instanceof PublicStreamErrorCode) && (publicStreamErrorCode = (PublicStreamErrorCode) obj8) != null) {
                            numValueOf = Integer.valueOf(publicStreamErrorCode.value());
                        }
                        objArr3[1] = numValueOf;
                        interfaceC316300CLh10.LJJLJLI(client4, 501, 0L, objArr3);
                        break;
                    }
                }
                break;
            case -1349867671:
                if (str.equals("onError")) {
                    StringBuilder sb8 = StringBuilderCache.get();
                    sb8.append("ON_ERROR ");
                    sb8.append(event.LIZJ);
                    C0P9S.LIZ("RTCEngineEventHandler", StringBuilderCache.release(sb8));
                    HashMap<String, Object> map18 = event.LIZJ;
                    Object obj9 = map18 != null ? map18.get("err") : null;
                    if ((obj9 instanceof Integer) && (num3 = (Integer) obj9) != null) {
                        int iIntValue5 = num3.intValue();
                        AbstractC641380Oyz abstractC641380Oyz3 = this.LIZLLL;
                        if (abstractC641380Oyz3 != null) {
                            abstractC641380Oyz3.LIZIZ(iIntValue5);
                        }
                        IRTCEngineEventHandler iRTCEngineEventHandler3 = this.LJ;
                        if (iRTCEngineEventHandler3 != null) {
                            iRTCEngineEventHandler3.onError(iIntValue5);
                        }
                        InterfaceC316300CLh interfaceC316300CLh11 = this.LIZJ;
                        if (interfaceC316300CLh11 != null) {
                            Client client5 = this.LIZIZ;
                            long jIntValue2 = num3.intValue();
                            StringBuilder sb9 = StringBuilderCache.get();
                            sb9.append("onError, code: ");
                            sb9.append(num3);
                            interfaceC316300CLh11.LJJZ(client5, -3, jIntValue2, new Exception(StringBuilderCache.release(sb9)));
                            break;
                        }
                    }
                }
                break;
            case -1069387032:
                if (str.equals("onUserStartAudioCapture")) {
                    StringBuilder sb10 = StringBuilderCache.get();
                    sb10.append("ON_USER_START_AUDIO_CAPTURE ");
                    sb10.append(event.LIZJ);
                    C0P9S.LIZ("RTCEngineEventHandler", StringBuilderCache.release(sb10));
                    HashMap<String, Object> map19 = event.LIZJ;
                    Object obj10 = map19 != null ? map19.get("roomId") : null;
                    Intrinsics.checkNotNull(obj10, "null cannot be cast to non-null type kotlin.String");
                    String str2 = (String) obj10;
                    HashMap<String, Object> map20 = event.LIZJ;
                    Object obj11 = map20 != null ? map20.get("uid") : null;
                    Intrinsics.checkNotNull(obj11, "null cannot be cast to non-null type kotlin.String");
                    String str3 = (String) obj11;
                    IRTCEngineEventHandler iRTCEngineEventHandler4 = this.LJ;
                    if (iRTCEngineEventHandler4 != null) {
                        iRTCEngineEventHandler4.onUserStartAudioCapture(str2, str3);
                        break;
                    }
                }
                break;
            case -996770046:
                if (str.equals("onAudioRouteChanged")) {
                    StringBuilder sb11 = StringBuilderCache.get();
                    sb11.append("ON_AUDIO_ROUTE_CHANGED ");
                    sb11.append(event.LIZJ);
                    C0P9S.LIZ("RTCEngineEventHandler", StringBuilderCache.release(sb11));
                    HashMap<String, Object> map21 = event.LIZJ;
                    Object obj12 = map21 != null ? map21.get("route") : null;
                    Intrinsics.checkNotNull(obj12, "null cannot be cast to non-null type com.ss.bytertc.engine.data.AudioRoute");
                    AudioRoute audioRoute = (AudioRoute) obj12;
                    IRTCEngineEventHandler iRTCEngineEventHandler5 = this.LJ;
                    if (iRTCEngineEventHandler5 != null) {
                        iRTCEngineEventHandler5.onAudioRouteChanged(audioRoute);
                    }
                    if (this.LIZLLL != null) {
                    }
                }
                break;
            case -950494761:
                if (str.equals("onUserStopVideoCapture")) {
                    StringBuilder sb12 = StringBuilderCache.get();
                    sb12.append("ON_USER_STOP_VIDEO_CAPTURE ");
                    sb12.append(event.LIZJ);
                    C0P9S.LIZ("RTCEngineEventHandler", StringBuilderCache.release(sb12));
                    HashMap<String, Object> map22 = event.LIZJ;
                    Object obj13 = map22 != null ? map22.get("roomId") : null;
                    Intrinsics.checkNotNull(obj13, "null cannot be cast to non-null type kotlin.String");
                    String str4 = (String) obj13;
                    HashMap<String, Object> map23 = event.LIZJ;
                    Object obj14 = map23 != null ? map23.get("uid") : null;
                    Intrinsics.checkNotNull(obj14, "null cannot be cast to non-null type kotlin.String");
                    String str5 = (String) obj14;
                    IRTCEngineEventHandler iRTCEngineEventHandler6 = this.LJ;
                    if (iRTCEngineEventHandler6 != null) {
                        iRTCEngineEventHandler6.onUserStopVideoCapture(str4, str5);
                        break;
                    }
                }
                break;
            case -891080437:
                if (str.equals("onRemoteAudioPropertiesReportEx")) {
                    HashMap<String, Object> map24 = event.LIZJ;
                    Object obj15 = map24 != null ? map24.get("audioPropertiesInfos") : null;
                    Intrinsics.checkNotNull(obj15, "null cannot be cast to non-null type kotlin.Array<com.ss.bytertc.engine.data.RemoteAudioPropertiesInfo>");
                    RemoteAudioPropertiesInfo[] remoteAudioPropertiesInfoArr2 = (RemoteAudioPropertiesInfo[]) obj15;
                    IRTCEngineEventHandler iRTCEngineEventHandler7 = this.LJ;
                    if (iRTCEngineEventHandler7 != null) {
                        iRTCEngineEventHandler7.onRemoteAudioPropertiesReportEx(remoteAudioPropertiesInfoArr2);
                        break;
                    }
                }
                break;
            case -809201487:
                if (str.equals("onFirstLocalAudioFrame")) {
                    StringBuilder sb13 = StringBuilderCache.get();
                    sb13.append("ON_FIRST_LOCAL_AUDIO_FRAME ");
                    sb13.append(event.LIZJ);
                    C0P9S.LIZ("RTCEngineEventHandler", StringBuilderCache.release(sb13));
                    HashMap<String, Object> map25 = event.LIZJ;
                    Object obj16 = map25 != null ? map25.get("streamIndex") : null;
                    Intrinsics.checkNotNull(obj16, "null cannot be cast to non-null type com.ss.bytertc.engine.data.StreamIndex");
                    StreamIndex streamIndex = (StreamIndex) obj16;
                    IRTCEngineEventHandler iRTCEngineEventHandler8 = this.LJ;
                    if (iRTCEngineEventHandler8 != null) {
                        iRTCEngineEventHandler8.onFirstLocalAudioFrame(streamIndex);
                        break;
                    }
                }
                break;
            case -546686691:
                if (str.equals("onRemoteVideoSizeChanged")) {
                    StringBuilder sb14 = StringBuilderCache.get();
                    sb14.append("ON_REMOTE_VIDEO_SIZE_CHANGED ");
                    sb14.append(event.LIZJ);
                    C0P9S.LIZ("RTCEngineEventHandler", StringBuilderCache.release(sb14));
                    HashMap<String, Object> map26 = event.LIZJ;
                    Object obj17 = map26 != null ? map26.get("remoteStreamKey") : null;
                    RemoteStreamKey remoteStreamKey = obj17 instanceof RemoteStreamKey ? (RemoteStreamKey) obj17 : null;
                    HashMap<String, Object> map27 = event.LIZJ;
                    Object obj18 = map27 != null ? map27.get("frameInfo") : null;
                    VideoFrameInfo videoFrameInfo = obj18 instanceof VideoFrameInfo ? (VideoFrameInfo) obj18 : null;
                    InterfaceC316300CLh interfaceC316300CLh12 = this.LIZJ;
                    if (interfaceC316300CLh12 != null) {
                        Client client6 = this.LIZIZ;
                        Object[] objArr4 = new Object[3];
                        objArr4[0] = remoteStreamKey != null ? remoteStreamKey.getUserId() : null;
                        objArr4[1] = videoFrameInfo != null ? Integer.valueOf(videoFrameInfo.getWidth()) : null;
                        objArr4[2] = videoFrameInfo != null ? Integer.valueOf(videoFrameInfo.getHeight()) : null;
                        interfaceC316300CLh12.LJJLJLI(client6, 19, 0L, objArr4);
                        break;
                    }
                }
                break;
            case -331775504:
                if (str.equals("onNetworkTimeSynchronized")) {
                    StringBuilder sb15 = StringBuilderCache.get();
                    sb15.append("ON_NETWORK_TIME_SYNCHRONIZED ");
                    sb15.append(event.LIZJ);
                    C0P9S.LIZ("RTCEngineEventHandler", StringBuilderCache.release(sb15));
                    InterfaceC316300CLh interfaceC316300CLh13 = this.LIZJ;
                    if (interfaceC316300CLh13 != null) {
                        interfaceC316300CLh13.LJJLJLI(this.LIZIZ, 37, 0L, new Object[0]);
                        break;
                    }
                }
                break;
            case 369813155:
                if (str.equals("onUserStartVideoCapture")) {
                    StringBuilder sb16 = StringBuilderCache.get();
                    sb16.append("ON_USER_START_VIDEO_CAPTURE ");
                    sb16.append(event.LIZJ);
                    C0P9S.LIZ("RTCEngineEventHandler", StringBuilderCache.release(sb16));
                    HashMap<String, Object> map28 = event.LIZJ;
                    Object obj19 = map28 != null ? map28.get("roomId") : null;
                    Intrinsics.checkNotNull(obj19, "null cannot be cast to non-null type kotlin.String");
                    String str6 = (String) obj19;
                    HashMap<String, Object> map29 = event.LIZJ;
                    Object obj20 = map29 != null ? map29.get("uid") : null;
                    Intrinsics.checkNotNull(obj20, "null cannot be cast to non-null type kotlin.String");
                    String str7 = (String) obj20;
                    IRTCEngineEventHandler iRTCEngineEventHandler9 = this.LJ;
                    if (iRTCEngineEventHandler9 != null) {
                        iRTCEngineEventHandler9.onUserStartVideoCapture(str6, str7);
                        break;
                    }
                }
                break;
            case 436637513:
                if (str.equals("onStreamSyncInfoReceived")) {
                    StringBuilder sb17 = StringBuilderCache.get();
                    sb17.append("ON_STREAM_SYNC_INFO_RECEIVED ");
                    sb17.append(event.LIZJ);
                    C0P9S.LIZ("RTCEngineEventHandler", StringBuilderCache.release(sb17));
                    HashMap<String, Object> map30 = event.LIZJ;
                    Object obj21 = map30 != null ? map30.get("streamKey") : null;
                    if (!(obj21 instanceof RemoteStreamKey)) {
                        obj21 = null;
                    }
                    HashMap<String, Object> map31 = event.LIZJ;
                    Object obj22 = map31 != null ? map31.get("streamType") : null;
                    if (!(obj22 instanceof StreamSycnInfoConfig.SyncInfoStreamType)) {
                        obj22 = null;
                    }
                    HashMap<String, Object> map32 = event.LIZJ;
                    Object obj23 = map32 != null ? map32.get("data") : null;
                    Object obj24 = obj23 instanceof ByteBuffer ? obj23 : null;
                    InterfaceC316300CLh interfaceC316300CLh14 = this.LIZJ;
                    if (interfaceC316300CLh14 != null) {
                        interfaceC316300CLh14.LJJLJLI(this.LIZIZ, 17, 0L, obj21, obj22, obj24);
                        break;
                    }
                }
                break;
            case 765010641:
                if (str.equals("onLocalAudioPropertiesReport")) {
                    HashMap<String, Object> map33 = event.LIZJ;
                    Object obj25 = map33 != null ? map33.get("audioPropertiesInfos") : null;
                    Intrinsics.checkNotNull(obj25, "null cannot be cast to non-null type kotlin.Array<com.ss.bytertc.engine.data.LocalAudioPropertiesInfo>");
                    LocalAudioPropertiesInfo[] localAudioPropertiesInfoArr = (LocalAudioPropertiesInfo[]) obj25;
                    IRTCEngineEventHandler iRTCEngineEventHandler10 = this.LJ;
                    if (iRTCEngineEventHandler10 != null) {
                        iRTCEngineEventHandler10.onLocalAudioPropertiesReport(localAudioPropertiesInfoArr);
                        break;
                    }
                }
                break;
            case 850523384:
                if (str.equals("onAudioVADStateUpdate") && (interfaceC316300CLh5 = this.LIZJ) != null) {
                    Client client7 = this.LIZIZ;
                    Object[] objArr5 = new Object[1];
                    HashMap<String, Object> map34 = event.LIZJ;
                    objArr5[0] = map34 != null ? map34.get("state") : null;
                    interfaceC316300CLh5.LJJLJLI(client7, 28, 0L, objArr5);
                    break;
                }
                break;
            case 865628750:
                if (str.equals("onFirstRemoteAudioFrame")) {
                    StringBuilder sb18 = StringBuilderCache.get();
                    sb18.append("ON_FIRST_REMOTE_AUDIO_FRAME ");
                    sb18.append(event.LIZJ);
                    C0P9S.LIZ("RTCEngineEventHandler", StringBuilderCache.release(sb18));
                    HashMap<String, Object> map35 = event.LIZJ;
                    Object obj26 = map35 != null ? map35.get("remoteStreamKey") : null;
                    RemoteStreamKey remoteStreamKey2 = obj26 instanceof RemoteStreamKey ? (RemoteStreamKey) obj26 : null;
                    IRTCEngineEventHandler iRTCEngineEventHandler11 = this.LJ;
                    if (iRTCEngineEventHandler11 != null) {
                        iRTCEngineEventHandler11.onFirstRemoteAudioFrame(remoteStreamKey2);
                    }
                    if (remoteStreamKey2 != null && (interfaceC316300CLh4 = this.LIZJ) != null) {
                        interfaceC316300CLh4.LJJLJLI(this.LIZIZ, 10, 0L, remoteStreamKey2.getUserId(), MiscUtils.getUUID("interact-audio"));
                        break;
                    }
                }
                break;
            case 872877984:
                if (str.equals("onConnectionStateChanged")) {
                    StringBuilder sb19 = StringBuilderCache.get();
                    sb19.append("ON_CONNECTION_STATE_CHANGED ");
                    sb19.append(event.LIZJ);
                    C0P9S.LIZ("RTCEngineEventHandler", StringBuilderCache.release(sb19));
                    HashMap<String, Object> map36 = event.LIZJ;
                    Object obj27 = map36 != null ? map36.get("state") : null;
                    int iIntValue6 = (!(obj27 instanceof Integer) || (num2 = (Integer) obj27) == null) ? 0 : num2.intValue();
                    HashMap<String, Object> map37 = event.LIZJ;
                    Object obj28 = map37 != null ? map37.get(MiPushCommandMessage.KEY_REASON) : null;
                    int iIntValue7 = (!(obj28 instanceof Integer) || (num = (Integer) obj28) == null) ? 0 : num.intValue();
                    AbstractC641380Oyz abstractC641380Oyz4 = this.LIZLLL;
                    if (abstractC641380Oyz4 != null) {
                        abstractC641380Oyz4.LIZ(iIntValue6, iIntValue7);
                    }
                    InterfaceC316300CLh interfaceC316300CLh15 = this.LIZJ;
                    if (interfaceC316300CLh15 != null) {
                        StringBuilder sb20 = StringBuilderCache.get();
                        sb20.append("onConnectionStateChanged: state ");
                        sb20.append(iIntValue6);
                        sb20.append(", reason ");
                        sb20.append(iIntValue7);
                        interfaceC316300CLh15.LJJLJLI(this.LIZIZ, 6, iIntValue6, StringBuilderCache.release(sb20));
                        break;
                    }
                }
                break;
            case 1086908205:
                if (str.equals("onFirstRemoteVideoFrameDecoded")) {
                    StringBuilder sb21 = StringBuilderCache.get();
                    sb21.append("ON_FIRST_REMOTE_VIDEO_FRAME_DECODED ");
                    sb21.append(event.LIZJ);
                    C0P9S.LIZ("RTCEngineEventHandler", StringBuilderCache.release(sb21));
                    HashMap<String, Object> map38 = event.LIZJ;
                    Object obj29 = map38 != null ? map38.get("remoteStreamKey") : null;
                    Intrinsics.checkNotNull(obj29, "null cannot be cast to non-null type com.ss.bytertc.engine.data.RemoteStreamKey");
                    RemoteStreamKey remoteStreamKey3 = (RemoteStreamKey) obj29;
                    HashMap<String, Object> map39 = event.LIZJ;
                    Object obj30 = map39 != null ? map39.get("frameInfo") : null;
                    Intrinsics.checkNotNull(obj30, "null cannot be cast to non-null type com.ss.bytertc.engine.data.VideoFrameInfo");
                    VideoFrameInfo videoFrameInfo2 = (VideoFrameInfo) obj30;
                    String interactId = remoteStreamKey3.getUserId();
                    C0P1Y c0p1yLJIJJ = this.LIZ.LJIJJ();
                    C642180P0r c642180P0r = (c0p1yLJIJJ == null || (c0p1oLJFF = c0p1yLJIJJ.LJFF()) == null || (concurrentHashMap = c0p1oLJFF.LJI) == null) ? null : concurrentHashMap.get(interactId);
                    C642180P0r c642180P0r2 = c642180P0r instanceof C642180P0r ? c642180P0r : null;
                    C0P1M c0p1mLIZ = this.LIZ.LIZ();
                    int iLIZ = -1;
                    if (!((c0p1mLIZ == null || c0p1mLIZ.LJIIJJI()) ? false : true)) {
                        if (c642180P0r2 != null && (interfaceC316300CLh2 = this.LIZJ) != null) {
                            Client client8 = this.LIZIZ;
                            Object[] objArr6 = new Object[5];
                            objArr6[0] = interactId;
                            InterfaceC642720P2t interfaceC642720P2t = c642180P0r2.h;
                            objArr6[1] = interfaceC642720P2t != null ? interfaceC642720P2t.LIZJ() : null;
                            C0P2V c0p2vLJI = this.LIZ.LJI();
                            if (c0p2vLJI != null) {
                                Intrinsics.checkNotNullExpressionValue(interactId, "interactId");
                                iLIZ = (int) c0p2vLJI.LIZ(interactId);
                            }
                            objArr6[2] = Integer.valueOf(iLIZ);
                            objArr6[3] = Integer.valueOf(videoFrameInfo2.getWidth());
                            objArr6[4] = Integer.valueOf(videoFrameInfo2.getHeight());
                            interfaceC316300CLh2.LJJLJLI(client8, 11, 1L, objArr6);
                            break;
                        }
                    } else if (c642180P0r2 != null && (interfaceC316300CLh3 = this.LIZJ) != null) {
                        Client client9 = this.LIZIZ;
                        Object[] objArr7 = new Object[5];
                        objArr7[0] = interactId;
                        InterfaceC642720P2t interfaceC642720P2t2 = c642180P0r2.h;
                        objArr7[1] = interfaceC642720P2t2 != null ? interfaceC642720P2t2.getRenderView() : null;
                        C0P2V c0p2vLJI2 = this.LIZ.LJI();
                        if (c0p2vLJI2 != null) {
                            Intrinsics.checkNotNullExpressionValue(interactId, "interactId");
                            iLIZ = (int) c0p2vLJI2.LIZ(interactId);
                        }
                        objArr7[2] = Integer.valueOf(iLIZ);
                        objArr7[3] = Integer.valueOf(videoFrameInfo2.getWidth());
                        objArr7[4] = Integer.valueOf(videoFrameInfo2.getHeight());
                        interfaceC316300CLh3.LJJLJLI(client9, 11, 0L, objArr7);
                        break;
                    }
                }
                break;
            case 1703707889:
                if (str.equals("onAudioAEDStateUpdate") && (interfaceC316300CLh = this.LIZJ) != null) {
                    Client client10 = this.LIZIZ;
                    Object[] objArr8 = new Object[1];
                    HashMap<String, Object> map40 = event.LIZJ;
                    objArr8[0] = map40 != null ? map40.get("state") : null;
                    interfaceC316300CLh.LJJLJLI(client10, 29, 0L, objArr8);
                    break;
                }
                break;
            case 1751529863:
                if (str.equals("onLoginResult")) {
                    StringBuilder sb22 = StringBuilderCache.get();
                    sb22.append("ON_LOGIN_RESULT ");
                    sb22.append(event.LIZJ);
                    C0P9S.LIZ("RTCEngineEventHandler", StringBuilderCache.release(sb22));
                    InterfaceC316300CLh interfaceC316300CLh16 = this.LIZJ;
                    if (interfaceC316300CLh16 != null) {
                        Client client11 = this.LIZIZ;
                        Object[] objArr9 = new Object[3];
                        HashMap<String, Object> map41 = event.LIZJ;
                        objArr9[0] = map41 != null ? map41.get("errorCode") : null;
                        HashMap<String, Object> map42 = event.LIZJ;
                        objArr9[1] = map42 != null ? map42.get("uid") : null;
                        HashMap<String, Object> map43 = event.LIZJ;
                        objArr9[2] = map43 != null ? map43.get("elapsed") : null;
                        interfaceC316300CLh16.LJJLJLI(client11, 506, 0L, objArr9);
                        break;
                    }
                }
                break;
            case 1764135159:
                if (str.equals("onNetworkDetectionStopped")) {
                    StringBuilder sb23 = StringBuilderCache.get();
                    sb23.append("ON_NETWORK_DETECTION_STOPPED ");
                    sb23.append(event.LIZJ);
                    C0P9S.LIZ("RTCEngineEventHandler", StringBuilderCache.release(sb23));
                    InterfaceC316300CLh interfaceC316300CLh17 = this.LIZJ;
                    if (interfaceC316300CLh17 != null) {
                        Client client12 = this.LIZIZ;
                        Object[] objArr10 = new Object[1];
                        HashMap<String, Object> map44 = event.LIZJ;
                        objArr10[0] = map44 != null ? map44.get(MiPushCommandMessage.KEY_REASON) : null;
                        interfaceC316300CLh17.LJJLJLI(client12, 31, 0L, objArr10);
                        break;
                    }
                }
                break;
            case 1905272348:
                if (str.equals("onUserStopAudioCapture")) {
                    StringBuilder sb24 = StringBuilderCache.get();
                    sb24.append("ON_USER_STOP_AUDIO_CAPTURE ");
                    sb24.append(event.LIZJ);
                    C0P9S.LIZ("RTCEngineEventHandler", StringBuilderCache.release(sb24));
                    HashMap<String, Object> map45 = event.LIZJ;
                    Object obj31 = map45 != null ? map45.get("roomId") : null;
                    Intrinsics.checkNotNull(obj31, "null cannot be cast to non-null type kotlin.String");
                    String str8 = (String) obj31;
                    HashMap<String, Object> map46 = event.LIZJ;
                    Object obj32 = map46 != null ? map46.get("uid") : null;
                    Intrinsics.checkNotNull(obj32, "null cannot be cast to non-null type kotlin.String");
                    String str9 = (String) obj32;
                    IRTCEngineEventHandler iRTCEngineEventHandler12 = this.LJ;
                    if (iRTCEngineEventHandler12 != null) {
                        iRTCEngineEventHandler12.onUserStopAudioCapture(str8, str9);
                        break;
                    }
                }
                break;
        }
    }

    public C642520P1z(InterfaceC642470P1u service) {
        Intrinsics.checkNotNullParameter(service, "service");
        this.LIZ = service;
    }

    public final void LIZIZ(C0P2L event) {
        Object obj;
        StreamIndex streamIndex;
        RemoteStreamStats remoteStreamStats;
        StreamKey streamKey;
        Object obj2;
        String str;
        LocalStreamStats localStreamStats;
        InterfaceC316300CLh interfaceC316300CLh;
        C0P2N c0p2n;
        C0P2M c0p2m;
        Object obj3;
        Object obj4;
        SourceWantedData sourceWantedData;
        InterfaceC316300CLh interfaceC316300CLh2;
        Integer numValueOf;
        Integer numValueOf2;
        Intrinsics.checkNotNullParameter(event, "event");
        String str2 = event.LIZIZ.LIZ;
        int iHashCode = str2.hashCode();
        Object objValueOf = null;
        if (iHashCode != -1974277958) {
            if (iHashCode != -1932693357) {
                if (iHashCode == -608127885 && str2.equals("onPerformanceAlarms")) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("ON_PERFORMANCE_ALARMS ");
                    sb.append(event.LIZJ);
                    C0P9S.LIZ("RTCEngineEventHandler", StringBuilderCache.release(sb));
                    HashMap<String, Object> map = event.LIZJ;
                    if (map != null) {
                        obj3 = map.get("index");
                    } else {
                        obj3 = null;
                    }
                    if (!(obj3 instanceof StreamIndex)) {
                        obj3 = null;
                    }
                    HashMap<String, Object> map2 = event.LIZJ;
                    if (map2 != null) {
                        obj4 = map2.get("data");
                    } else {
                        obj4 = null;
                    }
                    if (obj4 instanceof SourceWantedData) {
                        sourceWantedData = (SourceWantedData) obj4;
                    } else {
                        sourceWantedData = null;
                    }
                    if (obj3 == StreamIndex.STREAM_INDEX_MAIN && (interfaceC316300CLh2 = this.LIZJ) != null) {
                        Client client = this.LIZIZ;
                        Object[] objArr = new Object[3];
                        if (sourceWantedData != null) {
                            numValueOf = Integer.valueOf(sourceWantedData.width);
                        } else {
                            numValueOf = null;
                        }
                        objArr[0] = numValueOf;
                        if (sourceWantedData != null) {
                            numValueOf2 = Integer.valueOf(sourceWantedData.height);
                        } else {
                            numValueOf2 = null;
                        }
                        objArr[1] = numValueOf2;
                        if (sourceWantedData != null) {
                            objValueOf = Integer.valueOf(sourceWantedData.frameRate);
                        }
                        objArr[2] = objValueOf;
                        interfaceC316300CLh2.LJJLJLI(client, 13, 0L, objArr);
                        return;
                    }
                    return;
                }
                return;
            }
            if (!str2.equals("onLocalStreamStats")) {
                return;
            }
            HashMap<String, Object> map3 = event.LIZJ;
            if (map3 != null) {
                obj2 = map3.get("index");
            } else {
                obj2 = null;
            }
            if (!(obj2 instanceof StreamIndex)) {
                obj2 = null;
            }
            C0P35 c0p35LIZJ = this.LIZ.LIZJ();
            if (c0p35LIZJ != null && (c0p2n = (C0P2N) c0p35LIZJ.LIZIZ("TYPE_LIVE_RTC_EXT_INFO", Reflection.getOrCreateKotlinClass(C0P2N.class))) != null && (c0p2m = c0p2n.LIZJ) != null) {
                str = c0p2m.LJ;
            } else {
                str = null;
            }
            if (obj2 != StreamIndex.STREAM_INDEX_MAIN) {
                return;
            }
            HashMap<String, Object> map4 = event.LIZJ;
            if (map4 != null) {
                objValueOf = map4.get("stats");
            }
            if (!(objValueOf instanceof LocalStreamStats) || (localStreamStats = (LocalStreamStats) objValueOf) == null) {
                return;
            }
            InterfaceC316300CLh interfaceC316300CLh3 = this.LIZJ;
            if (interfaceC316300CLh3 != null) {
                interfaceC316300CLh3.LJJLJLI(this.LIZIZ, 12, 0L, str, Integer.valueOf(localStreamStats.txQuality), Integer.valueOf(localStreamStats.rxQuality));
            }
            LocalAudioStats localAudioStats = localStreamStats.audioStats;
            if (localAudioStats == null || (interfaceC316300CLh = this.LIZJ) == null) {
                return;
            }
            interfaceC316300CLh.LJJLJLI(this.LIZIZ, 18, 0L, String.valueOf(str), Integer.valueOf(localAudioStats.audioDeviceLoopDelay));
            return;
        }
        if (!str2.equals("onRemoteStreamStats")) {
            return;
        }
        HashMap<String, Object> map5 = event.LIZJ;
        if (map5 != null) {
            obj = map5.get("streamKey");
        } else {
            obj = null;
        }
        if ((obj instanceof StreamKey) && (streamKey = (StreamKey) obj) != null) {
            streamIndex = streamKey.getStreamIndex();
        } else {
            streamIndex = null;
        }
        if (streamIndex != StreamIndex.STREAM_INDEX_MAIN) {
            return;
        }
        HashMap<String, Object> map6 = event.LIZJ;
        if (map6 != null) {
            objValueOf = map6.get("stats");
        }
        if (!(objValueOf instanceof RemoteStreamStats) || (remoteStreamStats = (RemoteStreamStats) objValueOf) == null) {
            return;
        }
        InterfaceC316300CLh interfaceC316300CLh4 = this.LIZJ;
        if (interfaceC316300CLh4 != null) {
            interfaceC316300CLh4.LJJLJLI(this.LIZIZ, 12, 0L, remoteStreamStats.uid, Integer.valueOf(remoteStreamStats.txQuality), Integer.valueOf(remoteStreamStats.rxQuality));
        }
        InterfaceC316300CLh interfaceC316300CLh5 = this.LIZJ;
        if (interfaceC316300CLh5 == null) {
            return;
        }
        interfaceC316300CLh5.LJJLJLI(this.LIZIZ, 1, 0L, Integer.valueOf(remoteStreamStats.audioStats.jitterBufferDelay));
    }
}
