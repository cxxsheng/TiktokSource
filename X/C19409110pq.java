package X;

import O.O;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.json.JsonUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.downgradeimpl.DowngradeGoldFamiliarFollowServiceImpl;
import com.ss.android.ugc.aweme.goldbooster_api.IGoldFamiliarFollowService;
import com.ss.android.ugc.aweme.profile.cardentry.AwemeCardMobParams$mobCardDuration$1;
import com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView;
import com.ss.android.ugc.aweme.profile.model.CardEntry;
import com.ss.android.ugc.aweme.profile.model.EditPageInfoStruct;
import com.ss.android.ugc.aweme.profile.model.InterestGroupCardEntryCardData;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaLog;
import com.ss.android.ugc.aweme.profile.util.CardEntriesMob;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import org.json.JSONObject;

/* renamed from: X.10pq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public class C19409110pq implements InterfaceC19411810qH {
    public final User LIZ;
    public final C19409210pr LIZIZ;

    public C19409110pq(User user, C19409210pr c19409210pr) {
        Intrinsics.checkNotNullParameter(user, "user");
        this.LIZ = user;
        this.LIZIZ = c19409210pr;
    }

    @Override // X.InterfaceC19411810qH
    public final void LIZ(IProfileCardEntryView view, C19408410pj params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(view, "view");
        Pair<Map<String, String>, Map<String, String>> pairLIZJ = LIZJ(params, view, CardEntriesMob.Scene.SHOW);
        Map<String, String> param = pairLIZJ.getFirst();
        Map<String, String> second = pairLIZJ.getSecond();
        Intrinsics.checkNotNullParameter(param, "param");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam(param);
        eventMapBuilderNewBuilder.appendParam(second);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_function_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.util.CardEntriesMob", "com.ss.android.ugc.aweme.profile.util.CardEntriesMob", "mobCardItemShow", "(Ljava/util/Map;Ljava/util/Map;)V", ProfileManager.VERSION);
    }

    @Override // X.InterfaceC19411810qH
    public void LIZIZ(IProfileCardEntryView view, C19408410pj params) {
        String strRelease;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(view, "view");
        CardEntry cardEntry = params.LIZLLL;
        Intrinsics.checkNotNullExpressionValue(cardEntry, "getCardEntry(...)");
        Object obj = params.LJ.get("param_current_page");
        String str = "";
        if (Intrinsics.areEqual(obj, "my_function") || Intrinsics.areEqual(obj, "my_service")) {
            strRelease = "";
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(params.LIZIZ);
            sb.append('-');
            sb.append(params.LIZ + 1);
            strRelease = StringBuilderCache.release(sb);
        }
        Pair<Map<String, String>, Map<String, String>> pairLIZJ = LIZJ(params, view, CardEntriesMob.Scene.CLICK);
        Map<String, String> param = pairLIZJ.getFirst();
        Map<String, String> second = pairLIZJ.getSecond();
        Intrinsics.checkNotNullParameter(param, "param");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam(param);
        eventMapBuilderNewBuilder.appendParam(second);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_function_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.util.CardEntriesMob", "com.ss.android.ugc.aweme.profile.util.CardEntriesMob", "mobCardItemClick", "(Ljava/util/Map;Ljava/util/Map;)V", ProfileManager.VERSION);
        C19409210pr c19409210pr = this.LIZIZ;
        if (c19409210pr != null) {
            String uid = this.LIZ.getUid();
            if (uid == null) {
                uid = "";
            }
            String strValueOf = String.valueOf(cardEntry.type);
            boolean pointVisible = view.getPointVisible();
            int i = C19409810px.LIZ[view.getCurrentPage().ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        str = "my_function";
                    } else if (i == 4) {
                        str = "my_service";
                    }
                } else {
                    str = "others_homepage";
                }
            } else {
                str = "personal_homepage";
            }
            c19409210pr.LIZIZ = new C19409710pw(cardEntry, uid, strValueOf, strRelease, pointVisible ? 1 : 0, str, view, params.LJI);
            c19409210pr.LIZJ = System.currentTimeMillis();
        }
    }

    public final void LIZLLL(int i, long j, boolean z) {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new AwemeCardMobParams$mobCardDuration$1(z, j, i, null), 3, null);
    }

    public final Pair<Map<String, String>, Map<String, String>> LIZJ(C19408410pj c19408410pj, IProfileCardEntryView iProfileCardEntryView, CardEntriesMob.Scene scene) {
        String strRelease;
        String iconStatusMobString;
        String str;
        InterestGroupCardEntryCardData interestGroupCardEntryCardData;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String strLIZ;
        JSONObject jsonObject;
        Iterator<String> itKeys;
        C19408110pg c19408110pg;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        boolean zLJIL = C10W6.LJIL(this.LIZ);
        CardEntry cardEntry = c19408410pj.LIZLLL;
        Intrinsics.checkNotNullExpressionValue(cardEntry, "getCardEntry(...)");
        Object obj = c19408410pj.LJ.get("param_current_page");
        if (Intrinsics.areEqual(obj, "my_function") || Intrinsics.areEqual(obj, "my_service")) {
            strRelease = "";
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(c19408410pj.LIZIZ);
            sb.append('-');
            sb.append(c19408410pj.LIZ + 1);
            strRelease = StringBuilderCache.release(sb);
        }
        if (!(iProfileCardEntryView instanceof C19408110pg) || (c19408110pg = (C19408110pg) iProfileCardEntryView) == null || (iconStatusMobString = c19408110pg.getIconStatusMobString()) == null) {
            iconStatusMobString = "";
        }
        if (c19408410pj.LIZLLL.type == 120) {
            str = "more_function";
        } else if (iProfileCardEntryView instanceof C19409510pu) {
            str = "function";
        } else if (!(iProfileCardEntryView instanceof C192333106e) && zLJIL) {
            str = "";
        } else {
            str = "service";
        }
        String str7 = cardEntry.cardData;
        if (str7 != null) {
            try {
                interestGroupCardEntryCardData = (InterestGroupCardEntryCardData) GsonUtil.fromJson(str7, InterestGroupCardEntryCardData.class);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.uti.car41", "gnottyfcard", "java/lang/Exception", ProfileManager.VERSION);
                PandaLog.LIZLLL("getNoticeTypeFromCardData", O.C("card data invalid: ", e.getMessage()));
            }
        } else {
            interestGroupCardEntryCardData = null;
        }
        IProfileCardEntryView.CardAppearance.CurrentPage currentPage = iProfileCardEntryView.getCurrentPage();
        IProfileCardEntryView.CardAppearance.CurrentPage currentPage2 = IProfileCardEntryView.CardAppearance.CurrentPage.ALL_SERVICE;
        if (currentPage == currentPage2) {
            EditPageInfoStruct editPageInfoStruct = cardEntry.editPageInfo;
            if (editPageInfoStruct != null) {
                str2 = editPageInfoStruct.title;
            } else {
                str2 = null;
            }
        } else {
            str2 = cardEntry.title;
        }
        if (iProfileCardEntryView.getCurrentPage() == currentPage2) {
            EditPageInfoStruct editPageInfoStruct2 = cardEntry.editPageInfo;
            if (editPageInfoStruct2 != null) {
                str3 = editPageInfoStruct2.subtitle;
            } else {
                str3 = null;
            }
        } else {
            str3 = cardEntry.subtitle;
        }
        if (zLJIL) {
            str4 = "personal_homepage";
            str5 = "profile_page";
        } else {
            str4 = "others_homepage";
            str5 = "";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str4);
        eventMapBuilderNewBuilder.appendParam("to_user_id", this.LIZ.getUid());
        eventMapBuilderNewBuilder.appendParam("function_id", String.valueOf(cardEntry.type));
        eventMapBuilderNewBuilder.appendParam("function_type", str);
        eventMapBuilderNewBuilder.appendParam("function_name", str2);
        if (obj instanceof String) {
            str6 = (String) obj;
        } else {
            str6 = null;
        }
        eventMapBuilderNewBuilder.appendParam("function_position", str6);
        eventMapBuilderNewBuilder.appendParam("sub_content", str3);
        eventMapBuilderNewBuilder.appendParam("is_red_dot", iProfileCardEntryView.getPointVisible() ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("index", strRelease);
        eventMapBuilderNewBuilder.appendParam("tab_name", str5);
        eventMapBuilderNewBuilder.appendParam("function_use_type", "");
        eventMapBuilderNewBuilder.appendParam("icon_status", iconStatusMobString);
        if (interestGroupCardEntryCardData != null) {
            strLIZ = interestGroupCardEntryCardData.LIZ();
        } else {
            strLIZ = null;
        }
        eventMapBuilderNewBuilder.appendParam("notice_type", strLIZ);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        linkedHashMap.putAll(mapBuilder);
        HashMap map = new HashMap(c19408410pj.LJI);
        Object obj2 = c19408410pj.LJ.get("entrance_type");
        if (obj2 != null) {
            map.put("entrance_type", obj2.toString());
        }
        Object obj3 = c19408410pj.LJ.get("entrance_sub_type");
        if (obj3 != null) {
            map.put("entrance_sub_type", obj3.toString());
        }
        if (scene == CardEntriesMob.Scene.SHOW) {
            IGoldFamiliarFollowService iGoldFamiliarFollowServiceLJIJ = DowngradeGoldFamiliarFollowServiceImpl.LJIJ();
            mapBuilder.get("to_user_id");
            iGoldFamiliarFollowServiceLJIJ.LJIIIIZZ();
            map.put("follow_button_with_gold_coins", "0");
        }
        for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (!linkedHashMap.containsKey(key)) {
                linkedHashMap.put(key, value);
            }
        }
        String str8 = c19408410pj.LIZLLL.eventParams;
        if (str8 != null && (jsonObject = JsonUtilKt.toJsonObject(str8)) != null && (itKeys = jsonObject.keys()) != null) {
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                map.put(next, jsonObject.get(next).toString());
                if (!linkedHashMap.containsKey(next)) {
                    linkedHashMap.put(next, jsonObject.get(next).toString());
                }
            }
        }
        return new Pair<>(linkedHashMap, null);
    }
}
