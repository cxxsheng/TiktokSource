package Y;

import X.C1758440vkd;
import X.C20901916k2;
import X.C20924616nh;
import X.C20951316s0;
import X.C210166176b;
import X.C210174176j;
import X.C210175176k;
import X.C21248617yr;
import X.InterfaceC1616790s4A;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.livesdk.link.model.IBattleRivalsWithTab;
import com.bytedance.android.livesdk.link.model.IGroupRivals;
import com.bytedance.android.livesdk.link.model.IRivalRankRecommendResponse;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes39.dex */
public class AObjectS0S2101100_43 implements Function1 {
    public final int $t;
    public int i3;
    public long j4;
    public Object l2;
    public String s0;
    public String s1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static final Object invoke$1(AObjectS0S2101100_43 aObjectS0S2101100_43, Object obj) throws JSONException {
        InterfaceC1616790s4A interfaceC1616790s4A;
        C20924616nh c20924616nhLJIILLIIL;
        C210174176j c210174176j = (C210174176j) aObjectS0S2101100_43.l2;
        String str = aObjectS0S2101100_43.s0;
        long j = aObjectS0S2101100_43.j4;
        int i = aObjectS0S2101100_43.i3;
        String str2 = aObjectS0S2101100_43.s1;
        Throwable th = (Throwable) obj;
        c210174176j.getClass();
        if (!Intrinsics.areEqual(str, "timer") && !Intrinsics.areEqual(str, "ai")) {
            if (0 == 0 && (c20924616nhLJIILLIIL = C20901916k2.LJIILLIIL()) != null) {
                C20924616nh.LJIIZILJ(c20924616nhLJIILLIIL, "battle/rivals/recommend", th, System.currentTimeMillis() - j, i, 0, null, 48);
            }
            if (0 == 0) {
                if (C20951316s0.LIZ(i, str2)) {
                    Intrinsics.checkNotNull(th);
                    c210174176j.LJIILIIL.put(str2, new C1758440vkd(i, j, System.currentTimeMillis(), str2, th));
                } else {
                    Intrinsics.checkNotNull(th);
                    C1758440vkd c1758440vkd = new C1758440vkd(i, j, System.currentTimeMillis(), str2, th);
                    c210174176j.LJIIIZ.put(i, c1758440vkd);
                    C210166176b c210166176bLJFF = C210174176j.LJFF();
                    if (c210166176bLJFF != null && (interfaceC1616790s4A = (InterfaceC1616790s4A) c210166176bLJFF.n.LIZ(c210166176bLJFF, C210166176b.f4389t[4])) != null) {
                        interfaceC1616790s4A.LIZ(new Pair(C210174176j.LJIILIIL(str), c1758440vkd));
                    }
                }
                return Unit.INSTANCE;
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$0(AObjectS0S2101100_43 aObjectS0S2101100_43, Object obj) throws JSONException {
        boolean z;
        ExtraResponse extraResponse;
        IRivalRankRecommendResponse iRivalRankRecommendResponse;
        boolean z2;
        C210166176b c210166176bLJFF;
        InterfaceC1616790s4A<Pair<String, C210175176k>> interfaceC1616790s4AAl1;
        InterfaceC1616790s4A<Pair<String, C210175176k>> interfaceC1616790s4AAl12;
        C210166176b c210166176bLJFF2;
        C210166176b c210166176bLJFF3;
        Map<Long, IGroupRivals> groupRivals;
        boolean z3;
        C210166176b c210166176bLJFF4;
        InterfaceC1616790s4A<Pair<String, C210175176k>> interfaceC1616790s4AAl13;
        InterfaceC1616790s4A<Pair<String, C210175176k>> interfaceC1616790s4AAl14;
        C210166176b c210166176bLJFF5;
        InterfaceC1616790s4A<Pair<String, C210175176k>> interfaceC1616790s4AAl15;
        C210166176b c210166176bLJFF6;
        InterfaceC1616790s4A<Pair<String, C210175176k>> interfaceC1616790s4AAl16;
        HashMap mapHashMapOf;
        HashMap mapHashMapOf2;
        InterfaceC1616790s4A<Pair<String, C210175176k>> interfaceC1616790s4AAl17;
        C210174176j c210174176j = (C210174176j) aObjectS0S2101100_43.l2;
        String str = aObjectS0S2101100_43.s0;
        long j = aObjectS0S2101100_43.j4;
        int i = aObjectS0S2101100_43.i3;
        String str2 = aObjectS0S2101100_43.s1;
        Pair pair = (Pair) obj;
        c210174176j.getClass();
        if (!Intrinsics.areEqual(str, "timer") && !Intrinsics.areEqual(str, "ai")) {
            z = false;
            C20924616nh c20924616nhLJIILLIIL = C20901916k2.LJIILLIIL();
            if (c20924616nhLJIILLIIL != null) {
                C20924616nh.LJIJ(c20924616nhLJIILLIIL, "battle/rivals/recommend", System.currentTimeMillis() - j, i, 0, null, 24);
            }
        } else {
            z = true;
        }
        c210174176j.LJIIJJI.remove(C210174176j.LJIIIIZZ(i, str2));
        if (pair != null && (extraResponse = (ExtraResponse) pair.getFirst()) != null && (iRivalRankRecommendResponse = (IRivalRankRecommendResponse) extraResponse.LIZJ) != null) {
            if (C20951316s0.LIZ(i, str2)) {
                C210175176k c210175176k = new C210175176k(i, str2, iRivalRankRecommendResponse, j, System.currentTimeMillis(), (Map) pair.getSecond());
                c210174176j.LJIIL.put(str2, c210175176k);
                C210166176b c210166176bLJFF7 = C210174176j.LJFF();
                if (c210166176bLJFF7 != null && (interfaceC1616790s4AAl17 = c210166176bLJFF7.al1()) != null) {
                    interfaceC1616790s4AAl17.LIZ(new Pair<>(C210174176j.LJIILIIL(str), c210175176k));
                }
            } else {
                int loadType = (int) iRivalRankRecommendResponse.getLoadType();
                IRivalRankRecommendResponse.LoadType loadType2 = IRivalRankRecommendResponse.LoadType.All;
                if (loadType == loadType2.ordinal()) {
                    if ((Intrinsics.areEqual(str, "init") || Intrinsics.areEqual(str, "timer")) && (c210166176bLJFF3 = C210174176j.LJFF()) != null) {
                        c210166176bLJFF3.r = iRivalRankRecommendResponse.getListAbValueMap();
                    }
                    IBattleRivalsWithTab tabRivals = iRivalRankRecommendResponse.getTabRivals();
                    if (tabRivals != null && (groupRivals = tabRivals.getGroupRivals()) != null && !groupRivals.isEmpty()) {
                        FlexModel flexModel = (FlexModel) C21248617yr.LIZLLL(IRivalRankRecommendResponse.class);
                        IRivalRankRecommendResponse iRivalRankRecommendResponse2 = (IRivalRankRecommendResponse) flexModel;
                        iRivalRankRecommendResponse2.setLoadType(IRivalRankRecommendResponse.LoadType.OnlyRecommendRivals.ordinal());
                        iRivalRankRecommendResponse2.setTabRivals((IBattleRivalsWithTab) ((FlexModel) C21248617yr.LIZLLL(IBattleRivalsWithTab.class)));
                        IBattleRivalsWithTab tabRivals2 = iRivalRankRecommendResponse2.getTabRivals();
                        if (tabRivals2 != null) {
                            IGroupRivals.GroupType groupType = IGroupRivals.GroupType.GroupFeedRecommend;
                            IGroupRivals iGroupRivals = groupRivals.get(Long.valueOf(groupType.ordinal()));
                            if (iGroupRivals != null) {
                                mapHashMapOf2 = MapsKt__MapsKt.hashMapOf(TuplesKt.to(Long.valueOf(groupType.ordinal()), iGroupRivals));
                            } else {
                                mapHashMapOf2 = null;
                            }
                            tabRivals2.setGroupRivals(mapHashMapOf2);
                        }
                        FlexModel flexModel2 = (FlexModel) C21248617yr.LIZLLL(IRivalRankRecommendResponse.class);
                        IRivalRankRecommendResponse iRivalRankRecommendResponse3 = (IRivalRankRecommendResponse) flexModel2;
                        iRivalRankRecommendResponse3.setLoadType(IRivalRankRecommendResponse.LoadType.OnlyFollowRivals.ordinal());
                        iRivalRankRecommendResponse3.setTabRivals((IBattleRivalsWithTab) ((FlexModel) C21248617yr.LIZLLL(IBattleRivalsWithTab.class)));
                        IBattleRivalsWithTab tabRivals3 = iRivalRankRecommendResponse3.getTabRivals();
                        if (tabRivals3 != null) {
                            IGroupRivals.GroupType groupType2 = IGroupRivals.GroupType.GroupFeedFollowed;
                            IGroupRivals iGroupRivals2 = groupRivals.get(Long.valueOf(groupType2.ordinal()));
                            if (iGroupRivals2 != null) {
                                z3 = true;
                                mapHashMapOf = MapsKt__MapsKt.hashMapOf(TuplesKt.to(Long.valueOf(groupType2.ordinal()), iGroupRivals2));
                            } else {
                                z3 = true;
                                mapHashMapOf = null;
                            }
                            tabRivals3.setGroupRivals(mapHashMapOf);
                        } else {
                            z3 = true;
                        }
                        Triple triple = new Triple(iRivalRankRecommendResponse, flexModel, flexModel2);
                        C210175176k c210175176kLJIILJJIL = c210174176j.LJIILJJIL(str2, IRivalRankRecommendResponse.LoadType.Other.ordinal(), (IRivalRankRecommendResponse) triple.getFirst(), j);
                        if (c210175176kLJIILJJIL != null && (c210166176bLJFF6 = C210174176j.LJFF()) != null && (interfaceC1616790s4AAl16 = c210166176bLJFF6.al1()) != null) {
                            interfaceC1616790s4AAl16.LIZ(new Pair<>(C210174176j.LJIILIIL(str), c210175176kLJIILJJIL));
                        }
                        C210175176k c210175176kLJIILJJIL2 = c210174176j.LJIILJJIL(str2, IRivalRankRecommendResponse.LoadType.OnlyRecommendRivals.ordinal(), (IRivalRankRecommendResponse) triple.getSecond(), j);
                        if (c210175176kLJIILJJIL2 != null && (c210166176bLJFF5 = C210174176j.LJFF()) != null && (interfaceC1616790s4AAl15 = c210166176bLJFF5.al1()) != null) {
                            interfaceC1616790s4AAl15.LIZ(new Pair<>(C210174176j.LJIILIIL(str), c210175176kLJIILJJIL2));
                        }
                        if (!z || !c210174176j.LIZIZ((IRivalRankRecommendResponse) triple.getThird())) {
                            z3 = false;
                        }
                        C210175176k c210175176kLJIILJJIL3 = c210174176j.LJIILJJIL(str2, IRivalRankRecommendResponse.LoadType.OnlyFollowRivals.ordinal(), (IRivalRankRecommendResponse) triple.getThird(), j);
                        if (c210175176kLJIILJJIL3 != null) {
                            if (z3) {
                                C210166176b c210166176bLJFF8 = C210174176j.LJFF();
                                if (c210166176bLJFF8 != null && (interfaceC1616790s4AAl14 = c210166176bLJFF8.al1()) != null) {
                                    interfaceC1616790s4AAl14.LIZ(new Pair<>("timer", c210175176kLJIILJJIL3));
                                }
                            } else if (!z && (c210166176bLJFF4 = C210174176j.LJFF()) != null && (interfaceC1616790s4AAl13 = c210166176bLJFF4.al1()) != null) {
                                interfaceC1616790s4AAl13.LIZ(new Pair<>(C210174176j.LJIILIIL(str), c210175176kLJIILJJIL3));
                            }
                        }
                    }
                    c210174176j.LJIIIIZZ.put(loadType2.ordinal(), new C210175176k(loadType2.ordinal(), "0", iRivalRankRecommendResponse, j, System.currentTimeMillis()));
                } else {
                    if (Intrinsics.areEqual(str, "init") && (c210166176bLJFF2 = C210174176j.LJFF()) != null) {
                        c210166176bLJFF2.r = iRivalRankRecommendResponse.getListAbValueMap();
                    }
                    if (z && c210174176j.LIZIZ(iRivalRankRecommendResponse) && loadType == IRivalRankRecommendResponse.LoadType.OnlyFollowRivals.ordinal()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    C210175176k c210175176kLJIILJJIL4 = c210174176j.LJIILJJIL(str2, loadType, iRivalRankRecommendResponse, j);
                    if (c210175176kLJIILJJIL4 != null) {
                        if (z2) {
                            C210166176b c210166176bLJFF9 = C210174176j.LJFF();
                            if (c210166176bLJFF9 != null && (interfaceC1616790s4AAl12 = c210166176bLJFF9.al1()) != null) {
                                interfaceC1616790s4AAl12.LIZ(new Pair<>("timer", c210175176kLJIILJJIL4));
                            }
                        } else if (!z && (c210166176bLJFF = C210174176j.LJFF()) != null && (interfaceC1616790s4AAl1 = c210166176bLJFF.al1()) != null) {
                            interfaceC1616790s4AAl1.LIZ(new Pair<>(C210174176j.LJIILIIL(str), c210175176kLJIILJJIL4));
                        }
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    public AObjectS0S2101100_43(C210174176j c210174176j, String str, long j, int i, String str2, int i2) {
        this.$t = i2;
        this.l2 = c210174176j;
        this.s0 = str;
        this.j4 = j;
        this.i3 = i;
        this.s1 = str2;
    }
}
