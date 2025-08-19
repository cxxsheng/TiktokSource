package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.setting.LiveInfraPluginProperties;
import com.bytedance.android.live.link.IMultiLinkServiceExternal;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.linkpanel.util.LinkPanelUtilKt;
import com.bytedance.android.live.liveinteract.multianchor.model.LinkmicPositionItem;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.model.IMessageBoardInfo;
import com.bytedance.android.live.liveinteract.plantform.model.IMicPosTagInfo;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.interact.model.LinkMicPlayMode;
import com.bytedance.android.livesdk.chatroom.model.interact.EnlargeGuestInfo;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.BuiltinFetcher;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Bar, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C295180Bar {
    public static final String LIZ(int i) {
        switch (i) {
            case 100:
                return "chatroom";
            case 101:
                return "ktv";
            case 102:
                return "chorus";
            case 103:
                return "live";
            default:
                return "";
        }
    }

    public static String LIZIZ() {
        Integer numValueOf = Integer.valueOf(C0BTH.LIZ());
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LJJIII(numValueOf, null, linkedHashMap);
        String str = (String) linkedHashMap.get("function_type");
        if (str == null) {
            return "live";
        }
        return str;
    }

    public static final Pair<String, String> LJFF() {
        String str;
        if (Intrinsics.areEqual(C309360Bxj.LJIIJ().isAnchor(), Boolean.TRUE)) {
            str = "anchor";
        } else {
            str = "admin";
        }
        return TuplesKt.to("user_type", str);
    }

    public static final String LJ() {
        Integer numLIZ = LiveInfraPluginProperties.AUDIENCE_APPLY_SORT_MODE.LIZ();
        if (numLIZ == null || numLIZ.intValue() == 40) {
            return "time_first";
        }
        if (numLIZ.intValue() == 41) {
            return "money_first";
        }
        if (numLIZ.intValue() != 42) {
            return "time_first";
        }
        return "complex_value";
    }

    public static final boolean LJIIIIZZ() {
        if (!Intrinsics.areEqual(C309360Bxj.LJIIJ().isAnchor(), Boolean.TRUE) && !((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().isTalkRoomAdmin()) {
            return false;
        }
        return true;
    }

    public static final String LIZLLL() {
        C310440BzT value;
        InterfaceC1162204Zt<Set<Integer>> interfaceC1162204ZtBl1;
        Set<Integer> value2;
        Sequence sequenceAsSequence;
        String str;
        ArrayList arrayList = new ArrayList();
        InterfaceC1702406ep<C310440BzT> interfaceC1702406epLJIJ = C309360Bxj.LJFF().LJIJ();
        if (interfaceC1702406epLJIJ != null && (value = interfaceC1702406epLJIJ.getValue()) != null && (interfaceC1162204ZtBl1 = value.bl1()) != null && (value2 = interfaceC1162204ZtBl1.getValue()) != null && (sequenceAsSequence = CollectionsKt___CollectionsKt.asSequence(value2)) != null) {
            Iterator it = sequenceAsSequence.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue();
                StringBuilder sb = StringBuilderCache.get();
                if (iIntValue != 13) {
                    if (iIntValue != 19) {
                        if (iIntValue != 21) {
                            if (iIntValue != 23) {
                                if (iIntValue != 29) {
                                    if (iIntValue != 31) {
                                        if (iIntValue != Integer.MAX_VALUE) {
                                            if (iIntValue != 16) {
                                                if (iIntValue != 17) {
                                                    switch (iIntValue) {
                                                        case 5:
                                                            str = "boom";
                                                            break;
                                                        case 6:
                                                            str = "sing_challenge";
                                                            break;
                                                        case 7:
                                                            str = "grouppk";
                                                            break;
                                                        case 8:
                                                            str = "ksong";
                                                            break;
                                                        case 9:
                                                            str = "bgm";
                                                            break;
                                                        case 10:
                                                            str = "ktv";
                                                            break;
                                                        case 11:
                                                            str = "rechargeable_normal";
                                                            break;
                                                        default:
                                                            str = LiveAudienceAvatarConfig.DEFAULT;
                                                            break;
                                                    }
                                                } else {
                                                    str = "self_discipline";
                                                }
                                            } else {
                                                str = "room_grouppk";
                                            }
                                        } else {
                                            str = "order_by_user";
                                        }
                                    } else {
                                        str = "danmu";
                                    }
                                } else {
                                    str = "meetgame";
                                }
                            } else {
                                str = "pk_chorus";
                            }
                        } else {
                            str = "music";
                        }
                    } else {
                        str = "request_song";
                    }
                } else {
                    str = "enlarge";
                }
                sb.append(str);
                sb.append("");
                String strRelease = StringBuilderCache.release(sb);
                if (!Intrinsics.areEqual(strRelease, LiveAudienceAvatarConfig.DEFAULT)) {
                    arrayList.add(strRelease);
                }
            }
        }
        if (LinkPanelUtilKt.LIZJ() == 16) {
            arrayList.add("link_room");
        }
        if (arrayList.size() == 0) {
            arrayList.add(LiveAudienceAvatarConfig.DEFAULT);
        }
        return CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, "[", "]", 0, null, null, 56, null);
    }

    public static final void LJIILLIIL(Map<String, String> extraParams) {
        Intrinsics.checkNotNullParameter(extraParams, "extraParams");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(extraParams);
        LJJIII(Integer.valueOf(C0BTH.LIZ()), null, linkedHashMap);
        linkedHashMap.put("user_type", LinkPanelUtilKt.LJII());
        MiddlewareLiveLogger.inst().sendLog("livesdk_panel_first_frame_duration", linkedHashMap, IRoom.class, C274780Aj3.class);
    }

    public static final void LJJ(String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("request_page", "link_panel");
        LJJIII(Integer.valueOf(C0BTH.LIZ()), null, linkedHashMap);
        linkedHashMap.put("source", source);
        MiddlewareLiveLogger.inst().sendLog("livesdk_room_grouppk_icon_show", linkedHashMap, IRoom.class);
    }

    public static final void LJJII(Map<String, String> logMap) {
        IRoom value;
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null && (value = room.getValue()) != null) {
            logMap.put("anchor_id", value.getOwnerUserIdString());
            logMap.put("room_id", String.valueOf(value.getId()));
        }
    }

    public static final void LJJIIZ(Map<String, String> logMap) {
        IRoom value;
        String str;
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null) {
            value = room.getValue();
        } else {
            value = null;
        }
        if (C07P4.LJ(value, null)) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        ((HashMap) logMap).put("is_paidlive", str);
    }

    public static final void LJJIJIIJIL(Map<String, String> logMap) {
        String strLIZIZ;
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        if (((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLinkPanelTransitService() != null && (strLIZIZ = C308500BwL.LIZIZ()) != null) {
            ((HashMap) logMap).put("grouppk_stage", strLIZIZ);
        }
    }

    public static final void LJJIJIL(Map<String, String> logMap) {
        String str;
        C0CCE value;
        C0C5M c0c5mLJJIII;
        List<Integer> list;
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        InterfaceC1702406ep<C0CCE> interfaceC1702406epLLIIZ = C309360Bxj.LJFF().LLIIZ();
        if (interfaceC1702406epLLIIZ != null && (value = interfaceC1702406epLLIIZ.getValue()) != null && (c0c5mLJJIII = value.LJJIII()) != null && (list = c0c5mLJJIII.LIZIZ) != null && list.contains(1)) {
            str = "video_friend";
        } else {
            str = "";
        }
        LinkPanelUtilKt.LIZJ();
        logMap.put("play_type", str);
    }

    public static final void LJJIJL(Map<String, String> logMap) {
        C0CCE value;
        C0C5M c0c5mLJJIII;
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        InterfaceC1702406ep<C0CCE> interfaceC1702406epLLIIZ = C309360Bxj.LJFF().LLIIZ();
        if (interfaceC1702406epLLIIZ != null && (value = interfaceC1702406epLLIIZ.getValue()) != null && (c0c5mLJJIII = value.LJJIII()) != null) {
            if (LinkMicPlayMode.haveDynamicLayoutPlayMode(c0c5mLJJIII.LIZIZ)) {
                logMap.put("seat_fit_status", "on");
            } else {
                logMap.put("seat_fit_status", "off");
            }
        }
    }

    public static final void LJIIJ(boolean z) {
        String str;
        HashMap map = new HashMap();
        if (z) {
            str = "voice_live";
        } else {
            str = "video_live";
        }
        map.put("live_type", str);
        map.put("user_type", "anchor");
        LJJIII(Integer.valueOf(((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene()), null, map);
        LJJIJIIJI(Integer.valueOf(((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene()), map);
        LJJIJLIJ("livesdk_anchor_audience_connection_invite_more_button_click", map, new Object[0]);
    }

    public static final void LJIJJLI(String source) {
        long roomId;
        String ownerUserIdString;
        IRoom value;
        IRoom value2;
        Intrinsics.checkNotNullParameter(source, "source");
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null && (value2 = room.getValue()) != null) {
            roomId = value2.getRoomId();
        } else {
            roomId = 0;
        }
        InterfaceC1162204Zt<IRoom> room2 = C309360Bxj.LJIIJ().getRoom();
        if (room2 != null && (value = room2.getValue()) != null) {
            ownerUserIdString = value.getOwnerUserIdString();
        } else {
            ownerUserIdString = null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LJJIIZI(C0BTH.LIZ(), linkedHashMap);
        LJJIII(Integer.valueOf(C0BTH.LIZ()), null, linkedHashMap);
        LJJIJL(linkedHashMap);
        linkedHashMap.put("source", source);
        linkedHashMap.put("room_id", String.valueOf(roomId));
        linkedHashMap.put("anchor_id", String.valueOf(ownerUserIdString));
        MiddlewareLiveLogger.inst().sendLog("livesdk_live_music_icon_show", linkedHashMap, IRoom.class);
    }

    public static final void LJJI(String source) {
        String str;
        Intrinsics.checkNotNullParameter(source, "source");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LJJIII(Integer.valueOf(C0BTH.LIZ()), null, linkedHashMap);
        linkedHashMap.put("request_page", "link_panel");
        if (Intrinsics.areEqual(C309360Bxj.LJIIJ().isAnchor(), Boolean.TRUE)) {
            str = "anchor";
        } else {
            str = "admin";
        }
        linkedHashMap.put("user_type", str);
        linkedHashMap.put("source", source);
        MiddlewareLiveLogger.inst().sendLog("livesdk_grouppk_icon_show", linkedHashMap, IRoom.class);
    }

    public static final void LJJIZ(boolean z) {
        String str;
        HashMap map = new HashMap();
        map.put("connection_type", "live_chat");
        map.put("_param_live_platfom", "live");
        map.put("event_belong", "live");
        map.put("event_page", "live_take_detail");
        map.put("local_time_ms", String.valueOf(System.currentTimeMillis()));
        int currentScene = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene();
        LJJIII(Integer.valueOf(currentScene), null, map);
        LJJIJIL(map);
        LJJIJIIJI(Integer.valueOf(currentScene), map);
        MiddlewareLiveLogger middlewareLiveLoggerInst = MiddlewareLiveLogger.inst();
        if (z) {
            str = "livesdk_admin_authorization_switch_open";
        } else {
            str = "livesdk_admin_authorization_switch_close";
        }
        middlewareLiveLoggerInst.sendLog(str, map, C274780Aj3.class, IRoom.class);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x008c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LJIILL(com.bytedance.android.livesdk.chatroom.model.ILinkmicInteractItem r6) {
        /*
            java.lang.String r0 = "item"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            int r0 = r6.getGameDataType()
            if (r0 == 0) goto L85
            long r3 = r6.getPlayModeId()
            r1 = 0
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 != 0) goto L85
            com.bytedance.android.livesdk.chatroom.model.IOpenPlatformInteractInfo r0 = r6.getInteractInfo()
            r5 = 0
            if (r0 == 0) goto L8c
            int r1 = r0.getInteractType()
            r0 = 100
            if (r1 == r0) goto L89
            r0 = 103(0x67, float:1.44E-43)
            if (r1 == r0) goto L86
            r0 = 104(0x68, float:1.46E-43)
            if (r1 != r0) goto L8c
            java.lang.String r3 = "little_game_sonic"
        L2e:
            r0 = 4
            kotlin.Pair[] r2 = new kotlin.Pair[r0]
            com.bytedance.android.livesdk.chatroom.model.IOpenPlatformInteractInfo r0 = r6.getInteractInfo()
            if (r0 == 0) goto L3d
            java.lang.String r1 = r0.getAppId()
            if (r1 != 0) goto L3f
        L3d:
            java.lang.String r1 = ""
        L3f:
            java.lang.String r0 = "program_id"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r1)
            r2[r5] = r0
            java.lang.String r1 = "program_name"
            java.lang.String r0 = r6.getTitle()
            kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)
            r4 = 1
            r2[r4] = r0
            java.lang.String r0 = "program_type"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r3)
            r0 = 2
            r2[r0] = r1
            java.lang.Class<com.bytedance.android.live.liveinteract.api.IInteractService> r0 = com.bytedance.android.live.liveinteract.api.IInteractService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.LJIIJ(r0)
            com.bytedance.android.live.liveinteract.api.IInteractService r0 = (com.bytedance.android.live.liveinteract.api.IInteractService) r0
            java.lang.String r1 = r0.getCurrentSwitchSceneSource()
            java.lang.String r0 = "source"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r1)
            r0 = 3
            r2[r0] = r1
            java.util.Map r3 = kotlin.collections.MapsKt.mutableMapOf(r2)
            com.bytedance.android.livesdk.log.MiddlewareLiveLogger r2 = com.bytedance.android.livesdk.log.MiddlewareLiveLogger.inst()
            java.lang.Object[] r1 = new java.lang.Object[r4]
            java.lang.Class<com.bytedance.android.livesdkapi.depend.model.live.IRoom> r0 = com.bytedance.android.livesdkapi.depend.model.live.IRoom.class
            r1[r5] = r0
            java.lang.String r0 = "livesdk_live_function_panel_program_show"
            r2.sendLog(r0, r3, r1)
        L85:
            return
        L86:
            java.lang.String r3 = "little_program"
            goto L2e
        L89:
            java.lang.String r3 = "little_plugin"
            goto L2e
        L8c:
            java.lang.String r3 = "unknown type"
            goto L2e
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C295180Bar.LJIILL(com.bytedance.android.livesdk.chatroom.model.ILinkmicInteractItem):void");
    }

    public static final void LJJIIJZLJL(int i, Map<String, String> logMap) {
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        int enlargeGuestType = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getEnlargeGuestType();
        if (enlargeGuestType != EnlargeGuestInfo.EnlargeGuestType.EnlargeGuestType_Unkown.ordinal()) {
            if (enlargeGuestType == EnlargeGuestInfo.EnlargeGuestType.EnlargeGuestType_Single.ordinal()) {
                if (i != 0) {
                    return;
                }
            } else {
                if (enlargeGuestType != EnlargeGuestInfo.EnlargeGuestType.EnlargeGuestType_Double.ordinal()) {
                    return;
                }
                if (i != 0 && i != 1) {
                    return;
                }
            }
            logMap.put("is_enlarge_seat", ProfileManager.VERSION);
        }
    }

    public static final void LJJIIZI(int i, Map logMap) {
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        if (i != 1) {
            if (i != 12) {
                if (i != 4) {
                    if (i != 5) {
                        switch (i) {
                            case 8:
                                logMap.put("live_type", "video_live");
                                break;
                            case 9:
                                logMap.put("live_type", "voice_live");
                                break;
                            case 10:
                                logMap.put("live_type", "voice_live");
                                break;
                        }
                        return;
                    }
                    logMap.put("live_type", "voice_live");
                    return;
                }
            } else {
                logMap.put("live_type", "video_live");
                return;
            }
        }
        logMap.put("live_type", "video_live");
    }

    public static final void LJJIJIIJI(Integer num, Map logMap) {
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        if (num != null && num.intValue() == 1) {
            logMap.put("pk_id", String.valueOf(((IMultiLinkServiceExternal) ServiceManager.LJIIJ(IMultiLinkServiceExternal.class)).getMultiDataHolderExternal().LJJJJLL()));
            logMap.put("is_in_pk", ProfileManager.VERSION);
        }
    }

    public static final void LJIILIIL(String switchName, String actionType) {
        Intrinsics.checkNotNullParameter(switchName, "switchName");
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LJJII(linkedHashMap);
        LJJIIZI(C0BTH.LIZ(), linkedHashMap);
        LJJIII(Integer.valueOf(C0BTH.LIZ()), null, linkedHashMap);
        linkedHashMap.put("play_mode", LIZLLL());
        linkedHashMap.put("switch_name", switchName);
        linkedHashMap.put("action_type", actionType);
        LJJIJIIJI(Integer.valueOf(((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene()), linkedHashMap);
        MiddlewareLiveLogger.inst().sendLog("livesdk_ktv_anchor_live_manage", linkedHashMap, IRoom.class);
    }

    public static final void LJIJJ(int i, String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LJJIIZI(C0BTH.LIZ(), linkedHashMap);
        LJJIII(Integer.valueOf(C0BTH.LIZ()), null, linkedHashMap);
        LJJIJL(linkedHashMap);
        linkedHashMap.put("playmode_type", String.valueOf(i));
        linkedHashMap.put("request_page", "Link_panel");
        linkedHashMap.put("source", source);
        MiddlewareLiveLogger.inst().sendLog("livesdk_live_link_interact_playmode_panel_item_show", linkedHashMap, IRoom.class);
    }

    public static final String LJIL(Integer num, List<Integer> list) {
        IRoom value;
        if (num != null) {
            num.intValue();
            InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
            boolean z = false;
            if (room != null && (value = room.getValue()) != null && value.isLiveTypeAudio()) {
                z = true;
            }
            if (z) {
                if (num.intValue() == 26 && ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getAnchorManualUiLayout() == 26) {
                    return "seat_enlarge_double";
                }
                if (!LinkMicPlayMode.hasCPositionPlayModeWithInt(list) && num.intValue() != 28) {
                    return LiveAudienceAvatarConfig.DEFAULT;
                }
                return "seat_enlarge";
            }
            int iIntValue = num.intValue();
            if (iIntValue != 2) {
                if (iIntValue != 3 && iIntValue != 6) {
                    if (iIntValue != 7) {
                        if (iIntValue != 43) {
                            if (iIntValue != 102 && iIntValue != 103) {
                                return LiveAudienceAvatarConfig.DEFAULT;
                            }
                            return "big_frame";
                        }
                    } else {
                        return "seat_fit";
                    }
                }
                return "seat_enlarge";
            }
            return "seat_fit";
        }
        return null;
    }

    public static final String LIZJ(Integer num, Integer num2) {
        IRoom value;
        if (num != null) {
            num.intValue();
            if (num.intValue() == 5) {
                if (num2 != null && num2.intValue() != 0) {
                    if (num2.intValue() == 22) {
                        return "party";
                    }
                } else {
                    InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
                    if (room != null && (value = room.getValue()) != null && LinkMicPlayMode.isEqualOnVoice(value)) {
                        return "party";
                    }
                }
                return "radio";
            }
            boolean z = true;
            if (num.intValue() == 8) {
                if (!((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).dynamicFromAudience() && !((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).dynamicFromAudienceGuestCache()) {
                    z = false;
                }
                if ((num2 == null || num2.intValue() == 7) && z) {
                    return "new_audience";
                }
            } else {
                if (num.intValue() == 9) {
                    if (num2 != null && num2.intValue() == 61) {
                        return "chorus";
                    }
                    return "ktv";
                }
                if (num.intValue() == 10) {
                    return "watch";
                }
                if (num.intValue() != 4) {
                    if (num.intValue() == 1) {
                        boolean zDynamicFromAudience = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).dynamicFromAudience();
                        if ((num2 == null || num2.intValue() == 7) && zDynamicFromAudience) {
                            return "new_audience";
                        }
                    } else if (num.intValue() == 12 || num.intValue() == 16) {
                        return "party";
                    }
                }
                return "audience";
            }
            return "radio";
        }
        return null;
    }

    public static final void LJIILJJIL(String showPageName, IMicPosTagInfo tagInfo) {
        IRoom value;
        String ownerUserIdString;
        String str;
        Intrinsics.checkNotNullParameter(showPageName, "showPageName");
        Intrinsics.checkNotNullParameter(tagInfo, "tagInfo");
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        Long lValueOf = null;
        if (room != null) {
            value = room.getValue();
        } else {
            value = null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (value != null) {
            lValueOf = Long.valueOf(value.getId());
        }
        linkedHashMap.put("room_id", String.valueOf(lValueOf));
        if (value == null || (ownerUserIdString = value.getOwnerUserIdString()) == null) {
            ownerUserIdString = "";
        }
        linkedHashMap.put("anchor_id", ownerUserIdString);
        linkedHashMap.put("function_type", LIZIZ());
        if (value != null && value.isLiveTypeAudio()) {
            str = "voice_live";
        } else {
            str = "video_live";
        }
        linkedHashMap.put("live_type", str);
        linkedHashMap.put("user_type", LinkPanelUtilKt.LJII());
        linkedHashMap.put("play_mode", LIZLLL());
        linkedHashMap.put("show_page_name", showPageName);
        linkedHashMap.put("tag_type", String.valueOf(tagInfo.getTagType()));
        linkedHashMap.put("resource_name", String.valueOf(tagInfo.getPositionTagName()));
        linkedHashMap.put("resource_type", "ksong");
        linkedHashMap.put("midi_id", "");
        LJJIJIIJI(Integer.valueOf(LinkPanelUtilKt.LIZJ()), linkedHashMap);
        MiddlewareLiveLogger.inst().sendLog("livesdk_connection_audience_tag_show", linkedHashMap, IRoom.class);
    }

    public static final void LJJIJLIJ(String str, Map<String, String> map, Object... objArr) {
        MiddlewareLiveLogger.inst().sendLog(str, map, IRoom.class, C274780Aj3.class, objArr);
    }

    public static final void LJJIII(Integer num, Integer num2, Map logMap) {
        String str;
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        if (((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLinkPanelTransitService() == null || (str = TalkRoomLogUtils.LJIIIIZZ) == null) {
            str = "live";
        }
        if (C0Q6W.LJLJLLL()) {
            logMap.put("function_type", str);
            return;
        }
        if (num != null && num.intValue() != 0) {
            String strLIZJ = LIZJ(num, num2);
            if (strLIZJ == null) {
                strLIZJ = "";
            }
            logMap.put("function_type", strLIZJ);
            return;
        }
        logMap.put("function_type", str);
    }

    public static final void LJI(String refuseType, IMessageBoardInfo iMessageBoardInfo, String fromUserId) {
        String str;
        String ownerUserIdString;
        String str2;
        IRoom value;
        Intrinsics.checkNotNullParameter(refuseType, "refuseType");
        Intrinsics.checkNotNullParameter(fromUserId, "fromUserId");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("refuse_type", refuseType);
        LJJIIZI(((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene(), linkedHashMap);
        LJJIII(Integer.valueOf(((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene()), null, linkedHashMap);
        LJJIJIL(linkedHashMap);
        if (LiveInfraPluginProperties.ENABLE_CHATROOM_DISTRIBUTE_TO_FRIEND.LIZ().booleanValue()) {
            str = "on";
        } else {
            str = "off";
        }
        linkedHashMap.put("link_distribute_switch_type", str);
        if (iMessageBoardInfo != null) {
            linkedHashMap.put("request_page", "gift_message_panel");
            linkedHashMap.put("message_text", iMessageBoardInfo.getMsgBoardContent());
        }
        linkedHashMap.put("from_user_id", fromUserId);
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null && (value = room.getValue()) != null) {
            ownerUserIdString = value.getOwnerUserIdString();
        } else {
            ownerUserIdString = null;
        }
        if (Intrinsics.areEqual(fromUserId, ownerUserIdString)) {
            str2 = "anchor";
        } else {
            str2 = "admin";
        }
        linkedHashMap.put("from_user_type", str2);
        LJJIJL(linkedHashMap);
        MiddlewareLiveLogger.inst().sendLog("livesdk_guest_refuse_chat_invited", linkedHashMap, C274780Aj3.class, IRoom.class);
    }

    public static final void LJIJI(int i, int i2, String isSearch, boolean z) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(isSearch, "isSearch");
        if (i == 1) {
            str = "invite";
        } else {
            str = "apply";
        }
        Pair[] pairArr = new Pair[4];
        if (z) {
            str2 = "voice_live";
        } else {
            str2 = "video_live";
        }
        pairArr[0] = TuplesKt.to("live_type", str2);
        pairArr[1] = LJFF();
        pairArr[2] = TuplesKt.to("request_page", str);
        String str3 = "seat";
        if (!Intrinsics.areEqual(str, "seat")) {
            str3 = "card";
            if (!Intrinsics.areEqual(str, "card")) {
                str3 = "icon";
            }
        }
        pairArr[3] = TuplesKt.to("enter_from", str3);
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        mapMutableMapOf.put("show_num", String.valueOf(i2));
        LJJIII(Integer.valueOf(C0BTH.LIZ()), null, mapMutableMapOf);
        LJJIJIIJI(Integer.valueOf(LinkPanelUtilKt.LIZJ()), mapMutableMapOf);
        mapMutableMapOf.put("is_search", isSearch);
        LJJIJLIJ("anchor_invite_search_page_show", mapMutableMapOf, new Object[0]);
    }

    public static final void LJII(int i, String inviteType, String inviteeId, String requestPage) {
        Object obj;
        List<LinkmicPositionItem> listQ;
        Object next;
        Intrinsics.checkNotNullParameter(inviteType, "inviteType");
        Intrinsics.checkNotNullParameter(inviteeId, "inviteeId");
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        HashMap map = new HashMap();
        map.put("invite_type", inviteType);
        inviteeId.toString();
        map.put("invitee_id", inviteeId);
        map.put("request_page", requestPage);
        boolean zBooleanValue = C0C07.LLJJIJIIJIL.LIZ().booleanValue();
        String str = ProfileManager.VERSION;
        if (!zBooleanValue) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        map.put("is_invite_only", obj);
        ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserInfoCenter = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLinkUserInfoCenter();
        if (linkUserInfoCenter != null && (listQ = linkUserInfoCenter.Q()) != null) {
            Iterator<T> it = listQ.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (((int) ((LinkmicPositionItem) next).getPosition()) == i) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            LinkmicPositionItem linkmicPositionItem = (LinkmicPositionItem) next;
            if (linkmicPositionItem != null) {
                if (linkmicPositionItem.getStatus() != LinkmicPositionItem.LinkmicPositionStatus.LOCKED.ordinal()) {
                    str = "0";
                }
                map.put("is_lock", str);
            }
        }
        int currentScene = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene();
        if (((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).dynamicFromAudience()) {
            map.put("function_type2", "new_audience");
        }
        LJJIIZI(currentScene, map);
        LJJIJIL(map);
        LJJIJL(map);
        map.put("play_mode", LIZLLL());
        LJJIJIIJI(Integer.valueOf(currentScene), map);
        LJJIIZ(map);
        String strLJIL = LJIL(Integer.valueOf(LinkPanelUtilKt.LIZLLL()), ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentPlayModes());
        if (strLJIL != null) {
            map.put("layout_type", strLJIL);
        }
        LJJIIJZLJL(i, map);
        MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_audience_connection_invite", map, C274780Aj3.class, IRoom.class);
    }

    public static final void LJIIIZ(String inviteeId, String str, boolean z, boolean z2, boolean z3, boolean z4) {
        String str2;
        Object obj;
        String str3;
        String str4;
        Object obj2;
        Object obj3;
        String strValueOf;
        Object obj4;
        Intrinsics.checkNotNullParameter(inviteeId, "inviteeId");
        if (LJIIIIZZ()) {
            HashMap map = new HashMap();
            if (z) {
                str2 = "voice_live";
            } else {
                str2 = "video_live";
            }
            map.put("live_type", str2);
            LJJIII(Integer.valueOf(((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene()), null, map);
            inviteeId.toString();
            map.put("invitee_id", inviteeId);
            map.put("invitee_type", str);
            boolean zAreEqual = Intrinsics.areEqual(str, "AI_guest");
            String str5 = ProfileManager.VERSION;
            if (!zAreEqual) {
                obj = "0";
            } else {
                obj = ProfileManager.VERSION;
            }
            map.put("is_AI_guest", obj);
            if (z2) {
                str3 = "online";
            } else {
                str3 = BuiltinFetcher.BUILTIN_DIR;
            }
            map.put("online_status", str3);
            if (Intrinsics.areEqual(C309360Bxj.LJIIJ().isAnchor(), Boolean.TRUE)) {
                str4 = "anchor";
            } else {
                str4 = "admin";
            }
            map.put("user_type", str4);
            if (!z3) {
                obj2 = "0";
            } else {
                obj2 = ProfileManager.VERSION;
            }
            map.put("icon_type", obj2);
            LJJIJIIJIL(map);
            if (!z4) {
                obj3 = "0";
            } else {
                obj3 = ProfileManager.VERSION;
            }
            map.put("if_invitee_subscribe", obj3);
            boolean z5 = true;
            if (((IMultiLinkServiceExternal) ServiceManager.LJIIJ(IMultiLinkServiceExternal.class)).getPkServiceExternal().LJFF() != 1) {
                z5 = false;
            }
            String strLJJIJIL = "";
            if (!z5) {
                strValueOf = "";
            } else {
                strValueOf = String.valueOf(((IMultiLinkServiceExternal) ServiceManager.LJIIJ(IMultiLinkServiceExternal.class)).getMultiDataHolderExternal().LJJJJLL());
            }
            map.put("pk_id", strValueOf);
            if (!z5) {
                obj4 = "0";
            } else {
                obj4 = ProfileManager.VERSION;
            }
            map.put("is_in_pk", obj4);
            if (LinkPanelUtilKt.LJJIJIIJIL()) {
                strLJJIJIL = LinkPanelUtilKt.LJJIJIL();
                strLJJIJIL.toString();
            }
            map.put("admin_id", strLJJIJIL);
            if (!LinkPanelUtilKt.LJJIJIIJIL()) {
                str5 = "0";
            }
            map.put("is_admin", str5);
            LJJIJLIJ("livesdk_anchor_invitee_show", map, new Object[0]);
        }
    }

    public static final void LJIIZILJ(String actionType, int i, String page, int i2, int i3, int i4) {
        String str;
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        Intrinsics.checkNotNullParameter(page, "page");
        if (i == 1) {
            str = "invite";
        } else {
            str = "apply";
        }
        Pair[] pairArr = new Pair[3];
        pairArr[0] = LJFF();
        pairArr[1] = TuplesKt.to("request_page", str);
        String str2 = "seat";
        if (!Intrinsics.areEqual(str, "seat")) {
            str2 = "card";
            if (!Intrinsics.areEqual(str, "card")) {
                str2 = "icon";
            }
        }
        pairArr[2] = TuplesKt.to("enter_from", str2);
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        LJJIII(Integer.valueOf(C0BTH.LIZ()), null, mapMutableMapOf);
        LJJIJIIJI(Integer.valueOf(LinkPanelUtilKt.LIZJ()), mapMutableMapOf);
        mapMutableMapOf.put("action_type", actionType);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("applicant", String.valueOf(i2));
        jSONObject.put("audience", String.valueOf(i3));
        jSONObject.put("mutual", String.valueOf(i4));
        mapMutableMapOf.put("show_num", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        LJJIJLIJ("anchor_invite_page_search_entry", mapMutableMapOf, new Object[0]);
    }

    public static final void LJIIJJI(int i, int i2, String requestPage, int i3, String enterFrom, String str, boolean z) throws JSONException {
        String str2;
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Pair[] pairArr = new Pair[4];
        if (z) {
            str2 = "voice_live";
        } else {
            str2 = "video_live";
        }
        pairArr[0] = TuplesKt.to("live_type", str2);
        pairArr[1] = LJFF();
        pairArr[2] = TuplesKt.to("request_page", requestPage);
        pairArr[3] = TuplesKt.to("enter_from", enterFrom);
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        if (!TextUtils.isEmpty(str)) {
            mapMutableMapOf.put("is_task", ProfileManager.VERSION);
            Intrinsics.checkNotNull(str);
            mapMutableMapOf.put("activity_name", str);
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("applicant", String.valueOf(i));
        jSONObject.put("audience", String.valueOf(i2));
        jSONObject.put("mutual", String.valueOf(i3));
        mapMutableMapOf.put("show_num", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        LJJIII(Integer.valueOf(C0BTH.LIZ()), null, mapMutableMapOf);
        LJJIJIIJI(Integer.valueOf(LinkPanelUtilKt.LIZJ()), mapMutableMapOf);
        LJJIJLIJ("anchor_invite_page_show", mapMutableMapOf, new Object[0]);
    }

    public static void LJIIL(boolean z, String inviteeId, boolean z2, String str, boolean z3, String str2, int i) {
        String str3;
        String str4;
        String str5;
        Object obj;
        String strValueOf;
        Object obj2;
        Object obj3;
        if ((i & 32) != 0) {
            str2 = null;
        }
        Intrinsics.checkNotNullParameter(inviteeId, "inviteeId");
        HashMap map = new HashMap();
        LJJIII(Integer.valueOf(((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene()), null, map);
        if (z) {
            str3 = "voice_live";
        } else {
            str3 = "video_live";
        }
        map.put("live_type", str3);
        if (z2) {
            str4 = "online";
        } else {
            str4 = BuiltinFetcher.BUILTIN_DIR;
        }
        map.put("online_status", str4);
        map.put("enter_from", "live_detail");
        map.put("request_page", str);
        if (Intrinsics.areEqual(C309360Bxj.LJIIJ().isAnchor(), Boolean.TRUE)) {
            str5 = "anchor";
        } else if (LinkPanelUtilKt.LJJIJIIJIL()) {
            str5 = "admin";
        } else {
            str5 = "link_user";
        }
        map.put("user_type", str5);
        inviteeId.toString();
        map.put("invitee_id", inviteeId);
        boolean zIsEmpty = TextUtils.isEmpty(str2);
        String str6 = ProfileManager.VERSION;
        if (!zIsEmpty) {
            map.put("is_task", ProfileManager.VERSION);
            Intrinsics.checkNotNull(str2);
            map.put("activity_name", str2);
        }
        LJJIJL(map);
        if (!z3) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        map.put("if_invitee_subscribe", obj);
        boolean z4 = true;
        if (((IMultiLinkServiceExternal) ServiceManager.LJIIJ(IMultiLinkServiceExternal.class)).getPkServiceExternal().LJFF() != 1) {
            z4 = false;
        }
        String strLJJIJIL = "";
        if (!z4) {
            strValueOf = "";
        } else {
            strValueOf = String.valueOf(((IMultiLinkServiceExternal) ServiceManager.LJIIJ(IMultiLinkServiceExternal.class)).getMultiDataHolderExternal().LJJJJLL());
        }
        map.put("pk_id", strValueOf);
        if (!z4) {
            obj2 = "0";
        } else {
            obj2 = ProfileManager.VERSION;
        }
        map.put("is_in_pk", obj2);
        if (LinkPanelUtilKt.LJJIJIIJIL()) {
            strLJJIJIL = LinkPanelUtilKt.LJJIJIL();
            strLJJIJIL.toString();
        }
        map.put("admin_id", strLJJIJIL);
        if (!LinkPanelUtilKt.LJJIJIIJIL()) {
            obj3 = "0";
        } else {
            obj3 = ProfileManager.VERSION;
        }
        map.put("is_admin", obj3);
        if (!C0C07.LLJJIJIIJIL.LIZ().booleanValue()) {
            str6 = "0";
        }
        map.put("is_invite_only", str6);
        if (((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).dynamicFromAudience()) {
            map.put("function_type2", "new_audience");
        }
        LJJIJLIJ("livesdk_anchor_friend_connection_invite", map, new Object[0]);
    }

    public static final void LJJIL(String str, boolean z, String fanTicket, String relationship, String topPos, String userLevel, Long l, String str2, String str3) {
        String str4;
        String str5;
        Intrinsics.checkNotNullParameter(fanTicket, "fanTicket");
        Intrinsics.checkNotNullParameter(relationship, "relationship");
        Intrinsics.checkNotNullParameter(topPos, "topPos");
        Intrinsics.checkNotNullParameter(userLevel, "userLevel");
        HashMap map = new HashMap();
        int currentScene = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene();
        if (currentScene != 5 && currentScene != 9) {
            str4 = "video_live";
        } else {
            str4 = "voice_live";
        }
        map.put("live_type", str4);
        ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene();
        String strLJJIJIL = "";
        if (str == null) {
            str = "";
        }
        map.put("applicant_id", str);
        String str6 = ProfileManager.VERSION;
        map.put("is_application_valid", ProfileManager.VERSION);
        if (z) {
            str5 = "anchor";
        } else {
            str5 = "administrator";
        }
        map.put("pass_type", str5);
        if (TextUtils.isEmpty("")) {
            map.put("is_application", "0");
        } else {
            map.put("is_application", ProfileManager.VERSION);
            map.put("application_message", "");
        }
        map.put("request_page", "list");
        LJJIJIIJIL(map);
        if ((z || LinkPanelUtilKt.LJJIJIIJIL()) && C0Q6W.LJIJ() == 1) {
            map.put("ordering_mode", LJ());
            map.put("money", fanTicket);
            map.put("relationship", relationship);
            map.put("top_r", topPos);
            map.put("contribution_level", userLevel);
        }
        if (l != null) {
            l.longValue();
            map.put("tag_type", String.valueOf(l));
        }
        if (LinkPanelUtilKt.LJJIJIIJIL()) {
            strLJJIJIL = LinkPanelUtilKt.LJJIJIL();
            strLJJIJIL.toString();
        }
        map.put("admin_id", strLJJIJIL);
        if (!LinkPanelUtilKt.LJJIJIIJIL()) {
            str6 = "0";
        }
        map.put("is_admin", str6);
        map.put("label_name_live", String.valueOf(str2));
        if (str3 != null && str3.length() > 0) {
            map.put("interactive_info", String.valueOf(str3));
        }
        map.put("module_type", "request");
        MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_audience_connection_pass_show", map, IRoom.class, C274780Aj3.class);
    }

    public static final void LJJIFFI(String applicantId, String passType, List<KtvMusic> songList, String page, boolean z, String fanTicket, String relationship, String topPos, String userLevel, boolean z2, Long l, boolean z3, Map<String, String> other) {
        Object obj;
        boolean z4;
        Object obj2;
        InterfaceC294680Ba3 interfaceC294680Ba3PaidLinkMicContext;
        InterfaceC294910BaQ widget;
        String str;
        Intrinsics.checkNotNullParameter(applicantId, "applicantId");
        Intrinsics.checkNotNullParameter(passType, "passType");
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(fanTicket, "fanTicket");
        Intrinsics.checkNotNullParameter(relationship, "relationship");
        Intrinsics.checkNotNullParameter(topPos, "topPos");
        Intrinsics.checkNotNullParameter(userLevel, "userLevel");
        Intrinsics.checkNotNullParameter(other, "other");
        HashMap map = new HashMap();
        applicantId.toString();
        map.put("applicant_id", applicantId);
        map.put("pass_type", passType);
        if (page.length() != 0) {
            map.put("request_page", page);
        }
        String str2 = "0";
        if (!z) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        map.put("is_application", obj);
        int currentScene = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene();
        LJJIII(Integer.valueOf(currentScene), null, map);
        Integer numValueOf = Integer.valueOf(currentScene);
        if (songList != null && !songList.isEmpty()) {
            z4 = false;
        } else {
            z4 = true;
        }
        boolean z5 = !z4;
        if (numValueOf != null && numValueOf.intValue() == 9 && z5) {
            map.put("guest_connection_type", "live_song");
        } else {
            map.put("guest_connection_type", "live_chat");
        }
        if (currentScene != 0 && songList != null && !songList.isEmpty()) {
            Intrinsics.checkNotNullParameter(songList, "songList");
            StringBuilder sb = new StringBuilder();
            StringBuilder sb2 = new StringBuilder();
            int i = 0;
            for (Object obj3 : songList) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                KtvMusic ktvMusic = (KtvMusic) obj3;
                if (i > 0) {
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
                sb.append(ktvMusic.getId());
                sb2.append(ktvMusic.getTitle());
                i = i2;
            }
            map.put("song_id", sb.toString());
            map.put("song_name", sb2.toString());
        }
        if (C0Q6W.LJIJ() == 1) {
            map.put("ordering_mode", LJ());
            fanTicket.toString();
            map.put("money", fanTicket);
            map.put("relationship", relationship);
            map.put("top_r", topPos);
            map.put("contribution_level", userLevel);
        }
        if (l != null) {
            map.put("tag_type", String.valueOf(l.longValue()));
        }
        LJJIJIL(map);
        LJJIIZI(currentScene, map);
        LJJIJIIJIL(map);
        if (!z2) {
            obj2 = "0";
        } else {
            obj2 = ProfileManager.VERSION;
        }
        map.put("if_invitee_subscribe", obj2);
        LJJIIZ(map);
        if (LinkPanelUtilKt.LJIL() && (interfaceC294680Ba3PaidLinkMicContext = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).paidLinkMicContext()) != null && (widget = interfaceC294680Ba3PaidLinkMicContext.getWidget()) != null && !widget.Cf()) {
            if (!Intrinsics.areEqual(other.get("paid_amount"), "0")) {
                str = "priority";
            } else {
                str = LiveAudienceAvatarConfig.DEFAULT;
            }
            map.put("queue_from", str);
        }
        if (!other.isEmpty()) {
            String str3 = other.get("position");
            if (str3 != null) {
                str2 = str3;
            }
            map.put("order", str2);
        }
        LJJIJIIJI(Integer.valueOf(currentScene), map);
        LJJIJIIJIL(map);
        if (z3) {
            map.put("is_enlarge_seat", ProfileManager.VERSION);
        }
        MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_audience_connection_pass", map, C274780Aj3.class, IRoom.class);
    }
}
