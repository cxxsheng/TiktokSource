package com.bytedance.android.livesdk.ktvimpl.base.logger;

import X.C0C07;
import X.C0C5M;
import X.C0C62;
import X.C0C7H;
import X.C0C8G;
import X.C0CBI;
import X.C0CCE;
import X.C0PR0;
import X.C0PR1;
import X.C0PSC;
import X.C0PSE;
import X.C0PWP;
import X.C0PWW;
import X.C268680AYd;
import X.C269520AaZ;
import X.C270210Abg;
import X.C270760AcZ;
import X.C271170AdE;
import X.C274780Aj3;
import X.C309360Bxj;
import X.C310440BzT;
import X.C310600Bzj;
import X.C648850PQi;
import X.C650330PWa;
import X.C651420Pa5;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC1591810rPs;
import X.InterfaceC1702406ep;
import X.InterfaceC649050PRc;
import X.InterfaceC651360PZz;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.ktv.common.model.api.GuessWord;
import com.bytedance.android.live.ktv.common.util.KtvUtilsKt;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.multilink.internal.api.core.service.IMultiLinkInternalService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.interact.model.LinkMicPlayMode;
import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.log.filter.IMiddlewarePageFilter;
import com.bytedance.android.livesdk.message.model.KtvChallengeType;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdk.message.model.PersonalSongInfo;
import com.bytedance.android.livesdk.utils.JsonUtilsKt;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.AFLambdaS369S0000000_15;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class KtvLoggerHelper implements InterfaceC651360PZz {
    public static Long LIZIZ;
    public static final KtvLoggerHelper LIZ = new KtvLoggerHelper();
    public static final Map<String, Boolean> LIZJ = new LinkedHashMap();
    public static final String LIZLLL = "room_link_status";

    public static int LJJ() {
        return ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene();
    }

    public static String LJJIIZI() {
        KtvContext.L1.getClass();
        if (C0PWP.LJ() == 8) {
            return "voice_live";
        }
        return C270760AcZ.LIZLLL();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static String LJJIJIIJIL() {
        if (C270760AcZ.LJIIIIZZ()) {
            return "anchor";
        }
        Integer num = (Integer) C0C7H.LJIIJ().LIZIZ;
        if (num != null && num.intValue() == 2) {
            return "guest";
        }
        return "user";
    }

    public static int LJJIJ() {
        if (C310600Bzj.LIZ()) {
            Integer numLIZ = C0C07.LJIIIIZZ.LIZ();
            if (numLIZ != null && numLIZ.intValue() == 1) {
                return 1;
            }
            return 0;
        }
        Integer numLIZ2 = C0C07.LJII.LIZ();
        if (numLIZ2 != null && numLIZ2.intValue() == 1) {
            return 1;
        }
        return 0;
    }

    @Override // X.InterfaceC651360PZz
    public final void LJIIIIZZ() {
        HashMap map = new HashMap();
        map.put("live_type", C270760AcZ.LIZLLL());
        map.put("function_type2", ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getFunctionType2());
        MiddlewareLiveLogger.inst().sendLog("livesdk_ksong_oppo_echo_setting_guide_click", map, IRoom.class, C274780Aj3.class);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Integer LJJI() {
        /*
            X.0rPs r2 = X.C309360Bxj.LJIIJ()
            if (r2 == 0) goto L50
            X.04Zt r0 = r2.getRoom()
            if (r0 == 0) goto L17
            java.lang.Object r0 = r0.getValue()
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = (com.bytedance.android.livesdkapi.depend.model.live.IRoom) r0
            if (r0 == 0) goto L17
            r0.isLiveTypeAudio()
        L17:
            X.04Zt r0 = r2.getRoom()
            if (r0 == 0) goto L50
            java.lang.Object r0 = r0.getValue()
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = (com.bytedance.android.livesdkapi.depend.model.live.IRoom) r0
            if (r0 == 0) goto L50
            boolean r1 = r0.isLiveTypeAudio()
            r0 = 1
            if (r1 != r0) goto L50
        L2c:
            r1 = 0
            if (r0 == 0) goto L52
            X.0C62 r0 = X.C309360Bxj.LJFF()
            if (r0 == 0) goto L4f
            X.06ep r0 = r0.LJJ()
            if (r0 == 0) goto L4f
            java.lang.Object r0 = r0.getValue()
            X.0C5u r0 = (X.InterfaceC312270C5u) r0
            if (r0 == 0) goto L4f
            X.0C5w r0 = r0.LJJIII()
            if (r0 == 0) goto L4f
            int r0 = r0.LIZIZ
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
        L4f:
            return r1
        L50:
            r0 = 0
            goto L2c
        L52:
            if (r2 == 0) goto L6e
            X.06ep r0 = r2.LLIIZ()
            if (r0 == 0) goto L6e
            java.lang.Object r0 = r0.getValue()
            X.0CCE r0 = (X.C0CCE) r0
            if (r0 == 0) goto L6e
            X.0C5M r0 = r0.LJJIII()
            if (r0 == 0) goto L6e
            int r0 = r0.LIZJ
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
        L6e:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.base.logger.KtvLoggerHelper.LJJI():java.lang.Integer");
    }

    public static String LJJIIZ() {
        InterfaceC1702406ep<C310440BzT> interfaceC1702406epLJIJ;
        C310440BzT value;
        C0C62 c0c62LJFF = C309360Bxj.LJFF();
        if (c0c62LJFF != null && (interfaceC1702406epLJIJ = c0c62LJFF.LJIJ()) != null && (value = interfaceC1702406epLJIJ.getValue()) != null && value.bl1().getValue().size() > 0) {
            Sequence sequenceFilter = SequencesKt___SequencesKt.filter(SequencesKt___SequencesKt.map(CollectionsKt___CollectionsKt.asSequence(value.bl1().getValue()), AFLambdaS369S0000000_15.get$arr$(183)), AFLambdaS358S0000000_6.get$arr$(231));
            if (!SequencesKt___SequencesKt.none(sequenceFilter)) {
                return SequencesKt___SequencesKt.joinToString$default(sequenceFilter, Constants.ACCEPT_TIME_SEPARATOR_SP, "[", "]", 0, null, null, 56, null);
            }
            return "[normal]";
        }
        return "[normal]";
    }

    public static void LJJJLL() {
        if (C270760AcZ.LJIIIIZZ()) {
            return;
        }
        HashMap map = new HashMap();
        map.put("function_type", "ktv");
        map.put("function_type2", "ktv");
        map.put("layout_type", LiveAudienceAvatarConfig.DEFAULT);
        LIZIZ = Long.valueOf(System.currentTimeMillis());
        MiddlewareLiveLogger.inst().sendLog("livesdk_audience_ktv_room_watch", map, IRoom.class, new C274780Aj3());
    }

    public static void LJJL() {
        String str;
        if (C270760AcZ.LJIIIIZZ()) {
            HashMap map = new HashMap();
            KtvContext.L1.getClass();
            if (Intrinsics.areEqual(C0PWP.LJI().P0, Boolean.TRUE)) {
                str = "live_take_page";
            } else {
                str = "ktv_tab";
            }
            map.put("source", str);
            LIZIZ = Long.valueOf(System.currentTimeMillis());
            MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_ktv_mode_open_success", map, IRoom.class, new C274780Aj3());
        }
    }

    public static void LJJII(Map map) {
        map.put("function_type", LJJIJIIJI(C270760AcZ.LIZJ()));
        map.put("function_type2", LJJIJIIJI(C270760AcZ.LIZJ()));
    }

    public static void LJJLIIIJJI(Map logMap) {
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        String strLJJLIIIJILLIZJL = LJJLIIIJILLIZJL(LJJI());
        if (strLJJLIIIJILLIZJL != null) {
            logMap.put("layout_type", strLJJLIIIJILLIZJL);
        }
    }

    public static String LJJIIJ(Integer num) {
        int value = KtvChallengeType.KTV_CHALLENGE_TYPE_GIFT.getValue();
        if (num != null && num.intValue() == value) {
            return "gift";
        }
        int value2 = KtvChallengeType.KTV_CHALLENGE_TYPE_MIDI.getValue();
        if (num != null && num.intValue() == value2) {
            return "midi_score";
        }
        int value3 = KtvChallengeType.KTV_CHALLENGE_TYPE_LIKE.getValue();
        if (num != null && num.intValue() == value3) {
            return "like";
        }
        return "";
    }

    public static void LJJJJL(String resourceType) {
        Intrinsics.checkNotNullParameter(resourceType, "resourceType");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("resource_type", resourceType);
        linkedHashMap.put("action_type", "open");
        linkedHashMap.put("user_type", LJJIJIIJIL());
        LJJII(linkedHashMap);
        MiddlewareLiveLogger.inst().sendLog("livesdk_audience_ksong_resource_more_icon_click", linkedHashMap, IRoom.class);
    }

    public static void LJJJLIIL(String show_page) {
        Intrinsics.checkNotNullParameter(show_page, "show_page");
        HashMap map = new HashMap();
        LJJII(map);
        map.put("live_type", LJJIIZI());
        map.put("show_page", show_page);
        MiddlewareLiveLogger.inst().sendLog("livesdk_ktv_sing_challenge_open_entrance_show", map, IRoom.class, C274780Aj3.class);
    }

    public static void LJJLIIIJJIZ(Map map) {
        InterfaceC1162704Zy<C0PWW> interfaceC1162704ZyEl1;
        C0PWW value;
        long jLongValue;
        C650330PWa.n.getClass();
        C650330PWa c650330PWaLIZ = C268680AYd.LIZ();
        if (c650330PWaLIZ != null && (interfaceC1162704ZyEl1 = c650330PWaLIZ.el1()) != null && (value = interfaceC1162704ZyEl1.getValue()) != null) {
            Long lZk1 = value.Zk1();
            if (lZk1 != null) {
                jLongValue = lZk1.longValue();
            } else {
                jLongValue = 0;
            }
            map.put("applicant_cnt", String.valueOf(jLongValue));
        }
    }

    public static void LJJLIIIJLLLLLLLZ(Map logMap) {
        List<Integer> list;
        InterfaceC1702406ep<C0CCE> interfaceC1702406epLLIIZ;
        C0CCE value;
        C0C5M c0c5mLJJIII;
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        C0C62 c0c62LJFF = C309360Bxj.LJFF();
        if (c0c62LJFF != null && (interfaceC1702406epLLIIZ = c0c62LJFF.LLIIZ()) != null && (value = interfaceC1702406epLLIIZ.getValue()) != null && (c0c5mLJJIII = value.LJJIII()) != null) {
            list = c0c5mLJJIII.LIZIZ;
        } else {
            list = null;
        }
        if (list != null) {
            if (LinkMicPlayMode.haveDynamicLayoutPlayMode(list)) {
                logMap.put("seat_fit_status", "on");
                return;
            } else {
                logMap.put("seat_fit_status", "off");
                return;
            }
        }
        logMap.put("seat_fit_status", "off");
    }

    public static void LJJJLZIJ(String over_path) {
        Long l;
        long jCurrentTimeMillis;
        Intrinsics.checkNotNullParameter(over_path, "over_path");
        if (!C270760AcZ.LJIIIIZZ() && (l = LIZIZ) != null && l.longValue() != 0) {
            HashMap map = new HashMap();
            map.put("over_type", over_path);
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            Long l2 = LIZIZ;
            if (l2 != null) {
                jCurrentTimeMillis = l2.longValue();
            } else {
                jCurrentTimeMillis = System.currentTimeMillis();
            }
            map.put("duration", String.valueOf((int) ((jCurrentTimeMillis2 - jCurrentTimeMillis) / 1000.0f)));
            map.put("function_type", "ktv");
            map.put("function_type2", "ktv");
            map.put("layout_type", LiveAudienceAvatarConfig.DEFAULT);
            LIZIZ = 0L;
            MiddlewareLiveLogger.inst().sendLog("livesdk_audience_ktv_room_watch_duration", map, IRoom.class, new C274780Aj3());
        }
    }

    public static void LJJJZ(String over_path) {
        long jCurrentTimeMillis;
        Intrinsics.checkNotNullParameter(over_path, "over_path");
        if (!C270760AcZ.LJIIIIZZ()) {
            return;
        }
        HashMap map = new HashMap();
        map.put("over_path", over_path);
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        Long l = LIZIZ;
        if (l != null) {
            jCurrentTimeMillis = l.longValue();
        } else {
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        map.put("duration", String.valueOf((int) ((jCurrentTimeMillis2 - jCurrentTimeMillis) / 1000.0f)));
        map.put("function_type", "ktv");
        map.put("function_type2", "ktv");
        LIZIZ = 0L;
        MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_ktv_mode_over", map, IRoom.class, new C274780Aj3());
    }

    public static String LJJLIIIJILLIZJL(Integer num) {
        InterfaceC1702406ep<C0CCE> interfaceC1702406epLLIIZ;
        C0CCE value;
        C0C5M c0c5mLJJIII;
        List<Integer> list = null;
        if (num == null) {
            return null;
        }
        num.intValue();
        Lazy lazy = KtvUtilsKt.LIZ;
        C0C62 c0c62LJFF = C309360Bxj.LJFF();
        if (c0c62LJFF != null && (interfaceC1702406epLLIIZ = c0c62LJFF.LLIIZ()) != null && (value = interfaceC1702406epLLIIZ.getValue()) != null && (c0c5mLJJIII = value.LJJIII()) != null) {
            list = c0c5mLJJIII.LIZIZ;
        }
        if (!LinkMicPlayMode.haveDynamicLayoutPlayMode(list) && num.intValue() != 2 && num.intValue() != 7) {
            if (num.intValue() != 3 && num.intValue() != 6) {
                return LiveAudienceAvatarConfig.DEFAULT;
            }
            return "seat_enlarge";
        }
        return "seat_fit";
    }

    public static void LJJLIIIJL(Map logMap) {
        IMiddlewarePageFilter iMiddlewarePageFilter;
        String relevantLiveEnterRoomExtraParams;
        JSONObject jsonObject;
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        try {
            ILiveLogFilter filter = MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class);
            if ((filter instanceof IMiddlewarePageFilter) && (iMiddlewarePageFilter = (IMiddlewarePageFilter) filter) != null && (relevantLiveEnterRoomExtraParams = iMiddlewarePageFilter.getRelevantLiveEnterRoomExtraParams()) != null && (jsonObject = JsonUtilsKt.toJsonObject(relevantLiveEnterRoomExtraParams)) != null) {
                String strOptString = jsonObject.optString("video_id");
                if (strOptString != null) {
                    logMap.put("video_id", strOptString);
                }
                String strOptString2 = jsonObject.optString("video_live_label");
                if (strOptString2 != null) {
                    logMap.put("video_live_label", strOptString2);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ktv.ba.log3.ktv4", "purel4livitlma", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.e("KtvLoggerHelper", "can't parse json for relevant log", e);
        }
    }

    public static String LJJLIIJ(int i) {
        String str;
        StringBuilder sb = StringBuilderCache.get();
        if (i != 13) {
            if (i != 19) {
                if (i != 21) {
                    if (i != 23) {
                        if (i != Integer.MAX_VALUE) {
                            if (i != 16) {
                                if (i != 17) {
                                    switch (i) {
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
        return StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC651360PZz
    public final void LJIJJLI(String requestPage) {
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        HashMap map = new HashMap();
        map.put("user_type", LJJIJIIJIL());
        map.put("function_type", ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getFunctionType2());
        map.put("function_type2", ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getFunctionType2());
        map.put("request_page", requestPage);
        map.put("live_type", LJJIIZI());
        C648850PQi.LIZIZ(map);
        MiddlewareLiveLogger.inst().sendLog("song_feedback_show", map, IRoom.class, C274780Aj3.class);
    }

    @Override // X.InterfaceC651360PZz
    public final void LJIL(boolean z) {
        String str;
        String str2;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("user_type", LJJIJIIJIL());
        linkedHashMap.put("live_type", LJJIIZI());
        LJJII(linkedHashMap);
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        linkedHashMap.put("is_ksong", str);
        if (Intrinsics.areEqual(C309360Bxj.LJIIJ().isAnchor(), Boolean.TRUE)) {
            ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserInfoCenter = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLinkUserInfoCenter();
            if (linkUserInfoCenter != null && linkUserInfoCenter.LIZJ() > 0) {
                str2 = "end_ahead";
            } else {
                str2 = LiveAudienceAvatarConfig.DEFAULT;
            }
            linkedHashMap.put("request_page", str2);
        }
        MiddlewareLiveLogger.inst().sendLog("livesdk_live_chat_feedback_show", linkedHashMap, C274780Aj3.class, IRoom.class);
    }

    public static String LJJIJIIJI(String functionType) {
        boolean z;
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        int iLJJ;
        Intrinsics.checkNotNullParameter(functionType, "functionType");
        KtvContext.L1.getClass();
        if (C0PWP.LJIIIZ()) {
            Integer numLJJI = LJJI();
            if (numLJJI != null && numLJJI.intValue() == 61) {
                return "chorus";
            }
            return "ktv";
        }
        if (LJJ() == 0) {
            functionType = "live";
        }
        if (((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).dynamicFromAudience()) {
            return "new_audience";
        }
        if (LJJ() == 4) {
            return "audience";
        }
        if (LJJ() == 5) {
            z = true;
        } else {
            z = false;
        }
        if (!z && (iLJJ = LJJ()) != 8 && iLJJ != 12 && iLJJ != 4) {
            return functionType;
        }
        if (LJJ() != 12) {
            InterfaceC1591810rPs interfaceC1591810rPsLJIIJ = C309360Bxj.LJIIJ();
            if (interfaceC1591810rPsLJIIJ != null && (room = interfaceC1591810rPsLJIIJ.getRoom()) != null && (value = room.getValue()) != null && LinkMicPlayMode.isEqualOnVoice(value)) {
                return "party";
            }
            return "radio";
        }
        return "party";
    }

    @Override // X.InterfaceC651360PZz
    public final void LJIIL(String tag, Throwable throwable) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        ALogger.e(tag, throwable);
    }

    public static void LJJIFFI(DataCenter dataCenter, HashMap map) {
        String strLIZ = C270760AcZ.LIZ(dataCenter);
        String strLJI = C270760AcZ.LJI();
        LJJII(map);
        if (strLJI.length() > 0) {
            map.put("user_type", strLJI);
        }
        if (strLIZ.length() > 0) {
            map.put("room_type", strLIZ);
        }
        map.put("live_type", LJJIIZI());
    }

    public static void LJJIII(MusicPanel musicPanel, HashMap map) {
        KtvMusic music = musicPanel.getMusic();
        if (music != null) {
            map.put("song_id", String.valueOf(music.LJIILIIL()));
            map.put("song_name", music.getTitle());
        }
        map.put("from_request_type", musicPanel.getFromRequestType());
    }

    public static void LJJIL(String clickType, String songId) {
        Intrinsics.checkNotNullParameter(clickType, "clickType");
        Intrinsics.checkNotNullParameter(songId, "songId");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("click_type", clickType);
        linkedHashMap.put("song_id", songId);
        linkedHashMap.put("enter_from", "music_effect");
        LJJII(linkedHashMap);
        MiddlewareLiveLogger.inst().sendLog("livesdk_interact_music_select_trail_click", linkedHashMap, IRoom.class);
    }

    public static void LJJJJ(String liveType, String roomType) {
        Intrinsics.checkNotNullParameter(liveType, "liveType");
        Intrinsics.checkNotNullParameter(roomType, "roomType");
        HashMap map = new HashMap(2);
        map.put("live_type", liveType);
        map.put("room_type", roomType);
        LJJII(map);
        MiddlewareLiveLogger.inst().sendLog("anchor_ksong_exit_click", map, IRoom.class);
    }

    @Override // X.InterfaceC651360PZz
    public final void LIZJ(String userId, String enterFrom) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("user_id", userId);
        linkedHashMap.put("enter_from", enterFrom);
        LJJII(linkedHashMap);
        MiddlewareLiveLogger.inst().sendLog("livesdk_solo_ktv_show", linkedHashMap, IRoom.class);
    }

    @Override // X.InterfaceC651360PZz
    public final void LJIIIZ(String userId, String enterFrom) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("user_id", userId);
        linkedHashMap.put("enter_from", enterFrom);
        LJJII(linkedHashMap);
        MiddlewareLiveLogger.inst().sendLog("livesdk_solo_ktv_click", linkedHashMap, IRoom.class);
    }

    public static void LJJJJLI(String key, Map map) {
        IRoom value;
        String ownerUserIdString;
        String string;
        InterfaceC1162204Zt<IRoom> room;
        Intrinsics.checkNotNullParameter(key, "key");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        InterfaceC1591810rPs interfaceC1591810rPsLJIIJ = C309360Bxj.LJIIJ();
        if (interfaceC1591810rPsLJIIJ != null && (room = interfaceC1591810rPsLJIIJ.getRoom()) != null) {
            value = room.getValue();
        } else {
            value = null;
        }
        linkedHashMap.put("live_type", "voice_live");
        String str = "";
        if (value == null || (ownerUserIdString = value.getOwnerUserIdString()) == null) {
            ownerUserIdString = "";
        }
        linkedHashMap.put("anchor_id", ownerUserIdString);
        if (value != null && (string = Long.valueOf(value.getRoomId()).toString()) != null) {
            str = string;
        }
        linkedHashMap.put("room_id", str);
        linkedHashMap.put("function_type", "ktv");
        if (map != null) {
            linkedHashMap.putAll(map);
        }
        MiddlewareLiveLogger.inst().sendLog(key, linkedHashMap, C274780Aj3.class, IRoom.class);
    }

    @Override // X.InterfaceC651360PZz
    public final void LJ(int i, GuessWord guessWord) {
        Intrinsics.checkNotNullParameter(guessWord, "guessWord");
        HashMap map = new HashMap();
        map.put("word_source", "sug");
        map.put("word_position", String.valueOf(i));
        map.put("word_content", guessWord.getContent());
        map.put("group_id", guessWord.getGroupId());
        map.put("impr_id", guessWord.getImprId());
        MiddlewareLiveLogger.inst().sendLogWithPrefixCheck("trending_words_click", false, map, new Object[0]);
    }

    @Override // X.InterfaceC651360PZz
    public final void LJI(int i, GuessWord guessWord) {
        Intrinsics.checkNotNullParameter(guessWord, "guessWord");
        HashMap map = new HashMap();
        map.put("word_source", "sug");
        map.put("word_position", String.valueOf(i));
        map.put("word_content", guessWord.getContent());
        map.put("group_id", guessWord.getGroupId());
        map.put("impr_id", guessWord.getImprId());
        MiddlewareLiveLogger.inst().sendLogWithPrefixCheck("trending_words_show", false, map, new Object[0]);
    }

    @JvmStatic
    public static final String LJJIIJZLJL(Integer num, Integer num2) {
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        if (num != null) {
            num.intValue();
            if (num.intValue() == 5) {
                if (num2 != null && num2.intValue() != 0) {
                    if (num2.intValue() == 22) {
                        return "party";
                    }
                } else {
                    InterfaceC1591810rPs interfaceC1591810rPsLJIIJ = C309360Bxj.LJIIJ();
                    if (interfaceC1591810rPsLJIIJ != null && (room = interfaceC1591810rPsLJIIJ.getRoom()) != null && (value = room.getValue()) != null && LinkMicPlayMode.isEqualOnVoice(value)) {
                        return "party";
                    }
                }
                return "radio";
            }
            if (num.intValue() == 9) {
                if (num2 != null && num2.intValue() == 61) {
                    return "chorus";
                }
                return "ktv";
            }
            if (num.intValue() == 8) {
                if (num2 != null && num2.intValue() == 7 && ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).dynamicFromAudience()) {
                    return "new_audience";
                }
            } else {
                if (num.intValue() == 10) {
                    return "watch";
                }
                if (num.intValue() == 4) {
                    return "audience";
                }
                if (num.intValue() != 12 && num.intValue() != 16) {
                    if (num.intValue() == 0) {
                        return "live";
                    }
                }
                return "party";
            }
            return "radio";
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00a3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJJLIIIJLJLI(com.bytedance.android.livesdk.message.model.MusicPanel r6, java.util.HashMap r7) {
        /*
            int r1 = LJJ()
            r0 = 9
            r2 = 1
            if (r1 != r0) goto L6b
            X.0Aa2 r0 = X.C650040PUx.o
            if (r0 == 0) goto L5c
            X.0PUx r0 = X.C269190Aa2.LIZ()
            if (r0 == 0) goto L5c
            X.04Zt r0 = r0.hl1()
            if (r0 == 0) goto L5c
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != r2) goto L5c
        L25:
            r5 = 1
        L26:
            java.lang.String r4 = "1"
            java.lang.String r3 = "0"
            if (r5 == 0) goto L5a
            r1 = r4
        L2d:
            java.lang.String r0 = "score_status"
            r7.put(r0, r1)
            if (r5 == 0) goto L58
            r1 = r4
        L35:
            java.lang.String r0 = "is_score"
            r7.put(r0, r1)
            if (r6 == 0) goto L56
            com.bytedance.android.livesdk.message.model.KtvMusic r0 = r6.getMusic()
            if (r0 == 0) goto L56
            java.lang.String r0 = r0.LJIJJLI()
            if (r0 == 0) goto L56
            int r0 = r0.length()
            if (r0 <= 0) goto L56
        L4e:
            java.lang.String r0 = "is_midi"
            if (r2 == 0) goto La5
            r7.put(r0, r4)
            return
        L56:
            r2 = 0
            goto L4e
        L58:
            r1 = r3
            goto L35
        L5a:
            r1 = r3
            goto L2d
        L5c:
            com.bytedance.android.livesdk.sharedpref.PluginProperty<java.lang.Boolean> r0 = X.C0C07.LJJJJI
            java.lang.Object r0 = r0.LIZ()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto La3
            goto L25
        L6b:
            X.0AYd r0 = X.C650330PWa.n
            r0.getClass()
            X.0PWa r0 = X.C268680AYd.LIZ()
            if (r0 == 0) goto L94
            X.04Zy r0 = r0.el1()
            if (r0 == 0) goto L94
            java.lang.Object r0 = r0.getValue()
            X.0PWW r0 = (X.C0PWW) r0
            if (r0 == 0) goto L94
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r0.n
            if (r0 == 0) goto L94
            java.lang.Object r1 = r0.getValue()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L25
        L94:
            com.bytedance.android.livesdk.sharedpref.PluginProperty<java.lang.Boolean> r0 = X.C0C07.LJJIZ
            java.lang.Object r0 = r0.LIZ()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto La3
            goto L25
        La3:
            r5 = 0
            goto L26
        La5:
            r7.put(r0, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.base.logger.KtvLoggerHelper.LJJLIIIJLJLI(com.bytedance.android.livesdk.message.model.MusicPanel, java.util.HashMap):void");
    }

    @Override // X.InterfaceC651360PZz
    public final void LJIIZILJ(String userType, String str) {
        InterfaceC649050PRc value;
        String enterFrom;
        InterfaceC1162704Zy<Boolean> interfaceC1162704ZyJl1;
        Boolean value2;
        String str2;
        String strLIZ;
        String strLIZIZ;
        Intrinsics.checkNotNullParameter(userType, "userType");
        KtvContext.L1.getClass();
        InterfaceC1162704Zy<InterfaceC649050PRc> interfaceC1162704ZyTl1 = C0PWP.LJI().tl1();
        if (interfaceC1162704ZyTl1 != null) {
            value = interfaceC1162704ZyTl1.getValue();
        } else {
            value = null;
        }
        HashMap map = new HashMap(2);
        map.put("tab_name", "search_result");
        if (str == null) {
            str = "";
        }
        map.put("main_tab", str);
        map.put("sub_tab", "搜索");
        if (value == null || (enterFrom = value.getEnterFrom()) == null) {
            enterFrom = "bottom";
        }
        map.put("enter_from", enterFrom);
        map.put("user_type", userType);
        map.put("live_type", LJJIIZI());
        if (value != null && (strLIZIZ = value.LIZIZ()) != null) {
            map.put("ksong_element_source", strLIZIZ);
        }
        LJJII(map);
        if (value != null && (strLIZ = value.LIZ()) != null) {
            map.put("element_open_method", strLIZ);
        }
        C650330PWa.n.getClass();
        C650330PWa c650330PWaLIZ = C268680AYd.LIZ();
        if (c650330PWaLIZ != null && (interfaceC1162704ZyJl1 = c650330PWaLIZ.jl1()) != null && (value2 = interfaceC1162704ZyJl1.getValue()) != null) {
            if (value2.booleanValue()) {
                str2 = "on";
            } else {
                str2 = "off";
            }
            map.put("order_status", str2);
        }
        LJJLIIIJJIZ(map);
        LJJLIIIJLLLLLLLZ(map);
        C269520AaZ.LIZIZ(map);
        C271170AdE.LIZ(map);
        C648850PQi.LIZIZ(map);
        MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_ksong_show", map, IRoom.class, C274780Aj3.class);
    }

    public static void LJJJ(MusicPanel musicPanel, String result, long j) {
        Intrinsics.checkNotNullParameter(musicPanel, "musicPanel");
        Intrinsics.checkNotNullParameter(result, "result");
        HashMap map = new HashMap();
        map.put("from_request_type", musicPanel.getFromRequestType());
        map.put("song_id", String.valueOf(musicPanel.getMusic().LJIILIIL()));
        String strLJIJJ = musicPanel.getMusic().LJIJJ();
        String str = "";
        if (strLJIJJ == null) {
            strLJIJJ = "";
        }
        map.put("song_name", strLJIJJ);
        String strLJIIJ = musicPanel.getMusic().LJIIJ();
        if (strLJIIJ != null) {
            str = strLJIIJ;
        }
        map.put("singer", str);
        map.put("result", result);
        map.put("live_type", C270760AcZ.LIZLLL());
        LJJII(map);
        if (j != -1) {
            map.put("duration", String.valueOf(j));
        }
        MiddlewareLiveLogger.inst().sendLog("livesdk_ksong_request_single_song_result", map, IRoom.class);
    }

    public static void LJJLIIIJ(long j, String effectName, String functionType) {
        Intrinsics.checkNotNullParameter(effectName, "effectName");
        Intrinsics.checkNotNullParameter(functionType, "functionType");
        HashMap map = new HashMap();
        map.put("duration", String.valueOf(j / 1000));
        map.put("effect_type", effectName);
        map.put("function_type", LJJIJIIJI(functionType));
        map.put("function_type2", ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getFunctionType2());
        map.put("user_type", LJJIJIIJIL());
        if (Intrinsics.areEqual(effectName, C0C07.LJI.LIZ())) {
            map.put("if_default", "0");
        } else {
            map.put("if_default", ProfileManager.VERSION);
        }
        map.put("live_type", LJJIIZI());
        LJJLIIIJLLLLLLLZ(map);
        MiddlewareLiveLogger.inst().sendLog("anchor_ksong_audio_effect_effective_duration", map, IRoom.class, new C274780Aj3());
    }

    @Override // X.InterfaceC651360PZz
    public final void LIZIZ(String str, String content, boolean z) {
        String str2;
        String str3;
        Intrinsics.checkNotNullParameter(content, "content");
        HashMap map = new HashMap();
        map.put("user_type", LJJIJIIJIL());
        map.put("live_type", LJJIIZI());
        LJJII(map);
        if (z) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        map.put("is_ksong", str2);
        if (str == null) {
            str = "";
        }
        map.put("first_feedback", str);
        map.put("second_feedback", content);
        if (Intrinsics.areEqual(C309360Bxj.LJIIJ().isAnchor(), Boolean.TRUE)) {
            ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserInfoCenter = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLinkUserInfoCenter();
            if (linkUserInfoCenter != null && linkUserInfoCenter.LIZJ() > 0) {
                str3 = "end_ahead";
            } else {
                str3 = LiveAudienceAvatarConfig.DEFAULT;
            }
            map.put("request_page", str3);
        }
        C648850PQi.LIZIZ(map);
        MiddlewareLiveLogger.inst().sendLog("livesdk_live_chat_feedback_success", map, C274780Aj3.class, IRoom.class);
    }

    public static void LJJIJIL(String requestPage, String toUserId, String toUserType, String liveType) {
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        Intrinsics.checkNotNullParameter(toUserType, "toUserType");
        Intrinsics.checkNotNullParameter(liveType, "liveType");
        HashMap map = new HashMap(2);
        map.put("live_type", liveType);
        map.put("request_page", requestPage);
        map.put("to_user_type", toUserType);
        map.put("to_user_id", toUserId);
        map.put("user_type", LJJIJIIJIL());
        LJJII(map);
        MiddlewareLiveLogger.inst().sendLog("livesdk_ksong_mark_label_click", map, C274780Aj3.class, IRoom.class);
    }

    public static void LJJIJL(String requestPage, String toUserId, String toUserType, String liveType) {
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        Intrinsics.checkNotNullParameter(toUserType, "toUserType");
        Intrinsics.checkNotNullParameter(liveType, "liveType");
        HashMap map = new HashMap(2);
        map.put("live_type", liveType);
        map.put("request_page", requestPage);
        map.put("to_user_type", toUserType);
        map.put("to_user_id", toUserId);
        map.put("user_type", LJJIJIIJIL());
        LJJII(map);
        MiddlewareLiveLogger.inst().sendLog("livesdk_ksong_mark_label_show", map, C274780Aj3.class, IRoom.class);
    }

    public static void LJJJI(long j, String playMode, String deviceType, String anchorId) {
        Intrinsics.checkNotNullParameter(playMode, "playMode");
        Intrinsics.checkNotNullParameter(deviceType, "deviceType");
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("live_type", LJJIIZI());
        anchorId.toString();
        linkedHashMap.put("anchor_id", anchorId);
        linkedHashMap.put("room_id", String.valueOf(j));
        LJJII(linkedHashMap);
        linkedHashMap.put("play_mode", playMode);
        linkedHashMap.put("device_type", deviceType);
        MiddlewareLiveLogger.inst().sendLog("livesdk_live_ksong_device_add_result", linkedHashMap, new Object[0]);
    }

    public static void LJJLI(int i, String str, String toUserType, String str2) {
        Intrinsics.checkNotNullParameter(toUserType, "toUserType");
        HashMap map = new HashMap(2);
        map.put("song_score", String.valueOf(i));
        map.put("user_type", LJJIJIIJIL());
        map.put("to_user_type", toUserType);
        if (str == null) {
            str = "";
        }
        map.put("to_user_id", str);
        if (str2 != null) {
            map.put("result_status", str2);
        }
        LJJII(map);
        MiddlewareLiveLogger.inst().sendLog("livesdk_ksong_score_result_show", map, C274780Aj3.class, IRoom.class);
    }

    @Override // X.InterfaceC651360PZz
    public final void LIZLLL(String requestPage, String songName, String singerName, String feedback) {
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        Intrinsics.checkNotNullParameter(songName, "songName");
        Intrinsics.checkNotNullParameter(singerName, "singerName");
        Intrinsics.checkNotNullParameter(feedback, "feedback");
        HashMap map = new HashMap();
        map.put("user_type", LJJIJIIJIL());
        LJJII(map);
        map.put("request_page", requestPage);
        map.put("song_name", songName);
        map.put("singer_name", singerName);
        map.put("feedback", feedback);
        map.put("live_type", LJJIIZI());
        C648850PQi.LIZIZ(map);
        MiddlewareLiveLogger.inst().sendLog("song_feedback_success", map, IRoom.class, C274780Aj3.class);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0074  */
    @Override // X.InterfaceC651360PZz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(java.lang.String r8, java.lang.String r9, java.lang.String r10, java.lang.String r11) {
        /*
            r7 = this;
            java.lang.String r0 = "userType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r6 = "source"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r6)
            X.0PWP r0 = com.bytedance.android.livesdk.ktvimpl.base.KtvContext.L1
            r0.getClass()
            com.bytedance.android.livesdk.ktvimpl.base.KtvContext r0 = X.C0PWP.LJI()
            r2 = 0
            if (r0 == 0) goto La2
            X.04Zy r0 = r0.tl1()
            if (r0 == 0) goto La2
            java.lang.Object r5 = r0.getValue()
            X.0PRc r5 = (X.InterfaceC649050PRc) r5
            if (r5 == 0) goto La3
            java.lang.String r3 = r5.LIZIZ()
            java.lang.String r2 = r5.LIZ()
        L2c:
            java.util.HashMap r4 = new java.util.HashMap
            r4.<init>()
            java.lang.String r0 = X.C270760AcZ.LIZJ()
            java.lang.String r1 = LJJIJIIJI(r0)
            java.lang.String r0 = "function_type"
            r4.put(r0, r1)
            java.lang.String r0 = "user_type"
            r4.put(r0, r8)
            r4.put(r6, r9)
            java.lang.String r1 = LJJIIZI()
            java.lang.String r0 = "live_type"
            r4.put(r0, r1)
            LJJLIIIJLLLLLLLZ(r4)
            java.lang.String r1 = "enter_from"
            if (r5 == 0) goto L5f
            java.lang.String r0 = r5.getEnterFrom()
            if (r0 == 0) goto L5f
            r4.put(r1, r0)
        L5f:
            if (r11 == 0) goto L64
            r4.put(r1, r11)
        L64:
            if (r3 == 0) goto L6b
            java.lang.String r0 = "ksong_element_source"
            r4.put(r0, r3)
        L6b:
            if (r2 == 0) goto L72
            java.lang.String r0 = "element_open_method"
            r4.put(r0, r2)
        L72:
            if (r10 == 0) goto L79
            java.lang.String r0 = "sub_tab"
            r4.put(r0, r10)
        L79:
            java.lang.Class<com.bytedance.android.live.liveinteract.api.IInteractService> r0 = com.bytedance.android.live.liveinteract.api.IInteractService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.LJIIJ(r0)
            com.bytedance.android.live.liveinteract.api.IInteractService r0 = (com.bytedance.android.live.liveinteract.api.IInteractService) r0
            java.lang.String r1 = r0.getFunctionType2()
            java.lang.String r0 = "function_type2"
            r4.put(r0, r1)
            X.C269520AaZ.LIZIZ(r4)
            X.C648850PQi.LIZIZ(r4)
            com.bytedance.android.livesdk.log.MiddlewareLiveLogger r3 = com.bytedance.android.livesdk.log.MiddlewareLiveLogger.inst()
            r0 = 1
            java.lang.Object[] r2 = new java.lang.Object[r0]
            r1 = 0
            java.lang.Class<com.bytedance.android.livesdkapi.depend.model.live.IRoom> r0 = com.bytedance.android.livesdkapi.depend.model.live.IRoom.class
            r2[r1] = r0
            java.lang.String r0 = "livesdk_anchor_ksong_request_search"
            r3.sendLog(r0, r4, r2)
            return
        La2:
            r5 = r2
        La3:
            r3 = r2
            goto L2c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.base.logger.KtvLoggerHelper.LJFF(java.lang.String, java.lang.String, java.lang.String, java.lang.String):void");
    }

    @Override // X.InterfaceC651360PZz
    public final void LJIJI(String searchContent, String str, String str2, String str3) {
        InterfaceC649050PRc value;
        String strLIZIZ;
        String enterFrom;
        Intrinsics.checkNotNullParameter(searchContent, "searchContent");
        KtvContext.L1.getClass();
        InterfaceC1162704Zy<InterfaceC649050PRc> interfaceC1162704ZyTl1 = C0PWP.LJI().tl1();
        if (interfaceC1162704ZyTl1 != null) {
            value = interfaceC1162704ZyTl1.getValue();
        } else {
            value = null;
        }
        HashMap map = new HashMap();
        map.put("search_content", searchContent);
        if (str != null) {
            map.put("search_content_type", str);
        }
        map.put("function_type", LJJIJIIJI(C270760AcZ.LIZJ()));
        map.put("user_type", LJJIJIIJIL());
        map.put("live_type", LJJIIZI());
        LJJLIIIJLLLLLLLZ(map);
        if (value != null && (enterFrom = value.getEnterFrom()) != null) {
            map.put("enter_from", enterFrom);
        }
        if (str3 != null) {
            map.put("enter_from", str3);
        }
        if (value != null && (strLIZIZ = value.LIZIZ()) != null) {
            map.put("ksong_element_source", strLIZIZ);
        }
        map.put("function_type2", ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getFunctionType2());
        C269520AaZ.LIZIZ(map);
        map.put("sub_tab", str2);
        MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_ksong_request_search_click", map, IRoom.class);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0033 A[PHI: r6
      0x0033: PHI (r6v7 java.lang.String) = (r6v0 java.lang.String), (r6v8 java.lang.String) binds: [B:9:0x0031, B:7:0x002e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0043 A[PHI: r6 r7
      0x0043: PHI (r6v5 java.lang.String) = (r6v1 java.lang.String), (r6v6 java.lang.String) binds: [B:40:0x0089, B:14:0x0041] A[DONT_GENERATE, DONT_INLINE]
      0x0043: PHI (r7v4 long) = (r7v0 long), (r7v5 long) binds: [B:40:0x0089, B:14:0x0041] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0046 A[PHI: r6 r7 r10
      0x0046: PHI (r6v2 java.lang.String) = (r6v5 java.lang.String), (r6v6 java.lang.String) binds: [B:16:0x0044, B:14:0x0041] A[DONT_GENERATE, DONT_INLINE]
      0x0046: PHI (r7v1 long) = (r7v4 long), (r7v5 long) binds: [B:16:0x0044, B:14:0x0041] A[DONT_GENERATE, DONT_INLINE]
      0x0046: PHI (r10v0 java.lang.String) = (r10v3 java.lang.String), (r10v4 java.lang.String) binds: [B:16:0x0044, B:14:0x0041] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0068 A[PHI: r11
      0x0068: PHI (r11v2 java.lang.String) = (r11v0 java.lang.String), (r11v3 java.lang.String) binds: [B:29:0x0066, B:27:0x0063] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0084 A[PHI: r6 r7 r10
      0x0084: PHI (r6v4 java.lang.String) = (r6v2 java.lang.String), (r6v2 java.lang.String), (r6v5 java.lang.String) binds: [B:18:0x004a, B:20:0x0050, B:16:0x0044] A[DONT_GENERATE, DONT_INLINE]
      0x0084: PHI (r7v3 long) = (r7v1 long), (r7v1 long), (r7v4 long) binds: [B:18:0x004a, B:20:0x0050, B:16:0x0044] A[DONT_GENERATE, DONT_INLINE]
      0x0084: PHI (r10v2 java.lang.String) = (r10v0 java.lang.String), (r10v0 java.lang.String), (r10v3 java.lang.String) binds: [B:18:0x004a, B:20:0x0050, B:16:0x0044] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0087 A[PHI: r6
      0x0087: PHI (r6v1 java.lang.String) = (r6v0 java.lang.String), (r6v7 java.lang.String) binds: [B:9:0x0031, B:11:0x0037] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJIL(java.lang.String r21, java.lang.String r22, com.bytedance.ies.sdk.widgets.DataCenter r23, com.bytedance.android.livesdk.message.model.MusicPanel r24) {
        /*
            r20 = this;
            java.lang.String r0 = "requestPage"
            r5 = r21
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "buttonType"
            r1 = r22
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            java.lang.String r2 = X.C270760AcZ.LJ(r23)
            java.lang.String r3 = X.C270760AcZ.LIZ(r23)
            java.lang.String r4 = X.C270760AcZ.LIZJ()
            java.lang.String r9 = X.C270760AcZ.LJI()
            java.lang.String r12 = ""
            r19 = r24
            if (r19 == 0) goto L30
            com.bytedance.android.livesdk.message.model.KtvMusic r0 = r19.getMusic()
            if (r0 == 0) goto L30
            java.lang.String r6 = r0.LJIJJ()
            if (r6 != 0) goto L33
        L30:
            r6 = r12
            if (r19 == 0) goto L87
        L33:
            com.bytedance.android.livesdk.message.model.KtvMusic r0 = r19.getMusic()
            if (r0 == 0) goto L87
            long r7 = r0.LJIILIIL()
        L3d:
            java.lang.String r10 = r19.getFromRequestType()
            if (r10 != 0) goto L46
        L43:
            r10 = r12
            if (r19 == 0) goto L84
        L46:
            com.bytedance.android.livesdk.message.model.KtvMusic r0 = r19.getMusic()
            if (r0 == 0) goto L84
            java.lang.String r0 = r0.LJIJJLI()
            if (r0 == 0) goto L84
            int r0 = r0.length()
            if (r0 <= 0) goto L82
            r0 = 1
        L59:
            java.lang.Boolean r17 = java.lang.Boolean.valueOf(r0)
        L5d:
            if (r19 == 0) goto L65
            java.lang.String r11 = r19.getArtistIdsString()
            if (r11 != 0) goto L68
        L65:
            r11 = r12
            if (r19 == 0) goto L75
        L68:
            com.bytedance.android.livesdk.message.model.KtvMusic r0 = r19.getMusic()
            if (r0 == 0) goto L75
            java.lang.String r0 = r0.LJIIJ()
            if (r0 == 0) goto L75
            r12 = r0
        L75:
            r13 = 0
            r14 = r5
            r0 = r20
            r15 = r13
            r16 = r13
            r18 = r13
            r0.LJIJ(r1, r2, r3, r4, r5, r6, r7, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
            return
        L82:
            r0 = 0
            goto L59
        L84:
            r17 = 0
            goto L5d
        L87:
            r7 = 0
            if (r19 == 0) goto L43
            goto L3d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.base.logger.KtvLoggerHelper.LJJJIL(java.lang.String, java.lang.String, com.bytedance.ies.sdk.widgets.DataCenter, com.bytedance.android.livesdk.message.model.MusicPanel):void");
    }

    public static void LJJIJLIJ(String connectionType, String liveType, String roomType, String enterFrom, String function) {
        Intrinsics.checkNotNullParameter(connectionType, "connectionType");
        Intrinsics.checkNotNullParameter(liveType, "liveType");
        Intrinsics.checkNotNullParameter(roomType, "roomType");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(function, "function");
        HashMap map = new HashMap();
        map.put("connection_type", connectionType);
        map.put("live_type", liveType);
        map.put("room_type", roomType);
        map.put("enter_from", enterFrom);
        map.put("function", function);
        LJJII(map);
        MiddlewareLiveLogger.inst().sendLog("anchor_ksong_icon_click", map, IRoom.class);
    }

    @Override // X.InterfaceC651360PZz
    public final void LJIILJJIL(String searchWord, String liveType, String roomType, boolean z, boolean z2) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(searchWord, "searchWord");
        Intrinsics.checkNotNullParameter(liveType, "liveType");
        Intrinsics.checkNotNullParameter(roomType, "roomType");
        HashMap map = new HashMap();
        map.put("live_type", liveType);
        map.put("room_type", roomType);
        map.put("search_word", searchWord);
        if (z) {
            str = "recent";
        } else {
            str = "frequent";
        }
        map.put("word_type", str);
        map.put("function", "audience_sing");
        if (z2) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        map.put("is_anchor", str2);
        MiddlewareLiveLogger.inst().sendLog("anchor_ksong_request_frequent_search_click", map, IRoom.class, C274780Aj3.class);
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x016e  */
    @Override // X.InterfaceC651360PZz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJII(com.bytedance.android.livesdk.message.model.MusicPanel r10, java.lang.String r11, java.lang.String r12, java.util.HashMap<java.lang.String, java.lang.String> r13, java.lang.String r14) {
        /*
            Method dump skipped, instructions count: 368
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.base.logger.KtvLoggerHelper.LJII(com.bytedance.android.livesdk.message.model.MusicPanel, java.lang.String, java.lang.String, java.util.HashMap, java.lang.String):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0098  */
    @Override // X.InterfaceC651360PZz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILLIIL(java.lang.String r10, java.lang.String r11, java.lang.String r12, java.lang.String r13, java.lang.String r14) {
        /*
            Method dump skipped, instructions count: 293
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.base.logger.KtvLoggerHelper.LJIILLIIL(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String):void");
    }

    public static void LJJJJI(String str, String str2, String resourceType, String isAvailable, String isRoomOnly, int i) {
        String dressId;
        if ((i & 16) != 0) {
            isRoomOnly = "0";
        }
        String str3 = "";
        if ((i & 32) != 0) {
            dressId = "";
        } else {
            dressId = null;
        }
        Intrinsics.checkNotNullParameter(resourceType, "resourceType");
        Intrinsics.checkNotNullParameter(isAvailable, "isAvailable");
        Intrinsics.checkNotNullParameter(isRoomOnly, "isRoomOnly");
        Intrinsics.checkNotNullParameter(dressId, "dressId");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (str != null) {
            linkedHashMap.put("tag_type", str);
        }
        if (str2 == null) {
            str2 = "";
        }
        linkedHashMap.put("resource_name", str2);
        linkedHashMap.put("resource_type", resourceType);
        linkedHashMap.put("is_available", isAvailable);
        linkedHashMap.put("is_roomonly", isRoomOnly);
        linkedHashMap.put("user_type", LJJIJIIJIL());
        if (Intrinsics.areEqual(resourceType, "midi")) {
            str3 = dressId;
        }
        linkedHashMap.put("midi_id", str3);
        LJJII(linkedHashMap);
        MiddlewareLiveLogger.inst().sendLog("livesdk_audience_ksong_resource_detail_click", linkedHashMap, IRoom.class);
    }

    public static void LJJJJJL(String str, String str2, String resourceType, String isAvailable, String isRoomOnly, int i) {
        String dressId;
        if ((i & 16) != 0) {
            isRoomOnly = "0";
        }
        String str3 = "";
        if ((i & 32) != 0) {
            dressId = "";
        } else {
            dressId = null;
        }
        Intrinsics.checkNotNullParameter(resourceType, "resourceType");
        Intrinsics.checkNotNullParameter(isAvailable, "isAvailable");
        Intrinsics.checkNotNullParameter(isRoomOnly, "isRoomOnly");
        Intrinsics.checkNotNullParameter(dressId, "dressId");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (str != null) {
            linkedHashMap.put("tag_type", str);
        }
        if (str2 == null) {
            str2 = "";
        }
        linkedHashMap.put("resource_name", str2);
        linkedHashMap.put("resource_type", resourceType);
        linkedHashMap.put("is_available", isAvailable);
        linkedHashMap.put("is_roomonly", isRoomOnly);
        linkedHashMap.put("user_type", LJJIJIIJIL());
        if (Intrinsics.areEqual(resourceType, "midi")) {
            str3 = dressId;
        }
        linkedHashMap.put("midi_id", str3);
        LJJII(linkedHashMap);
        MiddlewareLiveLogger.inst().sendLog("livesdk_audience_ksong_resource_detail_show", linkedHashMap, IRoom.class);
    }

    public static void LJJJJIZL(String str, String str2, String resourceType, String isAvailable, String isRoomOnly, String clickResult, String dressId) {
        Intrinsics.checkNotNullParameter(resourceType, "resourceType");
        Intrinsics.checkNotNullParameter(isAvailable, "isAvailable");
        Intrinsics.checkNotNullParameter(isRoomOnly, "isRoomOnly");
        Intrinsics.checkNotNullParameter(clickResult, "clickResult");
        Intrinsics.checkNotNullParameter(dressId, "dressId");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (str != null) {
            linkedHashMap.put("tag_type", str);
        }
        if (str2 == null) {
            str2 = "";
        }
        linkedHashMap.put("resource_name", str2);
        linkedHashMap.put("resource_type", resourceType);
        linkedHashMap.put("is_available", isAvailable);
        linkedHashMap.put("is_roomonly", isRoomOnly);
        linkedHashMap.put("click_result", clickResult);
        linkedHashMap.put("user_type", LJJIJIIJIL());
        if (!Intrinsics.areEqual(resourceType, "midi")) {
            dressId = "";
        }
        linkedHashMap.put("midi_id", dressId);
        LJJII(linkedHashMap);
        MiddlewareLiveLogger.inst().sendLog("livesdk_audience_ksong_resource_detail_click_result", linkedHashMap, IRoom.class);
    }

    public static void LJJIZ(Long l, String playMode, String anchorId, String roomId, String str, String str2, String str3) {
        String str4;
        DataCenter dataCenter;
        DataCenter dataCenter2;
        Intrinsics.checkNotNullParameter(playMode, "playMode");
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        HashMap map = new HashMap();
        map.put("anchor_id", anchorId);
        map.put("room_id", roomId);
        map.put("live_type", C270760AcZ.LIZLLL());
        if (str != null) {
            map.put("function_type", str);
            map.put("function_type2", str);
        } else {
            map.put("function_type", LJJIJIIJI(C270760AcZ.LIZJ()));
        }
        if (str2 != null) {
            map.put("layout_type", str2);
        }
        InterfaceC1591810rPs interfaceC1591810rPsLJIIJ = C309360Bxj.LJIIJ();
        if (interfaceC1591810rPsLJIIJ != null && (dataCenter2 = interfaceC1591810rPsLJIIJ.getDataCenter()) != null) {
            str4 = (String) dataCenter2.get("cmd_func_type_when_open_ktv_by_schema", "");
        } else {
            str4 = null;
        }
        if (str4 != null && str4.length() != 0) {
            InterfaceC1591810rPs interfaceC1591810rPsLJIIJ2 = C309360Bxj.LJIIJ();
            if (interfaceC1591810rPsLJIIJ2 != null && (dataCenter = interfaceC1591810rPsLJIIJ2.getDataCenter()) != null) {
                dataCenter.lambda$put$1("cmd_func_type_when_open_ktv_by_schema", "");
            }
            map.put("function_type", str4);
        }
        map.put("play_mode", playMode);
        if (l != null) {
            map.put("duration", String.valueOf(l.longValue()));
        }
        if (str3 != null) {
            map.put("source", str3);
        }
        LJJLIIIJLLLLLLLZ(map);
        MiddlewareLiveLogger.inst().sendLog("anchor_playmode_over", map, IRoom.class, C274780Aj3.class);
    }

    @Override // X.InterfaceC651360PZz
    public final void LJIJJ(String liveType, String roomType, String effectName, String functionType, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(liveType, "liveType");
        Intrinsics.checkNotNullParameter(roomType, "roomType");
        Intrinsics.checkNotNullParameter(effectName, "effectName");
        Intrinsics.checkNotNullParameter(functionType, "functionType");
        HashMap map = new HashMap();
        map.put("room_type", roomType);
        map.put("effect_type", effectName);
        map.put("function_type", LJJIJIIJI(functionType));
        map.put("user_type", LJJIJIIJIL());
        if (Intrinsics.areEqual(effectName, C0C07.LJI.LIZ())) {
            map.put("if_default", "0");
        } else {
            map.put("if_default", ProfileManager.VERSION);
        }
        map.put("live_type", LJJIIZI());
        LJJLIIIJLLLLLLLZ(map);
        map.put("enter_from", str);
        map.put("ksong_element_source", str2);
        map.put("element_open_method", str3);
        map.put("function_type2", ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getFunctionType2());
        C648850PQi.LIZIZ(map);
        MiddlewareLiveLogger.inst().sendLog("anchor_ksong_audio_effect_effective_user", map, IRoom.class, new C274780Aj3());
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0117  */
    @Override // X.InterfaceC651360PZz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(java.lang.String r15, java.lang.String r16, java.lang.Boolean r17, java.lang.Boolean r18, java.lang.String r19, java.lang.String r20, java.lang.String r21, java.lang.Boolean r22) {
        /*
            Method dump skipped, instructions count: 282
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.base.logger.KtvLoggerHelper.LIZ(java.lang.String, java.lang.String, java.lang.Boolean, java.lang.Boolean, java.lang.String, java.lang.String, java.lang.String, java.lang.Boolean):void");
    }

    @Override // X.InterfaceC651360PZz
    public final void LJIILIIL(String liveType, String roomType, String source, String content, boolean z, String str, String str2, String str3, String str4) {
        String str5;
        Intrinsics.checkNotNullParameter(liveType, "liveType");
        Intrinsics.checkNotNullParameter(roomType, "roomType");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(content, "content");
        HashMap map = new HashMap();
        map.put("live_type", liveType);
        map.put("function_type", LJJIJIIJI(roomType));
        map.put("function", "audience_sing");
        if (z) {
            str5 = ProfileManager.VERSION;
        } else {
            str5 = "0";
        }
        map.put("is_anchor", str5);
        map.put("source", source);
        map.put("search_content", content);
        map.put("user_type", LJJIJIIJIL());
        if (str != null) {
            map.put("search_content_type", str);
        }
        if (str2 != null) {
            map.put("enter_from", str2);
        }
        if (str3 != null) {
            map.put("ksong_element_source", str3);
        }
        if (str4 != null) {
            map.put("element_open_method", str4);
        }
        map.put("function_type2", ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getFunctionType2());
        C269520AaZ.LIZIZ(map);
        C648850PQi.LIZIZ(map);
        MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_ksong_request_search_success", map, IRoom.class);
    }

    @Override // X.InterfaceC651360PZz
    public final void LJIILL(long j, Integer num, String liveType, String roomType, String buttonActionType, String userType, String str, String str2, String str3) {
        InterfaceC649050PRc value;
        String enterFrom;
        Intrinsics.checkNotNullParameter(liveType, "liveType");
        Intrinsics.checkNotNullParameter(roomType, "roomType");
        Intrinsics.checkNotNullParameter(buttonActionType, "buttonActionType");
        Intrinsics.checkNotNullParameter(userType, "userType");
        KtvContext.L1.getClass();
        InterfaceC1162704Zy<InterfaceC649050PRc> interfaceC1162704ZyTl1 = C0PWP.LJI().tl1();
        if (interfaceC1162704ZyTl1 != null) {
            value = interfaceC1162704ZyTl1.getValue();
        } else {
            value = null;
        }
        HashMap map = new HashMap();
        map.put("function_type", LJJIJIIJI(roomType));
        map.put("button_action_type", buttonActionType);
        if (value == null || (enterFrom = value.getEnterFrom()) == null) {
            enterFrom = "";
        }
        map.put("enter_from", enterFrom);
        map.put("ksong_id", String.valueOf(j));
        map.put("user_type", userType);
        map.put("live_type", LJJIIZI());
        LJJLIIIJLLLLLLLZ(map);
        if (value != null) {
            String strLIZIZ = value.LIZIZ();
            if (strLIZIZ != null) {
                map.put("ksong_element_source", strLIZIZ);
            }
            String strLIZ = value.LIZ();
            if (strLIZ != null) {
                map.put("element_open_method", strLIZ);
            }
        }
        if (num != null) {
            map.put("song_top_n", String.valueOf(num.intValue()));
        }
        if (str2 != null) {
            map.put("search_id", str2);
        }
        if (str3 != null) {
            map.put("request_id", str3);
        }
        if (str != null) {
            map.put("from_request_type", str);
        }
        map.put("search_result_id", String.valueOf(j));
        map.put("function_type2", ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getFunctionType2());
        C269520AaZ.LIZIZ(map);
        C648850PQi.LIZIZ(map);
        MiddlewareLiveLogger.inst().sendLog("anchor_ksong_collect_icon_click", map, IRoom.class, new C274780Aj3());
    }

    public static void LJJJJLL(String buttonType, String songName, long j, String applicantId, String userType, String fromRequestType, String artistId, String artistName, boolean z, HashMap map, MusicPanel musicPanel) {
        String str;
        String orderFrom;
        Intrinsics.checkNotNullParameter(buttonType, "buttonType");
        Intrinsics.checkNotNullParameter(songName, "songName");
        Intrinsics.checkNotNullParameter(applicantId, "applicantId");
        Intrinsics.checkNotNullParameter(userType, "userType");
        Intrinsics.checkNotNullParameter(fromRequestType, "fromRequestType");
        Intrinsics.checkNotNullParameter(artistId, "artistId");
        Intrinsics.checkNotNullParameter(artistName, "artistName");
        if (map == null) {
            map = new HashMap();
        }
        map.put("button_type", buttonType);
        map.put("from_request_type", fromRequestType);
        LJJII(map);
        map.put("applicant_id", applicantId);
        map.put("song_name", songName);
        map.put("song_id", String.valueOf(j));
        map.put("user_type", userType);
        map.put("from_request_type", fromRequestType);
        map.put("artist_id", artistId);
        map.put("artist_name", artistName);
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        map.put("is_play_all", str);
        map.put("live_type", LJJIIZI());
        if (musicPanel != null && (orderFrom = musicPanel.getOrderFrom()) != null) {
            map.put("order_type", orderFrom);
            map.put("enter_method", "linkmic_karaoke_lottery");
        }
        C270210Abg.LIZ(musicPanel, map, true);
        C271170AdE.LIZLLL(map, musicPanel, fromRequestType);
        C648850PQi.LIZIZ(map);
        MiddlewareLiveLogger.inst().sendLog("anchor_ksong_order_button_click", map, IRoom.class);
    }

    @Override // X.InterfaceC651360PZz
    public final void LJIIJ(String anchorId, long j, String liveType, String roomType, String functionType, long j2, boolean z, String tuneType, int i, int i2, String str, Boolean bool) {
        InterfaceC649050PRc value;
        Object obj;
        InterfaceC1162704Zy<InterfaceC649050PRc> interfaceC1162704ZyTl1;
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        Intrinsics.checkNotNullParameter(liveType, "liveType");
        Intrinsics.checkNotNullParameter(roomType, "roomType");
        Intrinsics.checkNotNullParameter(functionType, "functionType");
        Intrinsics.checkNotNullParameter(tuneType, "tuneType");
        KtvContext.L1.getClass();
        KtvContext ktvContextLJI = C0PWP.LJI();
        if (ktvContextLJI != null && (interfaceC1162704ZyTl1 = ktvContextLJI.tl1()) != null) {
            value = interfaceC1162704ZyTl1.getValue();
        } else {
            value = null;
        }
        HashMap map = new HashMap();
        map.put("anchor_id", anchorId);
        map.put("room_id", String.valueOf(j));
        map.put("live_type", liveType);
        map.put("room_type", roomType);
        map.put("ksong_id", String.valueOf(j2));
        String str2 = ProfileManager.VERSION;
        if (!z) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        map.put("is_default", obj);
        map.put("tune_type", tuneType);
        map.put("user_type", LJJIJIIJIL());
        map.put("function_type", LJJIJIIJI(functionType));
        map.put("from_value", String.valueOf(i));
        map.put("to_value", String.valueOf(i2));
        LJJLIIIJLLLLLLLZ(map);
        map.put("enter_from", str);
        if (value != null) {
            String strLIZIZ = value.LIZIZ();
            if (strLIZIZ != null) {
                map.put("ksong_element_source", strLIZIZ);
            }
            String strLIZ = value.LIZ();
            if (strLIZ != null) {
                map.put("element_open_method", strLIZ);
            }
        }
        if (bool != null) {
            if (!bool.booleanValue()) {
                str2 = "0";
            }
            map.put("is_midi", str2);
        }
        map.put("function_type2", ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getFunctionType2());
        C648850PQi.LIZIZ(map);
        MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_ksong_tune_value", map, IRoom.class, C274780Aj3.class);
    }

    @Override // X.InterfaceC651360PZz
    public final void LJIIJJI(MusicPanel musicPanel, String enterFrom, String userType, String songName, long j, String fromRequestType, boolean z, String artistId, String artistName, HashMap<String, String> map, String str, String str2, Integer num, String str3, String str4, Boolean bool) {
        String str5;
        KtvMusic music;
        PersonalSongInfo personalSongInfoLJJII;
        HashMap<String, String> map2 = map;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(userType, "userType");
        Intrinsics.checkNotNullParameter(songName, "songName");
        Intrinsics.checkNotNullParameter(fromRequestType, "fromRequestType");
        Intrinsics.checkNotNullParameter(artistId, "artistId");
        Intrinsics.checkNotNullParameter(artistName, "artistName");
        if (map2 == null) {
            map2 = new HashMap<>();
        }
        map2.put("from_request_type", fromRequestType);
        if (j > 0) {
            map2.put("song_id", String.valueOf(j));
        }
        map2.put("song_name", songName);
        map2.put("user_type", userType);
        map2.put("enter_from", enterFrom);
        LJJII(map2);
        String str6 = "0";
        map2.put("is_original", "0");
        map2.put("is_play_all", "0");
        map2.put("artist_id", artistId);
        map2.put("artist_name", artistName);
        map2.put("live_type", LJJIIZI());
        if (!z) {
            str5 = "0";
        } else {
            str5 = ProfileManager.VERSION;
        }
        map2.put("is_priority_sing", str5);
        LJJLIIIJL(map2);
        LJJLIIIJLLLLLLLZ(map2);
        if (str != null) {
            map2.put("ksong_element_source", str);
        }
        if (str2 != null) {
            map2.put("element_open_method", str2);
        }
        if (num != null) {
            map2.put("song_top_n", String.valueOf(num.intValue()));
        }
        if (str3 != null) {
            map2.put("search_id", str3);
        }
        if (str4 != null) {
            map2.put("request_id", str4);
        }
        if (bool != null) {
            if (bool.booleanValue()) {
                str6 = ProfileManager.VERSION;
            }
            map2.put("is_midi", str6);
        }
        map2.put("search_result_id", String.valueOf(j));
        C269520AaZ.LIZIZ(map2);
        map2.put("midi_score", "");
        if (musicPanel != null && (music = musicPanel.getMusic()) != null && (personalSongInfoLJJII = music.LJJII()) != null) {
            double midiScore = personalSongInfoLJJII.getMidiScore();
            if (midiScore > 0.0d) {
                map2.put("midi_score", String.valueOf(midiScore));
            }
        }
        LJJLIIIJLJLI(musicPanel, map2);
        if (Intrinsics.areEqual(fromRequestType, "recommend") || Intrinsics.areEqual(fromRequestType, "推荐")) {
            C270210Abg.LIZ(musicPanel, map2, true);
        }
        C648850PQi.LIZIZ(map2);
        MiddlewareLiveLogger.inst().sendLog("anchor_ksong_request_button_click", map2, IRoom.class, new C274780Aj3());
    }

    public final void LJJLIIIIJ(MusicPanel musicPanel, String liveType, String roomType, String fromRequestType, long j, String functionType, String userType, String songName, long j2, HashMap map, String str, String str2, String str3, String str4, Boolean bool, String songAnchor) {
        PersonalSongInfo personalSongInfoLJJII;
        Intrinsics.checkNotNullParameter(liveType, "liveType");
        Intrinsics.checkNotNullParameter(roomType, "roomType");
        Intrinsics.checkNotNullParameter(fromRequestType, "fromRequestType");
        Intrinsics.checkNotNullParameter(functionType, "functionType");
        Intrinsics.checkNotNullParameter(userType, "userType");
        Intrinsics.checkNotNullParameter(songName, "songName");
        Intrinsics.checkNotNullParameter(songAnchor, "songAnchor");
        HashMap map2 = new HashMap();
        map2.put("sub_tab", fromRequestType);
        map2.put("room_type", roomType);
        map2.put("from_request_type", fromRequestType);
        if (!StringsKt__StringsKt.isBlank("")) {
            map2.put("enter_from", "");
        }
        String str5 = ProfileManager.VERSION;
        map2.put("is_original", ProfileManager.VERSION);
        map2.put("ksong_id", String.valueOf(j));
        C270210Abg.LIZ(musicPanel, map2, false);
        map2.put("song_name", songName);
        map2.put("function_type", LJJIJIIJI(functionType));
        map2.put("user_type", userType);
        map2.put("song_id", String.valueOf(j2));
        map2.put("live_type", LJJIIZI());
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                map2.put(entry.getKey(), entry.getValue());
            }
        }
        if (str != null) {
            map2.put("ksong_element_source", str);
        }
        if (str2 != null) {
            map2.put("element_open_method", str2);
        }
        if (str3 != null) {
            map2.put("search_id", str3);
        }
        if (str4 != null) {
            map2.put("request_id", str4);
        }
        if (bool != null) {
            if (!bool.booleanValue()) {
                str5 = "0";
            }
            map2.put("is_midi", str5);
        }
        map2.put("search_result_id", String.valueOf(j));
        map2.put("midi_score", "");
        KtvMusic music = musicPanel.getMusic();
        if (music != null && (personalSongInfoLJJII = music.LJJII()) != null) {
            double midiScore = personalSongInfoLJJII.getMidiScore();
            if (midiScore > 0.0d) {
                map2.put("midi_score", String.valueOf(midiScore));
            }
        }
        map2.put("is_original", String.valueOf(LJJIJ()));
        LJJLIIIJLJLI(musicPanel, map2);
        LJJLIIIJL(map2);
        LJJLIIIJLLLLLLLZ(map2);
        C269520AaZ.LIZIZ(map2);
        C271170AdE.LIZLLL(map2, musicPanel, fromRequestType);
        C648850PQi.LIZIZ(map2);
        MiddlewareLiveLogger.inst().sendLog("anchor_ksong_request_song_show", map2, IRoom.class, new C274780Aj3());
    }

    @Override // X.InterfaceC651360PZz
    public final void LJIJ(String buttonType, String liveType, String roomType, String functionType, String requestPage, String songName, long j, String userType, String fromRequestType, String artistId, String artistName, HashMap<String, String> map, String str, String str2, String str3, Boolean bool, Boolean bool2, MusicPanel musicPanel) {
        boolean z;
        String str4;
        String str5;
        HashMap<String, String> map2 = map;
        Intrinsics.checkNotNullParameter(buttonType, "buttonType");
        Intrinsics.checkNotNullParameter(liveType, "liveType");
        Intrinsics.checkNotNullParameter(roomType, "roomType");
        Intrinsics.checkNotNullParameter(functionType, "functionType");
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        Intrinsics.checkNotNullParameter(songName, "songName");
        Intrinsics.checkNotNullParameter(userType, "userType");
        Intrinsics.checkNotNullParameter(fromRequestType, "fromRequestType");
        Intrinsics.checkNotNullParameter(artistId, "artistId");
        Intrinsics.checkNotNullParameter(artistName, "artistName");
        if (map2 == null) {
            map2 = new HashMap<>();
        }
        map2.put("button_type", buttonType);
        map2.put("room_type", roomType);
        map2.put("from_request_type", fromRequestType);
        if (functionType.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            map2.put("function_type", LJJIJIIJI(functionType));
        }
        if (requestPage.length() > 0) {
            map2.put("request_page", requestPage);
        }
        if (songName.length() > 0) {
            map2.put("song_name", songName);
        }
        if (j != 0) {
            map2.put("song_id", String.valueOf(j));
        }
        if (userType.length() > 0) {
            map2.put("user_type", userType);
        }
        if (fromRequestType.length() > 0) {
            map2.put("from_request_type", fromRequestType);
        }
        map2.put("artist_id", artistId);
        map2.put("artist_name", artistName);
        map2.put("live_type", LJJIIZI());
        if (str != null && str.length() != 0) {
            map2.put("enter_from", str);
        }
        if (str2 != null) {
            map2.put("ksong_element_source", str2);
        }
        if (str3 != null) {
            map2.put("element_open_method", str3);
        }
        String str6 = ProfileManager.VERSION;
        if (bool != null) {
            if (!bool.booleanValue()) {
                str5 = "0";
            } else {
                str5 = ProfileManager.VERSION;
            }
            map2.put("is_midi", str5);
        }
        String functionType2 = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getFunctionType2();
        map2.put("function_type2", functionType2);
        if (Intrinsics.areEqual(functionType2, "new_audience")) {
            map2.put("function_type", "new_audience");
        }
        KtvContext.L1.getClass();
        if (!C0PWP.LJI().Fl1()) {
            str4 = "0";
        } else {
            str4 = ProfileManager.VERSION;
        }
        map2.put("is_song_owner", str4);
        if (!Intrinsics.areEqual(bool2, Boolean.TRUE)) {
            str6 = "0";
        }
        map2.put("is_play_all", str6);
        LJJLIIIJLLLLLLLZ(map2);
        if (Intrinsics.areEqual(buttonType, "order")) {
            LJJLIIIJJIZ(map2);
        }
        C269520AaZ.LIZIZ(map2);
        if (musicPanel != null) {
            String topUserIdString = musicPanel.getTopUserIdString();
            if (topUserIdString == null) {
                topUserIdString = "";
            }
            C269520AaZ.LIZJ(topUserIdString, map2);
            String orderFrom = musicPanel.getOrderFrom();
            if (orderFrom != null) {
                map2.put("order_type", orderFrom);
                map2.put("enter_method", "linkmic_karaoke_lottery");
            }
        }
        LJJLIIIJLJLI(musicPanel, map2);
        C270210Abg.LIZ(musicPanel, map2, true);
        C271170AdE.LIZLLL(map2, musicPanel, fromRequestType);
        C648850PQi.LIZIZ(map2);
        MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_ksong_button_click", map2, IRoom.class, C274780Aj3.class);
    }

    public static void LJJJJZ(String fromRequestType, String userType, String songName, long j, String artistId, String artistName, HashMap map, String str, boolean z, boolean z2, String str2, String str3, Boolean bool, boolean z3, Boolean bool2, boolean z4, String orderUserId, MusicPanel musicPanel, String str4, String str5, String chorusTime) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        int iLJIIJJI;
        InterfaceC1591810rPs interfaceC1591810rPsLJIIJ;
        String str6;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtBb;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtUa;
        C0C8G multiLinkComponentService;
        C0CBI c0cbiLJLJLJ;
        Object obj7;
        String orderFrom;
        Intrinsics.checkNotNullParameter(fromRequestType, "fromRequestType");
        Intrinsics.checkNotNullParameter(userType, "userType");
        Intrinsics.checkNotNullParameter(songName, "songName");
        Intrinsics.checkNotNullParameter(artistId, "artistId");
        Intrinsics.checkNotNullParameter(artistName, "artistName");
        Intrinsics.checkNotNullParameter(orderUserId, "orderUserId");
        Intrinsics.checkNotNullParameter(chorusTime, "chorusTime");
        Map<String, Boolean> map2 = LIZJ;
        if (!map2.containsKey("livesdk_anchor_ksong_play")) {
            Boolean bool3 = Boolean.TRUE;
            map2.put("livesdk_anchor_ksong_play", bool3);
            if (map == null) {
                map = new HashMap();
            }
            map.put("from_request_type", fromRequestType);
            map.put("ksong_id", String.valueOf(j));
            map.put("song_id", String.valueOf(j));
            map.put("function_type", LJJIJIIJI(C270760AcZ.LIZJ()));
            map.put("user_type", userType);
            map.put("song_name", songName);
            Integer numLIZ = C0C07.LJJJJLI.LIZ();
            String str7 = "0";
            if (numLIZ == null || numLIZ.intValue() != 1) {
                obj = "0";
            } else {
                obj = ProfileManager.VERSION;
            }
            map.put("is_camera_open", obj);
            map.put("artist_id", artistId);
            map.put("artist_name", artistName);
            if (str5 != null) {
                map.put("mv_id", str5);
            }
            if (str4 != null) {
                map.put("mv_type", str4);
            }
            map.put("live_type", LJJIIZI());
            map.put("is_play_all", "0");
            LJJLIIIJL(map);
            if (str != null) {
                map.put("enter_from", str);
            }
            if (musicPanel != null && (orderFrom = musicPanel.getOrderFrom()) != null) {
                map.put("order_type", orderFrom);
                map.put("enter_method", "linkmic_karaoke_lottery");
            }
            if (!z) {
                obj2 = "0";
            } else {
                obj2 = ProfileManager.VERSION;
            }
            map.put("is_original_flag", obj2);
            if (!z2) {
                obj3 = "0";
            } else {
                obj3 = ProfileManager.VERSION;
            }
            map.put("is_play_all", obj3);
            LJJLIIIJLLLLLLLZ(map);
            map.put("function_type2", ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getFunctionType2());
            if (str2 != null) {
                map.put("ksong_element_source", str2);
            }
            if (str3 != null) {
                map.put("element_open_method", str3);
            }
            if (bool != null) {
                if (!bool.booleanValue()) {
                    obj7 = "0";
                } else {
                    obj7 = ProfileManager.VERSION;
                }
                map.put("is_midi", obj7);
            }
            if (!Intrinsics.areEqual(bool2, bool3)) {
                obj4 = "0";
            } else {
                obj4 = ProfileManager.VERSION;
            }
            map.put("is_score", obj4);
            if (!z3) {
                obj5 = "0";
            } else {
                obj5 = ProfileManager.VERSION;
            }
            map.put("is_original", obj5);
            if (!z4) {
                obj6 = "0";
            } else {
                obj6 = ProfileManager.VERSION;
            }
            map.put("is_earphone", obj6);
            IMultiLinkInternalService iMultiLinkInternalService = (IMultiLinkInternalService) ServiceManager.getService(IMultiLinkInternalService.class);
            if (iMultiLinkInternalService != null && (multiLinkComponentService = iMultiLinkInternalService.getMultiLinkComponentService()) != null && (c0cbiLJLJLJ = multiLinkComponentService.LJLJLJ()) != null) {
                iLJIIJJI = c0cbiLJLJLJ.LJIIJJI();
            } else {
                iLJIIJJI = -1;
            }
            map.put("audioRoute", String.valueOf(iLJIIJJI));
            InterfaceC1591810rPs interfaceC1591810rPsLJIIJ2 = C309360Bxj.LJIIJ();
            if ((interfaceC1591810rPsLJIIJ2 != null && (interfaceC1162204ZtUa = interfaceC1591810rPsLJIIJ2.Ua()) != null && interfaceC1162204ZtUa.getValue().booleanValue()) || ((interfaceC1591810rPsLJIIJ = C309360Bxj.LJIIJ()) != null && (interfaceC1162204ZtBb = interfaceC1591810rPsLJIIJ.bb()) != null && interfaceC1162204ZtBb.getValue().booleanValue())) {
                str6 = "on";
            } else {
                str6 = "off";
            }
            map.put("earphone_status", str6);
            C269520AaZ.LIZIZ(map);
            C269520AaZ.LIZJ(orderUserId, map);
            LJJLIIIJLJLI(musicPanel, map);
            C270210Abg.LIZ(musicPanel, map, true);
            KtvContext.L1.getClass();
            if (!C0PWP.LJI().Fl1()) {
                str7 = ProfileManager.VERSION;
            }
            map.put("is_chorus", str7);
            C271170AdE.LIZIZ(map);
            C271170AdE.LIZ(map);
            map.put("chorus_time", chorusTime);
            C648850PQi.LIZIZ(map);
            MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_ksong_play", map, IRoom.class, C274780Aj3.class);
        }
    }

    public static void LJJJJZI(String fromRequestType, long j, long j2, String userType, String songName, boolean z, String endType, boolean z2, String artistId, String artistName, HashMap map, int i, String echoType, boolean z3, String str, boolean z4, String str2, String str3, Boolean bool, Integer num, boolean z5, Boolean bool2, Boolean bool3, MusicPanel musicPanel, Integer num2, Integer num3) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        String string;
        String string2;
        C651420Pa5 c651420Pa5Yc0;
        Long lValueOf;
        C651420Pa5 c651420Pa5Yc02;
        Long lValueOf2;
        C651420Pa5 c651420Pa5Yc03;
        Object obj7;
        String orderFrom;
        Object obj8;
        String string3;
        String string4;
        HashMap map2 = map;
        Intrinsics.checkNotNullParameter(fromRequestType, "fromRequestType");
        Intrinsics.checkNotNullParameter(userType, "userType");
        Intrinsics.checkNotNullParameter(songName, "songName");
        Intrinsics.checkNotNullParameter(endType, "endType");
        Intrinsics.checkNotNullParameter(artistId, "artistId");
        Intrinsics.checkNotNullParameter(artistName, "artistName");
        Intrinsics.checkNotNullParameter(echoType, "echoType");
        Map<String, Boolean> map3 = LIZJ;
        if (map3.containsKey("livesdk_anchor_ksong_play")) {
            map3.remove("livesdk_anchor_ksong_play");
            if (map2 == null) {
                map2 = new HashMap();
            }
            map2.put("from_request_type", fromRequestType);
            map2.put("ksong_id", String.valueOf(j));
            map2.put("song_id", String.valueOf(j));
            if (num3 != null && (string4 = num3.toString()) != null) {
                map2.put("user_mv_used", string4);
            }
            if (num2 != null && (string3 = num2.toString()) != null) {
                map2.put("recommend_mv_used", string3);
            }
            map2.put("duration", String.valueOf(j2));
            map2.put("end_type", endType);
            map2.put("function_type", LJJIJIIJI(C270760AcZ.LIZJ()));
            map2.put("user_type", userType);
            map2.put("song_name", songName);
            String str4 = "0";
            if (!z) {
                obj = "0";
            } else {
                obj = ProfileManager.VERSION;
            }
            map2.put("is_full", obj);
            if (bool3 != null) {
                if (!bool3.booleanValue()) {
                    obj8 = "0";
                } else {
                    obj8 = ProfileManager.VERSION;
                }
                map2.put("is_play_all", obj8);
            }
            if (musicPanel != null && (orderFrom = musicPanel.getOrderFrom()) != null) {
                map2.put("order_type", orderFrom);
                map2.put("enter_method", "linkmic_karaoke_lottery");
            }
            if (!z2) {
                obj2 = "0";
            } else {
                obj2 = ProfileManager.VERSION;
            }
            map2.put("original_switch_used", obj2);
            map2.put("artist_id", artistId);
            map2.put("artist_name", artistName);
            map2.put("live_type", LJJIIZI());
            map2.put("earphone_used", String.valueOf(i));
            map2.put("earphone_type", echoType);
            map2.put("is_support_earphone", String.valueOf(z3));
            LJJLIIIJL(map2);
            if (str != null) {
                map2.put("enter_from", str);
            }
            if (!z4) {
                obj3 = "0";
            } else {
                obj3 = ProfileManager.VERSION;
            }
            map2.put("is_original_flag", obj3);
            LJJLIIIJLLLLLLLZ(map2);
            map2.put("function_type2", ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getFunctionType2());
            if (str2 != null) {
                map2.put("ksong_element_source", str2);
            }
            if (str3 != null) {
                map2.put("element_open_method", str3);
            }
            if (bool != null) {
                if (!bool.booleanValue()) {
                    obj7 = "0";
                } else {
                    obj7 = ProfileManager.VERSION;
                }
                map2.put("is_midi", obj7);
            }
            map2.put("midi_score", "");
            if (num != null) {
                map2.put("midi_score", String.valueOf(num.intValue()));
            }
            if (!z5) {
                obj4 = "0";
            } else {
                obj4 = ProfileManager.VERSION;
            }
            map2.put("is_original_used", obj4);
            Boolean bool4 = Boolean.TRUE;
            if (!Intrinsics.areEqual(bool2, bool4)) {
                obj5 = "0";
            } else {
                obj5 = ProfileManager.VERSION;
            }
            map2.put("is_score", obj5);
            C269520AaZ.LIZIZ(map2);
            C269520AaZ.LIZJ("", map2);
            if (!Intrinsics.areEqual(bool3, bool4)) {
                obj6 = "0";
            } else {
                obj6 = ProfileManager.VERSION;
            }
            map2.put("is_play_all", obj6);
            if (C0PSE.LIZ()) {
                C0PR1 c0pr1 = C0PR0.d;
                c0pr1.getClass();
                C0PSC c0pscLIZIZ = C0PR1.LIZIZ();
                Integer numValueOf = null;
                if (c0pscLIZIZ != null && (c651420Pa5Yc03 = c0pscLIZIZ.Yc0()) != null) {
                    numValueOf = Integer.valueOf(c651420Pa5Yc03.LJFF);
                }
                map2.put("goal_type", LJJIIJ(numValueOf));
                c0pr1.getClass();
                C0PSC c0pscLIZIZ2 = C0PR1.LIZIZ();
                if (c0pscLIZIZ2 == null || (c651420Pa5Yc02 = c0pscLIZIZ2.Yc0()) == null || (lValueOf2 = Long.valueOf(c651420Pa5Yc02.LIZLLL)) == null || (string = lValueOf2.toString()) == null) {
                    string = "0";
                }
                map2.put("play_time", string);
                c0pr1.getClass();
                C0PSC c0pscLIZIZ3 = C0PR1.LIZIZ();
                if (c0pscLIZIZ3 == null || (c651420Pa5Yc0 = c0pscLIZIZ3.Yc0()) == null || (lValueOf = Long.valueOf(c651420Pa5Yc0.LIZJ)) == null || (string2 = lValueOf.toString()) == null) {
                    string2 = "0";
                }
                map2.put("goal", string2);
            }
            LJJLIIIJLJLI(musicPanel, map2);
            C270210Abg.LIZ(musicPanel, map2, true);
            KtvContext.L1.getClass();
            if (!C0PWP.LJI().Fl1()) {
                str4 = ProfileManager.VERSION;
            }
            map2.put("is_chorus", str4);
            C271170AdE.LIZIZ(map2);
            C271170AdE.LIZ(map2);
            C648850PQi.LIZIZ(map2);
            MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_ksong_play_duration", map2, IRoom.class, C274780Aj3.class);
        }
    }
}
