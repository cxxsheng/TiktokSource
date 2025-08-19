package Y;

import X.C0Y9M;
import X.C0YBH;
import X.C0YG3;
import X.C861680XkR;
import X.C877210YMq;
import X.C886040Yid;
import X.C886050Yie;
import X.InterfaceC1992507kW;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.ss.android.ugc.aweme.discover.model.suggest.RecomWordData;
import com.ss.android.ugc.aweme.discover.model.suggest.TypeWords;
import com.ss.android.ugc.aweme.discover.model.suggest.Word;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService;
import com.ss.android.ugc.aweme.search.components.tool.ChannelLogDataWrapper;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.mob.SearchLivePlayMobEvent;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public class ACallableS28S0400000_21 implements Callable {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS28S0400000_21 aCallableS28S0400000_21) {
        ((C886040Yid) aCallableS28S0400000_21.l0).LJ((List) aCallableS28S0400000_21.l1, (RecomWordData) aCallableS28S0400000_21.l2, false);
        C886050Yie.LIZIZ((List) aCallableS28S0400000_21.l1, (RecomWordData) aCallableS28S0400000_21.l2, (TypeWords) aCallableS28S0400000_21.l3, ((C886040Yid) aCallableS28S0400000_21.l0).LJFF);
        return Unit.INSTANCE;
    }

    public static final Object call$1(ACallableS28S0400000_21 aCallableS28S0400000_21) {
        String idString;
        User owner;
        Long lValueOf;
        C0YBH c0ybhLIZJ;
        C0YG3 c0yg3LLLLLZL;
        SearchLivePlayMobEvent searchLivePlayMobEvent = new SearchLivePlayMobEvent((Aweme) aCallableS28S0400000_21.l0, (ItemMobParam) aCallableS28S0400000_21.l1);
        searchLivePlayMobEvent.LJJIJIIJI(((ItemMobParam) aCallableS28S0400000_21.l1).LJII);
        searchLivePlayMobEvent.LJJJLZIJ(((ItemMobParam) aCallableS28S0400000_21.l1).LJIIIIZZ);
        searchLivePlayMobEvent.LJJLL(((ItemMobParam) aCallableS28S0400000_21.l1).LJIIL);
        searchLivePlayMobEvent.LJJZ(((ItemMobParam) aCallableS28S0400000_21.l1).LJFF);
        searchLivePlayMobEvent.LJLIIIL(((ItemMobParam) aCallableS28S0400000_21.l1).LIZLLL);
        searchLivePlayMobEvent.LJJLIIIJL(((ItemMobParam) aCallableS28S0400000_21.l1).LJIILLIIL);
        searchLivePlayMobEvent.LJJLIIIJ(((ItemMobParam) aCallableS28S0400000_21.l1).LJIILJJIL);
        Room room = (Room) aCallableS28S0400000_21.l2;
        String groupId = null;
        if (room == null || (idString = room.getOwnerUserIdString()) == null) {
            Room room2 = (Room) aCallableS28S0400000_21.l2;
            if (room2 != null && (owner = room2.getOwner()) != null) {
                idString = owner.getIdString();
            } else {
                idString = null;
            }
        }
        searchLivePlayMobEvent.LJJJJIZL(String.valueOf(idString));
        Room room3 = (Room) aCallableS28S0400000_21.l2;
        if (room3 != null) {
            lValueOf = Long.valueOf(room3.getId());
        } else {
            lValueOf = null;
        }
        searchLivePlayMobEvent.LJJLIIIJJIZ(String.valueOf(lValueOf));
        searchLivePlayMobEvent.LJLI(((ItemMobParam) aCallableS28S0400000_21.l1).LJIL.invoke((Aweme) aCallableS28S0400000_21.l0));
        searchLivePlayMobEvent.LJJLIIJ(Integer.valueOf(((ItemMobParam) aCallableS28S0400000_21.l1).LJIIZILJ));
        searchLivePlayMobEvent.appendExtraParams(((ItemMobParam) aCallableS28S0400000_21.l1).LJJJIL);
        SearchLivePlayMobEvent searchLivePlayMobEvent2 = searchLivePlayMobEvent;
        searchLivePlayMobEvent2.LJJIIZI(((ItemMobParam) aCallableS28S0400000_21.l1).LJJJLL);
        searchLivePlayMobEvent2.LJJI("is_aladdin", ((ItemMobParam) aCallableS28S0400000_21.l1).LJJLI);
        Intrinsics.checkNotNull(searchLivePlayMobEvent2, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.SearchLiveMobEvent");
        searchLivePlayMobEvent2.LJJI("token_type", ((ItemMobParam) aCallableS28S0400000_21.l1).LJJIIZI);
        Intrinsics.checkNotNull(searchLivePlayMobEvent2, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.SearchLiveMobEvent");
        searchLivePlayMobEvent2.LJJI("result_source", ((ItemMobParam) aCallableS28S0400000_21.l1).LJJLIIIIJ);
        Intrinsics.checkNotNull(searchLivePlayMobEvent2, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.SearchLiveMobEvent");
        Aweme aweme = (Aweme) aCallableS28S0400000_21.l0;
        ISearchService.LIZ.getClass();
        ISearchService iSearchServiceLIZIZ = ISearchService.Companion.LIZIZ();
        if (iSearchServiceLIZIZ != null && (c0yg3LLLLLZL = iSearchServiceLIZIZ.LLLLLZL()) != null) {
            c0yg3LLLLLZL.appendAdParam(searchLivePlayMobEvent2, aweme);
        }
        ChannelLogDataWrapper channelLogDataWrapper = ((C0Y9M) aCallableS28S0400000_21.l3).f2550m;
        if (channelLogDataWrapper != null) {
            searchLivePlayMobEvent2.LJJJJ(channelLogDataWrapper);
        }
        searchLivePlayMobEvent2.LJ("list_item_id", ((ItemMobParam) aCallableS28S0400000_21.l1).LJJIFFI.invoke((Aweme) aCallableS28S0400000_21.l0), InterfaceC1992507kW.LIZ);
        searchLivePlayMobEvent2.appendExtraParams(((ItemMobParam) aCallableS28S0400000_21.l1).LJJIIJZLJL);
        Aweme aweme2 = (Aweme) aCallableS28S0400000_21.l0;
        if (aweme2 != null && aweme2.isAd() && C861680XkR.LIZ()) {
            ISearchBusinessService.LIZ.getClass();
            ISearchBusinessService iSearchBusinessServiceLIZIZ = C877210YMq.LIZIZ();
            if (iSearchBusinessServiceLIZIZ != null && (c0ybhLIZJ = iSearchBusinessServiceLIZIZ.LIZJ()) != null) {
                c0ybhLIZJ.LIZ(AwemeRawAdExtensions.LIZIZ((Aweme) aCallableS28S0400000_21.l0), searchLivePlayMobEvent2);
            }
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ((Aweme) aCallableS28S0400000_21.l0);
            if (awemeRawAdLIZIZ != null && awemeRawAdLIZIZ.isSearchFirstLocalLiveAd()) {
                Aweme aweme3 = (Aweme) aCallableS28S0400000_21.l0;
                if (aweme3 != null) {
                    groupId = aweme3.getGroupId();
                }
                searchLivePlayMobEvent2.LIZLLL("list_item_id", groupId);
            }
        }
        searchLivePlayMobEvent2.LJLILLLLZI(((ItemMobParam) aCallableS28S0400000_21.l1).LJJLIIIJL);
        searchLivePlayMobEvent2.LJLIIL(((ItemMobParam) aCallableS28S0400000_21.l1).LJJLIIIJJIZ);
        searchLivePlayMobEvent2.post();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ACallableS28S0400000_21(Object obj, C886040Yid c886040Yid, List<Word> list, RecomWordData recomWordData, TypeWords typeWords) {
        this.$t = typeWords;
        this.l0 = obj;
        this.l1 = c886040Yid;
        this.l2 = list;
        this.l3 = recomWordData;
    }
}
