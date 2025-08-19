package X;

import Y.AConsumerS130S0100000_43;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.broadcast.bgbroadcast.game.link.network.LinkSearchApi;
import com.bytedance.android.live.broadcast.bgbroadcast.game.link.ui.ScreenLiveSearchPkFragment;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.interact.model.RivalExtraInfo;
import com.bytedance.android.livesdk.chatroom.model.interact.ListRivalsSearchData;
import com.bytedance.android.livesdk.chatroom.model.interact.RivalsSearchAnchorInfo;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.Lists;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS142S0101000_43;
import kotlin.jvm.internal.ALambdaS927S0100000_43;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17K7, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17K7 extends C17KO {
    public List<String> LIZJ;
    public final MutableLiveData<List<String>> LIZLLL;
    public final List<RivalsSearchAnchorInfo> LJ;
    public final MutableLiveData<List<RivalsSearchAnchorInfo>> LJFF;
    public final List<MutableLiveData<?>> LJI;
    public final MutableLiveData<ListRivalsSearchData> LJII;
    public final String LJIIIIZZ;
    public boolean LJIIIZ;
    public final MutableLiveData<Boolean> LJIIJ;
    public boolean LJIIJJI;
    public final MutableLiveData<Boolean> LJIIL;
    public String LJIILIIL;
    public String LJIILJJIL;
    public int LJIILL;
    public int LJIILLIIL;
    public final Room LJIIZILJ;

    public final Map<String, List<String>> LJII() {
        Map<String, List<String>> mapLIZ = LivePluginProperties.GAME_RIVALS_SEARCH_HISTORY_UID_MAP.LIZ();
        Intrinsics.checkNotNullExpressionValue(mapLIZ, "getValue(...)");
        return mapLIZ;
    }

    public static InterfaceC21050717Je LJIIIIZZ() {
        InterfaceC1456630ntq.f2.getClass();
        if (C1456640ntr.LIZ() != null) {
            InterfaceC1456630ntq interfaceC1456630ntqLIZ = C1456640ntr.LIZ();
            Intrinsics.checkNotNull(interfaceC1456630ntqLIZ);
            return interfaceC1456630ntqLIZ.getLinkOutManager();
        }
        return null;
    }

    public final void LJI() {
        this.LIZJ.clear();
        Map<String, List<String>> mapLJII = LJII();
        mapLJII.put(String.valueOf(this.LJIIIIZZ), this.LIZJ);
        PluginProperty<Map<String, List<String>>> pluginProperty = LivePluginProperties.GAME_RIVALS_SEARCH_HISTORY_UID_MAP;
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, mapLJII);
        this.LIZLLL.postValue(this.LIZJ);
    }

    public final void LJIIIZ() {
        Map<String, List<String>> mapLJII = LJII();
        String str = this.LJIIIIZZ;
        if (str != null && mapLJII.containsKey(str)) {
            String str2 = this.LJIIIIZZ;
            str2.toString();
            List<String> list = mapLJII.get(str2);
            Intrinsics.checkNotNull(list);
            this.LIZJ = list;
        } else if (this.LJIIIIZZ != null && mapLJII.isEmpty()) {
            PluginProperty<List<String>> pluginProperty = LivePluginProperties.GAME_RIVALS_SEARCH_HISTORY_LIST;
            if (!Lists.isEmpty(pluginProperty.LIZ())) {
                List<String> listLIZ = pluginProperty.LIZ();
                Intrinsics.checkNotNullExpressionValue(listLIZ, "getValue(...)");
                this.LIZJ = listLIZ;
                String str3 = this.LJIIIIZZ;
                str3.toString();
                mapLJII.put(str3, this.LIZJ);
                PluginProperty<Map<String, List<String>>> pluginProperty2 = LivePluginProperties.GAME_RIVALS_SEARCH_HISTORY_UID_MAP;
                pluginProperty2.getClass();
                C289910BHu.LJ(pluginProperty2, mapLJII);
                C289910BHu.LJ(pluginProperty, new ArrayList());
            }
        }
        this.LIZLLL.postValue(this.LIZJ);
    }

    public C17K7(ScreenLiveSearchPkFragment screenLiveSearchPkFragment) {
        String currentUserIdStr;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        super(screenLiveSearchPkFragment);
        this.LIZJ = new ArrayList();
        MutableLiveData<List<String>> mutableLiveData = new MutableLiveData<>();
        this.LIZLLL = mutableLiveData;
        this.LJ = new ArrayList();
        MutableLiveData<List<RivalsSearchAnchorInfo>> mutableLiveData2 = new MutableLiveData<>();
        this.LJFF = mutableLiveData2;
        ArrayList arrayList = new ArrayList();
        this.LJI = arrayList;
        MutableLiveData<ListRivalsSearchData> mutableLiveData3 = new MutableLiveData<>();
        this.LJII = mutableLiveData3;
        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
        if (iUserService != null && (interfaceC1485280oe3User = iUserService.user()) != null) {
            currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr();
        } else {
            currentUserIdStr = null;
        }
        this.LJIIIIZZ = currentUserIdStr;
        this.LJIIIZ = true;
        MutableLiveData<Boolean> mutableLiveData4 = new MutableLiveData<>();
        this.LJIIJ = mutableLiveData4;
        MutableLiveData<Boolean> mutableLiveData5 = new MutableLiveData<>();
        this.LJIIL = mutableLiveData5;
        this.LJIILIIL = "";
        this.LJIILJJIL = "";
        this.LJIIZILJ = ((ILiveRoomService) ServiceManager.LJIIJ(IRoomService.class)).getCurrentRoom();
        arrayList.add(mutableLiveData2);
        arrayList.add(mutableLiveData);
        arrayList.add(mutableLiveData4);
        arrayList.add(mutableLiveData5);
        arrayList.add(mutableLiveData3);
    }

    @Override // X.C17KO
    public final void LIZLLL(Room room, int i) {
        InterfaceC21050717Je interfaceC21050717JeLJIIIIZZ = LJIIIIZZ();
        if (interfaceC21050717JeLJIIIIZZ != null) {
            long jLIZ = C17J1.LIZ();
            long id = room.getId();
            String ownerUserIdString = room.getOwnerUserIdString();
            Intrinsics.checkNotNullExpressionValue(ownerUserIdString, "getOwnerUserIdString(...)");
            User owner = room.getOwner();
            Intrinsics.checkNotNull(owner);
            String secUid = owner.getSecUid();
            Intrinsics.checkNotNullExpressionValue(secUid, "<get-secUid>(...)");
            interfaceC21050717JeLJIIIIZZ.LIZ(new C20990916yO(14, ownerUserIdString, jLIZ, secUid, id, i, "click_item_cancel"));
        }
    }

    @Override // X.C17KO
    public final void LIZJ(Room room, int i) {
        InterfaceC21050717Je interfaceC21050717JeLJIIIIZZ;
        String userId;
        if (room != null && room.linkMap != null && room.linkMap.get("7") != null) {
            Long l = room.linkMap.get("7");
            Intrinsics.checkNotNull(l);
            long jLongValue = l.longValue();
            if (this.LJIIZILJ != null && (interfaceC21050717JeLJIIIIZZ = LJIIIIZZ()) != null) {
                long id = this.LJIIZILJ.getId();
                long id2 = room.getId();
                User owner = room.getOwner();
                Intrinsics.checkNotNull(owner);
                String secUid = owner.getSecUid();
                Intrinsics.checkNotNullExpressionValue(secUid, "<get-secUid>(...)");
                User owner2 = room.getOwner();
                if (owner2 == null || (userId = owner2.getUserId()) == null) {
                    userId = "";
                }
                interfaceC21050717JeLJIIIIZZ.LIZLLL(new C20991016yP(14, id, id2, i, secUid, userId, jLongValue, room, 0, ""));
            }
        }
    }

    @Override // X.C17KO
    public final void LJ(Room room, int i, RivalExtraInfo rivalExtraInfo) {
        InterfaceC21050717Je interfaceC21050717JeLJIIIIZZ;
        if (room == null) {
            return;
        }
        if (rivalExtraInfo != null && rivalExtraInfo.gameInfo != null) {
            C1445830ncQ c1445830ncQ = room.gameCategoryInfo;
            if (c1445830ncQ == null) {
                c1445830ncQ = new C1445830ncQ();
                room.gameCategoryInfo = c1445830ncQ;
            }
            c1445830ncQ.LJI(rivalExtraInfo.gameInfo.gameName);
        }
        if (this.LJIIZILJ != null && (interfaceC21050717JeLJIIIIZZ = LJIIIIZZ()) != null) {
            long id = this.LJIIZILJ.getId();
            long id2 = room.getId();
            String ownerUserIdString = room.getOwnerUserIdString();
            Intrinsics.checkNotNullExpressionValue(ownerUserIdString, "getOwnerUserIdString(...)");
            User owner = room.getOwner();
            Intrinsics.checkNotNull(owner);
            String secUid = owner.getSecUid();
            Intrinsics.checkNotNullExpressionValue(secUid, "<get-secUid>(...)");
            interfaceC21050717JeLJIIIIZZ.LJFF(new C20990216yH(14, id, id2, i, ownerUserIdString, secUid, room, 1L));
        }
    }

    @Override // X.C17KO
    public final void LJFF(int i, int i2, String str, String str2, boolean z) {
        if (z) {
            Intrinsics.checkNotNull(str);
            this.LIZLLL.setValue(null);
            Iterator<String> it = this.LIZJ.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                String next = it.next();
                if (next != null && Intrinsics.areEqual(next, str)) {
                    this.LIZJ.remove(str);
                    break;
                }
            }
            this.LIZJ.add(0, str);
            if (this.LIZJ.size() > 10) {
                this.LIZJ.remove(r1.size() - 1);
            }
            Map<String, List<String>> mapLJII = LJII();
            mapLJII.put(String.valueOf(this.LJIIIIZZ), this.LIZJ);
            PluginProperty<Map<String, List<String>>> pluginProperty = LivePluginProperties.GAME_RIVALS_SEARCH_HISTORY_UID_MAP;
            pluginProperty.getClass();
            C289910BHu.LJ(pluginProperty, mapLJII);
            this.LJIILIIL = str;
            this.LJIILL = 0;
            this.LJIILLIIL = i2;
            this.LJIIIZ = true;
            this.LJIILJJIL = "";
            ((ArrayList) this.LJ).clear();
        } else {
            this.LJIIJ.postValue(Boolean.valueOf(this.LJIIIZ));
        }
        if (this.LJIIIZ && !this.LJIIJJI) {
            this.LJIIJJI = true;
            this.LJIIL.postValue(Boolean.valueOf(z));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("queryWord:");
            sb.append(str);
            sb.append(",offset:");
            sb.append(i);
            sb.append(",count:");
            sb.append(i2);
            sb.append(",offset:");
            sb.append(i);
            sb.append(",isNew:");
            sb.append(z);
            C17NR.LIZ(0, "search_start", "", StringBuilderCache.release(sb));
            Observable<C12M5<ListRivalsSearchData>> observableSearchRivals = ((LinkSearchApi) LiveClient.get().getService(LinkSearchApi.class)).searchRivals(str, i, i2, str2, "", 2);
            C1634400sWZ c1634400sWZLIZJ = C1634400sWZ.LIZJ(this.LIZIZ.c.getLifecycleOwner(), Lifecycle.Event.ON_DESTROY);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            ((InterfaceC918970Zue) observableSearchRivals.as(C1634230sWI.LIZ(c1634400sWZLIZJ, new C945080aal()))).LIZJ(new AConsumerS130S0100000_43((Function1) new ALambdaS142S0101000_43(this, i2, 1), 70), new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 39), 70));
        }
    }
}
