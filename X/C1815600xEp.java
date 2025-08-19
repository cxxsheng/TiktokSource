package X;

import com.bytedance.android.xr.business.manager.xr.XRLiveCoreController;
import com.bytedance.android.xr.business.sync.XrSyncInfoCenter;
import com.bytedance.android.xr.business.sync.model.SyncInfoContent;
import com.bytedance.android.xr.business.user.XrUserManager;
import com.bytedance.android.xr.chatroom.data.server.ServerRoomParticipant;
import com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager;
import com.bytedance.android.xr.fusion.feedshare.clock.XrRoomClockController;
import com.bytedance.android.xr.fusion.feedshare.model.XrFeedShareLocalInfo;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.xrsdk_api.business.IXrMsgObservable;
import com.bytedance.android.xr.xrsdk_api.business.IXrRTCMsgAbility;
import com.bytedance.android.xr.xrsdk_api.model.DispatchType;
import com.bytedance.android.xr.xrsdk_api.model.MsgCacheModel;
import com.bytedance.android.xr.xrsdk_api.model.RTMClockMsg;
import com.bytedance.android.xr.xrsdk_api.model.SEIType;
import com.bytedance.android.xr.xrsdk_api.model.VoipSEISyncInfo;
import com.bytedance.android.xr.xrsdk_api.model.XrFeedShareSyncInfo;
import com.bytedance.android.xr.xrsdk_api.model.XrMsgChannel;
import com.bytedance.android.xr.xrsdk_api.model.XrMsgModel;
import com.bytedance.android.xr.xrsdk_api.model.XrMsgMonitorInfo;
import com.bytedance.android.xr.xrsdk_api.model.XrMsgType;
import com.bytedance.android.xrsdk.api.model.XrChatMsgType;
import com.bytedance.android.xrsdk.api.model.XrEmojiContent;
import com.bytedance.android.xrsdk.api.model.XrTextContent;
import com.bytedance.android.xrsdk.api.model.XrXtmMsgModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.base.utils.ExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.ALambdaS561S0200000_36;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0xEp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1815600xEp implements IXrMsgObservable {
    public static IXrRTCMsgAbility b;
    public static final C1815600xEp a = new C1815600xEp();
    public static final C1815430xEY c = new C1815430xEY();

    public static int LIZ(Integer num) {
        int value = XrMsgType.SYNC.getValue();
        if (num != null && num.intValue() == value) {
            return 6;
        }
        return 4;
    }

    public static void LIZIZ(XrFeedShareSyncInfo xrFeedShareSyncInfo) {
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleSharingNotify feedShareSyncInfo = ");
        sb.append(xrFeedShareSyncInfo.getPayload());
        xrRtcLogger.LJI("[xr_msg] XrInteractMsgSender", StringBuilderCache.release(sb));
        String monitor_info = xrFeedShareSyncInfo.getMonitor_info();
        if (monitor_info != null) {
            Integer numValueOf = Integer.valueOf(XrMsgType.FEED.getValue());
            LIZJ(XrMsgChannel.SERVER.getValue(), monitor_info, xrFeedShareSyncInfo.getIdentifier(), numValueOf, true);
        }
    }

    @Override // com.bytedance.android.xr.xrsdk_api.business.IXrMsgObservable
    public final void onReceiveSEISyncInfo(VoipSEISyncInfo voipSEISyncInfo, boolean z) {
        String monitor_info;
        XrMsgType xrMsgType;
        String identifier;
        XrFeedShareSyncInfo voipFeedShareSEIModel;
        XrFeedShareSyncInfo xrFeedShareSyncInfoTransSEIModel2FeedModel;
        Integer version;
        C1815190xEA c1815190xEA;
        int i;
        C1815190xEA c1815190xEA2;
        Intrinsics.checkNotNullParameter(voipSEISyncInfo, "voipSEISyncInfo");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onReceiveSEISyncInfo ,isValid = ");
        sb.append(z);
        xrRtcLogger.LJI("[xr_msg] XrInteractMsgSender", StringBuilderCache.release(sb));
        int type = voipSEISyncInfo.getType();
        SEIType sEIType = SEIType.FEED_SHARE;
        if (type == sEIType.getValue()) {
            XrFeedShareSceneManager xrFeedShareSceneManager = XrFeedShareSceneManager.a;
            xrFeedShareSceneManager.getClass();
            if (voipSEISyncInfo.getType() == sEIType.getValue() && (voipFeedShareSEIModel = voipSEISyncInfo.getVoipFeedShareSEIModel()) != null && ((version = (xrFeedShareSyncInfoTransSEIModel2FeedModel = new XrFeedShareSyncInfo("", -1L, -1L, -1, 1, 0, null, null, null, null, null, null).transSEIModel2FeedModel(voipFeedShareSEIModel)).getVersion()) == null || version.intValue() != 0)) {
                XrFeedShareLocalInfo xrFeedShareLocalInfo = XrFeedShareSceneManager.g;
                if (xrFeedShareLocalInfo != null && (c1815190xEA = xrFeedShareLocalInfo.LJIJ) != null) {
                    XrFeedShareLocalInfo xrFeedShareLocalInfo2 = XrFeedShareSceneManager.g;
                    if (xrFeedShareLocalInfo2 != null && (c1815190xEA2 = xrFeedShareLocalInfo2.LJIJ) != null) {
                        i = c1815190xEA2.LIZLLL;
                    } else {
                        i = 0;
                    }
                    c1815190xEA.LIZLLL = i + 1;
                }
                if (z) {
                    xrFeedShareSceneManager.LJJIIZI(xrFeedShareSyncInfoTransSEIModel2FeedModel, XrMsgChannel.SEI);
                }
            }
        } else {
            SEIType.EFFECT_GAME.getValue();
        }
        XrFeedShareSyncInfo voipFeedShareSEIModel2 = voipSEISyncInfo.getVoipFeedShareSEIModel();
        if (voipFeedShareSEIModel2 != null && (monitor_info = voipFeedShareSEIModel2.getMonitor_info()) != null) {
            if (voipSEISyncInfo.getType() == SEIType.EFFECT_GAME.getValue()) {
                xrMsgType = XrMsgType.GAME;
            } else if (voipSEISyncInfo.getType() == sEIType.getValue()) {
                xrMsgType = XrMsgType.FEED;
            } else {
                xrMsgType = XrMsgType.NONE;
            }
            Integer numValueOf = Integer.valueOf(xrMsgType.getValue());
            XrFeedShareSyncInfo voipFeedShareSEIModel3 = voipSEISyncInfo.getVoipFeedShareSEIModel();
            if (voipFeedShareSEIModel3 != null) {
                identifier = voipFeedShareSEIModel3.getIdentifier();
            } else {
                identifier = null;
            }
            LIZJ(XrMsgChannel.SEI.getValue(), monitor_info, identifier, numValueOf, z);
        }
    }

    @Override // com.bytedance.android.xr.xrsdk_api.business.IXrMsgObservable
    public final void onRTMMsgSendResult(long j, int i, String source) throws JSONException, NumberFormatException {
        IXrRTCMsgAbility iXrRTCMsgAbility;
        ConcurrentLinkedQueue<MsgCacheModel> rtmMessageCache;
        MsgCacheModel msgCacheModelPoll;
        long jLongValue;
        Long lSafeToLong;
        Intrinsics.checkNotNullParameter(source, "source");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onRTMMsgSendResult msgId: ");
        sb.append(j);
        sb.append(", error: ");
        sb.append(i);
        sb.append(", source: ");
        sb.append(source);
        xrRtcLogger.LJI("[xr_msg] XrInteractMsgSender", StringBuilderCache.release(sb));
        if (i != 0) {
            if (Intrinsics.areEqual(source, "user") && (iXrRTCMsgAbility = b) != null && (rtmMessageCache = iXrRTCMsgAbility.getRtmMessageCache()) != null && (msgCacheModelPoll = rtmMessageCache.poll()) != null) {
                try {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("onRTMMsgSendResult msgId = ");
                    sb2.append(j);
                    xrRtcLogger.LJI("[xr_msg] XrInteractMsgSender", StringBuilderCache.release(sb2));
                    if (msgCacheModelPoll.getModel().getContent() != null) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("onRTMMsgSendResult feedShareSyncInfo: ");
                        sb3.append(msgCacheModelPoll.getModel().getContent());
                        xrRtcLogger.LJI("[xr_msg] XrInteractMsgSender", StringBuilderCache.release(sb3));
                        C1815430xEY c1815430xEY = c;
                        String roomId = msgCacheModelPoll.getRoomId();
                        long j2 = -1;
                        if (roomId != null && (lSafeToLong = ExtKt.safeToLong(roomId)) != null) {
                            jLongValue = lSafeToLong.longValue();
                        } else {
                            jLongValue = -1;
                        }
                        Long[] lArr = new Long[1];
                        String uid = msgCacheModelPoll.getUid();
                        if (uid != null) {
                            j2 = Long.parseLong(uid);
                        }
                        lArr[0] = Long.valueOf(j2);
                        c1815430xEY.dispatchFeedShareInfo(jLongValue, CollectionsKt__CollectionsKt.mutableListOf(lArr), DispatchType.ItemSharing, LIZ(msgCacheModelPoll.getModel().getType()), msgCacheModelPoll.getModel().getContent());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.x.fus.fee5.xri", "ortmmssenres", "java/lang/Exception", ProfileManager.VERSION);
                    XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("e:");
                    sb4.append(e.getMessage());
                    XrRtcLogger.LIZ.LJFF("[xr_msg] XrInteractMsgSender", StringBuilderCache.release(sb4), null);
                }
                C1817530xHw c1817530xHw = C1817530xHw.LIZ;
                String roomId2 = msgCacheModelPoll.getRoomId();
                Integer numValueOf = Integer.valueOf(i);
                Long lValueOf = Long.valueOf(j);
                c1817530xHw.getClass();
                JSONObject jSONObject = new JSONObject();
                if (roomId2 != null) {
                    try {
                        jSONObject.put("room_id", roomId2);
                    } catch (JSONException e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.a.x.fus.fee5.fee8", "lrtm1senres", "org/json/JSONException", ProfileManager.VERSION);
                    }
                }
                if (numValueOf != null) {
                    jSONObject.put("error_code", numValueOf.intValue());
                }
                if (lValueOf != null) {
                    jSONObject.put("message_id", lValueOf.longValue());
                }
                jSONObject.put("source", source);
                C1817530xHw.LJI("rtv_dev_rtm_send_result", jSONObject);
            }
            if (i == 200) {
                return;
            }
        }
        Intrinsics.areEqual(source, "room");
    }

    @Override // com.bytedance.android.xr.xrsdk_api.business.IXrMsgObservable
    public final void onReceiveRTMInfo(XrMsgModel model, String str, boolean z) {
        String identifier;
        Integer version;
        C1815190xEA c1815190xEA;
        C1815190xEA c1815190xEA2;
        String content;
        String json;
        Intrinsics.checkNotNullParameter(model, "model");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onReceiveRTMInfo: model=");
        sb.append(model);
        sb.append(",  uid = ");
        sb.append(str);
        sb.append(", isValid = ");
        sb.append(z);
        xrRtcLogger.LJI("[xr_msg] XrInteractMsgSender", StringBuilderCache.release(sb));
        Integer type = model.getType();
        int value = XrMsgType.FOLLOW.getValue();
        if (type == null || type.intValue() != value) {
            XrMsgType xrMsgType = XrMsgType.SYNC;
            int value2 = xrMsgType.getValue();
            if (type != null && type.intValue() == value2) {
                if (!z) {
                    return;
                }
                XrSyncInfoCenter xrSyncInfoCenter = XrSyncInfoCenter.LIZ;
                Integer type2 = model.getType();
                int value3 = xrMsgType.getValue();
                if (type2 != null && type2.intValue() == value3) {
                    try {
                        SyncInfoContent syncInfoContent = (SyncInfoContent) GsonUtil.fromJson(model.getContent(), SyncInfoContent.class);
                        String roomId = syncInfoContent.getRoomId();
                        Intrinsics.checkNotNull(syncInfoContent);
                        xrSyncInfoCenter.LIZIZ(roomId, syncInfoContent);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.x.bu.sy.xrs2", "orec1syme", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            } else {
                int value4 = XrMsgType.MESSAGE.getValue();
                int i = 0;
                String str2 = "";
                if (type != null && type.intValue() == value4) {
                    XRLiveCoreController.a.getClass();
                    XrRoomInfo xrRoomInfo = XRLiveCoreController.e;
                    if (xrRoomInfo != null && (content = model.getContent()) != null && content.length() != 0 && xrRoomInfo.LJJJJZ()) {
                        try {
                            XrXtmMsgModel xrXtmMsgModel = (XrXtmMsgModel) GsonUtil.fromJson(model.getContent(), XrXtmMsgModel.class);
                            Long user_id = xrXtmMsgModel.getUser_id();
                            long jLIZJ = XrUserManager.LIZJ();
                            if (user_id == null || user_id.longValue() != jLIZJ) {
                                Object content2 = xrXtmMsgModel.getContent();
                                if (content2 == null) {
                                    json = "";
                                } else {
                                    if (content2 instanceof String) {
                                        Object content3 = xrXtmMsgModel.getContent();
                                        Intrinsics.checkNotNull(content3, "null cannot be cast to non-null type kotlin.String");
                                        json = (String) content3;
                                    } else if (content2 instanceof Map) {
                                        json = GsonUtil.toJson(xrXtmMsgModel.getContent());
                                    }
                                    if (json != null) {
                                    }
                                }
                                if (json.length() != 0) {
                                    int msg_type = xrXtmMsgModel.getMsg_type();
                                    if (msg_type == XrChatMsgType.TEXT.getValue()) {
                                        xrXtmMsgModel.setContent(GsonUtil.fromJson(json, XrTextContent.class));
                                    } else if (msg_type == XrChatMsgType.INTERACTIVE_EMOJI.getValue()) {
                                        xrXtmMsgModel.setContent(GsonUtil.fromJson(json, XrEmojiContent.class));
                                    }
                                    MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS561S0200000_36(xrRoomInfo, xrXtmMsgModel, 54));
                                }
                            }
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.b.a.x.fus.fee5.xri", "himme", "java/lang/Exception", ProfileManager.VERSION);
                            XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
                            String message = e2.getMessage();
                            if (message != null) {
                                str2 = message;
                            }
                            XrRtcLogger.LIZ.LJFF("[xr_msg] XrInteractMsgSender", str2, null);
                        }
                    }
                } else {
                    XrFeedShareSceneManager xrFeedShareSceneManager = XrFeedShareSceneManager.a;
                    xrFeedShareSceneManager.getClass();
                    Integer type3 = model.getType();
                    int value5 = XrMsgType.FEED.getValue();
                    if (type3 != null && type3.intValue() == value5) {
                        XrFeedShareSyncInfo xrFeedShareSyncInfo = (XrFeedShareSyncInfo) GsonUtil.fromJson(model.getContent(), XrFeedShareSyncInfo.class);
                        XrRoomInfo xrRoomInfo2 = XrFeedShareSceneManager.b;
                        if (xrRoomInfo2 != null) {
                            xrRoomInfo2.getClass();
                        }
                        if (xrFeedShareSyncInfo != null && ((version = xrFeedShareSyncInfo.getVersion()) == null || version.intValue() != 0)) {
                            XrFeedShareLocalInfo xrFeedShareLocalInfo = XrFeedShareSceneManager.g;
                            if (xrFeedShareLocalInfo != null && (c1815190xEA = xrFeedShareLocalInfo.LJIJ) != null) {
                                XrFeedShareLocalInfo xrFeedShareLocalInfo2 = XrFeedShareSceneManager.g;
                                if (xrFeedShareLocalInfo2 != null && (c1815190xEA2 = xrFeedShareLocalInfo2.LJIJ) != null) {
                                    i = c1815190xEA2.LJ;
                                }
                                c1815190xEA.LJ = i + 1;
                            }
                            if (z) {
                                xrFeedShareSceneManager.LJJIIZI(xrFeedShareSyncInfo, XrMsgChannel.RTM);
                            }
                        }
                    } else {
                        int value6 = XrMsgType.CLOCK.getValue();
                        if (type3 != null && type3.intValue() == value6 && (identifier = model.getIdentifier()) != null) {
                            RTMClockMsg clockMsg = (RTMClockMsg) GsonUtil.fromJson(model.getContent(), RTMClockMsg.class);
                            XrRoomClockController xrRoomClockController = XrFeedShareSceneManager.p;
                            if (xrRoomClockController != null) {
                                String uid = String.valueOf(str);
                                Intrinsics.checkNotNull(clockMsg);
                                Intrinsics.checkNotNullParameter(uid, "uid");
                                Intrinsics.checkNotNullParameter(clockMsg, "clockMsg");
                                InterfaceC1815310xEM interfaceC1815310xEMLIZIZ = xrRoomClockController.LIZIZ();
                                if (interfaceC1815310xEMLIZIZ != null) {
                                    interfaceC1815310xEMLIZIZ.LIZJ(identifier, uid, clockMsg);
                                }
                            }
                        }
                    }
                }
            }
        }
        String monitor_info = model.getMonitor_info();
        if (monitor_info != null) {
            LIZJ(XrMsgChannel.RTM.getValue(), monitor_info, model.getIdentifier(), model.getType(), z);
        }
    }

    public static void LIZLLL(XrMsgChannel xrMsgChannel, String str, String str2, Object msg) {
        ArrayList arrayList;
        boolean z;
        Integer type;
        String identifier;
        XrMsgType xrMsgType;
        List<Long> listMutableListOf;
        XrMsgType xrMsgType2;
        Long lSafeToLong;
        List<Long> listMutableListOf2;
        XrMsgType xrMsgType3;
        Long lSafeToLong2;
        List<ServerRoomParticipant> listLJIILLIIL;
        XrMsgChannel channel = xrMsgChannel;
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(msg, "msg");
        ConcurrentHashMap<String, XrRoomInfo> concurrentHashMap = C1817110xHG.LIZ;
        XrRoomInfo xrRoomInfoLIZJ = C1817110xHG.LIZJ(str);
        Integer num = null;
        identifier = null;
        String identifier2 = null;
        if (xrRoomInfoLIZJ != null && (listLJIILLIIL = xrRoomInfoLIZJ.LJIILLIIL(Long.valueOf(XrUserManager.LIZJ()))) != null) {
            ArrayList arrayList2 = new ArrayList();
            for (ServerRoomParticipant serverRoomParticipant : listLJIILLIIL) {
                ServerRoomParticipant serverRoomParticipant2 = serverRoomParticipant;
                if (serverRoomParticipant2.isOnTheCall() || serverRoomParticipant2.isAccepted() || serverRoomParticipant2.isRinging() || serverRoomParticipant2.isCalling()) {
                    arrayList2.add(serverRoomParticipant);
                }
            }
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                arrayList.add(Long.valueOf(((ServerRoomParticipant) it.next()).getUserImUid()));
            }
            if (arrayList.isEmpty()) {
                return;
            }
        } else {
            arrayList = null;
        }
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendMessage channel = ");
        sb.append(channel);
        sb.append(", rtcMessageAbility = ");
        if (b != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append(", uid = ");
        sb.append(str2);
        sb.append(", msg = ");
        sb.append(msg);
        xrRtcLogger.LJI("[xr_msg] XrInteractMsgSender", StringBuilderCache.release(sb));
        if (b == null) {
            channel = XrMsgChannel.SERVER;
        }
        int i = C1815610xEq.LIZ[channel.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    boolean z2 = msg instanceof VoipSEISyncInfo;
                    C1815430xEY c1815430xEY = c;
                    long jLongValue = -1;
                    if (z2) {
                        if (str2 == null && (arrayList == null || arrayList.isEmpty())) {
                            return;
                        }
                        VoipSEISyncInfo voipSEISyncInfo = (VoipSEISyncInfo) msg;
                        int iLIZ = LIZ(Integer.valueOf(voipSEISyncInfo.getType()));
                        if (str != null && (lSafeToLong2 = ExtKt.safeToLong(str)) != null) {
                            jLongValue = lSafeToLong2.longValue();
                        }
                        if (str2 == null) {
                            if (arrayList == null) {
                                listMutableListOf2 = new ArrayList<>();
                            } else {
                                listMutableListOf2 = arrayList;
                            }
                        } else {
                            listMutableListOf2 = CollectionsKt__CollectionsKt.mutableListOf(Long.valueOf(Long.parseLong(str2)));
                        }
                        c1815430xEY.dispatchFeedShareInfo(jLongValue, listMutableListOf2, DispatchType.ItemSharing, iLIZ, GsonUtil.toJson(voipSEISyncInfo.getVoipFeedShareSEIModel()));
                        if (voipSEISyncInfo.getType() == SEIType.EFFECT_GAME.getValue()) {
                            xrMsgType3 = XrMsgType.GAME;
                        } else if (voipSEISyncInfo.getType() == SEIType.FEED_SHARE.getValue()) {
                            xrMsgType3 = XrMsgType.FEED;
                        } else {
                            xrMsgType3 = XrMsgType.NONE;
                        }
                        type = Integer.valueOf(xrMsgType3.getValue());
                        XrFeedShareSyncInfo voipFeedShareSEIModel = voipSEISyncInfo.getVoipFeedShareSEIModel();
                        if (voipFeedShareSEIModel != null) {
                            identifier = voipFeedShareSEIModel.getIdentifier();
                        }
                        num = type;
                    } else {
                        if (msg instanceof XrMsgModel) {
                            XrMsgModel xrMsgModel = (XrMsgModel) msg;
                            int iLIZ2 = LIZ(xrMsgModel.getType());
                            if (str != null && (lSafeToLong = ExtKt.safeToLong(str)) != null) {
                                jLongValue = lSafeToLong.longValue();
                            }
                            if (str2 == null) {
                                if (arrayList == null) {
                                    listMutableListOf = new ArrayList<>();
                                } else {
                                    listMutableListOf = arrayList;
                                }
                            } else {
                                listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(Long.valueOf(Long.parseLong(str2)));
                            }
                            c1815430xEY.dispatchFeedShareInfo(jLongValue, listMutableListOf, DispatchType.ItemSharing, iLIZ2, xrMsgModel.getContent());
                            Integer type2 = xrMsgModel.getType();
                            int value = SEIType.EFFECT_GAME.getValue();
                            if (type2 != null && type2.intValue() == value) {
                                xrMsgType2 = XrMsgType.GAME;
                            } else {
                                Integer type3 = xrMsgModel.getType();
                                int value2 = SEIType.FEED_SHARE.getValue();
                                if (type3 != null && type3.intValue() == value2) {
                                    xrMsgType2 = XrMsgType.FEED;
                                } else {
                                    xrMsgType2 = XrMsgType.NONE;
                                }
                            }
                            type = Integer.valueOf(xrMsgType2.getValue());
                            identifier2 = xrMsgModel.getIdentifier();
                        }
                        identifier = null;
                    }
                    identifier = identifier2;
                    num = type;
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                if (msg instanceof VoipSEISyncInfo) {
                    IXrRTCMsgAbility iXrRTCMsgAbility = b;
                    if (iXrRTCMsgAbility != null) {
                        iXrRTCMsgAbility.sendSEIMessage((VoipSEISyncInfo) msg);
                    }
                    VoipSEISyncInfo voipSEISyncInfo2 = (VoipSEISyncInfo) msg;
                    if (voipSEISyncInfo2.getType() == SEIType.EFFECT_GAME.getValue()) {
                        xrMsgType = XrMsgType.GAME;
                    } else if (voipSEISyncInfo2.getType() == SEIType.FEED_SHARE.getValue()) {
                        xrMsgType = XrMsgType.FEED;
                    } else {
                        xrMsgType = XrMsgType.NONE;
                    }
                    type = Integer.valueOf(xrMsgType.getValue());
                    XrFeedShareSyncInfo voipFeedShareSEIModel2 = voipSEISyncInfo2.getVoipFeedShareSEIModel();
                    if (voipFeedShareSEIModel2 != null) {
                        identifier = voipFeedShareSEIModel2.getIdentifier();
                    } else {
                        identifier = identifier2;
                    }
                    num = type;
                }
                identifier = null;
            }
        } else {
            if (msg instanceof XrMsgModel) {
                IXrRTCMsgAbility iXrRTCMsgAbility2 = b;
                if (iXrRTCMsgAbility2 != null) {
                    iXrRTCMsgAbility2.sendRTMMessage(str2, str, arrayList, (XrMsgModel) msg);
                }
                XrMsgModel xrMsgModel2 = (XrMsgModel) msg;
                type = xrMsgModel2.getType();
                identifier2 = xrMsgModel2.getIdentifier();
                identifier = identifier2;
                num = type;
            }
            identifier = null;
        }
        if (str2 == null) {
            if (arrayList != null) {
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    C1817530xHw.LJFF(C1817530xHw.LIZ, str, num, String.valueOf(XrUserManager.LIZJ()), String.valueOf(((Number) it2.next()).longValue()), identifier);
                }
                return;
            }
            return;
        }
        C1817530xHw.LJFF(C1817530xHw.LIZ, str, num, String.valueOf(XrUserManager.LIZJ()), str2, identifier);
    }

    public static void LIZJ(int i, String str, String str2, Integer num, boolean z) {
        long jLongValue;
        int i2;
        try {
            XrMsgMonitorInfo xrMsgMonitorInfo = (XrMsgMonitorInfo) GsonUtil.fromJson(str, XrMsgMonitorInfo.class);
            if (xrMsgMonitorInfo != null) {
                Long send_time = xrMsgMonitorInfo.getSend_time();
                if (send_time != null) {
                    jLongValue = send_time.longValue();
                } else {
                    jLongValue = 0;
                }
                Integer need_report = xrMsgMonitorInfo.getNeed_report();
                if (need_report != null) {
                    int i3 = 1;
                    if (need_report.intValue() == 1) {
                        C1817530xHw c1817530xHw = C1817530xHw.LIZ;
                        String room_id = xrMsgMonitorInfo.getRoom_id();
                        String sender_uid = xrMsgMonitorInfo.getSender_uid();
                        String strValueOf = String.valueOf(XrUserManager.LIZJ());
                        XrFeedShareSceneManager.a.getClass();
                        if (XrFeedShareSceneManager.LJIIL() != 0) {
                            i2 = 1;
                        } else {
                            i2 = 0;
                        }
                        long jLJIIL = XrFeedShareSceneManager.LJIIL() - jLongValue;
                        if (!z) {
                            i3 = -1;
                        }
                        Integer numValueOf = Integer.valueOf(i);
                        Long lValueOf = Long.valueOf(jLJIIL);
                        Integer numValueOf2 = Integer.valueOf(i2);
                        Integer numValueOf3 = Integer.valueOf(i3);
                        c1817530xHw.getClass();
                        C1817530xHw.LJ(room_id, num, str2, sender_uid, strValueOf, numValueOf, lValueOf, numValueOf2, numValueOf3);
                    }
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.x.fus.fee5.xri", "rmoi", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
