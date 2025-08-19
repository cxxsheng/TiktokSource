package X;

import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.discover.model.EcomInfo;
import com.ss.android.ugc.aweme.discover.model.ScoreTags;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.discover.model.SearchUser;
import com.ss.android.ugc.aweme.discover.model.TextTag;
import com.ss.android.ugc.aweme.discover.model.UserService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.log.LiveLogParam;
import com.ss.android.ugc.aweme.live.log.LiveLogParamUtilKt;
import com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.mob.BaseSearchResultMobEvent;
import com.ss.android.ugc.aweme.search.mob.ClickStoreEntranceMobEvent;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.mob.LivesdkLiveShowMobEvent;
import com.ss.android.ugc.aweme.search.mob.SearchResultClickMobEvent;
import com.ss.android.ugc.aweme.search.mob.SearchResultShowMobEvent;
import com.ss.android.ugc.aweme.search.mob.StoreEntranceMobEvent;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0YGd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C875520YGd extends C0YL5 {
    public static final /* synthetic */ int f = 0;
    public SearchUser e;

    public final ClickStoreEntranceMobEvent LJFF() {
        Set<Map.Entry<String, ? extends Object>> setEntrySet;
        ClickStoreEntranceMobEvent clickStoreEntranceMobEvent = new ClickStoreEntranceMobEvent();
        LIZLLL(clickStoreEntranceMobEvent);
        Map<String, ? extends Object> map = LJJJIL().LJJLJ;
        if (map != null && (setEntrySet = map.entrySet()) != null) {
            Iterator<T> it = setEntrySet.iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                clickStoreEntranceMobEvent.LJJI((String) entry.getKey(), String.valueOf(entry.getValue()));
            }
        }
        return clickStoreEntranceMobEvent;
    }

    public final SearchResultShowMobEvent LJII() {
        Set<Map.Entry<String, ? extends Object>> setEntrySet;
        SearchResultShowMobEvent searchResultShowMobEvent = new SearchResultShowMobEvent(LJJJIL());
        LIZJ(searchResultShowMobEvent);
        LJ(searchResultShowMobEvent);
        Map<String, ? extends Object> map = LJJJIL().LJJLJ;
        if (map != null && (setEntrySet = map.entrySet()) != null) {
            Iterator<T> it = setEntrySet.iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                searchResultShowMobEvent.LJJI((String) entry.getKey(), String.valueOf(entry.getValue()));
            }
        }
        return searchResultShowMobEvent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C875520YGd(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
    }

    public final void LIZLLL(StoreEntranceMobEvent<?> storeEntranceMobEvent) {
        String uid;
        EcomInfo eComInfo;
        User user;
        storeEntranceMobEvent.LJJJJIZL();
        storeEntranceMobEvent.LJJJJJL("shop");
        storeEntranceMobEvent.LJJI("search_type", "search_shop");
        Intrinsics.checkNotNull(storeEntranceMobEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.StoreEntranceMobEvent");
        SearchUser searchUser = this.e;
        String shopId = null;
        if (searchUser != null && (user = searchUser.getUser()) != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        storeEntranceMobEvent.LJJIFFI(uid);
        SearchUser searchUser2 = this.e;
        if (searchUser2 != null && (eComInfo = searchUser2.getEComInfo()) != null) {
            shopId = eComInfo.getShopId();
        }
        storeEntranceMobEvent.LJJI("shop_id", shopId);
        Intrinsics.checkNotNull(storeEntranceMobEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.StoreEntranceMobEvent");
        storeEntranceMobEvent.LJJJJI(C875510YGc.LIZ(LJJJIL().LJII, LJJJIL().LJJIIZI));
    }

    public final void LJ(BaseSearchResultMobEvent<?> event) {
        List<UserService> userServiceInfo;
        List<UserService> userServiceInfo2;
        UserService userService;
        List<UserService> userServiceInfo3;
        UserService userService2;
        TextTag textTag;
        String textTagType;
        Intrinsics.checkNotNullParameter(event, "event");
        SearchUser searchUser = this.e;
        String buttonType = null;
        if (searchUser != null && searchUser.getUserServiceInfo() != null) {
            SearchUser searchUser2 = this.e;
            if (searchUser2 != null) {
                userServiceInfo = searchUser2.getUserServiceInfo();
            } else {
                userServiceInfo = null;
            }
            Intrinsics.checkNotNull(userServiceInfo);
            if (userServiceInfo.size() > 1) {
                SearchUser searchUser3 = this.e;
                if (searchUser3 != null && (userServiceInfo3 = searchUser3.getUserServiceInfo()) != null && (userService2 = userServiceInfo3.get(1)) != null && (textTag = userService2.getTextTag()) != null && (textTagType = textTag.getTextTagType()) != null) {
                    buttonType = textTagType;
                } else {
                    SearchUser searchUser4 = this.e;
                    if (searchUser4 != null && (userServiceInfo2 = searchUser4.getUserServiceInfo()) != null && (userService = userServiceInfo2.get(1)) != null) {
                        buttonType = userService.getButtonType();
                    }
                }
            }
        }
        event.LJJI("recom_label_info", buttonType);
        Intrinsics.checkNotNull(event, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseSearchMobEvent");
    }

    public final SearchResultClickMobEvent LJI(String str) {
        Set<Map.Entry<String, ? extends Object>> setEntrySet;
        SearchResultClickMobEvent searchResultClickMobEvent = new SearchResultClickMobEvent(LJJJIL());
        LIZJ(searchResultClickMobEvent);
        LJ(searchResultClickMobEvent);
        Map<String, ? extends Object> map = LJJJIL().LJJLJ;
        if (map != null && (setEntrySet = map.entrySet()) != null) {
            Iterator<T> it = setEntrySet.iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                searchResultClickMobEvent.LJJI((String) entry.getKey(), String.valueOf(entry.getValue()));
            }
        }
        searchResultClickMobEvent.LJJI("button_type", str);
        return searchResultClickMobEvent;
    }

    public final void LIZJ(BaseSearchResultMobEvent<?> baseSearchResultMobEvent) {
        EcomInfo eComInfo;
        Map<String, String> logInfo;
        EcomInfo eComInfo2;
        List<ScoreTags> scoreTags;
        String str;
        ItemMobParam itemMobParamLJJJIL = LJJJIL();
        baseSearchResultMobEvent.LJLLI("0");
        baseSearchResultMobEvent.LJZ(itemMobParamLJJJIL.LJJIIZI);
        baseSearchResultMobEvent.LJLZ(itemMobParamLJJJIL.LJJLIIIIJ);
        Integer num = itemMobParamLJJJIL.LJJLIIIJLLLLLLLZ;
        if (num != null && num.intValue() == 290) {
            baseSearchResultMobEvent.LIZLLL("from_engine", ProfileManager.VERSION);
        }
        SearchUser searchUser = this.e;
        if (searchUser != null && (eComInfo2 = searchUser.getEComInfo()) != null && (scoreTags = eComInfo2.getScoreTags()) != null && !scoreTags.isEmpty()) {
            Intrinsics.checkNotNull(searchUser);
            EcomInfo eComInfo3 = searchUser.getEComInfo();
            Intrinsics.checkNotNull(eComInfo3);
            List<ScoreTags> scoreTags2 = eComInfo3.getScoreTags();
            Intrinsics.checkNotNull(scoreTags2);
            int type = scoreTags2.get(0).getType();
            if (type != 1) {
                if (type != 4) {
                    str = null;
                } else {
                    str = "star";
                }
            } else {
                str = "douzuan";
            }
            baseSearchResultMobEvent.LJJI("shop_credit", str);
            EcomInfo eComInfo4 = searchUser.getEComInfo();
            Intrinsics.checkNotNull(eComInfo4);
            List<ScoreTags> scoreTags3 = eComInfo4.getScoreTags();
            Intrinsics.checkNotNull(scoreTags3);
            baseSearchResultMobEvent.LJJI("credit_score", scoreTags3.get(0).getText());
        }
        SearchUser searchUser2 = this.e;
        if (searchUser2 != null && (eComInfo = searchUser2.getEComInfo()) != null && (logInfo = eComInfo.getLogInfo()) != null) {
            for (String str2 : logInfo.keySet()) {
                baseSearchResultMobEvent.LJJI(str2, logInfo.get(str2));
            }
        }
        baseSearchResultMobEvent.LJJLIIIJL(itemMobParamLJJJIL.LJIILLIIL);
        baseSearchResultMobEvent.LJJLIIIJ(itemMobParamLJJJIL.LJIILJJIL);
        baseSearchResultMobEvent.LJJLL(itemMobParamLJJJIL.LJIIL);
        baseSearchResultMobEvent.LJLI(itemMobParamLJJJIL.LJIL.invoke(null));
        baseSearchResultMobEvent.LJJZ(itemMobParamLJJJIL.LJFF);
        baseSearchResultMobEvent.LJJLIIJ(Integer.valueOf(itemMobParamLJJJIL.LJIIZILJ));
        baseSearchResultMobEvent.LJJIJIIJI(itemMobParamLJJJIL.LJII);
        baseSearchResultMobEvent.LJLILLLLZI(itemMobParamLJJJIL.LJJLIIIJL);
        baseSearchResultMobEvent.LJLIIL(itemMobParamLJJJIL.LJJLIIIJJIZ);
    }

    public final void LJIIIIZZ(Map<String, ? extends Object> map) {
        String str;
        String uid;
        Room room;
        Set<Map.Entry<String, ? extends Object>> setEntrySet;
        Aweme liveInfo;
        String groupId;
        User user;
        IRoom room2;
        SearchUser searchUser;
        User user2;
        Aweme liveInfo2;
        String groupId2;
        User user3;
        SearchUser searchUser2 = this.e;
        if (searchUser2 != null && (user3 = searchUser2.getUser()) != null) {
            uid = user3.getUid();
            str = user3.roomIdStr;
        } else {
            str = null;
            uid = null;
        }
        String str2 = "";
        if (C860360XiJ.LIZ && (searchUser = this.e) != null && searchUser.getUser() != null) {
            SearchUser searchUser3 = this.e;
            if (searchUser3 != null) {
                user2 = searchUser3.getUser();
            } else {
                user2 = null;
            }
            Intrinsics.checkNotNull(user2);
            LiveLogParam liveLogParamLJI = LiveLogParamUtilKt.LJI(user2);
            liveLogParamLJI.LIZJ("enter_from", C0YNF.LIZLLL(this.a.getContext()));
            liveLogParamLJI.LIZ = C0YNF.LIZLLL(this.a.getContext());
            liveLogParamLJI.LIZIZ = "others_photo";
            liveLogParamLJI.LIZJ("anchor_id", uid);
            liveLogParamLJI.LIZJ("room_id", str);
            liveLogParamLJI.LIZJ("search_keyword", LJJJIL().LJFF);
            liveLogParamLJI.LIZJ("account_type", "click");
            liveLogParamLJI.LJ = "click";
            liveLogParamLJI.LIZJ("search_id", LJJJIL().LJIIL);
            liveLogParamLJI.LIZJ("search_type", "goods");
            liveLogParamLJI.LIZJ("request_id", LJJJIL().LJIIL);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("search_id", LJJJIL().LJIIL);
            jSONObject.put("search_result_id", LJJJIL().LJIL.invoke(null));
            SearchUser searchUser4 = this.e;
            if (searchUser4 != null && (liveInfo2 = searchUser4.getLiveInfo()) != null && (groupId2 = liveInfo2.getGroupId()) != null) {
                str2 = groupId2;
            }
            jSONObject.put("list_item_id", str2);
            liveLogParamLJI.LIZJ("search_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            LiveOuterService.LLLLLLIL().LLIIIJ();
            C921650Zyy.LIZ.LIZJ(liveLogParamLJI);
            return;
        }
        LivesdkLiveShowMobEvent livesdkLiveShowMobEvent = new LivesdkLiveShowMobEvent();
        livesdkLiveShowMobEvent.LJJIJIIJI(C0YNF.LIZLLL(this.a.getContext()));
        livesdkLiveShowMobEvent.LJLJLJ(C0YNF.LIZLLL(this.a.getContext()));
        livesdkLiveShowMobEvent.LJJJLZIJ("others_photo");
        livesdkLiveShowMobEvent.LJJJJIZL(uid);
        livesdkLiveShowMobEvent.LJLJLLL(str);
        livesdkLiveShowMobEvent.LJJZ(LJJJIL().LJFF);
        livesdkLiveShowMobEvent.LJJJJI("click");
        livesdkLiveShowMobEvent.LJJLL(LJJJIL().LJIIL);
        livesdkLiveShowMobEvent.LJLIIIL("goods");
        SearchUser searchUser5 = this.e;
        if (searchUser5 != null && (user = searchUser5.getUser()) != null && (room2 = user.getRoom()) != null) {
            room = AwemeUtilsKt.toRoom(room2);
        } else {
            room = null;
        }
        livesdkLiveShowMobEvent.LJLL(room);
        livesdkLiveShowMobEvent.LJJJI(LJJJIL().LJIIL);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("search_id", LJJJIL().LJIIL);
        jSONObject2.put("search_result_id", LJJJIL().LJIL.invoke(null));
        SearchUser searchUser6 = this.e;
        if (searchUser6 != null && (liveInfo = searchUser6.getLiveInfo()) != null && (groupId = liveInfo.getGroupId()) != null) {
            str2 = groupId;
        }
        jSONObject2.put("list_item_id", str2);
        livesdkLiveShowMobEvent.LJJZZIII(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
        if ((map != null || (map = LJJJIL().LJJLJ) != null) && (setEntrySet = map.entrySet()) != null) {
            Iterator<T> it = setEntrySet.iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                livesdkLiveShowMobEvent.LJJI((String) entry.getKey(), String.valueOf(entry.getValue()));
            }
        }
        livesdkLiveShowMobEvent.post();
    }

    @Override // X.C0YL5
    public final void LIZIZ(SearchAggregateCommodity searchAggregateCommodity, int i) {
        SearchUser searchUser;
        Intrinsics.checkNotNullParameter(searchAggregateCommodity, "searchAggregateCommodity");
        List<SearchUser> users = searchAggregateCommodity.getUsers();
        if (users != null) {
            searchUser = (SearchUser) CollectionsKt___CollectionsKt.getOrNull(users, 0);
        } else {
            searchUser = null;
        }
        this.e = searchUser;
    }
}
