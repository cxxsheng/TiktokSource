package X;

import Y.AConsumerS130S0100000_43;
import Y.AFunctionS475S0100000_43;
import Y.AObjectS0S2101100_43;
import Y.AObjectS46S0000000_43;
import Y.AObjectS65S1100000_43;
import android.util.SparseArray;
import androidx.collection.RenamedArrayMap;
import androidx.collection.RenamedArraySet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.livesdk.link.model.IBattleRival;
import com.bytedance.android.livesdk.link.model.IBattleRivalsWithTab;
import com.bytedance.android.livesdk.link.model.IGroupRivals;
import com.bytedance.android.livesdk.link.model.IRivalRankRecommendResponse;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.176j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C210174176j {
    public static final /* synthetic */ int LJIIZILJ = 0;
    public int LIZIZ;
    public long LIZJ;
    public Disposable LIZLLL;
    public Disposable LJ;
    public Disposable LJFF;
    public Disposable LJI;
    public Disposable LJII;
    public long LIZ = -1;
    public final SparseArray<C210175176k> LJIIIIZZ = new SparseArray<>();
    public final SparseArray<C1758440vkd> LJIIIZ = new SparseArray<>();
    public final SparseArray<Long> LJIIJ = new SparseArray<>();
    public final RenamedArraySet<String> LJIIJJI = new RenamedArraySet<>(0);
    public final RenamedArrayMap<String, C210175176k> LJIIL = new RenamedArrayMap<>();
    public final RenamedArrayMap<String, C1758440vkd> LJIILIIL = new RenamedArrayMap<>();
    public final RenamedArrayMap<String, Long> LJIILJJIL = new RenamedArrayMap<>();
    public boolean LJIILL = true;
    public final Lazy LJIILLIIL = LazyKt__LazyJVMKt.lazy(new AObjectS46S0000000_43(382));

    public static C210166176b LJFF() {
        C210166176b.s.getClass();
        return C20877716g8.LIZIZ();
    }

    public final void LJIIL() {
        Disposable disposable = this.LJ;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposable2 = this.LJFF;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        this.LJIILL = true;
    }

    public final void LJIIJ() {
        this.LIZJ = System.currentTimeMillis();
        C20955616sh c20955616shLJJJLIIL = C20901916k2.LJJJLIIL();
        if (c20955616shLJJJLIIL != null) {
            c20955616shLJJJLIIL.LJ = this.LIZJ;
        }
        Disposable disposable = this.LIZLLL;
        if (disposable != null) {
            disposable.dispose();
        }
        this.LJIIIZ.clear();
        this.LJIILIIL.clear();
        if (!C20955716si.LIZIZ()) {
            this.LJIIIIZZ.clear();
            this.LJIIL.clear();
            this.LJIIIZ.clear();
            this.LJIILIIL.clear();
            this.LJIIJJI.clear();
            this.LJIIL.clear();
        }
        AnonymousClass1701 anonymousClass1701 = AnonymousClass1701.LIZ;
        anonymousClass1701.getClass();
        if (((Boolean) AnonymousClass1701.LJIIL.getValue(anonymousClass1701, AnonymousClass1701.LIZIZ[10])).booleanValue()) {
            Disposable disposable2 = this.LJI;
            if (disposable2 != null) {
                disposable2.dispose();
            }
            Disposable disposable3 = this.LJII;
            if (disposable3 != null) {
                disposable3.dispose();
            }
            this.LIZLLL = LIZLLL(IRivalRankRecommendResponse.LoadType.Other.ordinal(), this);
            this.LJI = LIZLLL(IRivalRankRecommendResponse.LoadType.OnlyFollowRivals.ordinal(), this);
            this.LJII = LIZLLL(IRivalRankRecommendResponse.LoadType.OnlyRecommendRivals.ordinal(), this);
            return;
        }
        this.LIZLLL = LIZLLL(IRivalRankRecommendResponse.LoadType.All.ordinal(), this);
    }

    public static String LJIILIIL(String str) {
        if (Intrinsics.areEqual(str, "ai")) {
            return "timer";
        }
        return str;
    }

    public final boolean LIZIZ(IRivalRankRecommendResponse iRivalRankRecommendResponse) {
        int size;
        int size2;
        C210175176k c210175176k;
        IRivalRankRecommendResponse iRivalRankRecommendResponse2;
        IBattleRivalsWithTab tabRivals;
        Map<Long, IGroupRivals> groupRivals;
        IGroupRivals iGroupRivals;
        List<IBattleRival> rivals;
        IBattleRivalsWithTab tabRivals2;
        Map<Long, IGroupRivals> groupRivals2;
        IGroupRivals iGroupRivals2;
        List<IBattleRival> rivals2;
        if (iRivalRankRecommendResponse != null && (tabRivals2 = iRivalRankRecommendResponse.getTabRivals()) != null && (groupRivals2 = tabRivals2.getGroupRivals()) != null && (iGroupRivals2 = groupRivals2.get(Long.valueOf(IGroupRivals.GroupType.GroupFeedFollowed.ordinal()))) != null && (rivals2 = iGroupRivals2.getRivals()) != null) {
            size = rivals2.size();
        } else {
            size = 0;
        }
        SparseArray<C210175176k> sparseArray = this.LJIIIIZZ;
        if (sparseArray != null && (c210175176k = sparseArray.get(IRivalRankRecommendResponse.LoadType.OnlyFollowRivals.ordinal())) != null && (iRivalRankRecommendResponse2 = c210175176k.LIZJ) != null && (tabRivals = iRivalRankRecommendResponse2.getTabRivals()) != null && (groupRivals = tabRivals.getGroupRivals()) != null && (iGroupRivals = groupRivals.get(Long.valueOf(IGroupRivals.GroupType.GroupFeedFollowed.ordinal()))) != null && (rivals = iGroupRivals.getRivals()) != null) {
            size2 = rivals.size();
        } else {
            size2 = 0;
        }
        if (size2 == size) {
            return false;
        }
        return true;
    }

    public final void LIZJ(String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        LJIIL();
        if (!C20955716si.LIZIZ() || Intrinsics.areEqual(source, "clear")) {
            this.LJIIIIZZ.clear();
            this.LJIIL.clear();
            this.LJIIIZ.clear();
            this.LJIILIIL.clear();
            this.LJIIJJI.clear();
        }
        Disposable disposable = this.LJI;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposable2 = this.LIZLLL;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        Disposable disposable3 = this.LJII;
        if (disposable3 != null) {
            disposable3.dispose();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x01a7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJJI(java.lang.String r21) {
        /*
            Method dump skipped, instructions count: 482
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C210174176j.LJIIJJI(java.lang.String):void");
    }

    public static Disposable LIZLLL(int i, C210174176j c210174176j) {
        return c210174176j.LJ(0, i, "0", "init", "");
    }

    public static String LJIIIIZZ(int i, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(i);
        sb.append('-');
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    public final boolean LJI(int i, String activityId) {
        Intrinsics.checkNotNullParameter(activityId, "activityId");
        if (!this.LJIIJJI.contains(LJIIIIZZ(i, activityId)) && !this.LJIIJJI.contains(LJIIIIZZ(IRivalRankRecommendResponse.LoadType.All.ordinal(), activityId))) {
            return false;
        }
        return true;
    }

    public final Pair<String, C210175176k> LIZ(int i, String activityId) {
        C210175176k c210175176k;
        long validOtherInterval;
        IBattleRivalsWithTab tabRivals;
        Map<Long, IGroupRivals> groupRivals;
        IGroupRivals iGroupRivals;
        List<IBattleRival> rivals;
        String idStr;
        Intrinsics.checkNotNullParameter(activityId, "activityId");
        if (C20951316s0.LIZ(i, activityId)) {
            c210175176k = this.LJIIL.get(activityId);
        } else {
            c210175176k = this.LJIIIIZZ.get(i);
            if (i == IRivalRankRecommendResponse.LoadType.All.ordinal() && c210175176k == null) {
                c210175176k = this.LJIIIIZZ.get(IRivalRankRecommendResponse.LoadType.Other.ordinal());
                SparseArray<C210175176k> sparseArray = this.LJIIIIZZ;
                IRivalRankRecommendResponse.LoadType loadType = IRivalRankRecommendResponse.LoadType.OnlyFollowRivals;
                C210175176k c210175176k2 = sparseArray.get(loadType.ordinal());
                SparseArray<C210175176k> sparseArray2 = this.LJIIIIZZ;
                IRivalRankRecommendResponse.LoadType loadType2 = IRivalRankRecommendResponse.LoadType.OnlyRecommendRivals;
                C210175176k c210175176k3 = sparseArray2.get(loadType2.ordinal());
                if (c210175176k != null) {
                    if (c210175176k2 != null) {
                        LJII(loadType.ordinal(), c210175176k.LIZJ, c210175176k2.LIZJ);
                    }
                    if (c210175176k3 != null) {
                        LJII(loadType2.ordinal(), c210175176k.LIZJ, c210175176k3.LIZJ);
                    }
                }
            }
        }
        if (c210175176k == null) {
            return null;
        }
        if (!C20955716si.LIZIZ()) {
            return TuplesKt.to("cache", c210175176k);
        }
        if (C20951316s0.LIZ(i, activityId)) {
            validOtherInterval = AnonymousClass1701.LIZ.LJII().getValidActInterval();
        } else if (i == IRivalRankRecommendResponse.LoadType.OnlyFollowRivals.ordinal()) {
            validOtherInterval = AnonymousClass1701.LIZ.LJI().getValidInterval();
        } else if (i == IRivalRankRecommendResponse.LoadType.OnlyRecommendRivals.ordinal()) {
            validOtherInterval = AnonymousClass1701.LIZ.LJII().getValidRecInterval();
        } else {
            validOtherInterval = AnonymousClass1701.LIZ.LJII().getValidOtherInterval();
        }
        if (validOtherInterval > -1 && System.currentTimeMillis() - c210175176k.LIZLLL > validOtherInterval) {
            return null;
        }
        if (i == IRivalRankRecommendResponse.LoadType.Other.ordinal()) {
            C20955616sh c20955616shLJJJLIIL = C20901916k2.LJJJLIIL();
            if (c20955616shLJJJLIIL != null) {
                c20955616shLJJJLIIL.LJFF |= 1;
            }
        } else if (i == IRivalRankRecommendResponse.LoadType.OnlyFollowRivals.ordinal()) {
            C20955616sh c20955616shLJJJLIIL2 = C20901916k2.LJJJLIIL();
            if (c20955616shLJJJLIIL2 != null) {
                c20955616shLJJJLIIL2.LJFF |= 2;
            }
        } else if (i == IRivalRankRecommendResponse.LoadType.OnlyRecommendRivals.ordinal()) {
            IRivalRankRecommendResponse iRivalRankRecommendResponse = c210175176k.LIZJ;
            if (iRivalRankRecommendResponse != null && (tabRivals = iRivalRankRecommendResponse.getTabRivals()) != null && (groupRivals = tabRivals.getGroupRivals()) != null && (iGroupRivals = groupRivals.get(Long.valueOf(IGroupRivals.GroupType.GroupFeedRecommend.ordinal()))) != null && (rivals = iGroupRivals.getRivals()) != null && !rivals.isEmpty() && (true ^ ((HashSet) this.LJIILLIIL.getValue()).isEmpty())) {
                ArrayList arrayList = new ArrayList();
                for (IBattleRival iBattleRival : rivals) {
                    if (iBattleRival != null) {
                        HashSet hashSet = (HashSet) this.LJIILLIIL.getValue();
                        IRoom room = iBattleRival.getRoom();
                        if (room != null) {
                            idStr = room.getIdStr();
                        } else {
                            idStr = null;
                        }
                        if (!CollectionsKt___CollectionsKt.contains(hashSet, idStr)) {
                            arrayList.add(iBattleRival);
                        }
                    }
                }
                if (arrayList.size() >= AnonymousClass1701.LIZ.LJII().getValidRecCount() && iGroupRivals != null) {
                    iGroupRivals.setRivals(arrayList);
                }
            }
            C20955616sh c20955616shLJJJLIIL3 = C20901916k2.LJJJLIIL();
            if (c20955616shLJJJLIIL3 != null) {
                c20955616shLJJJLIIL3.LJFF |= 4;
            }
        }
        return TuplesKt.to("cache", c210175176k);
    }

    public static void LJIIIZ(int i, C210174176j c210174176j, String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        if (C20955716si.LIZ()) {
            if ((!Intrinsics.areEqual(source, "init") && !Intrinsics.areEqual(source, "cache")) || i != IRivalRankRecommendResponse.LoadType.OnlyRecommendRivals.ordinal()) {
                return;
            }
            c210174176j.LJIIIIZZ.remove(i);
            c210174176j.LJIIIZ.remove(i);
            c210174176j.LJIIJJI.remove(LJIIIIZZ(i, "0"));
        }
    }

    public static void LJII(int i, IRivalRankRecommendResponse iRivalRankRecommendResponse, IRivalRankRecommendResponse iRivalRankRecommendResponse2) {
        IBattleRivalsWithTab tabRivals;
        IBattleRivalsWithTab tabRivals2;
        Map<Long, IGroupRivals> groupRivals;
        IGroupRivals iGroupRivals;
        IBattleRivalsWithTab tabRivals3;
        Map<Long, IGroupRivals> mapEmptyMap;
        Map<Long, IGroupRivals> groupRivals2;
        IBattleRivalsWithTab tabRivals4;
        Map<Long, IGroupRivals> mapEmptyMap2;
        if (iRivalRankRecommendResponse.getTabRivals() == null) {
            iRivalRankRecommendResponse.setTabRivals(iRivalRankRecommendResponse2.getTabRivals());
            return;
        }
        IBattleRivalsWithTab tabRivals5 = iRivalRankRecommendResponse.getTabRivals();
        Map<Long, IGroupRivals> groupRivals3 = null;
        if ((tabRivals5 == null || tabRivals5.getGroupRivals() == null) && iRivalRankRecommendResponse2.getTabRivals() != null) {
            IBattleRivalsWithTab tabRivals6 = iRivalRankRecommendResponse.getTabRivals();
            if (tabRivals6 == null) {
                return;
            }
            IBattleRivalsWithTab tabRivals7 = iRivalRankRecommendResponse2.getTabRivals();
            if (tabRivals7 != null) {
                groupRivals3 = tabRivals7.getGroupRivals();
            }
            tabRivals6.setGroupRivals(groupRivals3);
            return;
        }
        IBattleRivalsWithTab tabRivals8 = iRivalRankRecommendResponse.getTabRivals();
        if (tabRivals8 == null || tabRivals8.getGroupRivals() == null || (tabRivals = iRivalRankRecommendResponse2.getTabRivals()) == null || tabRivals.getGroupRivals() == null) {
            return;
        }
        if (i == IRivalRankRecommendResponse.LoadType.OnlyRecommendRivals.ordinal()) {
            IBattleRivalsWithTab tabRivals9 = iRivalRankRecommendResponse2.getTabRivals();
            if (tabRivals9 == null || (groupRivals2 = tabRivals9.getGroupRivals()) == null) {
                return;
            }
            IGroupRivals.GroupType groupType = IGroupRivals.GroupType.GroupFeedRecommend;
            IGroupRivals iGroupRivals2 = groupRivals2.get(Long.valueOf(groupType.ordinal()));
            if (iGroupRivals2 == null || (tabRivals4 = iRivalRankRecommendResponse.getTabRivals()) == null) {
                return;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            IBattleRivalsWithTab tabRivals10 = iRivalRankRecommendResponse.getTabRivals();
            if (tabRivals10 == null || (mapEmptyMap2 = tabRivals10.getGroupRivals()) == null) {
                mapEmptyMap2 = MapsKt__MapsKt.emptyMap();
            }
            linkedHashMap.putAll(mapEmptyMap2);
            linkedHashMap.put(Long.valueOf(groupType.ordinal()), iGroupRivals2);
            tabRivals4.setGroupRivals(linkedHashMap);
            return;
        }
        if (i != IRivalRankRecommendResponse.LoadType.OnlyFollowRivals.ordinal() || (tabRivals2 = iRivalRankRecommendResponse2.getTabRivals()) == null || (groupRivals = tabRivals2.getGroupRivals()) == null || (iGroupRivals = groupRivals.get(Long.valueOf(IGroupRivals.GroupType.GroupFeedFollowed.ordinal()))) == null || (tabRivals3 = iRivalRankRecommendResponse.getTabRivals()) == null) {
            return;
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        IBattleRivalsWithTab tabRivals11 = iRivalRankRecommendResponse.getTabRivals();
        if (tabRivals11 == null || (mapEmptyMap = tabRivals11.getGroupRivals()) == null) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        linkedHashMap2.putAll(mapEmptyMap);
        linkedHashMap2.put(Long.valueOf(IGroupRivals.GroupType.GroupFeedRecommend.ordinal()), iGroupRivals);
        tabRivals3.setGroupRivals(linkedHashMap2);
    }

    public final C210175176k LJIILJJIL(String str, int i, IRivalRankRecommendResponse iRivalRankRecommendResponse, long j) {
        if (C20951316s0.LIZ(i, str)) {
            C210175176k c210175176k = new C210175176k(i, str, iRivalRankRecommendResponse, j, System.currentTimeMillis());
            this.LJIIL.put(str, c210175176k);
            return c210175176k;
        }
        if (i == IRivalRankRecommendResponse.LoadType.OnlyRecommendRivals.ordinal()) {
            ((HashSet) this.LJIILLIIL.getValue()).clear();
            C210175176k c210175176k2 = new C210175176k(i, "0", iRivalRankRecommendResponse, j, System.currentTimeMillis());
            this.LJIIIIZZ.put(i, c210175176k2);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateCache piece loadType=");
            sb.append(i);
            ALogger.i("LinkRevPanelLoader", StringBuilderCache.release(sb));
            return c210175176k2;
        }
        if (i != IRivalRankRecommendResponse.LoadType.Other.ordinal() && i != IRivalRankRecommendResponse.LoadType.OnlyFollowRivals.ordinal()) {
            return null;
        }
        C210175176k c210175176k3 = new C210175176k(i, "0", iRivalRankRecommendResponse, j, System.currentTimeMillis());
        this.LJIIIIZZ.put(i, c210175176k3);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("updateCache piece loadType=");
        sb2.append(i);
        ALogger.i("LinkRevPanelLoader", StringBuilderCache.release(sb2));
        return c210175176k3;
    }

    public final Disposable LJ(int i, int i2, String activityId, String source, String posStr) {
        String str;
        String str2;
        Observable map;
        Intrinsics.checkNotNullParameter(activityId, "activityId");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(posStr, "posStr");
        this.LJIIJJI.add(LJIIIIZZ(i2, activityId));
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (C20951316s0.LIZ(i2, activityId)) {
            this.LJIILJJIL.put(activityId, Long.valueOf(jCurrentTimeMillis));
        } else {
            this.LJIIJ.put(i2, Long.valueOf(jCurrentTimeMillis));
        }
        boolean zAreEqual = Intrinsics.areEqual(source, "init");
        if (Intrinsics.areEqual(source, "init")) {
            str = "";
        } else {
            str = "common_pk";
        }
        InterfaceC20981816wv interfaceC20981816wvLIZ = C20954316sU.LIZ(InterfaceC20981816wv.LIZ);
        int iLIZ = C0Q6Q.LIZ.LIZ();
        if (Intrinsics.areEqual(source, "timer")) {
            str2 = "cache";
        } else {
            str2 = "ai";
            if (!Intrinsics.areEqual(source, "ai")) {
                str2 = "";
            }
        }
        Observable observableLJIIJJI = interfaceC20981816wvLIZ.LJIIJJI(1, str, activityId, iLIZ, i, i2, zAreEqual ? 1 : 0, posStr, str2);
        if (observableLJIIJJI != null && (map = observableLJIIJJI.map(new AFunctionS475S0100000_43((Object) new AObjectS65S1100000_43(this, activityId, 16), 124))) != null) {
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            Observable observableCompose = map.compose(new C945080aal());
            if (observableCompose != null) {
                return observableCompose.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS0S2101100_43(this, source, jCurrentTimeMillis, i2, activityId, 0), 957), new AConsumerS130S0100000_43((Object) new AObjectS0S2101100_43(this, source, jCurrentTimeMillis, i2, activityId, 1), 958));
            }
            return null;
        }
        return null;
    }
}
