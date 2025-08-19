package X;

import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.discover.model.EcomInfo;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.discover.model.SearchUser;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.log.LiveLogParam;
import com.ss.android.ugc.aweme.live.log.LiveLogParamUtilKt;
import com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.mob.BaseSearchResultMobEvent;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.mob.LivesdkLiveShowMobEvent;
import com.ss.android.ugc.aweme.search.mob.SearchResultClickMobEvent;
import com.ss.android.ugc.aweme.search.mob.StoreEntranceMobEvent;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0YGa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public class C875490YGa extends C0YL5 {
    public SearchUser e;

    public final void LJFF() {
        String str;
        String uid;
        Room room;
        User user;
        IRoom room2;
        SearchUser searchUser;
        User user2;
        User user3;
        SearchUser searchUser2 = this.e;
        if (searchUser2 != null && (user3 = searchUser2.getUser()) != null) {
            uid = user3.getUid();
            str = user3.roomIdStr;
        } else {
            str = null;
            uid = null;
        }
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
        SearchUser searchUser4 = this.e;
        if (searchUser4 != null && (user = searchUser4.getUser()) != null && (room2 = user.getRoom()) != null) {
            room = AwemeUtilsKt.toRoom(room2);
        } else {
            room = null;
        }
        livesdkLiveShowMobEvent.LJLL(room);
        livesdkLiveShowMobEvent.LJJJI(LJJJIL().LJIIL);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("search_id", LJJJIL().LJIIL);
        jSONObject2.put("search_result_id", LJJJIL().LJIL.invoke(null));
        livesdkLiveShowMobEvent.LJJZZIII(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
        livesdkLiveShowMobEvent.post();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C875490YGa(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
    }

    public final SearchResultClickMobEvent LJ(String buttonType) {
        Intrinsics.checkNotNullParameter(buttonType, "buttonType");
        SearchResultClickMobEvent searchResultClickMobEvent = new SearchResultClickMobEvent(null);
        searchResultClickMobEvent.LJJI("aladdin_button_type", buttonType);
        LIZJ(searchResultClickMobEvent);
        return searchResultClickMobEvent;
    }

    public void LIZJ(BaseSearchResultMobEvent<?> event) {
        Intrinsics.checkNotNullParameter(event, "event");
        ItemMobParam itemMobParamLJJJIL = LJJJIL();
        event.LJLLI(ProfileManager.VERSION);
        event.LJZ(itemMobParamLJJJIL.LJJIIZI);
        event.LJJLIIIJL(itemMobParamLJJJIL.LJIILLIIL);
        event.LJJLIIIJ(itemMobParamLJJJIL.LJIILJJIL);
        event.LJJLL(itemMobParamLJJJIL.LJIIL);
        event.LJLI(LJJJIL().LJIL.invoke(null));
        event.LJJZ(itemMobParamLJJJIL.LJFF);
        event.LJJLIIJ(Integer.valueOf(itemMobParamLJJJIL.LJIIZILJ));
        event.LJJIJIIJI(itemMobParamLJJJIL.LJII);
    }

    public final void LIZLLL(StoreEntranceMobEvent<?> storeEntranceMobEvent) {
        String str;
        String shopId;
        User user;
        EcomInfo eComInfo;
        EcomInfo eComInfo2;
        Integer numValueOf;
        storeEntranceMobEvent.LJJJJIZL();
        SearchUser searchUser = this.e;
        String uid = null;
        if (searchUser != null && (eComInfo2 = searchUser.getEComInfo()) != null && (numValueOf = Integer.valueOf(eComInfo2.getJumpType())) != null) {
            numValueOf.intValue();
            if (numValueOf.intValue() == 1) {
                str = "window";
            } else {
                str = "shop";
            }
        } else {
            str = null;
        }
        storeEntranceMobEvent.LJJJJJL(str);
        SearchUser searchUser2 = this.e;
        if (searchUser2 != null && (eComInfo = searchUser2.getEComInfo()) != null) {
            shopId = eComInfo.getShopId();
        } else {
            shopId = null;
        }
        storeEntranceMobEvent.LJJI("shop_id", shopId);
        Intrinsics.checkNotNull(storeEntranceMobEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.StoreEntranceMobEvent");
        SearchUser searchUser3 = this.e;
        if (searchUser3 != null && (user = searchUser3.getUser()) != null) {
            uid = user.getUid();
        }
        storeEntranceMobEvent.LJJIFFI(uid);
        storeEntranceMobEvent.LJJJJJ(LJJJIL().LJII);
        storeEntranceMobEvent.LJJJJI(C875510YGc.LIZ(LJJJIL().LJII, LJJJIL().LJJIIZI));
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
