package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.component.api.multilink.dynamiclink.MultiLinkHybLinkCallScene;
import com.bytedance.android.live.liveinteract.component.api.multilink.dynamiclink.MultiLinkHybMediaChangeAction;
import com.bytedance.android.live.liveinteract.linkpanel.util.LinkPanelUtilKt;
import com.bytedance.android.live.livelink.api.multilink.media.ILinkMediaManager;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livelinksdk.Client;
import com.bytedance.android.livelinksdk.model.Config;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.avframework.livestreamv2.core.LiveCore;
import com.ss.bytertc.engine.RTCRoomConfig;
import com.ss.bytertc.engine.RTCRoomEx;
import com.ss.bytertc.engine.data.StreamIndex;
import com.ss.bytertc.engine.type.MediaStreamType;
import com.ss.bytertc.engine.type.RoomProfile;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.ALambdaS488S0200000_15;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PA2, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PA2 extends C0PA6 {
    public static final C0PA2 LIZIZ = new C0PA2();

    public static void LIZ(LiveCore liveCore) {
        if (HeliosOptimize.shouldSkip(9200026, liveCore)) {
            liveCore.resume();
            return;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(9200026, liveCore, objArr)) {
            liveCore.resume();
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()V");
        extraInfo.setHashTokenValue(-886350832);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(9200026, "com/ss/avframework/livestreamv2/core/LiveCore", "resume", liveCore, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        liveCore.resume();
    }

    public static void LIZIZ(LiveCore liveCore) {
        if (HeliosOptimize.shouldSkip(9200027, liveCore)) {
            liveCore.stop();
            return;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(9200027, liveCore, objArr)) {
            liveCore.stop();
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()V");
        extraInfo.setHashTokenValue(-886350832);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(9200027, "com/ss/avframework/livestreamv2/core/LiveCore", "stop", liveCore, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        liveCore.stop();
    }

    public static void LIZLLL(JsonObject jsonObject, C0C8G c0c8g) {
        Boolean boolValueOf;
        C0CBI c0cbiLJLJLJ;
        Client client;
        JsonElement jsonElement = jsonObject.get("is_single_view_mode");
        if (jsonElement != null) {
            boolValueOf = Boolean.valueOf(jsonElement.getAsBoolean());
        } else {
            boolValueOf = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("routeMediaChangeCall ");
        sb.append(MultiLinkHybMediaChangeAction.RtcSetSingleViewMode);
        sb.append(" mode=");
        sb.append(boolValueOf);
        ALogger.i("HybLinkManager-MediaChangeRoute", StringBuilderCache.release(sb));
        if (boolValueOf != null && c0c8g != null && (c0cbiLJLJLJ = c0c8g.LJLJLJ()) != null && (client = c0cbiLJLJLJ.getClient()) != null) {
            client.LLIIIILZ(Intrinsics.areEqual(boolValueOf, Boolean.TRUE));
        }
    }

    public static void LJFF(JsonObject jsonObject, C0C8G c0c8g) {
        Integer numValueOf;
        Config.MixStreamType mixStreamType;
        C0CBI c0cbiLJLJLJ;
        Client client;
        JsonElement jsonElement = jsonObject.get("mix_type");
        if (jsonElement != null) {
            numValueOf = Integer.valueOf(jsonElement.getAsInt());
        } else {
            numValueOf = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("routeMediaChangeCall ");
        sb.append(MultiLinkHybMediaChangeAction.RtcSwitchStreamMixType);
        sb.append(" mixTpe=");
        sb.append(numValueOf);
        ALogger.i("HybLinkManager-MediaChangeRoute", StringBuilderCache.release(sb));
        if (numValueOf != null) {
            int iIntValue = numValueOf.intValue();
            if (iIntValue != 0) {
                if (iIntValue != 1) {
                    if (iIntValue != 2) {
                        if (iIntValue != 3) {
                            mixStreamType = Config.MixStreamType.NONE;
                        } else {
                            mixStreamType = Config.MixStreamType.RTC_CLIENT_MIX;
                        }
                    } else {
                        mixStreamType = Config.MixStreamType.CLIENT_MIX;
                    }
                } else {
                    mixStreamType = Config.MixStreamType.SERVER_MIX;
                }
            } else {
                mixStreamType = Config.MixStreamType.NONE;
            }
            if (c0c8g != null && (c0cbiLJLJLJ = c0c8g.LJLJLJ()) != null && (client = c0cbiLJLJLJ.getClient()) != null) {
                client.LLLFZ(mixStreamType);
            }
        }
    }

    public static void LJII(JsonObject jsonObject, C0C8G c0c8g) {
        String asString;
        C0CBI c0cbiLJLJLJ;
        try {
            JsonElement jsonElement = jsonObject.get("rtc_ext_info");
            if (jsonElement != null) {
                asString = jsonElement.getAsString();
            } else {
                asString = null;
            }
            ALogger.i("HybLinkManager-MediaChangeRoute", "routeMediaChangeCall handleUpdateRtcExtInfo, rtcExtInfo=" + asString);
            if (c0c8g != null && (c0cbiLJLJLJ = c0c8g.LJLJLJ()) != null) {
                c0cbiLJLJLJ.LJIIIIZZ(asString);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.man.dy.upd.mul4", "handleUpdateRtcExtInfo", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.e("HybLinkManager-MediaChangeRoute", "routeMediaChangeCall " + MultiLinkHybMediaChangeAction.RtcUpdateRtcExtInfo + " exception=" + e.getMessage());
        }
    }

    public static void LIZJ(JsonObject jsonObject, C0C8G c0c8g) {
        String asString;
        JsonObject asJsonObject;
        Integer numValueOf;
        boolean z;
        Client.RtcBusinessType rtcBusinessType;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        C0CBI c0cbiLJLJLJ;
        Client client;
        JsonElement jsonElement = jsonObject.get("sub_rtc_ext_info");
        Integer numValueOf2 = null;
        if (jsonElement != null) {
            asString = jsonElement.getAsString();
        } else {
            asString = null;
        }
        JsonElement jsonElement2 = jsonObject.get("rtc_room_config");
        if (jsonElement2 != null) {
            asJsonObject = jsonElement2.getAsJsonObject();
        } else {
            asJsonObject = null;
        }
        JsonElement jsonElement3 = jsonObject.get("business_type");
        if (jsonElement3 != null) {
            numValueOf = Integer.valueOf(jsonElement3.getAsInt());
        } else {
            numValueOf = null;
        }
        JsonElement jsonElement4 = jsonObject.get("visibility");
        if (jsonElement4 != null && jsonElement4.getAsBoolean()) {
            z = true;
        } else {
            z = false;
        }
        C641780Ozd c641780OzdLIZ = C642000Ozz.LIZ(asString);
        Client.RtcBusinessType[] rtcBusinessTypeArrValues = Client.RtcBusinessType.values();
        int length = rtcBusinessTypeArrValues.length;
        int i = 0;
        while (true) {
            if (i < length) {
                rtcBusinessType = rtcBusinessTypeArrValues[i];
                int iOrdinal = rtcBusinessType.ordinal();
                if (numValueOf != null && iOrdinal == numValueOf.intValue()) {
                    break;
                } else {
                    i++;
                }
            } else {
                rtcBusinessType = null;
                break;
            }
        }
        if (asJsonObject != null) {
            JsonElement jsonElement5 = asJsonObject.get("profile");
            if (jsonElement5 != null) {
                numValueOf2 = Integer.valueOf(jsonElement5.getAsInt());
            }
            JsonElement jsonElement6 = asJsonObject.get("isPublishAudio");
            if (jsonElement6 != null && jsonElement6.getAsBoolean()) {
                z2 = true;
            } else {
                z2 = false;
            }
            JsonElement jsonElement7 = asJsonObject.get("isPublishVideo");
            if (jsonElement7 != null && jsonElement7.getAsBoolean()) {
                z3 = true;
            } else {
                z3 = false;
            }
            JsonElement jsonElement8 = asJsonObject.get("isAutoSubscribeAudio");
            if (jsonElement8 != null && jsonElement8.getAsBoolean()) {
                z4 = true;
            } else {
                z4 = false;
            }
            JsonElement jsonElement9 = asJsonObject.get("isAutoSubscribeVideo");
            if (jsonElement9 != null && jsonElement9.getAsBoolean()) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (numValueOf2 != null) {
                RTCRoomConfig rTCRoomConfig = new RTCRoomConfig(RoomProfile.fromId(numValueOf2.intValue()), z2, z3, z4, z5);
                if (c0c8g != null && (c0cbiLJLJLJ = c0c8g.LJLJLJ()) != null && (client = c0cbiLJLJLJ.getClient()) != null) {
                    client.LLJJJIL(rTCRoomConfig, c641780OzdLIZ, null, null, rtcBusinessType, z);
                }
            }
        }
    }

    public static void LJ(JsonObject jsonObject, C0C8G c0c8g) {
        String asString;
        Integer numValueOf;
        Integer numValueOf2;
        C0CBI c0cbiLJLJLJ;
        Client client;
        RTCRoomEx rTCRoomExLLL;
        JsonElement jsonElement = jsonObject.get("uid");
        StreamIndex streamIndex = null;
        if (jsonElement != null) {
            asString = jsonElement.getAsString();
        } else {
            asString = null;
        }
        JsonElement jsonElement2 = jsonObject.get("stream_index");
        if (jsonElement2 != null) {
            numValueOf = Integer.valueOf(jsonElement2.getAsInt());
        } else {
            numValueOf = null;
        }
        JsonElement jsonElement3 = jsonObject.get("media_stream_type");
        if (jsonElement3 != null) {
            numValueOf2 = Integer.valueOf(jsonElement3.getAsInt());
        } else {
            numValueOf2 = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleSubscribeExRoomStream, interactId=");
        sb.append(asString);
        sb.append(", streamIndex=");
        sb.append(numValueOf);
        sb.append(", mediaStreamType=");
        sb.append(numValueOf2);
        ALogger.i("HybLinkManager-MediaChangeRoute", StringBuilderCache.release(sb));
        if (asString != null && numValueOf != null && numValueOf2 != null) {
            StreamIndex[] streamIndexArrValues = StreamIndex.values();
            int length = streamIndexArrValues.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                StreamIndex streamIndex2 = streamIndexArrValues[i];
                if (streamIndex2.value() == numValueOf.intValue()) {
                    streamIndex = streamIndex2;
                    break;
                }
                i++;
            }
            MediaStreamType mediaStreamTypeValueOf = MediaStreamType.valueOf(numValueOf2.intValue());
            if (streamIndex != null && c0c8g != null && (c0cbiLJLJLJ = c0c8g.LJLJLJ()) != null && (client = c0cbiLJLJLJ.getClient()) != null && (rTCRoomExLLL = client.LLL()) != null) {
                rTCRoomExLLL.subscribeStream(asString, streamIndex, mediaStreamTypeValueOf);
            }
        }
    }

    public static void LJI(JsonObject jsonObject, C0C8G c0c8g) {
        String asString;
        Integer numValueOf;
        Integer numValueOf2;
        C0CBI c0cbiLJLJLJ;
        Client client;
        RTCRoomEx rTCRoomExLLL;
        JsonElement jsonElement = jsonObject.get("uid");
        StreamIndex streamIndex = null;
        if (jsonElement != null) {
            asString = jsonElement.getAsString();
        } else {
            asString = null;
        }
        JsonElement jsonElement2 = jsonObject.get("stream_index");
        if (jsonElement2 != null) {
            numValueOf = Integer.valueOf(jsonElement2.getAsInt());
        } else {
            numValueOf = null;
        }
        JsonElement jsonElement3 = jsonObject.get("media_stream_type");
        if (jsonElement3 != null) {
            numValueOf2 = Integer.valueOf(jsonElement3.getAsInt());
        } else {
            numValueOf2 = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleUnSubscribeExRoomStream, interactId=");
        sb.append(asString);
        sb.append(", streamIndex=");
        sb.append(numValueOf);
        sb.append(", mediaStreamType=");
        sb.append(numValueOf2);
        ALogger.i("HybLinkManager-MediaChangeRoute", StringBuilderCache.release(sb));
        if (asString != null && numValueOf != null && numValueOf2 != null) {
            StreamIndex[] streamIndexArrValues = StreamIndex.values();
            int length = streamIndexArrValues.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                StreamIndex streamIndex2 = streamIndexArrValues[i];
                if (streamIndex2.value() == numValueOf.intValue()) {
                    streamIndex = streamIndex2;
                    break;
                }
                i++;
            }
            MediaStreamType mediaStreamTypeValueOf = MediaStreamType.valueOf(numValueOf2.intValue());
            if (streamIndex != null && c0c8g != null && (c0cbiLJLJLJ = c0c8g.LJLJLJ()) != null && (client = c0cbiLJLJLJ.getClient()) != null && (rTCRoomExLLL = client.LLL()) != null) {
                rTCRoomExLLL.unsubscribeStream(asString, streamIndex, mediaStreamTypeValueOf);
            }
        }
    }

    public final C0PC9 LJIIIIZZ(C0PC8 changeActionCall, C0C8G c0c8g) {
        boolean asBoolean;
        String asString;
        InterfaceC313400CAd interfaceC313400CAdMw;
        ILinkMediaManager iLinkMediaManagerLIZ;
        String asString2;
        C0CBI c0cbiLJLJLJ;
        Client client;
        String asString3;
        String asString4;
        C0CBI c0cbiLJLJLJ2;
        Client client2;
        String asString5;
        C0CBI c0cbiLJLJLJ3;
        Client client3;
        C0CBI c0cbiLJLJLJ4;
        Client client4;
        JsonObject asJsonObject;
        Set<Map.Entry<String, JsonElement>> setEntrySet;
        C0CBI c0cbiLJLJLJ5;
        Client client5;
        JsonObject asJsonObject2;
        Set<Map.Entry<String, JsonElement>> setEntrySet2;
        boolean asBoolean2;
        boolean asBoolean3;
        String asString6;
        boolean asBoolean4;
        String asString7;
        String asString8;
        boolean asBoolean5;
        C0CBI c0cbiLJLJLJ6;
        Client client6;
        String asString9;
        boolean asBoolean6;
        String asString10;
        C0CBI c0cbiLJLJLJ7;
        Client client7;
        boolean asBoolean7;
        C0CBI c0cbiLJLJLJ8;
        Client client8;
        boolean asBoolean8;
        String asString11;
        C0CBI c0cbiLJLJLJ9;
        Client client9;
        C0CBI c0cbiLJLJLJ10;
        Client client10;
        C0CBI c0cbiLJLJLJ11;
        Client client11;
        C0CBI c0cbiLJLJLJ12;
        Client client12;
        C0CBI c0cbiLJLJLJ13;
        Client client13;
        C0CBI c0cbiLJLJLJ14;
        Client client14;
        InterfaceC313400CAd interfaceC313400CAdMw2;
        ILinkMediaManager iLinkMediaManagerLIZ2;
        InterfaceC316240CLb interfaceC316240CLbLLILIL;
        LiveCore liveCore;
        InterfaceC313400CAd interfaceC313400CAdMw3;
        ILinkMediaManager iLinkMediaManagerLIZ3;
        InterfaceC316240CLb interfaceC316240CLbLLILIL2;
        LiveCore liveCore2;
        Intrinsics.checkNotNullParameter(changeActionCall, "changeActionCall");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("routeMediaChangeCall, callScene=");
        sb.append(changeActionCall.LIZ());
        sb.append(" changeAction=");
        sb.append(changeActionCall.LIZIZ());
        ALogger.d("HybLinkManager-MediaChangeRoute", StringBuilderCache.release(sb));
        MultiLinkHybLinkCallScene multiLinkHybLinkCallSceneLIZ = changeActionCall.LIZ();
        MultiLinkHybLinkCallScene multiLinkHybLinkCallScene = MultiLinkHybLinkCallScene.MediaControl;
        if (multiLinkHybLinkCallSceneLIZ != multiLinkHybLinkCallScene && !(changeActionCall.LIZIZ() instanceof MultiLinkHybMediaChangeAction)) {
            ALogger.i("HybLinkManager-MediaChangeRoute", "routeMediaChangeCall but not match");
            return null;
        }
        JsonObject jsonObject = new JsonObject();
        JsonObject jsonObjectLIZJ = changeActionCall.LIZJ();
        C0PC6 c0pc6LIZIZ = changeActionCall.LIZIZ();
        MultiLinkHybMediaChangeAction multiLinkHybMediaChangeAction = MultiLinkHybMediaChangeAction.LiveCoreStopPlay;
        if (c0pc6LIZIZ == multiLinkHybMediaChangeAction) {
            if (c0c8g != null && (interfaceC313400CAdMw3 = c0c8g.mw()) != null && (iLinkMediaManagerLIZ3 = interfaceC313400CAdMw3.LIZ()) != null && (interfaceC316240CLbLLILIL2 = iLinkMediaManagerLIZ3.LLILIL()) != null && (liveCore2 = interfaceC316240CLbLLILIL2.getLiveCore()) != null) {
                LIZIZ(liveCore2);
            }
            return new C0PC9(true, multiLinkHybLinkCallScene, multiLinkHybMediaChangeAction, jsonObject);
        }
        MultiLinkHybMediaChangeAction multiLinkHybMediaChangeAction2 = MultiLinkHybMediaChangeAction.LiveCoreResumePlay;
        if (c0pc6LIZIZ == multiLinkHybMediaChangeAction2) {
            if (c0c8g != null && (interfaceC313400CAdMw2 = c0c8g.mw()) != null && (iLinkMediaManagerLIZ2 = interfaceC313400CAdMw2.LIZ()) != null && (interfaceC316240CLbLLILIL = iLinkMediaManagerLIZ2.LLILIL()) != null && (liveCore = interfaceC316240CLbLLILIL.getLiveCore()) != null) {
                LIZ(liveCore);
            }
            return new C0PC9(true, multiLinkHybLinkCallScene, multiLinkHybMediaChangeAction2, jsonObject);
        }
        if (c0pc6LIZIZ == MultiLinkHybMediaChangeAction.RtcSetLocalUserVisibility) {
            try {
                if (jsonObjectLIZJ.has("visibility")) {
                    JsonElement jsonElement = jsonObjectLIZJ.get("visibility");
                    if (jsonElement != null) {
                        asBoolean = jsonElement.getAsBoolean();
                    } else {
                        asBoolean = false;
                    }
                    JsonElement jsonElement2 = jsonObjectLIZJ.get("source");
                    if (jsonElement2 == null || (asString = jsonElement2.getAsString()) == null) {
                        asString = "";
                    }
                    if (c0c8g != null && (interfaceC313400CAdMw = c0c8g.mw()) != null && (iLinkMediaManagerLIZ = interfaceC313400CAdMw.LIZ()) != null) {
                        iLinkMediaManagerLIZ.LLF(asString, asBoolean);
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.man.dy.upd.mul4", "roumedchacal", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("routeMediaChangeCall ");
                sb2.append(MultiLinkHybMediaChangeAction.RtcSetLocalUserVisibility);
                sb2.append(" exception=");
                sb2.append(e.getMessage());
                ALogger.e("HybLinkManager-MediaChangeRoute", StringBuilderCache.release(sb2));
            }
            return new C0PC9(true, MultiLinkHybLinkCallScene.MediaControl, MultiLinkHybMediaChangeAction.RtcSetLocalUserVisibility, jsonObject);
        }
        if (c0pc6LIZIZ == MultiLinkHybMediaChangeAction.RtcUpdateToken) {
            try {
                if (jsonObjectLIZJ.has("token")) {
                    JsonElement jsonElement3 = jsonObjectLIZJ.get("token");
                    if (jsonElement3 == null || (asString2 = jsonElement3.getAsString()) == null) {
                        asString2 = "";
                    }
                    if (c0c8g != null && (c0cbiLJLJLJ = c0c8g.LJLJLJ()) != null && (client = c0cbiLJLJLJ.getClient()) != null) {
                        client.LJIIIIZZ(asString2);
                    }
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.l.liv1.man.dy.upd.mul4", "roumedchacal", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("routeMediaChangeCall ");
                sb3.append(MultiLinkHybMediaChangeAction.RtcUpdateToken);
                sb3.append(" exception=");
                sb3.append(e2.getMessage());
                ALogger.e("HybLinkManager-MediaChangeRoute", StringBuilderCache.release(sb3));
            }
            return new C0PC9(true, MultiLinkHybLinkCallScene.MediaControl, MultiLinkHybMediaChangeAction.RtcUpdateToken, jsonObject);
        }
        if (c0pc6LIZIZ == MultiLinkHybMediaChangeAction.RtcSendTextMessageToUser) {
            try {
                if (jsonObjectLIZJ.has("to_rtc_uid") && jsonObjectLIZJ.has("msg")) {
                    JsonElement jsonElement4 = jsonObjectLIZJ.get("to_rtc_uid");
                    if (jsonElement4 == null || (asString3 = jsonElement4.getAsString()) == null) {
                        asString3 = "";
                    }
                    JsonElement jsonElement5 = jsonObjectLIZJ.get("msg");
                    if (jsonElement5 == null || (asString4 = jsonElement5.getAsString()) == null) {
                        asString4 = "";
                    }
                    if (c0c8g != null && (c0cbiLJLJLJ2 = c0c8g.LJLJLJ()) != null && (client2 = c0cbiLJLJLJ2.getClient()) != null) {
                        client2.LLIIJLIL(asString3, asString4);
                    }
                }
            } catch (Exception e3) {
                CatcherTrace.reportThrowable(e3, "c.b.a.l.liv1.man.dy.upd.mul4", "roumedchacal", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("routeMediaChangeCall ");
                sb4.append(MultiLinkHybMediaChangeAction.RtcSendTextMessageToUser);
                sb4.append(" exception=");
                sb4.append(e3.getMessage());
                ALogger.e("HybLinkManager-MediaChangeRoute", StringBuilderCache.release(sb4));
            }
            return new C0PC9(false, MultiLinkHybLinkCallScene.MediaControl, MultiLinkHybMediaChangeAction.RtcSendTextMessageToUser, jsonObject);
        }
        if (c0pc6LIZIZ == MultiLinkHybMediaChangeAction.RtcSendRoomTextMessage) {
            try {
                if (jsonObjectLIZJ.has("msg")) {
                    JsonElement jsonElement6 = jsonObjectLIZJ.get("msg");
                    if (jsonElement6 == null || (asString5 = jsonElement6.getAsString()) == null) {
                        asString5 = "";
                    }
                    if (c0c8g != null && (c0cbiLJLJLJ3 = c0c8g.LJLJLJ()) != null && (client3 = c0cbiLJLJLJ3.getClient()) != null) {
                        client3.LIZ(asString5);
                    }
                }
            } catch (Exception e4) {
                CatcherTrace.reportThrowable(e4, "c.b.a.l.liv1.man.dy.upd.mul4", "roumedchacal", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("routeMediaChangeCall ");
                sb5.append(MultiLinkHybMediaChangeAction.RtcSendRoomTextMessage);
                sb5.append(" exception=");
                sb5.append(e4.getMessage());
                ALogger.e("HybLinkManager-MediaChangeRoute", StringBuilderCache.release(sb5));
            }
            return new C0PC9(false, MultiLinkHybLinkCallScene.MediaControl, MultiLinkHybMediaChangeAction.RtcSendRoomTextMessage, jsonObject);
        }
        if (c0pc6LIZIZ != MultiLinkHybMediaChangeAction.RtcSendBinaryMessageToUser && c0pc6LIZIZ != MultiLinkHybMediaChangeAction.RtcSendRoomBinaryMessage) {
            if (c0pc6LIZIZ == MultiLinkHybMediaChangeAction.RtcStartForwardStreamToOtherRooms) {
                try {
                    if (jsonObjectLIZJ.has("room_list")) {
                        ArrayList arrayList = new ArrayList();
                        JsonElement jsonElement7 = jsonObjectLIZJ.get("room_list");
                        if (jsonElement7 != null && (asJsonObject = jsonElement7.getAsJsonObject()) != null && (setEntrySet = asJsonObject.entrySet()) != null) {
                            Iterator<T> it = setEntrySet.iterator();
                            while (it.hasNext()) {
                                Map.Entry entry = (Map.Entry) it.next();
                                arrayList.add(new C641940Ozt((String) entry.getKey(), ((JsonElement) entry.getValue()).getAsString()));
                            }
                        }
                        if (c0c8g != null && (c0cbiLJLJLJ4 = c0c8g.LJLJLJ()) != null && (client4 = c0cbiLJLJLJ4.getClient()) != null) {
                            client4.LLJJJJ(arrayList);
                        }
                    }
                } catch (Exception e5) {
                    CatcherTrace.reportThrowable(e5, "c.b.a.l.liv1.man.dy.upd.mul4", "roumedchacal", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("routeMediaChangeCall ");
                    sb6.append(MultiLinkHybMediaChangeAction.RtcStartForwardStreamToOtherRooms);
                    sb6.append(" exception=");
                    sb6.append(e5.getMessage());
                    ALogger.e("HybLinkManager-MediaChangeRoute", StringBuilderCache.release(sb6));
                }
                return new C0PC9(false, MultiLinkHybLinkCallScene.MediaControl, MultiLinkHybMediaChangeAction.RtcStartForwardStreamToOtherRooms, jsonObject);
            }
            if (c0pc6LIZIZ == MultiLinkHybMediaChangeAction.RtcUpdateForwardStreamToOtherRoomsConfig) {
                try {
                    if (jsonObjectLIZJ.has("room_list")) {
                        ArrayList arrayList2 = new ArrayList();
                        JsonElement jsonElement8 = jsonObjectLIZJ.get("room_list");
                        if (jsonElement8 != null && (asJsonObject2 = jsonElement8.getAsJsonObject()) != null && (setEntrySet2 = asJsonObject2.entrySet()) != null) {
                            Iterator<T> it2 = setEntrySet2.iterator();
                            while (it2.hasNext()) {
                                Map.Entry entry2 = (Map.Entry) it2.next();
                                arrayList2.add(new C641940Ozt((String) entry2.getKey(), ((JsonElement) entry2.getValue()).getAsString()));
                            }
                        }
                        if (c0c8g != null && (c0cbiLJLJLJ5 = c0c8g.LJLJLJ()) != null && (client5 = c0cbiLJLJLJ5.getClient()) != null) {
                            client5.LLLIIII(arrayList2);
                        }
                    }
                } catch (Exception e6) {
                    CatcherTrace.reportThrowable(e6, "c.b.a.l.liv1.man.dy.upd.mul4", "roumedchacal", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb7 = StringBuilderCache.get();
                    sb7.append("routeMediaChangeCall ");
                    sb7.append(MultiLinkHybMediaChangeAction.RtcUpdateForwardStreamToOtherRoomsConfig);
                    sb7.append(" exception=");
                    sb7.append(e6.getMessage());
                    ALogger.e("HybLinkManager-MediaChangeRoute", StringBuilderCache.release(sb7));
                }
                return new C0PC9(false, MultiLinkHybLinkCallScene.MediaControl, MultiLinkHybMediaChangeAction.RtcUpdateForwardStreamToOtherRoomsConfig, jsonObject);
            }
            MultiLinkHybMediaChangeAction multiLinkHybMediaChangeAction3 = MultiLinkHybMediaChangeAction.RtcStopForwardStreamToOtherRooms;
            if (c0pc6LIZIZ == multiLinkHybMediaChangeAction3) {
                if (c0c8g != null && (c0cbiLJLJLJ14 = c0c8g.LJLJLJ()) != null && (client14 = c0cbiLJLJLJ14.getClient()) != null) {
                    client14.LJJLIIIJJIZ();
                }
                return new C0PC9(false, multiLinkHybLinkCallScene, multiLinkHybMediaChangeAction3, jsonObject);
            }
            MultiLinkHybMediaChangeAction multiLinkHybMediaChangeAction4 = MultiLinkHybMediaChangeAction.RtcPauseForwardStreamToOtherRooms;
            if (c0pc6LIZIZ == multiLinkHybMediaChangeAction4) {
                if (c0c8g != null && (c0cbiLJLJLJ13 = c0c8g.LJLJLJ()) != null && (client13 = c0cbiLJLJLJ13.getClient()) != null) {
                    client13.LLFZ();
                }
                return new C0PC9(false, multiLinkHybLinkCallScene, multiLinkHybMediaChangeAction4, jsonObject);
            }
            MultiLinkHybMediaChangeAction multiLinkHybMediaChangeAction5 = MultiLinkHybMediaChangeAction.RtcResumeForwardStreamToOtherRooms;
            if (c0pc6LIZIZ == multiLinkHybMediaChangeAction5) {
                if (c0c8g != null && (c0cbiLJLJLJ12 = c0c8g.LJLJLJ()) != null && (client12 = c0cbiLJLJLJ12.getClient()) != null) {
                    client12.LLILIL();
                }
                return new C0PC9(false, multiLinkHybLinkCallScene, multiLinkHybMediaChangeAction5, jsonObject);
            }
            if (c0pc6LIZIZ != MultiLinkHybMediaChangeAction.MuteLocalVideo) {
                if (c0pc6LIZIZ == MultiLinkHybMediaChangeAction.MuteLocalAudio) {
                    try {
                        if (jsonObjectLIZJ.has("mute_enable")) {
                            JsonElement jsonElement9 = jsonObjectLIZJ.get("mute_enable");
                            if (jsonElement9 != null) {
                                asBoolean2 = jsonElement9.getAsBoolean();
                            } else {
                                asBoolean2 = false;
                            }
                            JsonElement jsonElement10 = jsonObjectLIZJ.get(MiPushCommandMessage.KEY_REASON);
                            if (jsonElement10 != null) {
                                jsonElement10.getAsString();
                            }
                            IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
                            if (iInteractService != null) {
                                iInteractService.handleLinkLynxPanelMuteAction(0, asBoolean2, true, false, LinkPanelUtilKt.LJJIJIL(), "");
                            }
                        }
                    } catch (Exception e7) {
                        CatcherTrace.reportThrowable(e7, "c.b.a.l.liv1.man.dy.upd.mul4", "roumedchacal", "java/lang/Exception", ProfileManager.VERSION);
                        StringBuilder sb8 = StringBuilderCache.get();
                        sb8.append("routeMediaChangeCall ");
                        sb8.append(MultiLinkHybMediaChangeAction.MuteLocalAudio);
                        sb8.append(" exception=");
                        sb8.append(e7.getMessage());
                        ALogger.e("HybLinkManager-MediaChangeRoute", StringBuilderCache.release(sb8));
                    }
                    return new C0PC9(false, MultiLinkHybLinkCallScene.MediaControl, MultiLinkHybMediaChangeAction.MuteLocalAudio, jsonObject);
                }
                if (c0pc6LIZIZ != MultiLinkHybMediaChangeAction.MuteOtherVideo) {
                    if (c0pc6LIZIZ == MultiLinkHybMediaChangeAction.MuteOtherAudio) {
                        try {
                            if (jsonObjectLIZJ.has("mute_enable") && jsonObjectLIZJ.has("uid")) {
                                JsonElement jsonElement11 = jsonObjectLIZJ.get("mute_enable");
                                if (jsonElement11 != null) {
                                    asBoolean3 = jsonElement11.getAsBoolean();
                                } else {
                                    asBoolean3 = false;
                                }
                                JsonElement jsonElement12 = jsonObjectLIZJ.get("uid");
                                if (jsonElement12 == null || (asString6 = jsonElement12.getAsString()) == null) {
                                    asString6 = "";
                                }
                                JsonElement jsonElement13 = jsonObjectLIZJ.get(MiPushCommandMessage.KEY_REASON);
                                if (jsonElement13 != null) {
                                    jsonElement13.getAsString();
                                }
                                IInteractService iInteractService2 = (IInteractService) ServiceManager.getService(IInteractService.class);
                                if (iInteractService2 != null) {
                                    iInteractService2.handleLinkLynxPanelMuteAction(0, asBoolean3, false, false, asString6, "");
                                }
                            }
                        } catch (Exception e8) {
                            CatcherTrace.reportThrowable(e8, "c.b.a.l.liv1.man.dy.upd.mul4", "roumedchacal", "java/lang/Exception", ProfileManager.VERSION);
                            StringBuilder sb9 = StringBuilderCache.get();
                            sb9.append("routeMediaChangeCall ");
                            sb9.append(MultiLinkHybMediaChangeAction.MuteOtherAudio);
                            sb9.append(" exception=");
                            sb9.append(e8.getMessage());
                            ALogger.e("HybLinkManager-MediaChangeRoute", StringBuilderCache.release(sb9));
                        }
                        return new C0PC9(false, MultiLinkHybLinkCallScene.MediaControl, MultiLinkHybMediaChangeAction.MuteOtherAudio, jsonObject);
                    }
                    if (c0pc6LIZIZ == MultiLinkHybMediaChangeAction.MuteOtherRoomAudio) {
                        try {
                            if (jsonObjectLIZJ.has("mute_enable") && jsonObjectLIZJ.has("other_room_id")) {
                                JsonElement jsonElement14 = jsonObjectLIZJ.get("mute_enable");
                                if (jsonElement14 != null) {
                                    asBoolean4 = jsonElement14.getAsBoolean();
                                } else {
                                    asBoolean4 = false;
                                }
                                JsonElement jsonElement15 = jsonObjectLIZJ.get("other_room_id");
                                if (jsonElement15 == null || (asString7 = jsonElement15.getAsString()) == null) {
                                    asString7 = "";
                                }
                                JsonElement jsonElement16 = jsonObjectLIZJ.get(MiPushCommandMessage.KEY_REASON);
                                if (jsonElement16 != null) {
                                    jsonElement16.getAsString();
                                }
                                IInteractService iInteractService3 = (IInteractService) ServiceManager.getService(IInteractService.class);
                                if (iInteractService3 != null) {
                                    iInteractService3.handleLinkLynxPanelMuteAction(0, asBoolean4, false, true, "", asString7);
                                }
                            }
                        } catch (Exception e9) {
                            CatcherTrace.reportThrowable(e9, "c.b.a.l.liv1.man.dy.upd.mul4", "roumedchacal", "java/lang/Exception", ProfileManager.VERSION);
                            StringBuilder sb10 = StringBuilderCache.get();
                            sb10.append("routeMediaChangeCall ");
                            sb10.append(MultiLinkHybMediaChangeAction.MuteOtherRoomAudio);
                            sb10.append(" exception=");
                            sb10.append(e9.getMessage());
                            ALogger.e("HybLinkManager-MediaChangeRoute", StringBuilderCache.release(sb10));
                        }
                        return new C0PC9(false, MultiLinkHybLinkCallScene.MediaControl, MultiLinkHybMediaChangeAction.MuteOtherRoomAudio, jsonObject);
                    }
                    if (c0pc6LIZIZ == MultiLinkHybMediaChangeAction.RtcSubscribeRemoteVideoStream) {
                        try {
                            if (jsonObjectLIZJ.has("subscribe_enable") && jsonObjectLIZJ.has("interact_id")) {
                                JsonElement jsonElement17 = jsonObjectLIZJ.get("interact_id");
                                if (jsonElement17 == null || (asString8 = jsonElement17.getAsString()) == null) {
                                    asString8 = "";
                                }
                                JsonElement jsonElement18 = jsonObjectLIZJ.get("subscribe_enable");
                                if (jsonElement18 != null) {
                                    asBoolean5 = jsonElement18.getAsBoolean();
                                } else {
                                    asBoolean5 = false;
                                }
                                if (c0c8g != null && (c0cbiLJLJLJ6 = c0c8g.LJLJLJ()) != null && (client6 = c0cbiLJLJLJ6.getClient()) != null) {
                                    client6.LJJLIIIJJI(asString8, asBoolean5);
                                }
                            }
                        } catch (Exception e10) {
                            CatcherTrace.reportThrowable(e10, "c.b.a.l.liv1.man.dy.upd.mul4", "roumedchacal", "java/lang/Exception", ProfileManager.VERSION);
                            StringBuilder sb11 = StringBuilderCache.get();
                            sb11.append("routeMediaChangeCall ");
                            sb11.append(MultiLinkHybMediaChangeAction.RtcSubscribeRemoteVideoStream);
                            sb11.append(" exception=");
                            sb11.append(e10.getMessage());
                            ALogger.e("HybLinkManager-MediaChangeRoute", StringBuilderCache.release(sb11));
                        }
                        return new C0PC9(false, MultiLinkHybLinkCallScene.MediaControl, MultiLinkHybMediaChangeAction.RtcSubscribeRemoteVideoStream, jsonObject);
                    }
                    if (c0pc6LIZIZ == MultiLinkHybMediaChangeAction.RtcSubscribeRemoteAudioStream) {
                        try {
                            if (jsonObjectLIZJ.has("mute_enable") && jsonObjectLIZJ.has("interact_id")) {
                                JsonElement jsonElement19 = jsonObjectLIZJ.get("interact_id");
                                if (jsonElement19 == null || (asString9 = jsonElement19.getAsString()) == null) {
                                    asString9 = "";
                                }
                                JsonElement jsonElement20 = jsonObjectLIZJ.get("mute_enable");
                                if (jsonElement20 != null) {
                                    asBoolean6 = jsonElement20.getAsBoolean();
                                } else {
                                    asBoolean6 = false;
                                }
                                JsonElement jsonElement21 = jsonObjectLIZJ.get(MiPushCommandMessage.KEY_REASON);
                                if (jsonElement21 == null || (asString10 = jsonElement21.getAsString()) == null) {
                                    asString10 = "";
                                }
                                if (c0c8g != null && (c0cbiLJLJLJ7 = c0c8g.LJLJLJ()) != null && (client7 = c0cbiLJLJLJ7.getClient()) != null) {
                                    client7.LJIIIZ(asString9, asBoolean6, asString10);
                                }
                            }
                        } catch (Exception e11) {
                            CatcherTrace.reportThrowable(e11, "c.b.a.l.liv1.man.dy.upd.mul4", "roumedchacal", "java/lang/Exception", ProfileManager.VERSION);
                            StringBuilder sb12 = StringBuilderCache.get();
                            sb12.append("routeMediaChangeCall ");
                            sb12.append(MultiLinkHybMediaChangeAction.RtcSubscribeRemoteAudioStream);
                            sb12.append(" exception=");
                            sb12.append(e11.getMessage());
                            ALogger.e("HybLinkManager-MediaChangeRoute", StringBuilderCache.release(sb12));
                        }
                        return new C0PC9(false, MultiLinkHybLinkCallScene.MediaControl, MultiLinkHybMediaChangeAction.RtcSubscribeRemoteAudioStream, jsonObject);
                    }
                    if (c0pc6LIZIZ == MultiLinkHybMediaChangeAction.RtcSubscribeAllRemoteVideoStreams) {
                        try {
                            if (jsonObjectLIZJ.has("subscribe_enable")) {
                                JsonElement jsonElement22 = jsonObjectLIZJ.get("subscribe_enable");
                                if (jsonElement22 != null) {
                                    asBoolean7 = jsonElement22.getAsBoolean();
                                } else {
                                    asBoolean7 = false;
                                }
                                if (c0c8g != null && (c0cbiLJLJLJ8 = c0c8g.LJLJLJ()) != null && (client8 = c0cbiLJLJLJ8.getClient()) != null) {
                                    client8.LJLZ(asBoolean7);
                                }
                            }
                        } catch (Exception e12) {
                            CatcherTrace.reportThrowable(e12, "c.b.a.l.liv1.man.dy.upd.mul4", "roumedchacal", "java/lang/Exception", ProfileManager.VERSION);
                            StringBuilder sb13 = StringBuilderCache.get();
                            sb13.append("routeMediaChangeCall ");
                            sb13.append(MultiLinkHybMediaChangeAction.RtcSubscribeAllRemoteVideoStreams);
                            sb13.append(" exception=");
                            sb13.append(e12.getMessage());
                            ALogger.e("HybLinkManager-MediaChangeRoute", StringBuilderCache.release(sb13));
                        }
                        return new C0PC9(false, MultiLinkHybLinkCallScene.MediaControl, MultiLinkHybMediaChangeAction.RtcSubscribeAllRemoteVideoStreams, jsonObject);
                    }
                    if (c0pc6LIZIZ == MultiLinkHybMediaChangeAction.RtcSubscribeAllRemoteAudioStreams) {
                        try {
                            if (jsonObjectLIZJ.has("subscribe_enable")) {
                                JsonElement jsonElement23 = jsonObjectLIZJ.get("subscribe_enable");
                                if (jsonElement23 != null) {
                                    asBoolean8 = jsonElement23.getAsBoolean();
                                } else {
                                    asBoolean8 = false;
                                }
                                JsonElement jsonElement24 = jsonObjectLIZJ.get(MiPushCommandMessage.KEY_REASON);
                                if (jsonElement24 == null || (asString11 = jsonElement24.getAsString()) == null) {
                                    asString11 = "";
                                }
                                if (c0c8g != null && (c0cbiLJLJLJ9 = c0c8g.LJLJLJ()) != null && (client9 = c0cbiLJLJLJ9.getClient()) != null) {
                                    client9.LLILLJJLI(asBoolean8, asString11);
                                }
                            }
                        } catch (Exception e13) {
                            CatcherTrace.reportThrowable(e13, "c.b.a.l.liv1.man.dy.upd.mul4", "roumedchacal", "java/lang/Exception", ProfileManager.VERSION);
                            StringBuilder sb14 = StringBuilderCache.get();
                            sb14.append("routeMediaChangeCall ");
                            sb14.append(MultiLinkHybMediaChangeAction.RtcSubscribeAllRemoteAudioStreams);
                            sb14.append(" exception=");
                            sb14.append(e13.getMessage());
                            ALogger.e("HybLinkManager-MediaChangeRoute", StringBuilderCache.release(sb14));
                        }
                        return new C0PC9(false, MultiLinkHybLinkCallScene.MediaControl, MultiLinkHybMediaChangeAction.RtcSubscribeAllRemoteAudioStreams, jsonObject);
                    }
                    MultiLinkHybMediaChangeAction multiLinkHybMediaChangeAction6 = MultiLinkHybMediaChangeAction.RtcUpdateRtcExtInfo;
                    if (c0pc6LIZIZ == multiLinkHybMediaChangeAction6) {
                        LJII(jsonObjectLIZJ, c0c8g);
                        return new C0PC9(false, multiLinkHybLinkCallScene, multiLinkHybMediaChangeAction6, jsonObject);
                    }
                    MultiLinkHybMediaChangeAction multiLinkHybMediaChangeAction7 = MultiLinkHybMediaChangeAction.RtcJoinRtcExRoom;
                    if (c0pc6LIZIZ == multiLinkHybMediaChangeAction7) {
                        LIZJ(jsonObjectLIZJ, c0c8g);
                        return new C0PC9(false, multiLinkHybLinkCallScene, multiLinkHybMediaChangeAction7, jsonObject);
                    }
                    MultiLinkHybMediaChangeAction multiLinkHybMediaChangeAction8 = MultiLinkHybMediaChangeAction.RtcLeaveRtcExRoom;
                    if (c0pc6LIZIZ == multiLinkHybMediaChangeAction8) {
                        if (c0c8g != null && (c0cbiLJLJLJ11 = c0c8g.LJLJLJ()) != null && (client11 = c0cbiLJLJLJ11.getClient()) != null) {
                            client11.LJLL();
                        }
                        return new C0PC9(false, multiLinkHybLinkCallScene, multiLinkHybMediaChangeAction8, jsonObject);
                    }
                    MultiLinkHybMediaChangeAction multiLinkHybMediaChangeAction9 = MultiLinkHybMediaChangeAction.RTC_SET_AUDIO_SCENARIO;
                    if (c0pc6LIZIZ == multiLinkHybMediaChangeAction9) {
                        JsonElement jsonElement25 = jsonObjectLIZJ.get("mode");
                        if (jsonElement25 != null) {
                            int asInt = jsonElement25.getAsInt();
                            if (c0c8g != null && (c0cbiLJLJLJ10 = c0c8g.LJLJLJ()) != null && (client10 = c0cbiLJLJLJ10.getClient()) != null) {
                                client10.setAudioScenario(asInt);
                            }
                        }
                        return new C0PC9(false, multiLinkHybLinkCallScene, multiLinkHybMediaChangeAction9, jsonObject);
                    }
                    MultiLinkHybMediaChangeAction multiLinkHybMediaChangeAction10 = MultiLinkHybMediaChangeAction.RTC_SET_AUDIO_ENCODE_CONFIG;
                    if (c0pc6LIZIZ == multiLinkHybMediaChangeAction10) {
                        UtilityKotlinExtentionsKt.LIZJ(this, new ALambdaS488S0200000_15(jsonObjectLIZJ, c0c8g, 39));
                        return new C0PC9(false, multiLinkHybLinkCallScene, multiLinkHybMediaChangeAction10, jsonObject);
                    }
                    MultiLinkHybMediaChangeAction multiLinkHybMediaChangeAction11 = MultiLinkHybMediaChangeAction.RtcSubscribeExRoomStream;
                    if (c0pc6LIZIZ == multiLinkHybMediaChangeAction11) {
                        LJ(jsonObjectLIZJ, c0c8g);
                        return new C0PC9(false, multiLinkHybLinkCallScene, multiLinkHybMediaChangeAction11, jsonObject);
                    }
                    MultiLinkHybMediaChangeAction multiLinkHybMediaChangeAction12 = MultiLinkHybMediaChangeAction.RtcUnSubscribeExRoomStream;
                    if (c0pc6LIZIZ == multiLinkHybMediaChangeAction12) {
                        LJI(jsonObjectLIZJ, c0c8g);
                        return new C0PC9(false, multiLinkHybLinkCallScene, multiLinkHybMediaChangeAction12, jsonObject);
                    }
                    MultiLinkHybMediaChangeAction multiLinkHybMediaChangeAction13 = MultiLinkHybMediaChangeAction.RtcSetSingleViewMode;
                    if (c0pc6LIZIZ == multiLinkHybMediaChangeAction13) {
                        LIZLLL(jsonObjectLIZJ, c0c8g);
                        return new C0PC9(false, multiLinkHybLinkCallScene, multiLinkHybMediaChangeAction13, jsonObject);
                    }
                    MultiLinkHybMediaChangeAction multiLinkHybMediaChangeAction14 = MultiLinkHybMediaChangeAction.RtcSwitchStreamMixType;
                    if (c0pc6LIZIZ == multiLinkHybMediaChangeAction14) {
                        LJFF(jsonObjectLIZJ, c0c8g);
                        return new C0PC9(false, multiLinkHybLinkCallScene, multiLinkHybMediaChangeAction14, jsonObject);
                    }
                    StringBuilder sb15 = StringBuilderCache.get();
                    sb15.append("routeMediaChangeCall unknown updateAction ");
                    sb15.append(changeActionCall.LIZIZ());
                    ALogger.i("HybLinkManager-MediaChangeRoute", StringBuilderCache.release(sb15));
                    return null;
                }
                return null;
            }
            return null;
        }
        return null;
    }
}
