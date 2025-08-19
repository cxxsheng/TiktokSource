package X;

import com.bytedance.android.anya.MVIState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftVerticalState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ItemListData;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.PagerListData;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntProgression;
import kotlin.ranges.IntRange;

/* renamed from: X.0syi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1651850syi {
    public final C1645770sou LIZ;
    public final C1643770slg LIZIZ;
    public final Function1<Integer, Integer> LIZJ;
    public final Map<Integer, IntRange> LIZLLL;
    public long LJ;
    public final Map<Integer, Long> LJFF;

    public final void LIZJ(C1651970syu<GiftVerticalState> c1651970syu, IntRange intRange) {
        Intrinsics.checkNotNullParameter(c1651970syu, "<this>");
        if (intRange == null) {
            return;
        }
        int first = intRange.getFirst();
        int last = intRange.getLast();
        int step = intRange.getStep();
        if (step > 0) {
            if (first > last) {
                return;
            }
        } else if (step >= 0 || last > first) {
            return;
        }
        while (true) {
            if (((LinkedHashMap) this.LJFF).get(Integer.valueOf(first)) == null) {
                this.LJFF.put(Integer.valueOf(first), Long.valueOf(System.currentTimeMillis()));
            }
            if (first == last) {
                return;
            } else {
                first += step;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1651850syi(C1645770sou giftPanelLogService, C1643770slg giftListService, Function1<? super Integer, Integer> getOrder) {
        Intrinsics.checkNotNullParameter(giftPanelLogService, "giftPanelLogService");
        Intrinsics.checkNotNullParameter(giftListService, "giftListService");
        Intrinsics.checkNotNullParameter(getOrder, "getOrder");
        this.LIZ = giftPanelLogService;
        this.LIZIZ = giftListService;
        this.LIZJ = getOrder;
        this.LIZLLL = new LinkedHashMap();
        this.LJFF = new LinkedHashMap();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZ(C1651970syu<GiftVerticalState> c1651970syu, GiftVerticalState state, int i) {
        boolean z;
        int iIntValue;
        Intrinsics.checkNotNullParameter(c1651970syu, "<this>");
        Intrinsics.checkNotNullParameter(state, "state");
        for (Map.Entry entry : ((LinkedHashMap) this.LJFF).entrySet()) {
            int iIntValue2 = ((Number) entry.getKey()).intValue();
            long jLongValue = ((Number) entry.getValue()).longValue();
            InterfaceC21118117do<GiftVerticalState, PagerListData> panelList = state.getPanelList();
            c1651970syu.getClass();
            if (AbstractC1652570szs.LIZ(panelList) > i) {
                AbstractC21117617dj abstractC21117617dj = (AbstractC21117617dj) state.getPanelList();
                MVIState mVIState = (MVIState) ((List) abstractC21117617dj.LIZJ()).get(i);
                try {
                    new C1651970syu(0);
                    PagerListData pagerListData = (PagerListData) mVIState;
                    if (AbstractC1652570szs.LIZ(pagerListData.getItemDataList()) > iIntValue2) {
                        try {
                            InterfaceC21118117do<PagerListData, ItemListData> itemDataList = pagerListData.getItemDataList();
                            MVIState mVIState2 = (MVIState) ((C21117817dl) itemDataList).LIZJ().get(iIntValue2);
                            try {
                                new C1651970syu(0);
                                C1651860syj c1651860syj = (C1651860syj) AbstractC1652570szs.LIZIZ(((ItemListData) mVIState2).getItemData());
                                C1645770sou c1645770sou = this.LIZ;
                                long j = c1651860syj.LIZIZ;
                                if (!c1651860syj.LJ) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                Integer num = (Integer) ((LinkedHashMap) this.LIZIZ.d).get(Integer.valueOf(i));
                                if (num != null) {
                                    iIntValue = num.intValue();
                                } else {
                                    iIntValue = 0;
                                }
                                try {
                                    c1645770sou.LJJJJ(j, z, iIntValue, i, iIntValue2, C1649600sv5.LIZ(c1651860syj), jLongValue, System.currentTimeMillis(), this.LIZJ.invoke(Integer.valueOf(i)).intValue());
                                    try {
                                        if (!mVIState2.modifiedProperties.isEmpty()) {
                                            ((C21120317eA) ((C21117817dl) itemDataList).LIZJ()).LJ(iIntValue2);
                                        }
                                    } catch (Throwable th) {
                                        th = th;
                                        if (!mVIState.modifiedProperties.isEmpty()) {
                                            ((C21120317eA) abstractC21117617dj.LIZJ()).LJ(i);
                                        }
                                        throw th;
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    if (!mVIState2.modifiedProperties.isEmpty()) {
                                        ((C21120317eA) ((C21117817dl) itemDataList).LIZJ()).LJ(iIntValue2);
                                    }
                                    throw th;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                        }
                    }
                    if (!mVIState.modifiedProperties.isEmpty()) {
                        ((C21120317eA) abstractC21117617dj.LIZJ()).LJ(i);
                    }
                } catch (Throwable th5) {
                    th = th5;
                }
            }
        }
        ((LinkedHashMap) this.LJFF).clear();
    }

    public final void LIZLLL(C1651970syu<GiftVerticalState> c1651970syu, GiftVerticalState state, int i, IntRange currentRange) {
        Intrinsics.checkNotNullParameter(c1651970syu, "<this>");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(currentRange, "currentRange");
        this.LJ = System.currentTimeMillis();
        this.LIZLLL.put(Integer.valueOf(i), currentRange);
    }

    public final void LIZIZ(C1651970syu<GiftVerticalState> c1651970syu, GiftVerticalState state, int i, IntRange currentRange) {
        int iIntValue;
        IntRange intRange;
        int last;
        int first;
        String strValueOf;
        String str;
        Intrinsics.checkNotNullParameter(c1651970syu, "<this>");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(currentRange, "currentRange");
        C1645770sou c1645770sou = this.LIZ;
        Integer num = (Integer) ((LinkedHashMap) ((C1643770slg) C1486800ogV.LIZ(C1643770slg.class)).d).get(Integer.valueOf(i));
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        IntProgression intProgression = (IntProgression) ((LinkedHashMap) this.LIZLLL).get(Integer.valueOf(i));
        if (intProgression != null) {
            intRange = new IntRange((intProgression.getFirst() / 4) + 1, (intProgression.getLast() / 4) + 1);
        } else {
            intRange = new IntRange(-1, -1);
        }
        IntProgression intProgression2 = (IntProgression) ((LinkedHashMap) this.LIZLLL).get(Integer.valueOf(i));
        if (intProgression2 != null) {
            last = intProgression2.getLast();
        } else {
            last = 0;
        }
        IntProgression intProgression3 = (IntProgression) ((LinkedHashMap) this.LIZLLL).get(Integer.valueOf(i));
        if (intProgression3 != null) {
            first = intProgression3.getFirst();
        } else {
            first = 0;
        }
        long jCurrentTimeMillis = (System.currentTimeMillis() - this.LJ) / 1000;
        c1645770sou.getClass();
        Pair[] pairArr = new Pair[7];
        pairArr[0] = TuplesKt.to("tab_name", ((C1643770slg) C1486800ogV.LIZ(C1643770slg.class)).A1(iIntValue));
        pairArr[1] = TuplesKt.to("tab_location", String.valueOf(i + 1));
        pairArr[2] = TuplesKt.to("scroll_rows", String.valueOf((intRange.getLast() - intRange.getFirst()) + 1));
        pairArr[3] = TuplesKt.to("start_row_location", String.valueOf(intRange.getFirst()));
        pairArr[4] = TuplesKt.to("end_row_location", String.valueOf(intRange.getLast()));
        pairArr[5] = TuplesKt.to("scroll_gift_num", String.valueOf((last - first) * 4));
        if (0 <= jCurrentTimeMillis && jCurrentTimeMillis < 10001) {
            strValueOf = String.valueOf(jCurrentTimeMillis);
        } else {
            strValueOf = "0";
        }
        pairArr[6] = TuplesKt.to("scroll_duration", strValueOf);
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        mapMutableMapOf.put("is_vs", String.valueOf(0));
        mapMutableMapOf.put("vs_season_id", "");
        if (iIntValue == 5) {
            str = ProfileManager.VERSION;
        } else {
            str = "2";
        }
        mapMutableMapOf.put("is_prop", str);
        c1645770sou.LJJLI("livesdk_gift_panel_scroll", mapMutableMapOf, true);
        this.LIZLLL.put(Integer.valueOf(i), currentRange);
    }
}
