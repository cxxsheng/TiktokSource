package Y;

import X.C0ZHL;
import X.C895480Yxr;
import X.C897930Z4i;
import X.C898510Z6o;
import X.InterfaceC1992507kW;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.ss.android.ugc.aweme.discover.mixfeed.player.live.SearchLiveCoreOld;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.mob.SearchLivePlayMobEvent;
import java.util.concurrent.Callable;
import kotlin.Unit;

/* loaded from: classes15.dex */
public class ACallableS55S0300000_21 implements Callable {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            default:
                return null;
        }
    }

    public static final Object call$2(ACallableS55S0300000_21 aCallableS55S0300000_21) {
        C895480Yxr c895480Yxr;
        if (!C897930Z4i.LIZ((C0ZHL) aCallableS55S0300000_21.l0) && (c895480Yxr = (C895480Yxr) aCallableS55S0300000_21.l1) != null) {
            c895480Yxr.I0(((C898510Z6o) aCallableS55S0300000_21.l2).getFlatList());
        }
        return Unit.INSTANCE;
    }

    public static final Object call$0(ACallableS55S0300000_21 aCallableS55S0300000_21) {
        String groupId;
        SearchLivePlayMobEvent searchLivePlayMobEvent = new SearchLivePlayMobEvent(((SearchLiveCoreOld) aCallableS55S0300000_21.l0).i, (ItemMobParam) aCallableS55S0300000_21.l1);
        searchLivePlayMobEvent.LJJIJIIJI(((ItemMobParam) aCallableS55S0300000_21.l1).LJII);
        searchLivePlayMobEvent.LJJJLZIJ(((ItemMobParam) aCallableS55S0300000_21.l1).LJIIIIZZ);
        searchLivePlayMobEvent.LJJLL(((ItemMobParam) aCallableS55S0300000_21.l1).LJIIL);
        searchLivePlayMobEvent.LJJZ(((ItemMobParam) aCallableS55S0300000_21.l1).LJFF);
        searchLivePlayMobEvent.LJLIIIL(((ItemMobParam) aCallableS55S0300000_21.l1).LIZLLL);
        searchLivePlayMobEvent.LJJLIIIJL(((ItemMobParam) aCallableS55S0300000_21.l1).LJIILLIIL);
        searchLivePlayMobEvent.LJJLIIIJ(((ItemMobParam) aCallableS55S0300000_21.l1).LJIILJJIL);
        SearchLiveCoreOld searchLiveCoreOld = (SearchLiveCoreOld) aCallableS55S0300000_21.l0;
        Room room = (Room) aCallableS55S0300000_21.l2;
        searchLiveCoreOld.getClass();
        searchLivePlayMobEvent.LJJJJIZL(SearchLiveCoreOld.LIZ(room));
        SearchLiveCoreOld searchLiveCoreOld2 = (SearchLiveCoreOld) aCallableS55S0300000_21.l0;
        Room room2 = (Room) aCallableS55S0300000_21.l2;
        searchLiveCoreOld2.getClass();
        searchLivePlayMobEvent.LJJLIIIJJIZ(SearchLiveCoreOld.LIZIZ(room2));
        searchLivePlayMobEvent.LJLI(String.valueOf(((SearchLiveCoreOld) aCallableS55S0300000_21.l0).j));
        searchLivePlayMobEvent.LJJLIIJ(Integer.valueOf(((ItemMobParam) aCallableS55S0300000_21.l1).LJIIZILJ));
        Aweme aweme = ((SearchLiveCoreOld) aCallableS55S0300000_21.l0).i;
        if (aweme != null) {
            groupId = aweme.getGroupId();
        } else {
            groupId = null;
        }
        searchLivePlayMobEvent.LJ("list_item_id", String.valueOf(groupId), InterfaceC1992507kW.LIZ);
        searchLivePlayMobEvent.appendExtraParams(((ItemMobParam) aCallableS55S0300000_21.l1).LJJIIJZLJL);
        searchLivePlayMobEvent.post();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x01b4 A[PHI: r0
      0x01b4: PHI (r0v24 com.ss.android.ugc.aweme.base.model.UrlModel) = 
      (r0v19 com.ss.android.ugc.aweme.base.model.UrlModel)
      (r0v21 com.ss.android.ugc.aweme.base.model.UrlModel)
      (r0v23 com.ss.android.ugc.aweme.base.model.UrlModel)
      (r0v37 com.ss.android.ugc.aweme.base.model.UrlModel)
      (r0v40 com.ss.android.ugc.aweme.base.model.UrlModel)
      (r0v41 com.ss.android.ugc.aweme.base.model.UrlModel)
      (r0v42 com.ss.android.ugc.aweme.base.model.UrlModel)
      (r0v47 com.ss.android.ugc.aweme.base.model.UrlModel)
      (r0v48 com.ss.android.ugc.aweme.base.model.UrlModel)
      (r0v49 com.ss.android.ugc.aweme.base.model.UrlModel)
      (r0v51 com.ss.android.ugc.aweme.base.model.UrlModel)
     binds: [B:88:0x015f, B:82:0x014d, B:76:0x013b, B:30:0x009e, B:63:0x0113, B:65:0x0119, B:68:0x0121, B:122:0x01f5, B:124:0x01fb, B:127:0x0203, B:112:0x01ae] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:137:0x00a0 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x012b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object call$1(Y.ACallableS55S0300000_21 r12) {
        /*
            Method dump skipped, instructions count: 578
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS55S0300000_21.call$1(Y.ACallableS55S0300000_21):java.lang.Object");
    }

    public ACallableS55S0300000_21(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
    }
}
