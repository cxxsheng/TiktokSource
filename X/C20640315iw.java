package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.label.UnReadCountInfo;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ttnet.TTNetInit;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.plane.view.ImPlaneEntranceViewManager;
import com.ss.android.ugc.aweme.im.sdk.abtest.MessageNoticeShowMobSocialExtSetting;
import com.ss.android.ugc.aweme.im.sdk.core.init.HLGImRainBubbleFor2023SpringFestival;
import com.ss.android.ugc.aweme.im.service.experiment.ABImGlobalPlaneExp;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.mute.api.MuteModeService;
import com.ss.android.ugc.aweme.notice.NoticeCountServiceImpl;
import com.ss.android.ugc.aweme.notice.api.count.NoticeCountService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.usercenter.model.ApiTable;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.15iw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20640315iw extends C1754240vdr implements InterfaceC1863300yTl {
    public static final C20640315iw LIZJ = new C20640315iw();
    public int LIZIZ;

    public final void LJIL(Map<String, String> map) {
        Integer numValueOf;
        int i;
        int i2;
        String string;
        NoticeCountService noticeCountServiceLIZIZ = NoticeCountServiceImpl.LIZIZ();
        int noticeUnReadCount = noticeCountServiceLIZIZ.getNoticeUnReadCount("ImMobServiceExtImpl#logMessageNoticeShow");
        if (noticeUnReadCount > 0 || noticeCountServiceLIZIZ.hasNewDotNotification()) {
            HashMap map2 = new HashMap();
            if (noticeUnReadCount > 0) {
                map2.put("notice_type", "number_dot");
                map2.put("show_cnt", String.valueOf(noticeUnReadCount));
                map2.put("previous_show_cnt", String.valueOf(this.LIZIZ));
                Map<Integer, Integer> noticeUnReadCountInUseArray = NoticeCountServiceImpl.LIZIZ().getNoticeUnReadCountInUseArray();
                if (noticeUnReadCountInUseArray.isEmpty()) {
                    string = "";
                } else {
                    StringBuilder sb = new StringBuilder();
                    for (Map.Entry<Integer, Integer> entry : noticeUnReadCountInUseArray.entrySet()) {
                        int iIntValue = entry.getKey().intValue();
                        int iIntValue2 = entry.getValue().intValue();
                        if (iIntValue2 > 0) {
                            sb.append("group_id_");
                            sb.append(iIntValue);
                            sb.append(Constants.COLON_SEPARATOR);
                            sb.append(iIntValue2);
                            sb.append(";");
                        }
                    }
                    if (noticeUnReadCountInUseArray.get(99) != null) {
                        Integer num = noticeUnReadCountInUseArray.get(99);
                        Intrinsics.checkNotNull(num);
                        if (num.intValue() > 0) {
                            for (Map.Entry entry2 : ((Map) C1862000yRf.LJI().getFirst()).entrySet()) {
                                sb.append("group_id_");
                                sb.append(((Number) entry2.getKey()).intValue());
                                sb.append(Constants.COLON_SEPARATOR);
                                sb.append(((Number) entry2.getValue()).intValue());
                                sb.append(";");
                            }
                        }
                    }
                    string = sb.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                }
                map2.put("component_extra", string);
            } else {
                map2.put("notice_type", "yellow_dot");
            }
            int i3 = 0;
            int demoteCountInfo = noticeCountServiceLIZIZ.getDemoteCountInfo(new int[0]);
            if (demoteCountInfo != -1) {
                map2.put("is_reduce", String.valueOf(demoteCountInfo));
            }
            IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
            if (ABImGlobalPlaneExp.LIZ() && bottomTabAbility != null && bottomTabAbility.getTabPosition("homepage_notification") == -1) {
                map2.put("show_from", "air_message");
                map2.put("enter_from", C20639715iq.LIZJ.LIZJ());
            } else {
                map2.put("show_from", "message_tab");
            }
            IHomeBottomTabAbility bottomTabAbility2 = EzHomePage.getBottomTabAbility();
            String strCurrentShowTab = null;
            if (bottomTabAbility2 != null) {
                numValueOf = Integer.valueOf(bottomTabAbility2.getBadgeStyle("homepage_notification"));
            } else {
                numValueOf = null;
            }
            if (numValueOf != null) {
                if (numValueOf.intValue() == 1) {
                    map2.put("ui_notice_type", "yellow_dot");
                    map2.put("ui_show_cnt", String.valueOf(noticeUnReadCount));
                } else if (numValueOf.intValue() == 3 || numValueOf.intValue() == 2) {
                    map2.put("ui_notice_type", "number_dot");
                    map2.put("ui_show_cnt", String.valueOf(noticeUnReadCount));
                }
            }
            IHomeBottomTabAbility bottomTabAbility3 = EzHomePage.getBottomTabAbility();
            if (bottomTabAbility3 != null) {
                strCurrentShowTab = bottomTabAbility3.currentShowTab();
            }
            if (Intrinsics.areEqual(strCurrentShowTab, "homepage_profile")) {
                InterfaceC1863550yUA.LIZ.getClass();
                if (ABImGlobalPlaneExp.LIZ() && ABImGlobalPlaneExp.LIZIZ().LIZJ() >= 1) {
                    if (ImPlaneEntranceViewManager.LIZJ()) {
                        map2.put("profile_if_capsule", ProfileManager.VERSION);
                    } else {
                        map2.put("profile_if_capsule", "0");
                    }
                }
            }
            if (map != null) {
                map2.putAll(map);
            }
            Map<Integer, Integer> noticeUnReadCountInUseArray2 = noticeCountServiceLIZIZ.getNoticeUnReadCountInUseArray();
            if ((!noticeUnReadCountInUseArray2.isEmpty()) && noticeUnReadCountInUseArray2.containsKey(99900)) {
                map2.put("has_unknown_group", ProfileManager.VERSION);
            } else {
                map2.put("has_unknown_group", "0");
            }
            if (((Number) MessageNoticeShowMobSocialExtSetting.LIZ.getValue()).intValue() == 1) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                if (!C381700Er7.LIZIZ.LJJIFFI(ApiTable.FamiliarConfidence)) {
                    linkedHashMap.put("is_confidence_data_ready", "0");
                } else {
                    linkedHashMap.put("is_confidence_data_ready", ProfileManager.VERSION);
                    Map<String, UnReadCountInfo> mapLJIJ = C1723450uqC.LIZ().LJIJ();
                    if (!mapLJIJ.isEmpty()) {
                        i3 = 0;
                        i = 0;
                        for (Map.Entry<String, UnReadCountInfo> entry3 : mapLJIJ.entrySet()) {
                            UnReadCountInfo value = entry3.getValue();
                            if (value != null && (i2 = (int) value.LIZ) > 0) {
                                long jLJ = C1754620veT.LJ(entry3.getKey());
                                if (jLJ > 0) {
                                    C1DCZ c1dcz = C1DCZ.LIZIZ;
                                    if (c1dcz.LIZ().LJ("MessageNoticeShowMob", String.valueOf(jLJ))) {
                                        i3 += i2;
                                    } else if (c1dcz.LIZ().LJFF("MessageNoticeShowMob", String.valueOf(jLJ))) {
                                        i += i2;
                                    }
                                }
                            }
                        }
                    }
                    linkedHashMap.put("high_familiar_message_confidence_count", String.valueOf(i3));
                    linkedHashMap.put("low_familiar_message_confidence_count", String.valueOf(i));
                    map2.putAll(linkedHashMap);
                }
                i = 0;
                linkedHashMap.put("high_familiar_message_confidence_count", String.valueOf(i3));
                linkedHashMap.put("low_familiar_message_confidence_count", String.valueOf(i));
                map2.putAll(linkedHashMap);
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("message_notice_show", map2, "com.ss.android.ugc.aweme.im.sdk.service.ImMobServiceExtImpl", "com.ss.android.ugc.aweme.im.sdk.service.ImMobServiceExtImpl", "logMessageNoticeShow", "(Ljava/util/Map;)V", "0");
            this.LIZIZ = noticeUnReadCount;
        }
    }

    public final void LJIJI(EventMapBuilder eventBuilder, Aweme aweme) {
        Intrinsics.checkNotNullParameter(eventBuilder, "eventBuilder");
        C559640LqR.LIZ(PlatformAbility.LIZIZ.getMobEvent().LJ(eventBuilder), aweme);
    }

    public final void LJIJJLI(String str, Map<String, String> map, boolean z) {
        LIZJ();
        if (!C1BTA.LIZIZ.LJJIIJ("homepage_notification") && z) {
            IMLog.i("skipped mob because of exp switch");
        } else {
            TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_homepage_message", LJIJJ(str, map, true), "com.ss.android.ugc.aweme.im.sdk.service.ImMobServiceExtImpl", "com.ss.android.ugc.aweme.im.sdk.service.ImMobServiceExtImpl", "logEnterMessageList", "(Ljava/lang/String;Ljava/util/Map;Z)V", "0");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Map<String, String> LJIJJ(String str, Map<String, String> map, boolean z) {
        String str2;
        int friendCount;
        Object[] objArr;
        Integer numValueOf;
        String str3;
        String string = "";
        if (Intrinsics.areEqual(str, "homepage_profile")) {
            str2 = "person_homepage";
        } else if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        C1754850veq.LIZ = str2;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        NoticeCountService noticeCountServiceLIZIZ = NoticeCountServiceImpl.LIZIZ();
        int noticeUnReadCount = noticeCountServiceLIZIZ.getNoticeUnReadCount("ImMobServiceExtImpl#getEnterMessageListParams");
        String str4 = ProfileManager.VERSION;
        if (noticeUnReadCount > 0) {
            linkedHashMap.put("notice_type", "number_dot");
            linkedHashMap.put("show_cnt", String.valueOf(noticeUnReadCount));
            if (z) {
                str3 = "component_extra";
            } else {
                str3 = "notification_component_extra";
            }
            Map<Integer, Integer> noticeUnReadCountInUseArray = NoticeCountServiceImpl.LIZIZ().getNoticeUnReadCountInUseArray();
            if (!noticeUnReadCountInUseArray.isEmpty()) {
                StringBuilder sb = new StringBuilder();
                try {
                    for (Map.Entry<Integer, Integer> entry : noticeUnReadCountInUseArray.entrySet()) {
                        if (entry.getValue().intValue() > 0) {
                            sb.append("group_id_");
                            sb.append(entry.getKey().intValue());
                            sb.append(Constants.COLON_SEPARATOR);
                            sb.append(entry.getValue().intValue());
                            sb.append(";");
                        }
                    }
                    if (noticeUnReadCountInUseArray.get(99) != null) {
                        Integer num = noticeUnReadCountInUseArray.get(99);
                        Intrinsics.checkNotNull(num);
                        if (num.intValue() > 0) {
                            for (Map.Entry entry2 : ((Map) C1862000yRf.LJI().getFirst()).entrySet()) {
                                sb.append("group_id_");
                                sb.append(((Number) entry2.getKey()).intValue());
                                sb.append(Constants.COLON_SEPARATOR);
                                sb.append(((Number) entry2.getValue()).intValue());
                                sb.append(";");
                            }
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.se.imm14", "pac1enhommemext1", "java/lang/Exception", ProfileManager.VERSION);
                }
                string = sb.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            }
            linkedHashMap.put(str3, string);
        } else if (noticeCountServiceLIZIZ.hasNewDotNotification()) {
            linkedHashMap.put("notice_type", "yellow_dot");
        }
        boolean zLIZIZ = MuteModeService.LIZIZ.LIZIZ();
        if (str == null) {
            str = C20639715iq.LIZJ.LIZJ();
        }
        linkedHashMap.put("enter_from", str);
        linkedHashMap.put("network_speed", String.valueOf(C13Q2.LIZ().LIZ));
        linkedHashMap.put("network_status", String.valueOf(TTNetInit.getEffectiveConnectionType()));
        linkedHashMap.put("network_speed_timestamp", String.valueOf(C13Q2.LIZ().LIZIZ));
        linkedHashMap.put("is_silence_mode", String.valueOf(zLIZIZ ? 1 : 0));
        User curUser = AccountProxyService.userService().getCurUser();
        boolean z2 = false;
        if (curUser != null) {
            friendCount = curUser.getFriendCount();
        } else {
            friendCount = 0;
        }
        if (friendCount == 0) {
            objArr = "0";
        } else {
            objArr = ProfileManager.VERSION;
        }
        linkedHashMap.put("has_friends", objArr);
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        String badgeText = null;
        if (bottomTabAbility != null) {
            numValueOf = Integer.valueOf(bottomTabAbility.getBadgeStyle("homepage_notification"));
        } else {
            numValueOf = null;
        }
        if (numValueOf != null && numValueOf.intValue() == 1) {
            linkedHashMap.put("ui_notice_type", "yellow_dot");
            linkedHashMap.put("ui_show_cnt", String.valueOf(noticeUnReadCount));
        } else if ((numValueOf != null && numValueOf.intValue() == 3) || (numValueOf != null && numValueOf.intValue() == 2)) {
            linkedHashMap.put("ui_notice_type", "number_dot");
            linkedHashMap.put("ui_show_cnt", String.valueOf(noticeUnReadCount));
        }
        Object obj = linkedHashMap.get("with_redpacket_raining_bubble");
        JSONObject jSONObject = HLGImRainBubbleFor2023SpringFestival.LIZ;
        IHomeBottomTabAbility bottomTabAbility2 = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility2 != null) {
            badgeText = bottomTabAbility2.getBadgeText("homepage_notification");
        }
        JSONObject jSONObject2 = HLGImRainBubbleFor2023SpringFestival.LIZ;
        if (jSONObject2 != null && Intrinsics.areEqual(badgeText, jSONObject2.optString("desc"))) {
            z2 = true;
        }
        if (!z2) {
            str4 = "0";
        }
        Intrinsics.areEqual(obj, str4);
        if (map != null) {
            linkedHashMap.putAll(map);
        }
        return linkedHashMap;
    }
}
