package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.Gson;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.service.model.ChatRoomEnterType;
import com.ss.android.ugc.aweme.im.service.model.EnterChatParamsV2;
import com.ss.android.ugc.aweme.im.service.model.IMAdLog;
import com.ss.android.ugc.aweme.im.service.model.IMChatExt;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import com.ss.android.ugc.aweme.poi.service.IPoiService;
import com.ss.android.ugc.aweme.profile.event.ProfileMobEvent;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.ui.header.NearbyEnterChatProvider;
import com.ss.android.ugc.aweme.profile.util.ProfileSchemaKey;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.10Zz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19310810Zz {
    public static final List<InterfaceC19310510Zw> LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC19310510Zw[]{new InterfaceC19310510Zw() { // from class: X.10Zx
        @Override // X.InterfaceC19310510Zw
        public final void LIZIZ(C19308510Zc context, EnterChatParamsV2.BusinessExtra extra) {
            String str;
            String str2;
            String str3;
            String strLIZLLL;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(extra, "extra");
            C19348710g6 c19348710g6 = context.LIZIZ;
            String str4 = null;
            if (c19348710g6 != null) {
                str = c19348710g6.LJFF;
            } else {
                str = null;
            }
            extra.setPreviousPage(str);
            if (c19348710g6 != null) {
                str2 = c19348710g6.LJI;
            } else {
                str2 = null;
            }
            extra.setSecondPreviousPage(str2);
            if (c19348710g6 != null) {
                str3 = c19348710g6.LJJLIIIJLJLI;
            } else {
                str3 = null;
            }
            extra.setPreviousChatType(str3);
            C19290610Sf c19290610Sf = context.LIZ;
            if (c19290610Sf != null) {
                strLIZLLL = c19290610Sf.LIZLLL(ProfileSchemaKey.CONVERSATION_ID);
            } else {
                strLIZLLL = null;
            }
            extra.setPreviousChatConversationID(strLIZLLL);
            if (c19348710g6 != null) {
                str4 = c19348710g6.LJJLIIIJL;
            }
            extra.setPreviousGroupCategory(str4);
        }

        @Override // X.InterfaceC19310510Zw
        public final void LIZ(C19308510Zc context, Map<String, String> extra) {
            String str;
            Object obj;
            String str2;
            String str3;
            String str4;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(extra, "extra");
            C19348710g6 c19348710g6 = context.LIZIZ;
            InterfaceC1863300yTl mobService = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getMobService();
            User user = context.LIZJ;
            String str5 = null;
            if (c19348710g6 != null) {
                str = c19348710g6.LIZJ;
                str5 = c19348710g6.LJIIIIZZ;
            } else {
                str = null;
            }
            mobService.getClass();
            HashMap map = new HashMap();
            map.put("author_id", user.getUid());
            map.put("group_id", str);
            map.put("video_id", str);
            map.put("from_group_id", str);
            LogPbBean logPbBean = new LogPbBean();
            logPbBean.setImprId(str5);
            map.put("log_pb", GsonProtectorUtils.toJson(new Gson(), logPbBean));
            StringBuilder sb = StringBuilderCache.get();
            String str6 = "";
            sb.append("");
            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
            int i = 1;
            if (platformAbility.getTeen().isChildrenMode() || platformAbility.getSecurityCompliance().isTeenModeON()) {
                i = 2;
            }
            sb.append(i);
            map.put("is_child_mode", StringBuilderCache.release(sb));
            map.put("request_id", str5);
            map.put("action_type", "click");
            map.put("enter_type", "normal_way");
            map.put("enter_from_merge", "others_homepage");
            platformAbility.getEnterprise().LJJII();
            map.put("role_id", platformAbility.getEnterprise().LIZJ(user));
            platformAbility.getEnterprise().LJIIZILJ();
            boolean zIsEnterpriseVerified = platformAbility.getEnterprise().isEnterpriseVerified(user);
            String str7 = ProfileManager.VERSION;
            if (!zIsEnterpriseVerified) {
                obj = "0";
            } else {
                obj = ProfileManager.VERSION;
            }
            map.put("is_enterprise", obj);
            platformAbility.getEnterprise().LJIILJJIL();
            if (!platformAbility.getEnterprise().LIZ(user, "Employee")) {
                str7 = "0";
            }
            map.put("is_employee", str7);
            platformAbility.getEnterprise().LJJIIZ();
            if (str != null) {
                str2 = "live";
            } else {
                str2 = UGCMonitor.TYPE_VIDEO;
            }
            map.put("scene_channel", str2);
            C19290610Sf c19290610Sf = context.LIZ;
            IIMService iIMService = IMProxy.get();
            if (iIMService != null && iIMService.getExperimentService().LJJIJIL()) {
                if (c19348710g6 == null || (str3 = c19348710g6.LJJLIIIJLJLI) == null) {
                    str3 = "";
                }
                extra.put("previous_chat_type", str3);
                if (c19290610Sf != null) {
                    String strLIZLLL = c19290610Sf.LIZLLL(ProfileSchemaKey.CONVERSATION_ID);
                    if (strLIZLLL == null) {
                        strLIZLLL = "";
                    }
                    extra.put("previous_conversation_id", strLIZLLL);
                }
                if (c19348710g6 != null && (str4 = c19348710g6.LJJLIIIJL) != null) {
                    str6 = str4;
                }
                extra.put("previous_group_category", str6);
            }
            extra.putAll(map);
        }
    }, new InterfaceC19310510Zw() { // from class: X.10Zu
        @Override // X.InterfaceC19310510Zw
        public final void LIZIZ(C19308510Zc context, EnterChatParamsV2.BusinessExtra extra) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(extra, "extra");
        }

        @Override // X.InterfaceC19310510Zw
        public final void LIZ(C19308510Zc context, Map<String, String> extra) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(extra, "extra");
            JSONObject jSONObject = context.LIZLLL;
            if (jSONObject != null) {
                try {
                    if (jSONObject.has("event_list")) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(',');
                        sb.append(JSONObjectProtectorUtils.getString(jSONObject, "event_list"));
                        sb.append(',');
                        String strRelease = StringBuilderCache.release(sb);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(',');
                        sb2.append(ProfileMobEvent.Name.enter_chat);
                        sb2.append(',');
                        if (StringsKt__StringsKt.contains$default((CharSequence) strRelease, (CharSequence) StringBuilderCache.release(sb2), false, 2, (Object) null)) {
                            JSONObject jSONObject2 = JSONObjectProtectorUtils.getJSONObject(jSONObject, "event_params");
                            Intrinsics.checkNotNullExpressionValue(jSONObject2, "getJSONObject(...)");
                            Iterator<String> itKeys = jSONObject2.keys();
                            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                            while (itKeys.hasNext()) {
                                try {
                                    String strValueOf = String.valueOf(itKeys.next());
                                    extra.put(strValueOf, jSONObject2.get(strValueOf).toString());
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.ui.he.OpenPageParamsJsonProvider", "providerMobExtra", "java/lang/Exception", ProfileManager.VERSION);
                                    CrashlyticsWrapper.logException(e);
                                }
                            }
                        }
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.pr.ui.he.OpenPageParamsJsonProvider", "providerMobExtra", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }
    }, new InterfaceC19310510Zw() { // from class: X.10Zs
        @Override // X.InterfaceC19310510Zw
        public final void LIZIZ(C19308510Zc context, EnterChatParamsV2.BusinessExtra extra) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(extra, "extra");
        }

        @Override // X.InterfaceC19310510Zw
        public final void LIZ(C19308510Zc context, Map<String, String> extra) {
            String strJoinToString$default;
            String imPigeonUserType;
            List<Long> roleIds;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(extra, "extra");
            C19348710g6 c19348710g6 = context.LIZIZ;
            if (c19348710g6 != null && c19348710g6.LJJLL != null) {
                User user = c19348710g6.LJJLL;
                if (user == null || (roleIds = user.getRoleIds()) == null || (strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(roleIds, null, "[", "]", 0, null, null, 57, null)) == null) {
                    strJoinToString$default = "[]";
                }
                extra.put("to_role_ids", strJoinToString$default);
                User user2 = c19348710g6.LJJLL;
                if (user2 == null || (imPigeonUserType = user2.getImPigeonUserType()) == null) {
                    imPigeonUserType = "";
                }
                extra.put("to_user_type", imPigeonUserType);
            }
        }
    }, new InterfaceC19310510Zw() { // from class: X.10Zt
        @Override // X.InterfaceC19310510Zw
        public final void LIZIZ(C19308510Zc context, EnterChatParamsV2.BusinessExtra extra) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(extra, "extra");
        }

        @Override // X.InterfaceC19310510Zw
        public final void LIZ(C19308510Zc context, Map<String, String> extra) {
            String str;
            String str2;
            String string;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(extra, "extra");
            C19348710g6 c19348710g6 = context.LIZIZ;
            String str3 = context.LJ;
            if (c19348710g6 == null || (str = c19348710g6.LJIIJ) == null) {
                str = "";
            }
            extra.put("room_id", str);
            if (c19348710g6 == null || (str2 = c19348710g6.LJIIJJI) == null) {
                str2 = "";
            }
            extra.put("anchor_id", str2);
            if (!TextUtils.isEmpty(str3)) {
                try {
                    JSONObject jSONObject = new JSONObject(str3);
                    if (jSONObject.length() > 0) {
                        Iterator<String> itKeys = jSONObject.keys();
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            Object objOpt = jSONObject.opt(next);
                            if (objOpt == null || (string = objOpt.toString()) == null) {
                                string = "";
                            }
                            extra.put(next, string);
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.ui.he.LiveRoomEnterChatParamsProvider", "providerMobExtra", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        }
    }, new InterfaceC19310510Zw() { // from class: X.10Zv
        @Override // X.InterfaceC19310510Zw
        public final void LIZIZ(C19308510Zc context, EnterChatParamsV2.BusinessExtra extra) {
            Aweme aweme;
            String logExtra;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(extra, "extra");
            C19348710g6 c19348710g6 = context.LIZIZ;
            Long creativeId = null;
            if (c19348710g6 != null) {
                aweme = c19348710g6.LIZIZ;
            } else {
                aweme = null;
            }
            if (C1975207hj.LIZ(aweme)) {
                AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
                if (awemeRawAdLIZIZ != null) {
                    logExtra = awemeRawAdLIZIZ.getLogExtra();
                } else {
                    logExtra = null;
                }
                AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
                if (awemeRawAdLIZIZ2 != null) {
                    creativeId = awemeRawAdLIZIZ2.getCreativeId();
                }
                extra.setImAdLog(new IMAdLog(logExtra, String.valueOf(creativeId)));
            }
        }

        @Override // X.InterfaceC19310510Zw
        public final void LIZ(C19308510Zc context, Map<String, String> extra) {
            Aweme aweme;
            String logExtra;
            boolean z;
            String str;
            Long creativeId;
            String string;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(extra, "extra");
            C19348710g6 c19348710g6 = context.LIZIZ;
            if (c19348710g6 != null) {
                aweme = c19348710g6.LIZIZ;
            } else {
                aweme = null;
            }
            if (C1975207hj.LIZ(aweme)) {
                AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
                String str2 = "";
                if (awemeRawAdLIZIZ == null || (logExtra = awemeRawAdLIZIZ.getLogExtra()) == null) {
                    logExtra = "";
                }
                extra.put("log_extra", logExtra);
                if (awemeRawAdLIZIZ != null && (creativeId = awemeRawAdLIZIZ.getCreativeId()) != null && (string = creativeId.toString()) != null) {
                    str2 = string;
                }
                extra.put("cid", str2);
                if (awemeRawAdLIZIZ != null && !awemeRawAdLIZIZ.isHardAd()) {
                    z = true;
                } else {
                    z = false;
                }
                String str3 = ProfileManager.VERSION;
                if (!z) {
                    str = "0";
                } else {
                    str = ProfileManager.VERSION;
                }
                extra.put("is_soft_ad", str);
                if (awemeRawAdLIZIZ == null || !awemeRawAdLIZIZ.isDoubleStock()) {
                    str3 = "0";
                }
                extra.put("is_double_stock", str3);
            }
            extra.put("extra_ad_type", C1084570eDk.LIZ(aweme));
        }
    }, new InterfaceC19310510Zw() { // from class: X.10ZZ
        @Override // X.InterfaceC19310510Zw
        public final void LIZIZ(C19308510Zc context, EnterChatParamsV2.BusinessExtra extra) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(extra, "extra");
            IMChatExt iMChatExt = new IMChatExt();
            iMChatExt.commerceScene = "homepage";
            extra.setChatExt(iMChatExt);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // X.InterfaceC19310510Zw
        public final void LIZ(C19308510Zc context, Map<String, String> extra) {
            Aweme aweme;
            String str;
            String str2;
            String str3;
            String str4;
            String str5;
            String str6;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(extra, "extra");
            if (!Intrinsics.areEqual(context.LJFF, "click_message")) {
                return;
            }
            C19348710g6 c19348710g6 = context.LIZIZ;
            HashMap mapLIZ = C566820M4v.LIZ(context.LIZJ);
            String str7 = null;
            if (c19348710g6 != null) {
                aweme = c19348710g6.LIZIZ;
            } else {
                aweme = null;
            }
            if (!mapLIZ.isEmpty()) {
                context.LJFF = "top_advice";
                extra.put("clue_source_id", "1016");
                Object obj = mapLIZ.get("to_uid");
                String str8 = "";
                if (obj == null) {
                    obj = "";
                }
                extra.put("to_uid", obj);
                Object obj2 = mapLIZ.get("from_uid");
                if (obj2 == null) {
                    obj2 = "";
                }
                extra.put("from_uid", obj2);
                Object obj3 = mapLIZ.get("life_account_id");
                if (obj3 == null) {
                    obj3 = "";
                }
                extra.put("life_account_id", obj3);
                Object obj4 = mapLIZ.get("personal_type");
                if (obj4 == null) {
                    obj4 = "";
                }
                extra.put("im_type", obj4);
                if (c19348710g6 == null || (str = c19348710g6.LJJIIZI) == null) {
                    str = "";
                }
                extra.put("merchant_user_id", str);
                if (c19348710g6 == null || (str2 = c19348710g6.LIZJ) == null) {
                    str2 = "";
                }
                extra.put("group_id", str2);
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(C10T0.LIZ(aweme));
                if (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString == null) {
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
                }
                extra.put("ad_info", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                if (c19348710g6 != null) {
                    str3 = c19348710g6.LJIILJJIL;
                } else {
                    str3 = null;
                }
                if (!TextUtils.isEmpty(str3)) {
                    IPoiService iPoiServiceLLJJJJLIIL = PoiServiceImpl.LLJJJJLIIL();
                    Intrinsics.checkNotNull(str3);
                    JSONObject jSONObjectLIZJ = iPoiServiceLLJJJJLIIL.LIZJ(str3);
                    Intrinsics.checkNotNull(jSONObjectLIZJ);
                    Intrinsics.checkNotNull(jSONObjectLIZJ);
                    extra.put("life_initial_info", jSONObjectLIZJ.optString("life_initial_info", ""));
                    extra.put("search_params", jSONObjectLIZJ.optString("search_params", ""));
                }
                extra.put("clue_enter_from", "private_chat");
                Object obj5 = mapLIZ.get("to_uid");
                if (obj5 == null) {
                    obj5 = "";
                }
                extra.put("life_to_uid", obj5);
                extra.put("private_chat_enter_page", "others_homepage");
                extra.put("private_chat_enter_method", "top_advice");
                if (c19348710g6 != null) {
                    str4 = c19348710g6.LJIJ;
                } else {
                    str4 = null;
                }
                if (!TextUtils.isEmpty(str4)) {
                    if (c19348710g6 != null) {
                        str5 = c19348710g6.LJIJ;
                        str6 = c19348710g6.LJJIJIIJIL;
                    }
                    str5 = null;
                    str6 = null;
                } else {
                    if (c19348710g6 != null) {
                        str5 = c19348710g6.LJFF;
                        str6 = c19348710g6.LJJIJIIJIL;
                    }
                    str5 = null;
                    str6 = null;
                }
                if (!TextUtils.isEmpty(str6)) {
                    if (c19348710g6 != null) {
                        str7 = c19348710g6.LJJIJIIJIL;
                    }
                } else if (c19348710g6 != null) {
                    str7 = c19348710g6.LJIL;
                }
                if (str5 == null) {
                    str5 = "";
                }
                extra.put("personal_enter_page", str5);
                if (str7 != null) {
                    str8 = str7;
                }
                extra.put("personal_enter_method", str8);
            }
        }
    }, new NearbyEnterChatProvider()});

    @JvmStatic
    public static final EnterChatParamsV2 LIZ(C19308510Zc context) {
        String uid;
        Intrinsics.checkNotNullParameter(context, "context");
        User user = context.LIZJ;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<T> it = LIZ.iterator();
        while (it.hasNext()) {
            try {
                ((InterfaceC19310510Zw) it.next()).LIZ(context, linkedHashMap);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.ui.he.ProfileEnterChatParamsUtils", "fillMobExtra", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.logException(e);
            }
        }
        EnterChatParamsV2.BusinessExtra businessExtra = new EnterChatParamsV2.BusinessExtra(false, -1, 1.0f, false, 0L, false, -1, null, -1, false, 0, null, 0, -1, false, true, null, null, "", null, null, null, null, null, "", null, 0, null, "", null, null, null, null, 0L, "", null, null, null, null, null, null, null, null, null, null, null, Boolean.FALSE, null, false, null, false, false, 0, null, null, null, null, 0, false, -1.0f, false, "", "", null, "", null, false, null, null, null, false, null, null, false, null);
        Iterator<T> it2 = LIZ.iterator();
        while (it2.hasNext()) {
            try {
                ((InterfaceC19310510Zw) it2.next()).LIZIZ(context, businessExtra);
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.pr.ui.he.ProfileEnterChatParamsUtils", "buildBusinessExtra", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.logException(e2);
            }
        }
        C0LKR c0lkr = new C0LKR(ChatRoomEnterType.TypeFriend.getIntValue());
        if (user != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        c0lkr.LIZIZ = uid;
        c0lkr.LJI = "others_homepage";
        c0lkr.LJII = context.LJFF;
        c0lkr.LJIIIIZZ = businessExtra;
        c0lkr.LIZIZ(linkedHashMap);
        return c0lkr.LIZ();
    }
}
