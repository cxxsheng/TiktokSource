package X;

import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.VipIconSource;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.following.experiment.SpecialFollowFixExperiment;
import com.ss.android.ugc.aweme.following.model.FollowingListFilterType;
import com.ss.android.ugc.aweme.metrics.EnterPersonalDetailEvent;
import com.ss.android.ugc.aweme.metrics.FollowUserEvent;
import com.ss.android.ugc.aweme.profile.model.FollowListInformationStruct;
import com.ss.android.ugc.aweme.profile.model.FollowerListSecondaryInformationStruct;
import com.ss.android.ugc.aweme.profile.model.FollowingListEntranceInfoStruct;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.model.UserCertInfo;
import com.ss.android.ugc.aweme.profile.model.UserInfoFollowLabel;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.10y6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19460310y6 {
    public static final Map<Integer, String> LIZ = MapsKt__MapsKt.mapOf(TuplesKt.to(0, "all_fans"), TuplesKt.to(1, "loyal_fans"), TuplesKt.to(2, "live_fans"), TuplesKt.to(3, "member"), TuplesKt.to(4, "member"));

    public static String LIZ(int i) {
        if (i == 13) {
            return "homepage_hot";
        }
        if (i == 19) {
            return "others_homepage";
        }
        if (i == 34) {
            return "personal_homepage";
        }
        switch (i) {
            case 9:
                return "personal_homepage";
            case 10:
            case 11:
                return "others_homepage";
            default:
                return "";
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [T, kotlin.Unit] */
    public static void LJJIIJZLJL() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [T, kotlin.Unit] */
    public static void LJJIIZ() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }

    public static void LIZLLL(String str) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("create_follow_group", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.following.FollowRelationMobHelper", "com.ss.android.ugc.aweme.following.FollowRelationMobHelper", "logCreateGroupClick", "(Ljava/lang/String;)V", "0");
    }

    public static String LIZIZ(List list) {
        Object next;
        Intrinsics.checkNotNullParameter(list, "<this>");
        if (!(!list.isEmpty())) {
            return null;
        }
        Iterator it = list.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                Integer numLIZ = ((FollowerListSecondaryInformationStruct) next).LIZ();
                if (numLIZ != null && numLIZ.intValue() == 1) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        FollowerListSecondaryInformationStruct followerListSecondaryInformationStruct = (FollowerListSecondaryInformationStruct) next;
        if (followerListSecondaryInformationStruct == null) {
            return null;
        }
        return followerListSecondaryInformationStruct.LIZIZ();
    }

    public static void LJJI(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("bhv_type", type);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("following_valid_bhv", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.following.FollowRelationMobHelper", "com.ss.android.ugc.aweme.following.FollowRelationMobHelper", "mobFollowingValidBhv", "(Ljava/lang/String;)V", "0");
    }

    public static void LJJII(String page) {
        Intrinsics.checkNotNullParameter(page, "page");
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("page_name", page);
        eventMapBuilder.appendParam("status", "2");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("friend_list_load_more_click", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.following.FollowRelationMobHelper", "com.ss.android.ugc.aweme.following.FollowRelationMobHelper", "mobLoadMoreBtnClick", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static String LJJIIZI(Integer num) {
        int id = FollowingListFilterType.Ecom.getId();
        if (num != null && num.intValue() == id) {
            return "102";
        }
        int id2 = FollowingListFilterType.FollowTogether.getId();
        if (num != null && num.intValue() == id2) {
            return "103";
        }
        return "101";
    }

    public static Map LIZJ(User user) {
        FollowListInformationStruct followListInfoStruct;
        List<UserInfoFollowLabel> followLabelList;
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to(16, 0), TuplesKt.to(17, 0), TuplesKt.to(18, 0), TuplesKt.to(19, 0));
        if (user != null && (followListInfoStruct = user.getFollowListInfoStruct()) != null && (followLabelList = followListInfoStruct.getFollowLabelList()) != null) {
            Iterator<T> it = followLabelList.iterator();
            while (it.hasNext()) {
                mapMutableMapOf.put(Integer.valueOf(((UserInfoFollowLabel) it.next()).getLabelType()), 1);
            }
        }
        return mapMutableMapOf;
    }

    public static void LJ(String str, String str2) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        eventMapBuilderNewBuilder.appendParam("follow_group_name", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("create_follow_group_confirm", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.following.FollowRelationMobHelper", "com.ss.android.ugc.aweme.following.FollowRelationMobHelper", "logCreateGroupClickConfirm", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LJIL(Integer num, boolean z) {
        String str;
        String strLJJIIZI = LJJIIZI(num);
        if (z) {
            str = "click";
        } else {
            str = "default";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("EVENT_ORIGIN_FEATURE", "TEMAI");
        eventMapBuilderNewBuilder.appendParam("tab_name", strLJJIIZI);
        eventMapBuilderNewBuilder.appendParam("click_type", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("follow_list_tab_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.following.FollowRelationMobHelper", "com.ss.android.ugc.aweme.following.FollowRelationMobHelper", "mobFollowListTabClickEvent", "(Ljava/lang/Integer;Z)V", "0");
    }

    public static void LJJIII(boolean z, boolean z2) {
        if (!z) {
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("follow_status_show", Boolean.valueOf(z2));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("aweme_following_list_logoff_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.following.FollowRelationMobHelper", "com.ss.android.ugc.aweme.following.FollowRelationMobHelper", "mobLogOffShowEvent", "(ZZ)V", "0");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:4:0x000c  */
    @kotlin.Deprecated(message = "旧的曝光埋点，只有直播可能在用，新增曝光用v2", replaceWith = @kotlin.ReplaceWith(expression = "mobCategoryShowV2()", imports = {}))
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIJJ(int r7, java.lang.String r8) {
        /*
            java.lang.String r0 = "type"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            int r0 = r8.hashCode()
            switch(r0) {
                case -1102429527: goto L29;
                case -934918565: goto L34;
                case 98629247: goto L3f;
                case 1743324417: goto L4a;
                default: goto Lc;
            }
        Lc:
            java.lang.String r2 = "others"
        Le:
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r1 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
            java.lang.String r0 = "position"
            r1.appendParam(r0, r7)
            java.util.Map r3 = r1.builder()
            java.lang.String r4 = "com.ss.android.ugc.aweme.following.FollowRelationMobHelper"
            java.lang.String r5 = "com.ss.android.ugc.aweme.following.FollowRelationMobHelper"
            java.lang.String r6 = "mobCategoryShow"
            java.lang.String r7 = "(Ljava/lang/String;I)V"
            java.lang.String r8 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r2, r3, r4, r5, r6, r7, r8)
            return
        L29:
            java.lang.String r0 = "living"
            boolean r0 = r8.equals(r0)
            if (r0 == 0) goto Lc
            java.lang.String r2 = "liveplay_group_exp"
            goto Le
        L34:
            java.lang.String r0 = "recent"
            boolean r0 = r8.equals(r0)
            if (r0 == 0) goto Lc
            java.lang.String r2 = "recent_update_exp"
            goto Le
        L3f:
            java.lang.String r0 = "group"
            boolean r0 = r8.equals(r0)
            if (r0 == 0) goto Lc
            java.lang.String r2 = "grouping_exp"
            goto Le
        L4a:
            java.lang.String r0 = "purchase"
            boolean r0 = r8.equals(r0)
            if (r0 == 0) goto Lc
            java.lang.String r2 = "product_update_exp"
            goto Le
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19460310y6.LJIJJ(int, java.lang.String):void");
    }

    public static void LJFF(String str, String previousPage, HashMap extraData) {
        Intrinsics.checkNotNullParameter(previousPage, "previousPage");
        Intrinsics.checkNotNullParameter(extraData, "extraData");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        eventMapBuilderNewBuilder.appendParam("previous_page", previousPage);
        eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) extraData);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_personal_detail", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.following.FollowRelationMobHelper", "com.ss.android.ugc.aweme.following.FollowRelationMobHelper", "logEnterPersonDetail", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/HashMap;)V", "0");
    }

    public static void LJJ(User user, String str, String str2) {
        String uid;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        if (user == null || (uid = user.getUid()) == null) {
            uid = "";
        }
        eventMapBuilderNewBuilder.appendParam("author_id", uid);
        eventMapBuilderNewBuilder.appendParam("action_type", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("following_video_entrance", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.following.FollowRelationMobHelper", "com.ss.android.ugc.aweme.following.FollowRelationMobHelper", "mobFollowingItemUnreadEntranceEvent", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/profile/model/User;Ljava/lang/String;)V", "0");
    }

    public static void LJJIFFI(int i, String str, boolean z) {
        int i2;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (z) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        eventMapBuilderNewBuilder.appendParam("status", i2);
        if (!z) {
            eventMapBuilderNewBuilder.appendParam(PushMessageHelper.ERROR_MESSAGE, str);
            eventMapBuilderNewBuilder.appendParam("error_code", i);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("hts_request_follower_result", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.following.FollowRelationMobHelper", "com.ss.android.ugc.aweme.following.FollowRelationMobHelper", "mobHtsFollowerResult", "(ZILjava/lang/String;)V", "0");
    }

    public static void LJIIZILJ(String clickType, String str, String str2) {
        String str3;
        Intrinsics.checkNotNullParameter(clickType, "clickType");
        if (str2 == null) {
            return;
        }
        if (Intrinsics.areEqual(str2, "fans")) {
            str3 = "fans_label_click";
        } else if (Intrinsics.areEqual(str2, "following")) {
            str3 = "following_label_click";
        } else {
            str3 = "multi_label_click";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("click_type", clickType);
        eventMapBuilderNewBuilder.appendParam("to_user_id", str);
        eventMapBuilderNewBuilder.appendParam("enter_from", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str3, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.following.FollowRelationMobHelper", "com.ss.android.ugc.aweme.following.FollowRelationMobHelper", "logMultiLabelClickEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LJIILLIIL(User user, String str, String str2, String secondPage) {
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(secondPage, "secondPage");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("uid", user.getUid());
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        eventMapBuilderNewBuilder.appendParam("previous_page", str2);
        eventMapBuilderNewBuilder.appendParam("second_page", secondPage);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("following_item_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.following.FollowRelationMobHelper", "com.ss.android.ugc.aweme.following.FollowRelationMobHelper", "logFollowingItemClick", "(Lcom/ss/android/ugc/aweme/profile/model/User;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0068  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJJIIJ(java.lang.Integer r7, java.lang.Integer r8, java.lang.Integer r9, java.lang.String r10) {
        /*
            if (r10 == 0) goto L68
            int r1 = r10.hashCode()
            r0 = 1020684063(0x3cd6671f, float:0.026172219)
            if (r1 == r0) goto L55
            r0 = 1807360813(0x6bba232d, float:4.5005263E26)
            if (r1 == r0) goto L60
            r0 = 1973362560(0x759f1f80, float:4.0342485E32)
            if (r1 != r0) goto L68
            java.lang.String r0 = "following_unread_feed"
            boolean r0 = r10.equals(r0)
            if (r0 == 0) goto L68
            java.lang.String r1 = "follow_list"
        L1f:
            if (r9 == 0) goto L28
            int r0 = r9.intValue()
            r3 = 1
            if (r0 == r3) goto L29
        L28:
            r3 = 0
        L29:
            java.lang.String r4 = "follow_list_recent_update_detail_show"
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r2 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
            java.lang.String r0 = "enter_from"
            r2.appendParam(r0, r1)
            java.lang.String r0 = "unread_count"
            r2.appendParam(r0, r7)
            java.lang.String r0 = "consumable_count"
            r2.appendParam(r0, r8)
            java.lang.String r0 = "is_friends"
            r2.appendParam(r0, r3)
            java.util.Map r5 = r2.builder()
            java.lang.String r6 = "com.ss.android.ugc.aweme.following.FollowRelationMobHelper"
            java.lang.String r7 = "com.ss.android.ugc.aweme.following.FollowRelationMobHelper"
            java.lang.String r8 = "mobRealNumberOfAwemeList"
            java.lang.String r9 = "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V"
            java.lang.String r10 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r4, r5, r6, r7, r8, r9, r10)
            return
        L55:
            java.lang.String r0 = "follow_recent_update"
            boolean r0 = r10.equals(r0)
            if (r0 == 0) goto L68
            java.lang.String r1 = "skylight_recent_update"
            goto L1f
        L60:
            java.lang.String r1 = "recent_update"
            boolean r0 = r10.equals(r1)
            if (r0 != 0) goto L1f
        L68:
            java.lang.String r1 = ""
            goto L1f
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19460310y6.LJJIIJ(java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.String):void");
    }

    public static void LJIJJLI(User user, int i, Pair pair, Integer num) {
        String str;
        FollowingListEntranceInfoStruct followingListEntranceInfoStruct;
        String entranceTrackInfo;
        Map map;
        HashMap map2;
        String str2;
        String queryParameter;
        String str3;
        Uri uri;
        Intrinsics.checkNotNullParameter(user, "user");
        FollowingListEntranceInfoStruct followingListEntranceInfoStruct2 = user.getFollowingListEntranceInfoStruct();
        if (followingListEntranceInfoStruct2 != null) {
            String str4 = "";
            if (TextUtils.equals(followingListEntranceInfoStruct2.getEntranceType(), "shop_enter")) {
                String entranceCommonUrl = followingListEntranceInfoStruct2.getEntranceCommonUrl();
                if ((entranceCommonUrl == null || entranceCommonUrl.length() <= 0) && ((entranceCommonUrl = followingListEntranceInfoStruct2.getEntranceUrl()) == null || entranceCommonUrl.length() <= 0)) {
                    entranceCommonUrl = null;
                }
                if (entranceCommonUrl != null && (uri = Uri.parse(entranceCommonUrl)) != null) {
                    queryParameter = uri.getQueryParameter("entrance_location");
                } else {
                    queryParameter = null;
                }
                String uid = user.getUid();
                int followStatus = user.getFollowStatus();
                String entranceText = followingListEntranceInfoStruct2.getEntranceText();
                if (i == 0) {
                    str3 = "show_store_entrance";
                } else {
                    str3 = "click_store_entrance";
                }
                if (queryParameter == null || queryParameter.length() == 0) {
                    int id = FollowingListFilterType.Ecom.getId();
                    if (num != null && num.intValue() == id) {
                        queryParameter = "following_tag_101";
                    } else {
                        queryParameter = "following_tag";
                    }
                }
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("EVENT_ORIGIN_FEATURE", "TEMAI");
                eventMapBuilderNewBuilder.appendParam("entrance_location", queryParameter);
                eventMapBuilderNewBuilder.appendParam("author_id", uid);
                eventMapBuilderNewBuilder.appendParam("follow_status", followStatus);
                if (!TextUtils.isEmpty(entranceText)) {
                    Intrinsics.checkNotNull(entranceText);
                    if (StringsKt__StringsKt.contains$default((CharSequence) entranceText, (CharSequence) "进店", false, 2, (Object) null)) {
                        str4 = "shop";
                    } else {
                        str4 = "window";
                    }
                }
                eventMapBuilderNewBuilder.appendParam("store_type", str4);
                TrackerAttributionWrapper.mobClickHelperOnEventV3(str3, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.following.FollowRelationMobHelper", "com.ss.android.ugc.aweme.following.FollowRelationMobHelper", "mobEcomEntranceEvent", "(ILjava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "0");
                return;
            }
            if (!TextUtils.equals(followingListEntranceInfoStruct2.getEntranceType(), "life_curtain") && !TextUtils.equals(followingListEntranceInfoStruct2.getEntranceType(), "life_merchant")) {
                String entranceType = followingListEntranceInfoStruct2.getEntranceType();
                if (entranceType == null || entranceType.length() == 0 || (followingListEntranceInfoStruct = user.getFollowingListEntranceInfoStruct()) == null || (entranceTrackInfo = followingListEntranceInfoStruct.getEntranceTrackInfo()) == null) {
                    return;
                }
                try {
                    HashMap map3 = (HashMap) GsonUtil.getGson().fromJson(entranceTrackInfo, new TypeToken<HashMap<String, HashMap<String, String>>>() { // from class: X.08AE
                    }.getType());
                    if (map3 == null || (map = (Map) map3.get("tea_key")) == null || map.isEmpty()) {
                        return;
                    }
                    if (i == 0) {
                        map2 = (HashMap) map3.get("tea_key");
                        if (map2 == null) {
                            return;
                        } else {
                            str2 = "show_entrance_event_name";
                        }
                    } else {
                        map2 = (HashMap) map3.get("tea_key");
                        if (map2 == null) {
                            return;
                        } else {
                            str2 = "click_entrance_event_name";
                        }
                    }
                    String str5 = (String) map2.get(str2);
                    if (str5 == null || str5.length() == 0) {
                        return;
                    }
                    EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder2.appendParam((HashMap<? extends String, ? extends String>) map3.get("tea_params"));
                    eventMapBuilderNewBuilder2.appendParam("second_info_label", C19453210wx.LIZ(user, pair, true));
                    TrackerAttributionWrapper.mobClickHelperOnEventV3(str5, eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.following.FollowRelationMobHelper", "com.ss.android.ugc.aweme.following.FollowRelationMobHelper", "mobLabelEntranceEvent", "(ILcom/ss/android/ugc/aweme/profile/model/User;Lkotlin/Pair;)V", "0");
                    return;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fol.fol7", "mlabente", "java/lang/Throwable", ProfileManager.VERSION);
                    return;
                }
            }
            String entranceType2 = followingListEntranceInfoStruct2.getEntranceType();
            if (entranceType2 == null) {
                return;
            }
            if (!Intrinsics.areEqual("life_curtain", entranceType2) && !Intrinsics.areEqual("life_merchant", entranceType2)) {
                return;
            }
            if (i == 0) {
                str = "life_showcase_entrance_show";
            } else {
                str = "life_showcase_entrance_click";
            }
            boolean zAreEqual = Intrinsics.areEqual("life_curtain", entranceType2);
            EventMapBuilder eventMapBuilderNewBuilder3 = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder3.appendParam("enter_from", "following");
            String uid2 = user.getUid();
            if (uid2 != null) {
                str4 = uid2;
            }
            eventMapBuilderNewBuilder3.appendParam("uid", str4);
            eventMapBuilderNewBuilder3.appendParam("showcase_type", zAreEqual ? 1 : 0);
            eventMapBuilderNewBuilder3.appendParam("second_info_label", C19453210wx.LIZ(user, pair, true));
            eventMapBuilderNewBuilder3.appendParam("relation_tag", C2245708kG.LIZ(Integer.valueOf(user.getFollowStatus())));
            Map<String, String> mapBuilder = eventMapBuilderNewBuilder3.builder();
            Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
            C1002310c54.LIZJ(str, mapBuilder);
        }
    }

    public static void LJIIJJI(String str, String str2, String str3, String str4, String str5) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        eventMapBuilderNewBuilder.appendParam("previous_page", str2);
        eventMapBuilderNewBuilder.appendParam("action_type", str3);
        eventMapBuilderNewBuilder.appendParam("follow_group_name", str4);
        eventMapBuilderNewBuilder.appendParam("follow_group_type", str5);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("follow_group_edit", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.following.FollowRelationMobHelper", "com.ss.android.ugc.aweme.following.FollowRelationMobHelper", "logFollowGroupEdit", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LJI(User user, String str, String previousPage, String secondPage, int i) {
        String strLIZIZ;
        String str2 = "";
        if ((i & 32) != 0) {
            secondPage = "";
        }
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(previousPage, "previousPage");
        Intrinsics.checkNotNullParameter(secondPage, "secondPage");
        List<FollowerListSecondaryInformationStruct> followerListSecondaryInfoStruct = user.getFollowerListSecondaryInfoStruct();
        if (followerListSecondaryInfoStruct != null) {
            strLIZIZ = LIZIZ(followerListSecondaryInfoStruct);
        } else {
            strLIZIZ = null;
        }
        EnterPersonalDetailEvent enterPersonalDetailEvent = new EnterPersonalDetailEvent();
        enterPersonalDetailEvent.LJJLI = user.getUid();
        if (str == null) {
            str = "";
        }
        enterPersonalDetailEvent.LIZJ = str;
        enterPersonalDetailEvent.LLIIJI = str;
        enterPersonalDetailEvent.LLIIL = null;
        enterPersonalDetailEvent.LJIJJLI = null;
        enterPersonalDetailEvent.LJJLIIIJLLLLLLLZ = previousPage;
        enterPersonalDetailEvent.LJJLIIIJLJLI = "1044";
        if (strLIZIZ != null) {
            str2 = strLIZIZ;
        }
        enterPersonalDetailEvent.LLILL = str2;
        enterPersonalDetailEvent.LJLJJLL = C2245708kG.LIZ(Integer.valueOf(user.getFollowStatus()));
        enterPersonalDetailEvent.LJLJL = secondPage;
        enterPersonalDetailEvent.post();
    }

    public static void LJIILL(int i, int i2, String str, String str2, String str3) {
        String str4;
        String str5;
        if (i != 0) {
            str4 = "follow_cancel_result";
        } else {
            str4 = "follow_result";
        }
        try {
            String strLIZ = LIZ(i2);
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", str2);
            eventMapBuilderNewBuilder.appendParam("to_user_id", str);
            if (i == 0) {
                str5 = "1007";
            } else {
                str5 = "1036";
            }
            eventMapBuilderNewBuilder.appendParam("scene_id", str5);
            eventMapBuilderNewBuilder.appendParam("home_enter_page", strLIZ);
            eventMapBuilderNewBuilder.appendParam("from_id", i2);
            eventMapBuilderNewBuilder.appendParam("status", 1);
            eventMapBuilderNewBuilder.appendParam("register_from", str3);
            TrackerAttributionWrapper.mobClickHelperOnEventV3(str4, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.following.FollowRelationMobHelper", "com.ss.android.ugc.aweme.following.FollowRelationMobHelper", "logFollowResultSuccess", "(Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;)V", "0");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fol.fol7", "lfolressu", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static void LJIILJJIL(int i, String str, String str2, Throwable th, String str3, int i2) {
        String str4;
        String str5;
        String localizedMessage;
        if (i != 0) {
            str4 = "follow_cancel_result";
        } else {
            str4 = "follow_result";
        }
        try {
            String strLIZ = LIZ(i2);
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", str2);
            eventMapBuilderNewBuilder.appendParam("to_user_id", str);
            if (i == 0) {
                str5 = "1007";
            } else {
                str5 = "1036";
            }
            eventMapBuilderNewBuilder.appendParam("scene_id", str5);
            eventMapBuilderNewBuilder.appendParam("home_enter_page", strLIZ);
            eventMapBuilderNewBuilder.appendParam("from_id", i2);
            eventMapBuilderNewBuilder.appendParam("status", 0);
            eventMapBuilderNewBuilder.appendParam("register_from", str3);
            if (th != null) {
                localizedMessage = th.getLocalizedMessage();
            } else {
                localizedMessage = null;
            }
            eventMapBuilderNewBuilder.appendParam(PushMessageHelper.ERROR_MESSAGE, localizedMessage);
            TrackerAttributionWrapper.mobClickHelperOnEventV3(str4, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.following.FollowRelationMobHelper", "com.ss.android.ugc.aweme.following.FollowRelationMobHelper", "logFollowResultFail", "(Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V", "0");
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.fol.fol7", "lfolresfa", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [com.ss.android.ugc.aweme.app.event.EventMapBuilder] */
    /* JADX WARN: Type inference failed for: r5v1, types: [int] */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    public static void LJIJ(User user, String str, Integer num, Long l, String str2, Pair pair) {
        ?? isTop;
        Intrinsics.checkNotNullParameter(user, "user");
        boolean zEquals = TextUtils.equals(str, "following");
        if (C1115400f1T.LIZIZ()) {
            isTop = 1;
            isTop = 1;
            if (user.specialFollowStatus != 1 && !user.getIsTop()) {
                isTop = 0;
            }
        } else {
            isTop = user.getIsTop();
        }
        ?? NewBuilder = EventMapBuilder.newBuilder();
        NewBuilder.appendParam("uid", user.getUid());
        NewBuilder.appendParam("enter_from", str);
        NewBuilder.appendParam("item_order", num);
        NewBuilder.appendParam("room_id", l);
        NewBuilder.appendParam("click_area", str2);
        NewBuilder.appendParam("is_live_high_value", user.liveHighValue);
        NewBuilder.appendParam("is_top", isTop);
        NewBuilder.appendParam("is_search_list", 0);
        NewBuilder.appendParam("second_info_label", C19453210wx.LIZ(user, pair, zEquals));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("following_item_click", NewBuilder.builder(), "com.ss.android.ugc.aweme.following.FollowRelationMobHelper", "com.ss.android.ugc.aweme.following.FollowRelationMobHelper", "logSelfFollowingItemClick", "(Lcom/ss/android/ugc/aweme/profile/model/User;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/String;Lkotlin/Pair;)V", "0");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [com.ss.android.ugc.aweme.app.event.EventMapBuilder] */
    /* JADX WARN: Type inference failed for: r5v1, types: [int] */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    public static void LJIJI(User user, String str, String str2, Pair pair, boolean z, Map map) {
        ?? isTop;
        Intrinsics.checkNotNullParameter(user, "user");
        if (user.isCache) {
            return;
        }
        int iLIZ = C2245708kG.LIZ(Integer.valueOf(user.getFollowStatus()));
        Map mapLIZJ = LIZJ(user);
        int i = 0;
        if (C1115400f1T.LIZIZ()) {
            if (user.specialFollowStatus != 1 && !user.getIsTop()) {
                isTop = 0;
            } else {
                isTop = 1;
            }
        } else {
            isTop = user.getIsTop();
        }
        if (SpecialFollowFixExperiment.LIZ() && user.specialFollowStatus == 1) {
            i = 1;
        }
        ?? NewBuilder = EventMapBuilder.newBuilder();
        NewBuilder.appendParam("uid", user.getUid());
        NewBuilder.appendParam("enter_from", str);
        NewBuilder.appendParam("previous_page", str2);
        NewBuilder.appendParam("relation_tag", iLIZ);
        NewBuilder.appendParam("second_info_label", C19453210wx.LIZ(user, pair, z));
        NewBuilder.appendParam("is_top", isTop);
        NewBuilder.appendParam("special_follow_icon_show", i);
        NewBuilder.appendParam("is_loyal_fans", mapLIZJ.get(16));
        NewBuilder.appendParam("is_live_fans", mapLIZJ.get(17));
        NewBuilder.appendParam("is_live_member", mapLIZJ.get(18));
        NewBuilder.appendParam("is_shopping_member", mapLIZJ.get(19));
        Map<String, String> mapBuilder = NewBuilder.builder();
        if (map != null) {
            mapBuilder.putAll(map);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("following_item_show", mapBuilder, "com.ss.android.ugc.aweme.following.FollowRelationMobHelper", "com.ss.android.ugc.aweme.following.FollowRelationMobHelper", "logShowEvent", "(Lcom/ss/android/ugc/aweme/profile/model/User;Ljava/lang/String;Ljava/lang/String;Lkotlin/Pair;ZLjava/util/Map;)V", "0");
        UserCertInfo accountCertInfoStruct = user.getAccountCertInfoStruct();
        if (accountCertInfoStruct != null) {
            AccountProxyService.accountPrivilegesService().LIZ(accountCertInfoStruct, str, VipIconSource.FOLLOW, user.getUid());
        }
    }

    public static void LJIIL(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        eventMapBuilderNewBuilder.appendParam("previous_page", str2);
        eventMapBuilderNewBuilder.appendParam("action_type", str3);
        eventMapBuilderNewBuilder.appendParam("follow_group_name", str4);
        eventMapBuilderNewBuilder.appendParam("follow_group_type", str5);
        eventMapBuilderNewBuilder.appendParam("to_user_id", str6);
        eventMapBuilderNewBuilder.appendParam("second_info_label", str7);
        eventMapBuilderNewBuilder.appendParam("filter_type", str8);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("follow_group_edit_confirm", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.following.FollowRelationMobHelper", "com.ss.android.ugc.aweme.following.FollowRelationMobHelper", "logFollowGroupEditConfirm", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LJII(String fansId, String enterFrom, int i, String str, User user, boolean z, String str2, Integer num) {
        UserCertInfo accountCertInfoStruct;
        List<FollowerListSecondaryInformationStruct> followerListSecondaryInfoStruct;
        Intrinsics.checkNotNullParameter(fansId, "fansId");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Map mapLIZJ = LIZJ(user);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (z) {
            eventMapBuilderNewBuilder.appendParam("is_fans_from_contact", ProfileManager.VERSION);
        }
        if (str2 != null) {
            eventMapBuilderNewBuilder.appendParam("tab_name", str2);
        }
        if (user != null && (followerListSecondaryInfoStruct = user.getFollowerListSecondaryInfoStruct()) != null) {
            eventMapBuilderNewBuilder.appendParam("follow_time", LIZIZ(followerListSecondaryInfoStruct));
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        eventMapBuilderNewBuilder.appendParam("to_user_id", fansId);
        eventMapBuilderNewBuilder.appendParam("relation_tag", i);
        eventMapBuilderNewBuilder.appendParam("second_info_label", str);
        eventMapBuilderNewBuilder.appendParam("index", num);
        eventMapBuilderNewBuilder.appendParam("is_loyal_fans", mapLIZJ.get(16));
        eventMapBuilderNewBuilder.appendParam("is_live_fans", mapLIZJ.get(17));
        eventMapBuilderNewBuilder.appendParam("is_live_member", mapLIZJ.get(18));
        eventMapBuilderNewBuilder.appendParam("is_shopping_member", mapLIZJ.get(19));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("fans_item_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.following.FollowRelationMobHelper", "com.ss.android.ugc.aweme.following.FollowRelationMobHelper", "logFansShowEvent", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Lcom/ss/android/ugc/aweme/profile/model/User;ZLjava/lang/String;Ljava/lang/Integer;)V", "0");
        if (user != null && (accountCertInfoStruct = user.getAccountCertInfoStruct()) != null) {
            AccountProxyService.accountPrivilegesService().LIZ(accountCertInfoStruct, enterFrom, VipIconSource.FOLLOW, user.getUid());
        }
    }

    public static void LJIIIZ(User user, int i, String previousPage, String eventType, String enterMethod, boolean z, boolean z2, String str) {
        String str2;
        String str3;
        String str4;
        String strLIZIZ;
        String str5;
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(previousPage, "previousPage");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        if (i == 0) {
            str2 = "follow_cancel";
        } else {
            str2 = "follow";
        }
        FollowUserEvent followUserEvent = new FollowUserEvent(str2);
        followUserEvent.LJJJJZI = previousPage;
        followUserEvent.LIZJ = eventType;
        followUserEvent.LJJLI = enterMethod;
        if (user.getFollowStatus() == 0) {
            str3 = "1007";
        } else {
            str3 = "1036";
        }
        followUserEvent.LJJJJZ = str3;
        String uid = user.getUid();
        followUserEvent.LJJJLL = uid;
        followUserEvent.LLFII = uid;
        followUserEvent.LJL = z ? 1 : 0;
        followUserEvent.LJLI = C192241102q.LIZIZ(user);
        followUserEvent.LLIFFJFJJ = user.getRegisterFrom();
        if (Intrinsics.areEqual(str2, "follow_cancel")) {
            if (user.getFollowStatus() == 2) {
                str5 = "be_followed";
            } else {
                str5 = "unfollow";
            }
            followUserEvent.LJJZ = str5;
        } else {
            followUserEvent.LLFF = z2;
            if (user.getFollowerStatus() == 1) {
                str4 = "mutual";
            } else {
                str4 = "single";
            }
            followUserEvent.LJJZ = str4;
        }
        if (str != null && str.length() != 0) {
            followUserEvent.LJIJJLI = str;
        }
        List<FollowerListSecondaryInformationStruct> followerListSecondaryInfoStruct = user.getFollowerListSecondaryInfoStruct();
        if (followerListSecondaryInfoStruct != null && (strLIZIZ = LIZIZ(followerListSecondaryInfoStruct)) != null && StringUtilsKt.isNonNullOrEmpty(strLIZIZ)) {
            followUserEvent.LLFZ = strLIZIZ;
        }
        followUserEvent.post();
    }
}
