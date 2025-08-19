package X;

import com.bytedance.android.livelinksdk.Client;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.bytertc.engine.SubscribeConfig;
import com.ss.bytertc.engine.UserInfo;
import com.ss.bytertc.engine.data.ForwardStreamEventInfo;
import com.ss.bytertc.engine.data.ForwardStreamStateInfo;
import com.ss.bytertc.engine.data.RemoteStreamKey;
import com.ss.bytertc.engine.data.StreamIndex;
import com.ss.bytertc.engine.data.StreamKey;
import com.ss.bytertc.engine.data.VideoFrameInfo;
import com.ss.bytertc.engine.handler.IRTCRoomEventHandler;
import com.ss.bytertc.engine.handler.IRTCRoomEventHandlerEx;
import com.ss.bytertc.engine.type.LocalAudioStats;
import com.ss.bytertc.engine.type.LocalStreamStats;
import com.ss.bytertc.engine.type.MediaStreamType;
import com.ss.bytertc.engine.type.NetworkQualityStats;
import com.ss.bytertc.engine.type.RTCRoomStats;
import com.ss.bytertc.engine.type.RemoteStreamStats;
import com.ss.bytertc.engine.type.RoomState;
import com.ss.bytertc.engine.type.RoomStateChangeReason;
import com.ss.bytertc.engine.type.StreamRemoveReason;
import com.ss.bytertc.engine.type.SubtitleMessage;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0P1y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C642510P1y {
    public final InterfaceC642470P1u LIZ;
    public Client LIZIZ;
    public InterfaceC316300CLh LIZJ;
    public AbstractC641380Oyz LIZLLL;
    public IRTCRoomEventHandler LJ;
    public IRTCRoomEventHandlerEx LJFF;

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void LIZ(C0P2L event) {
        ForwardStreamStateInfo[] forwardStreamStateInfoArr;
        InterfaceC316300CLh interfaceC316300CLh;
        Object[] objArr;
        Object[] objArr2;
        InterfaceC316300CLh interfaceC316300CLh2;
        String str;
        Integer num;
        InterfaceC316300CLh interfaceC316300CLh3;
        InterfaceC316300CLh interfaceC316300CLh4;
        String str2;
        String str3;
        InterfaceC316300CLh interfaceC316300CLh5;
        long jValue;
        InterfaceC316300CLh interfaceC316300CLh6;
        InterfaceC316300CLh interfaceC316300CLh7;
        C0P2N c0p2n;
        C0P2M c0p2m;
        RemoteStreamStats remoteStreamStats;
        Intrinsics.checkNotNullParameter(event, "event");
        String str4 = event.LIZIZ.LIZ;
        str = null;
        str = null;
        String str5 = null;
        switch (str4.hashCode()) {
            case -2104821350:
                if (str4.equals("onSubtitleStateChanged")) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("ON_SUBTITLE_STATE_CHANGED ");
                    sb.append(event.LIZJ);
                    C0P9S.LIZ("RTCRoomEventHandler", StringBuilderCache.release(sb));
                    InterfaceC316300CLh interfaceC316300CLh8 = this.LIZJ;
                    if (interfaceC316300CLh8 != null) {
                        Client client = this.LIZIZ;
                        Object[] objArr3 = new Object[3];
                        HashMap<String, Object> map = event.LIZJ;
                        objArr3[0] = map != null ? map.get("state") : null;
                        HashMap<String, Object> map2 = event.LIZJ;
                        objArr3[1] = map2 != null ? map2.get("errorCode") : null;
                        HashMap<String, Object> map3 = event.LIZJ;
                        objArr3[2] = map3 != null ? map3.get("errorMessage") : null;
                        interfaceC316300CLh8.LJJLJLI(client, 601, 0L, objArr3);
                        break;
                    }
                }
                break;
            case -1974277958:
                if (str4.equals("onRemoteStreamStats")) {
                    HashMap<String, Object> map4 = event.LIZJ;
                    Object obj = map4 != null ? map4.get("stats") : null;
                    if ((obj instanceof RemoteStreamStats) && (remoteStreamStats = (RemoteStreamStats) obj) != null) {
                        InterfaceC316300CLh interfaceC316300CLh9 = this.LIZJ;
                        if (interfaceC316300CLh9 != null) {
                            interfaceC316300CLh9.LJJLJLI(this.LIZIZ, 12, 0L, remoteStreamStats.uid, Integer.valueOf(remoteStreamStats.txQuality), Integer.valueOf(remoteStreamStats.rxQuality));
                        }
                        InterfaceC316300CLh interfaceC316300CLh10 = this.LIZJ;
                        if (interfaceC316300CLh10 != null) {
                            interfaceC316300CLh10.LJJLJLI(this.LIZIZ, 1, 0L, Integer.valueOf(remoteStreamStats.audioStats.jitterBufferDelay));
                            break;
                        }
                    }
                }
                break;
            case -1932693357:
                if (str4.equals("onLocalStreamStats")) {
                    HashMap<String, Object> map5 = event.LIZJ;
                    Object obj2 = map5 != null ? map5.get("stats") : null;
                    LocalStreamStats localStreamStats = obj2 instanceof LocalStreamStats ? (LocalStreamStats) obj2 : null;
                    C0P35 c0p35LIZJ = this.LIZ.LIZJ();
                    if (c0p35LIZJ != null && (c0p2n = (C0P2N) c0p35LIZJ.LIZIZ("TYPE_LIVE_RTC_EXT_INFO", Reflection.getOrCreateKotlinClass(C0P2N.class))) != null && (c0p2m = c0p2n.LIZJ) != null) {
                        str5 = c0p2m.LJ;
                    }
                    if (localStreamStats != null) {
                        InterfaceC316300CLh interfaceC316300CLh11 = this.LIZJ;
                        if (interfaceC316300CLh11 != null) {
                            interfaceC316300CLh11.LJJLJLI(this.LIZIZ, 12, 0L, str5, Integer.valueOf(localStreamStats.txQuality), Integer.valueOf(localStreamStats.rxQuality));
                        }
                        LocalAudioStats localAudioStats = localStreamStats.audioStats;
                        if (localAudioStats != null && (interfaceC316300CLh7 = this.LIZJ) != null) {
                            interfaceC316300CLh7.LJJLJLI(this.LIZIZ, 18, 0L, String.valueOf(str5), Integer.valueOf(localAudioStats.audioDeviceLoopDelay));
                            break;
                        }
                    }
                }
                break;
            case -1642280985:
                if (str4.equals("onRoomStateChangedWithReason")) {
                    HashMap<String, Object> map6 = event.LIZJ;
                    Object obj3 = map6 != null ? map6.get("roomId") : null;
                    String str6 = obj3 instanceof String ? (String) obj3 : null;
                    HashMap<String, Object> map7 = event.LIZJ;
                    Object obj4 = map7 != null ? map7.get("uid") : null;
                    if (!(obj4 instanceof String)) {
                        obj4 = null;
                    }
                    HashMap<String, Object> map8 = event.LIZJ;
                    Object obj5 = map8 != null ? map8.get("state") : null;
                    RoomState roomState = obj5 instanceof RoomState ? (RoomState) obj5 : null;
                    HashMap<String, Object> map9 = event.LIZJ;
                    Object obj6 = map9 != null ? map9.get(MiPushCommandMessage.KEY_REASON) : null;
                    RoomStateChangeReason roomStateChangeReason = obj6 instanceof RoomStateChangeReason ? (RoomStateChangeReason) obj6 : null;
                    InterfaceC642500P1x interfaceC642500P1xLJIIL = this.LIZ.LJIIL();
                    String strValueOf = String.valueOf(interfaceC642500P1xLJIIL != null ? interfaceC642500P1xLJIIL.LJI() : null);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("ON_ROOM_STATE_CHANGED_WITH_REASON roomId=");
                    sb2.append(str6);
                    sb2.append(" mainRoomId=");
                    sb2.append(strValueOf);
                    sb2.append(event.LIZJ);
                    sb2.append(" client ");
                    sb2.append(this.LIZIZ);
                    sb2.append(" listener ");
                    sb2.append(this.LIZJ);
                    C0P9S.LIZ("RTCRoomEventHandler", StringBuilderCache.release(sb2));
                    AbstractC641380Oyz abstractC641380Oyz = this.LIZLLL;
                    if (abstractC641380Oyz != null) {
                        abstractC641380Oyz.LIZLLL(String.valueOf(str6), String.valueOf(obj4), roomState, roomStateChangeReason);
                    }
                    IRTCRoomEventHandler iRTCRoomEventHandler = this.LJ;
                    if (iRTCRoomEventHandler != null) {
                        iRTCRoomEventHandler.onRoomStateChangedWithReason(String.valueOf(str6), String.valueOf(obj4), roomState, roomStateChangeReason);
                    }
                    if (roomState != null) {
                        int i = C642320P1f.LIZ[roomState.ordinal()];
                        if (i == 1) {
                            InterfaceC316300CLh interfaceC316300CLh12 = this.LIZJ;
                            if (interfaceC316300CLh12 != null) {
                                Client client2 = this.LIZIZ;
                                jValue = roomStateChangeReason != null ? roomStateChangeReason.value() : 0L;
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("onJoinRoomResult error: join failed code: ");
                                sb3.append(roomState);
                                interfaceC316300CLh12.LJJZ(client2, -3, jValue, new Exception(StringBuilderCache.release(sb3)));
                                break;
                            }
                        } else if (i == 2) {
                            if (roomStateChangeReason == RoomStateChangeReason.JOIN_ROOM) {
                                if (Intrinsics.areEqual(strValueOf, str6)) {
                                    InterfaceC316300CLh interfaceC316300CLh13 = this.LIZJ;
                                    if (interfaceC316300CLh13 != null) {
                                        interfaceC316300CLh13.LJJLJLI(this.LIZIZ, 4, 0L, new Object[0]);
                                        break;
                                    }
                                } else {
                                    InterfaceC316300CLh interfaceC316300CLh14 = this.LIZJ;
                                    if (interfaceC316300CLh14 != null) {
                                        interfaceC316300CLh14.LJJLJLI(this.LIZIZ, 1001, 0L, new Object[0]);
                                        break;
                                    }
                                }
                            }
                        } else if (i == 3) {
                            AbstractC641380Oyz abstractC641380Oyz2 = this.LIZLLL;
                            if (roomStateChangeReason != RoomStateChangeReason.LEAVE_ROOM && (interfaceC316300CLh6 = this.LIZJ) != null) {
                                Client client3 = this.LIZIZ;
                                jValue = roomStateChangeReason != null ? roomStateChangeReason.value() : 0L;
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("onJoinRoomResult error: left room code: ");
                                sb4.append(roomState);
                                interfaceC316300CLh6.LJJZ(client3, -4, jValue, new Exception(StringBuilderCache.release(sb4)));
                                break;
                            }
                        }
                    }
                }
                break;
            case -1628173474:
                if (str4.equals("onUserMessageReceived") && (interfaceC316300CLh5 = this.LIZJ) != null) {
                    Client client4 = this.LIZIZ;
                    Object[] objArr4 = new Object[3];
                    HashMap<String, Object> map10 = event.LIZJ;
                    objArr4[0] = map10 != null ? map10.get("uid") : null;
                    HashMap<String, Object> map11 = event.LIZJ;
                    objArr4[1] = map11 != null ? map11.get("message") : null;
                    objArr4[2] = 0;
                    interfaceC316300CLh5.LJJLJLI(client4, 202, 0L, objArr4);
                    break;
                }
                break;
            case -1422423151:
                if (str4.equals("onUserPublishStreamAudio")) {
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("ON_USER_PUBLISH_STREAM_AUDIO ");
                    sb5.append(event.LIZJ);
                    C0P9S.LIZ("RTCRoomEventHandler", StringBuilderCache.release(sb5));
                    HashMap<String, Object> map12 = event.LIZJ;
                    Object obj7 = map12 != null ? map12.get("roomId") : null;
                    if (!(obj7 instanceof String) || (str2 = (String) obj7) == null) {
                        str2 = "";
                    }
                    HashMap<String, Object> map13 = event.LIZJ;
                    Object obj8 = map13 != null ? map13.get("isPublish") : null;
                    Intrinsics.checkNotNull(obj8, "null cannot be cast to non-null type kotlin.Boolean");
                    boolean zBooleanValue = ((Boolean) obj8).booleanValue();
                    HashMap<String, Object> map14 = event.LIZJ;
                    Object obj9 = map14 != null ? map14.get("uid") : null;
                    if (!(obj9 instanceof String) || (str3 = (String) obj9) == null) {
                        str3 = "";
                    }
                    IRTCRoomEventHandler iRTCRoomEventHandler2 = this.LJ;
                    if (iRTCRoomEventHandler2 != null) {
                        iRTCRoomEventHandler2.onUserPublishStreamAudio(str2, str3, zBooleanValue);
                    }
                    if (zBooleanValue) {
                        AbstractC641380Oyz abstractC641380Oyz3 = this.LIZLLL;
                        if (abstractC641380Oyz3 != null) {
                            abstractC641380Oyz3.LJII(str3, MediaStreamType.RTC_MEDIA_STREAM_TYPE_AUDIO);
                        }
                    } else {
                        AbstractC641380Oyz abstractC641380Oyz4 = this.LIZLLL;
                        if (abstractC641380Oyz4 != null) {
                            abstractC641380Oyz4.LJIIIIZZ(str3, MediaStreamType.RTC_MEDIA_STREAM_TYPE_AUDIO, null);
                        }
                    }
                    InterfaceC316300CLh interfaceC316300CLh15 = this.LIZJ;
                    if (interfaceC316300CLh15 != null) {
                        interfaceC316300CLh15.LJJLJLI(this.LIZIZ, 16, 0L, str3, Boolean.valueOf(!zBooleanValue));
                        break;
                    }
                }
                break;
            case -1403386826:
                if (str4.equals("onUserPublishStreamVideo")) {
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("ON_USER_PUBLISH_STREAM_VIDEO ");
                    sb6.append(event.LIZJ);
                    C0P9S.LIZ("RTCRoomEventHandler", StringBuilderCache.release(sb6));
                    HashMap<String, Object> map15 = event.LIZJ;
                    Object obj10 = map15 != null ? map15.get("roomId") : null;
                    Intrinsics.checkNotNull(obj10, "null cannot be cast to non-null type kotlin.String");
                    String str7 = (String) obj10;
                    HashMap<String, Object> map16 = event.LIZJ;
                    Object obj11 = map16 != null ? map16.get("isPublish") : null;
                    Intrinsics.checkNotNull(obj11, "null cannot be cast to non-null type kotlin.Boolean");
                    boolean zBooleanValue2 = ((Boolean) obj11).booleanValue();
                    HashMap<String, Object> map17 = event.LIZJ;
                    Object obj12 = map17 != null ? map17.get("uid") : null;
                    Intrinsics.checkNotNull(obj12, "null cannot be cast to non-null type kotlin.String");
                    String str8 = (String) obj12;
                    IRTCRoomEventHandler iRTCRoomEventHandler3 = this.LJ;
                    if (iRTCRoomEventHandler3 != null) {
                        iRTCRoomEventHandler3.onUserPublishStreamVideo(str7, str8, zBooleanValue2);
                    }
                    if (zBooleanValue2) {
                        AbstractC641380Oyz abstractC641380Oyz5 = this.LIZLLL;
                        if (abstractC641380Oyz5 != null) {
                            abstractC641380Oyz5.LJII(str8, MediaStreamType.RTC_MEDIA_STREAM_TYPE_VIDEO);
                        }
                    } else {
                        AbstractC641380Oyz abstractC641380Oyz6 = this.LIZLLL;
                        if (abstractC641380Oyz6 != null) {
                            abstractC641380Oyz6.LJIIIIZZ(str8, MediaStreamType.RTC_MEDIA_STREAM_TYPE_VIDEO, null);
                        }
                    }
                    InterfaceC316300CLh interfaceC316300CLh16 = this.LIZJ;
                    if (interfaceC316300CLh16 != null) {
                        interfaceC316300CLh16.LJJLJLI(this.LIZIZ, 15, 0L, str8, Boolean.valueOf(!zBooleanValue2));
                        break;
                    }
                }
                break;
            case -1109270171:
                if (str4.equals("onRoomStats")) {
                    HashMap<String, Object> map18 = event.LIZJ;
                    Object obj13 = map18 != null ? map18.get("stats") : null;
                    Intrinsics.checkNotNull(obj13, "null cannot be cast to non-null type com.ss.bytertc.engine.type.RTCRoomStats");
                    RTCRoomStats rTCRoomStats = (RTCRoomStats) obj13;
                    IRTCRoomEventHandler iRTCRoomEventHandler4 = this.LJ;
                    if (iRTCRoomEventHandler4 != null) {
                        iRTCRoomEventHandler4.onRoomStats(rTCRoomStats);
                    }
                    AbstractC641380Oyz abstractC641380Oyz7 = this.LIZLLL;
                    InterfaceC316300CLh interfaceC316300CLh17 = this.LIZJ;
                    if (interfaceC316300CLh17 != null) {
                        interfaceC316300CLh17.LJJLJLI(this.LIZIZ, 2, rTCRoomStats.txVideoKBitRate, Integer.valueOf(rTCRoomStats.txAudioKBitRate));
                        break;
                    }
                }
                break;
            case -1073318910:
                if (str4.equals("onUserMessageSendResult") && (interfaceC316300CLh4 = this.LIZJ) != null) {
                    Client client5 = this.LIZIZ;
                    Object[] objArr5 = new Object[3];
                    HashMap<String, Object> map19 = event.LIZJ;
                    objArr5[0] = map19 != null ? map19.get("msgid") : null;
                    HashMap<String, Object> map20 = event.LIZJ;
                    objArr5[1] = map20 != null ? map20.get("error") : null;
                    objArr5[2] = 0;
                    interfaceC316300CLh4.LJJLJLI(client5, 201, 0L, objArr5);
                    break;
                }
                break;
            case -667338403:
                if (str4.equals("onRoomStateChanged")) {
                    StringBuilder sb7 = StringBuilderCache.get();
                    sb7.append("ON_ROOM_STATE_CHANGED ");
                    sb7.append(event.LIZJ);
                    C0P9S.LIZ("RTCRoomEventHandler", StringBuilderCache.release(sb7));
                    HashMap<String, Object> map21 = event.LIZJ;
                    Object obj14 = map21 != null ? map21.get("roomId") : null;
                    String str9 = obj14 instanceof String ? (String) obj14 : null;
                    HashMap<String, Object> map22 = event.LIZJ;
                    Object obj15 = map22 != null ? map22.get("uid") : null;
                    String str10 = obj15 instanceof String ? (String) obj15 : null;
                    HashMap<String, Object> map23 = event.LIZJ;
                    Object obj16 = map23 != null ? map23.get("state") : null;
                    Intrinsics.checkNotNull(obj16, "null cannot be cast to non-null type kotlin.Int");
                    int iIntValue = ((Integer) obj16).intValue();
                    HashMap<String, Object> map24 = event.LIZJ;
                    Object obj17 = map24 != null ? map24.get("extraInfo") : null;
                    String str11 = obj17 instanceof String ? (String) obj17 : null;
                    IRTCRoomEventHandler iRTCRoomEventHandler5 = this.LJ;
                    if (iRTCRoomEventHandler5 != null) {
                        iRTCRoomEventHandler5.onRoomStateChanged(str9, str10, iIntValue, str11);
                        break;
                    }
                }
                break;
            case -546686691:
                if (str4.equals("onRemoteVideoSizeChanged")) {
                    StringBuilder sb8 = StringBuilderCache.get();
                    sb8.append("ON_REMOTE_VIDEO_SIZE_CHANGED ");
                    sb8.append(event.LIZJ);
                    C0P9S.LIZ("RTCRoomEventHandler", StringBuilderCache.release(sb8));
                    HashMap<String, Object> map25 = event.LIZJ;
                    Object obj18 = map25 != null ? map25.get("remoteStreamKey") : null;
                    RemoteStreamKey remoteStreamKey = obj18 instanceof RemoteStreamKey ? (RemoteStreamKey) obj18 : null;
                    HashMap<String, Object> map26 = event.LIZJ;
                    Object obj19 = map26 != null ? map26.get("frameInfo") : null;
                    VideoFrameInfo videoFrameInfo = obj19 instanceof VideoFrameInfo ? (VideoFrameInfo) obj19 : null;
                    InterfaceC316300CLh interfaceC316300CLh18 = this.LIZJ;
                    if (interfaceC316300CLh18 != null) {
                        Client client6 = this.LIZIZ;
                        Object[] objArr6 = new Object[3];
                        objArr6[0] = String.valueOf(remoteStreamKey != null ? remoteStreamKey.getUserId() : null);
                        objArr6[1] = videoFrameInfo != null ? Integer.valueOf(videoFrameInfo.getWidth()) : null;
                        objArr6[2] = videoFrameInfo != null ? Integer.valueOf(videoFrameInfo.getHeight()) : null;
                        interfaceC316300CLh18.LJJLJLI(client6, 18, 0L, objArr6);
                        break;
                    }
                }
                break;
            case -495537074:
                if (str4.equals("onRoomMessageReceived") && (interfaceC316300CLh3 = this.LIZJ) != null) {
                    Client client7 = this.LIZIZ;
                    Object[] objArr7 = new Object[3];
                    HashMap<String, Object> map27 = event.LIZJ;
                    objArr7[0] = map27 != null ? map27.get("uid") : null;
                    HashMap<String, Object> map28 = event.LIZJ;
                    objArr7[1] = map28 != null ? map28.get("message") : null;
                    objArr7[2] = 0;
                    interfaceC316300CLh3.LJJLJLI(client7, 204, 0L, objArr7);
                    break;
                }
                break;
            case -267225424:
                if (str4.equals("onNetworkQuality")) {
                    HashMap<String, Object> map29 = event.LIZJ;
                    Object obj20 = map29 != null ? map29.get("localQuality") : null;
                    NetworkQualityStats networkQualityStats = obj20 instanceof NetworkQualityStats ? (NetworkQualityStats) obj20 : null;
                    HashMap<String, Object> map30 = event.LIZJ;
                    Object obj21 = map30 != null ? map30.get("remoteQualities") : null;
                    NetworkQualityStats[] networkQualityStatsArr = obj21 instanceof NetworkQualityStats[] ? (NetworkQualityStats[]) obj21 : null;
                    IRTCRoomEventHandler iRTCRoomEventHandler6 = this.LJ;
                    if (iRTCRoomEventHandler6 != null) {
                        iRTCRoomEventHandler6.onNetworkQuality(networkQualityStats, networkQualityStatsArr);
                    }
                    InterfaceC316300CLh interfaceC316300CLh19 = this.LIZJ;
                    if (interfaceC316300CLh19 != null) {
                        interfaceC316300CLh19.LJJLJLI(this.LIZIZ, 26, 0L, networkQualityStats, networkQualityStatsArr);
                        break;
                    }
                }
                break;
            case 290739853:
                if (str4.equals("onUserLeave")) {
                    StringBuilder sb9 = StringBuilderCache.get();
                    sb9.append("ON_USER_LEAVE ");
                    sb9.append(event.LIZJ);
                    C0P9S.LIZ("RTCRoomEventHandler", StringBuilderCache.release(sb9));
                    HashMap<String, Object> map31 = event.LIZJ;
                    Object obj22 = map31 != null ? map31.get("uid") : null;
                    if (!(obj22 instanceof String) || (str = (String) obj22) == null) {
                        str = "";
                    }
                    HashMap<String, Object> map32 = event.LIZJ;
                    Object obj23 = map32 != null ? map32.get(MiPushCommandMessage.KEY_REASON) : null;
                    int iIntValue2 = (!(obj23 instanceof Integer) || (num = (Integer) obj23) == null) ? 0 : num.intValue();
                    Object obj24 = event.LIZJ.get("eventRoomId");
                    if (!(obj24 instanceof String) || obj24 == null) {
                        obj24 = "";
                    }
                    AbstractC641380Oyz abstractC641380Oyz8 = this.LIZLLL;
                    if (abstractC641380Oyz8 != null) {
                        abstractC641380Oyz8.LJI(str, iIntValue2);
                    }
                    IRTCRoomEventHandler iRTCRoomEventHandler7 = this.LJ;
                    if (iRTCRoomEventHandler7 != null) {
                        iRTCRoomEventHandler7.onUserLeave(str, iIntValue2);
                    }
                    InterfaceC642500P1x interfaceC642500P1xLJIIL2 = this.LIZ.LJIIL();
                    if (Intrinsics.areEqual(interfaceC642500P1xLJIIL2 != null ? interfaceC642500P1xLJIIL2.LJI() : null, obj24)) {
                        InterfaceC316300CLh interfaceC316300CLh20 = this.LIZJ;
                        if (interfaceC316300CLh20 != null) {
                            interfaceC316300CLh20.LJJLJLI(this.LIZIZ, 8, 0L, str, Integer.valueOf(iIntValue2));
                            break;
                        }
                    } else {
                        InterfaceC316300CLh interfaceC316300CLh21 = this.LIZJ;
                        if (interfaceC316300CLh21 != null) {
                            interfaceC316300CLh21.LJJLJLI(this.LIZIZ, 1004, 0L, str, Integer.valueOf(iIntValue2));
                            break;
                        }
                    }
                }
                break;
            case 375208499:
                if (str4.equals("onUserJoined")) {
                    StringBuilder sb10 = StringBuilderCache.get();
                    sb10.append("ON_USER_JOINED ");
                    sb10.append(event.LIZJ);
                    C0P9S.LIZ("RTCRoomEventHandler", StringBuilderCache.release(sb10));
                    HashMap<String, Object> map33 = event.LIZJ;
                    Object obj25 = map33 != null ? map33.get("userInfo") : null;
                    UserInfo userInfo = obj25 instanceof UserInfo ? (UserInfo) obj25 : null;
                    Object obj26 = event.LIZJ.get("eventRoomId");
                    if (!(obj26 instanceof String) || obj26 == null) {
                        obj26 = "";
                    }
                    AbstractC641380Oyz abstractC641380Oyz9 = this.LIZLLL;
                    if (abstractC641380Oyz9 != null) {
                        abstractC641380Oyz9.LJFF(userInfo);
                    }
                    IRTCRoomEventHandler iRTCRoomEventHandler8 = this.LJ;
                    if (iRTCRoomEventHandler8 != null) {
                        iRTCRoomEventHandler8.onUserJoined(userInfo);
                    }
                    InterfaceC642500P1x interfaceC642500P1xLJIIL3 = this.LIZ.LJIIL();
                    if (Intrinsics.areEqual(interfaceC642500P1xLJIIL3 != null ? interfaceC642500P1xLJIIL3.LJI() : null, obj26)) {
                        InterfaceC316300CLh interfaceC316300CLh22 = this.LIZJ;
                        if (interfaceC316300CLh22 != null) {
                            Client client8 = this.LIZIZ;
                            Object[] objArr8 = new Object[1];
                            objArr8[0] = userInfo != null ? userInfo.getUid() : null;
                            interfaceC316300CLh22.LJJLJLI(client8, 7, 0L, objArr8);
                            break;
                        }
                    } else {
                        InterfaceC316300CLh interfaceC316300CLh23 = this.LIZJ;
                        if (interfaceC316300CLh23 != null) {
                            Client client9 = this.LIZIZ;
                            Object[] objArr9 = new Object[1];
                            objArr9[0] = userInfo != null ? userInfo.getUid() : null;
                            interfaceC316300CLh23.LJJLJLI(client9, 1003, 0L, objArr9);
                            break;
                        }
                    }
                }
                break;
            case 568897265:
                if (str4.equals("onSubtitleMessageReceived")) {
                    HashMap<String, Object> map34 = event.LIZJ;
                    Object obj27 = map34 != null ? map34.get("subtitles") : null;
                    if ((obj27 instanceof Object[]) && (objArr2 = (Object[]) obj27) != null) {
                        ArrayList arrayList = new ArrayList();
                        for (Object obj28 : objArr2) {
                            if (obj28 instanceof SubtitleMessage) {
                                arrayList.add(obj28);
                            }
                        }
                        SubtitleMessage[] subtitleMessageArr = (SubtitleMessage[]) arrayList.toArray(new SubtitleMessage[0]);
                        if (subtitleMessageArr != null && (interfaceC316300CLh2 = this.LIZJ) != null) {
                            interfaceC316300CLh2.LJJLJLI(this.LIZIZ, 602, 0L, Arrays.copyOf(subtitleMessageArr, subtitleMessageArr.length));
                            break;
                        }
                    }
                }
                break;
            case 1336191796:
                if (str4.equals("onForwardStreamEvent")) {
                    StringBuilder sb11 = StringBuilderCache.get();
                    sb11.append("ON_FORWARD_STREAM_EVENT ");
                    sb11.append(event.LIZJ);
                    C0P9S.LIZ("RTCRoomEventHandler", StringBuilderCache.release(sb11));
                    HashMap<String, Object> map35 = event.LIZJ;
                    Object obj29 = map35 != null ? map35.get("eventInfos") : null;
                    if ((obj29 instanceof ForwardStreamEventInfo[]) && (objArr = (Object[]) obj29) != null) {
                        Iterator it = ArrayIteratorKt.iterator(objArr);
                        while (it.hasNext()) {
                            ForwardStreamEventInfo forwardStreamEventInfo = (ForwardStreamEventInfo) it.next();
                            InterfaceC316300CLh interfaceC316300CLh24 = this.LIZJ;
                            if (interfaceC316300CLh24 != null) {
                                interfaceC316300CLh24.LJJLJLI(this.LIZIZ, 304, 0L, forwardStreamEventInfo.event, forwardStreamEventInfo.roomId);
                            }
                        }
                        break;
                    }
                }
                break;
            case 1414134941:
                if (str4.equals("onUserBinaryMessageReceived")) {
                    HashMap<String, Object> map36 = event.LIZJ;
                    Object obj30 = map36 != null ? map36.get("uid") : null;
                    if (!(obj30 instanceof String)) {
                        obj30 = null;
                    }
                    HashMap<String, Object> map37 = event.LIZJ;
                    Object obj31 = map37 != null ? map37.get("message") : null;
                    Object obj32 = obj31 instanceof ByteBuffer ? obj31 : null;
                    InterfaceC316300CLh interfaceC316300CLh25 = this.LIZJ;
                    if (interfaceC316300CLh25 != null) {
                        interfaceC316300CLh25.LJJLJLI(this.LIZIZ, 21, 0L, obj30, obj32);
                        break;
                    }
                }
                break;
            case 1630424339:
                if (str4.equals("onLeaveRoom")) {
                    StringBuilder sb12 = StringBuilderCache.get();
                    sb12.append("ON_LEAVE_ROOM ");
                    sb12.append(event.LIZJ);
                    C0P9S.LIZJ("RTCRoomEventHandler", StringBuilderCache.release(sb12));
                    HashMap<String, Object> map38 = event.LIZJ;
                    Object obj33 = map38 != null ? map38.get("stats") : null;
                    Intrinsics.checkNotNull(obj33, "null cannot be cast to non-null type com.ss.bytertc.engine.type.RTCRoomStats");
                    RTCRoomStats rTCRoomStats2 = (RTCRoomStats) obj33;
                    IRTCRoomEventHandler iRTCRoomEventHandler9 = this.LJ;
                    if (iRTCRoomEventHandler9 != null) {
                        iRTCRoomEventHandler9.onLeaveRoom(rTCRoomStats2);
                        break;
                    }
                }
                break;
            case 1980163849:
                if (str4.equals("onForwardStreamStateChanged")) {
                    StringBuilder sb13 = StringBuilderCache.get();
                    sb13.append("ON_FORWARD_STREAM_STATE_CHANGED ");
                    sb13.append(event.LIZJ);
                    C0P9S.LIZ("RTCRoomEventHandler", StringBuilderCache.release(sb13));
                    HashMap<String, Object> map39 = event.LIZJ;
                    Object obj34 = map39 != null ? map39.get("stateInfos") : null;
                    if ((obj34 instanceof ForwardStreamStateInfo[]) && (forwardStreamStateInfoArr = (ForwardStreamStateInfo[]) obj34) != null) {
                        for (ForwardStreamStateInfo forwardStreamStateInfo : forwardStreamStateInfoArr) {
                            ForwardStreamStateInfo.ForwardStreamState forwardStreamState = forwardStreamStateInfo.state;
                            if (forwardStreamState != null) {
                                int i2 = C642320P1f.LIZIZ[forwardStreamState.ordinal()];
                                if (i2 == 1) {
                                    InterfaceC316300CLh interfaceC316300CLh26 = this.LIZJ;
                                    if (interfaceC316300CLh26 != null) {
                                        interfaceC316300CLh26.LJJLJLI(this.LIZIZ, 301, 0L, forwardStreamStateInfo.error, forwardStreamStateInfo.roomId, 0);
                                    }
                                } else if (i2 == 2) {
                                    InterfaceC316300CLh interfaceC316300CLh27 = this.LIZJ;
                                    if (interfaceC316300CLh27 != null) {
                                        interfaceC316300CLh27.LJJLJLI(this.LIZIZ, 302, 0L, forwardStreamStateInfo.error, forwardStreamStateInfo.roomId, 0);
                                    }
                                } else if (i2 == 3 && (interfaceC316300CLh = this.LIZJ) != null) {
                                    interfaceC316300CLh.LJJLJLI(this.LIZIZ, 303, 0L, forwardStreamStateInfo.error, forwardStreamStateInfo.roomId, 0);
                                }
                            }
                        }
                        break;
                    }
                }
                break;
        }
    }

    public C642510P1y(InterfaceC642470P1u service) {
        Intrinsics.checkNotNullParameter(service, "service");
        this.LIZ = service;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void LIZIZ(C0P2L event) {
        Object obj;
        RemoteStreamKey remoteStreamKey;
        Object obj2;
        MediaStreamType mediaStreamType;
        Object obj3;
        Object obj4;
        Object obj5;
        StreamIndex streamIndex;
        String str;
        Object obj6;
        StreamKey streamKey;
        Object obj7;
        Object obj8;
        Object obj9;
        RemoteStreamKey remoteStreamKey2;
        Object obj10;
        MediaStreamType mediaStreamType2;
        Object obj11;
        StreamRemoveReason streamRemoveReason;
        StreamIndex streamIndex2;
        String str2;
        Integer num;
        Intrinsics.checkNotNullParameter(event, "event");
        String str3 = event.LIZIZ.LIZ;
        String str4 = "";
        int iIntValue = 0;
        StreamIndex streamIndex3 = null;
        SubscribeConfig subscribeConfig = null;
        StreamIndex streamIndex4 = null;
        String str5 = null;
        Object obj12 = null;
        switch (str3.hashCode()) {
            case -365409287:
                if (str3.equals("onStreamSubscribed")) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("ON_STREAM_SUBSCRIBED ");
                    sb.append(event.LIZJ);
                    C0P9S.LIZ("RTCRoomEventHandler", StringBuilderCache.release(sb));
                    Object obj13 = event.LIZJ.get("stateCode");
                    if ((obj13 instanceof Integer) && (num = (Integer) obj13) != null) {
                        iIntValue = num.intValue();
                    }
                    Object obj14 = event.LIZJ.get("userId");
                    if ((obj14 instanceof String) && (str2 = (String) obj14) != null) {
                        str4 = str2;
                    }
                    Object obj15 = event.LIZJ.get("streamIndex");
                    if (obj15 instanceof StreamIndex) {
                        streamIndex2 = (StreamIndex) obj15;
                    } else {
                        streamIndex2 = null;
                    }
                    Object obj16 = event.LIZJ.get("info");
                    if (obj16 instanceof SubscribeConfig) {
                        subscribeConfig = (SubscribeConfig) obj16;
                    }
                    IRTCRoomEventHandlerEx iRTCRoomEventHandlerEx = this.LJFF;
                    if (iRTCRoomEventHandlerEx != null) {
                        iRTCRoomEventHandlerEx.onStreamSubscribed(iIntValue, str4, streamIndex2, subscribeConfig);
                        break;
                    }
                }
                break;
            case 907966412:
                if (str3.equals("onUserUnpublishStream")) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("ON_USER_UNPUBLISH_STREAM ");
                    sb2.append(event.LIZJ);
                    C0P9S.LIZ("RTCRoomEventHandler", StringBuilderCache.release(sb2));
                    HashMap<String, Object> map = event.LIZJ;
                    if (map != null) {
                        obj9 = map.get("streamKey");
                    } else {
                        obj9 = null;
                    }
                    if (obj9 instanceof RemoteStreamKey) {
                        remoteStreamKey2 = (RemoteStreamKey) obj9;
                    } else {
                        remoteStreamKey2 = null;
                    }
                    HashMap<String, Object> map2 = event.LIZJ;
                    if (map2 != null) {
                        obj10 = map2.get("type");
                    } else {
                        obj10 = null;
                    }
                    if (obj10 instanceof MediaStreamType) {
                        mediaStreamType2 = (MediaStreamType) obj10;
                    } else {
                        mediaStreamType2 = null;
                    }
                    HashMap<String, Object> map3 = event.LIZJ;
                    if (map3 != null) {
                        obj11 = map3.get(MiPushCommandMessage.KEY_REASON);
                    } else {
                        obj11 = null;
                    }
                    if (obj11 instanceof StreamRemoveReason) {
                        streamRemoveReason = (StreamRemoveReason) obj11;
                    } else {
                        streamRemoveReason = null;
                    }
                    IRTCRoomEventHandlerEx iRTCRoomEventHandlerEx2 = this.LJFF;
                    if (iRTCRoomEventHandlerEx2 != null) {
                        iRTCRoomEventHandlerEx2.onUserUnpublishStream(remoteStreamKey2, mediaStreamType2, streamRemoveReason);
                    }
                    if (remoteStreamKey2 != null) {
                        streamIndex4 = remoteStreamKey2.getStreamIndex();
                    }
                    if (streamIndex4 == StreamIndex.STREAM_INDEX_MAIN) {
                        AbstractC641380Oyz abstractC641380Oyz = this.LIZLLL;
                        if (abstractC641380Oyz != null) {
                            abstractC641380Oyz.LJIIIIZZ(remoteStreamKey2.getUserId(), mediaStreamType2, streamRemoveReason);
                        }
                        String userId = remoteStreamKey2.getUserId();
                        if (mediaStreamType2 != null) {
                            int i = C642320P1f.LIZJ[mediaStreamType2.ordinal()];
                            if (i != 1) {
                                if (i != 2) {
                                    if (i == 3) {
                                        InterfaceC316300CLh interfaceC316300CLh = this.LIZJ;
                                        if (interfaceC316300CLh != null) {
                                            interfaceC316300CLh.LJJLJLI(this.LIZIZ, 16, 0L, userId, Boolean.TRUE);
                                        }
                                        InterfaceC316300CLh interfaceC316300CLh2 = this.LIZJ;
                                        if (interfaceC316300CLh2 != null) {
                                            interfaceC316300CLh2.LJJLJLI(this.LIZIZ, 15, 0L, userId, Boolean.TRUE);
                                            break;
                                        }
                                    }
                                } else {
                                    InterfaceC316300CLh interfaceC316300CLh3 = this.LIZJ;
                                    if (interfaceC316300CLh3 != null) {
                                        interfaceC316300CLh3.LJJLJLI(this.LIZIZ, 15, 0L, userId, Boolean.TRUE);
                                        break;
                                    }
                                }
                            } else {
                                InterfaceC316300CLh interfaceC316300CLh4 = this.LIZJ;
                                if (interfaceC316300CLh4 != null) {
                                    interfaceC316300CLh4.LJJLJLI(this.LIZIZ, 16, 0L, userId, Boolean.TRUE);
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
            case 1613378754:
                if (str3.equals("onStreamStateChanged")) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("ON_STREAM_STATE_CHANGED ");
                    sb3.append(event.LIZJ);
                    C0P9S.LIZ("RTCRoomEventHandler", StringBuilderCache.release(sb3));
                    HashMap<String, Object> map4 = event.LIZJ;
                    if (map4 != null) {
                        obj6 = map4.get("streamKey");
                    } else {
                        obj6 = null;
                    }
                    if (obj6 instanceof StreamKey) {
                        streamKey = (StreamKey) obj6;
                    } else {
                        streamKey = null;
                    }
                    HashMap<String, Object> map5 = event.LIZJ;
                    if (map5 != null) {
                        obj7 = map5.get("state");
                    } else {
                        obj7 = null;
                    }
                    Intrinsics.checkNotNull(obj7, "null cannot be cast to non-null type kotlin.Int");
                    int iIntValue2 = ((Integer) obj7).intValue();
                    HashMap<String, Object> map6 = event.LIZJ;
                    if (map6 != null) {
                        obj8 = map6.get("extraInfo");
                    } else {
                        obj8 = null;
                    }
                    if (obj8 instanceof String) {
                        str5 = (String) obj8;
                    }
                    IRTCRoomEventHandlerEx iRTCRoomEventHandlerEx3 = this.LJFF;
                    if (iRTCRoomEventHandlerEx3 != null) {
                        iRTCRoomEventHandlerEx3.onStreamStateChanged(streamKey, iIntValue2, str5);
                        break;
                    }
                }
                break;
            case 1828836371:
                if (str3.equals("onStreamPublishSuccess")) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("ON_STREAM_PUBLISH_SUCCESS ");
                    sb4.append(event.LIZJ);
                    C0P9S.LIZ("RTCRoomEventHandler", StringBuilderCache.release(sb4));
                    HashMap<String, Object> map7 = event.LIZJ;
                    if (map7 != null) {
                        obj4 = map7.get("uid");
                    } else {
                        obj4 = null;
                    }
                    if ((obj4 instanceof String) && (str = (String) obj4) != null) {
                        str4 = str;
                    }
                    HashMap<String, Object> map8 = event.LIZJ;
                    if (map8 != null) {
                        obj5 = map8.get("streamIndex");
                    } else {
                        obj5 = null;
                    }
                    if (obj5 instanceof StreamIndex) {
                        streamIndex = (StreamIndex) obj5;
                    } else {
                        streamIndex = null;
                    }
                    HashMap<String, Object> map9 = event.LIZJ;
                    if (map9 != null) {
                        obj12 = map9.get("isScreen");
                    }
                    Intrinsics.checkNotNull(obj12, "null cannot be cast to non-null type kotlin.Boolean");
                    boolean zBooleanValue = ((Boolean) obj12).booleanValue();
                    IRTCRoomEventHandlerEx iRTCRoomEventHandlerEx4 = this.LJFF;
                    if (iRTCRoomEventHandlerEx4 != null) {
                        iRTCRoomEventHandlerEx4.onStreamPublishSuccess(str4, streamIndex, zBooleanValue);
                    }
                    AbstractC641380Oyz abstractC641380Oyz2 = this.LIZLLL;
                    if (abstractC641380Oyz2 != null) {
                        abstractC641380Oyz2.LJ();
                    }
                    InterfaceC316300CLh interfaceC316300CLh5 = this.LIZJ;
                    if (interfaceC316300CLh5 != null) {
                        interfaceC316300CLh5.LJJLJLI(this.LIZIZ, 105, 0L, str4);
                        break;
                    }
                }
                break;
            case 1886872389:
                if (str3.equals("onUserPublishStream")) {
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("ON_USER_PUBLISH_STREAM ");
                    sb5.append(event.LIZJ);
                    C0P9S.LIZ("RTCRoomEventHandler", StringBuilderCache.release(sb5));
                    HashMap<String, Object> map10 = event.LIZJ;
                    if (map10 != null) {
                        obj = map10.get("streamKey");
                    } else {
                        obj = null;
                    }
                    if (obj instanceof RemoteStreamKey) {
                        remoteStreamKey = (RemoteStreamKey) obj;
                    } else {
                        remoteStreamKey = null;
                    }
                    HashMap<String, Object> map11 = event.LIZJ;
                    if (map11 != null) {
                        obj2 = map11.get("type");
                    } else {
                        obj2 = null;
                    }
                    if (obj2 instanceof MediaStreamType) {
                        mediaStreamType = (MediaStreamType) obj2;
                    } else {
                        mediaStreamType = null;
                    }
                    HashMap<String, Object> map12 = event.LIZJ;
                    if (map12 != null) {
                        obj3 = map12.get("isScreen");
                    } else {
                        obj3 = null;
                    }
                    Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                    boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
                    IRTCRoomEventHandlerEx iRTCRoomEventHandlerEx5 = this.LJFF;
                    if (iRTCRoomEventHandlerEx5 != null) {
                        iRTCRoomEventHandlerEx5.onUserPublishStream(remoteStreamKey, zBooleanValue2, mediaStreamType);
                    }
                    if (remoteStreamKey != null) {
                        streamIndex3 = remoteStreamKey.getStreamIndex();
                    }
                    if (streamIndex3 == StreamIndex.STREAM_INDEX_MAIN) {
                        AbstractC641380Oyz abstractC641380Oyz3 = this.LIZLLL;
                        if (abstractC641380Oyz3 != null) {
                            abstractC641380Oyz3.LJII(remoteStreamKey.getUserId(), mediaStreamType);
                        }
                        String userId2 = remoteStreamKey.getUserId();
                        if (mediaStreamType != null) {
                            int i2 = C642320P1f.LIZJ[mediaStreamType.ordinal()];
                            if (i2 != 1) {
                                if (i2 != 2) {
                                    if (i2 == 3) {
                                        InterfaceC316300CLh interfaceC316300CLh6 = this.LIZJ;
                                        if (interfaceC316300CLh6 != null) {
                                            interfaceC316300CLh6.LJJLJLI(this.LIZIZ, 16, 0L, userId2, Boolean.FALSE);
                                        }
                                        InterfaceC316300CLh interfaceC316300CLh7 = this.LIZJ;
                                        if (interfaceC316300CLh7 != null) {
                                            interfaceC316300CLh7.LJJLJLI(this.LIZIZ, 15, 0L, userId2, Boolean.FALSE);
                                            break;
                                        }
                                    }
                                } else {
                                    InterfaceC316300CLh interfaceC316300CLh8 = this.LIZJ;
                                    if (interfaceC316300CLh8 != null) {
                                        interfaceC316300CLh8.LJJLJLI(this.LIZIZ, 15, 0L, userId2, Boolean.FALSE);
                                        break;
                                    }
                                }
                            } else {
                                InterfaceC316300CLh interfaceC316300CLh9 = this.LIZJ;
                                if (interfaceC316300CLh9 != null) {
                                    interfaceC316300CLh9.LJJLJLI(this.LIZIZ, 16, 0L, userId2, Boolean.FALSE);
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
        }
    }
}
