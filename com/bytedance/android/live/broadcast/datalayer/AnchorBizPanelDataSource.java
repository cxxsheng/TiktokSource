package com.bytedance.android.live.broadcast.datalayer;

import X.C07Z8;
import X.C07ZT;
import X.C07ZV;
import X.C07ZW;
import X.C07ZX;
import X.C12M5;
import X.C1586890rHw;
import X.C1587540rIz;
import X.C1596190rWw;
import X.C1621630sBy;
import X.C1637570sbg;
import X.C945080aal;
import Y.AFunctionS439S0100000_3;
import com.bytedance.android.live.broadcast.viewmodel.IndicatorTitleStyle;
import com.bytedance.android.live.broadcast.viewmodel.IndicatorTitleType;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdkapi.message.Text;
import com.ss.android.ugc.aweme.R;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class AnchorBizPanelDataSource {
    public AnchorBizPanelData LIZ;
    public IndicatorTitleType LIZIZ = IndicatorTitleType.LEFT_TITLE;

    public final C07ZV LIZJ() {
        Pair<IndicatorTitleStyle, IndicatorTitleStyle> pairLJFF = LJFF();
        return new C07ZV(C1621630sBy.LJJIII(R.string.__res_0x7f1122f2), pairLJFF.getFirst(), C1621630sBy.LJJIII(R.string.__res_0x7f1122f6), pairLJFF.getSecond());
    }

    public final Pair<IndicatorTitleStyle, IndicatorTitleStyle> LJFF() {
        int i = C07ZX.LIZ[this.LIZIZ.ordinal()];
        if (i != 1) {
            if (i == 2) {
                return new Pair<>(IndicatorTitleStyle.NORMAL, IndicatorTitleStyle.SELECTED);
            }
            throw new NoWhenBranchMatchedException();
        }
        return new Pair<>(IndicatorTitleStyle.SELECTED, IndicatorTitleStyle.NORMAL);
    }

    public static List LIZIZ() {
        RoomStats roomStats = new RoomStats();
        roomStats.setStatsTitle(C1621630sBy.LJJIII(R.string.__res_0x7f113607));
        roomStats.setStatsValue(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
        RoomStats roomStats2 = new RoomStats();
        roomStats2.setStatsTitle(C1621630sBy.LJJIII(R.string.__res_0x7f117abf));
        roomStats2.setStatsValue(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
        RoomStats roomStats3 = new RoomStats();
        roomStats3.setStatsTitle(C1621630sBy.LJJIII(R.string.__res_0x7f11625d));
        roomStats3.setStatsValue(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
        return CollectionsKt__CollectionsKt.listOf((Object[]) new RoomStats[]{roomStats, roomStats2, roomStats3});
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.util.ArrayList] */
    public final C07ZV LJI() {
        ?? EmptyList;
        List<RoomStatsPanel> roomStatsPanelList;
        AnchorBizPanelData anchorBizPanelData = this.LIZ;
        if (anchorBizPanelData != null && (roomStatsPanelList = anchorBizPanelData.getRoomStatsPanelList()) != null) {
            EmptyList = new ArrayList();
            Iterator it = roomStatsPanelList.iterator();
            while (it.hasNext()) {
                String panelTitle = ((RoomStatsPanel) it.next()).getPanelTitle();
                if (panelTitle != null) {
                    EmptyList.add(panelTitle);
                }
            }
        } else {
            EmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        if (EmptyList.size() < 2) {
            ALogger.i("AnchorBizPanelDataSource", "title data less than expected! use default data");
            return LIZJ();
        }
        Pair<IndicatorTitleStyle, IndicatorTitleStyle> pairLJFF = LJFF();
        return new C07ZV((String) EmptyList.get(0), pairLJFF.getFirst(), (String) EmptyList.get(1), pairLJFF.getSecond());
    }

    public final Triple<C07ZW, C07Z8, C07ZT> LIZLLL() {
        Text changeText;
        List<Suggest> suggestList;
        String abnormalType;
        int i = 8;
        String str = "";
        if (this.LIZ == null) {
            C07ZW c07zw = new C07ZW(LIZJ(), LIZIZ());
            C07Z8 c07z8 = new C07Z8(null, "");
            Suggest suggest = new Suggest();
            C1586890rHw c1586890rHw = new C1586890rHw();
            String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f1122fa);
            Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
            c1586890rHw.LIZIZ(C1596190rWw.LJFF(strLJJIII));
            C1587540rIz c1587540rIz = new C1587540rIz();
            c1587540rIz.LIZLLL = C1621630sBy.LJ(R.color.__res_0x7f062012);
            c1586890rHw.LIZIZ = c1587540rIz;
            suggest.setLocalLeftText(c1586890rHw);
            List listListOf = CollectionsKt__CollectionsJVMKt.listOf(suggest);
            if (true ^ listListOf.isEmpty()) {
                i = 0;
            }
            C1586890rHw c1586890rHw2 = new C1586890rHw();
            String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f1122fb);
            Intrinsics.checkNotNullExpressionValue(strLJJIII2, "getString(...)");
            c1586890rHw2.LIZIZ(C1596190rWw.LJFF(strLJJIII2));
            C1587540rIz c1587540rIz2 = new C1587540rIz();
            c1587540rIz2.LIZLLL = C1621630sBy.LJ(R.color.__res_0x7f061c6f);
            c1586890rHw2.LIZIZ = c1587540rIz2;
            return new Triple<>(c07zw, c07z8, new C07ZT(null, c1586890rHw2, listListOf, i));
        }
        C07ZW c07zw2 = new C07ZW(LJI(), LJ(this.LIZIZ));
        AnchorBizPanelData anchorBizPanelData = this.LIZ;
        if (anchorBizPanelData != null) {
            changeText = anchorBizPanelData.getChangeText();
        } else {
            changeText = null;
        }
        AnchorBizPanelData anchorBizPanelData2 = this.LIZ;
        if (anchorBizPanelData2 != null && (abnormalType = anchorBizPanelData2.getAbnormalType()) != null) {
            str = abnormalType;
        }
        C07Z8 c07z82 = new C07Z8(changeText, str);
        AnchorBizPanelData anchorBizPanelData3 = this.LIZ;
        if (anchorBizPanelData3 != null && (suggestList = anchorBizPanelData3.getSuggestList()) != null && (!suggestList.isEmpty())) {
            i = 0;
        }
        AnchorBizPanelData anchorBizPanelData4 = this.LIZ;
        Intrinsics.checkNotNull(anchorBizPanelData4);
        return new Triple<>(c07zw2, c07z82, new C07ZT(anchorBizPanelData4.getSuggestText(), null, anchorBizPanelData4.getSuggestList(), i));
    }

    public static Observable LIZ(long j) {
        Observable<C12M5<AnchorBizPanelData>> observableRetry = ((LiveAnchorBizPanelApi) LiveClient.get().getService(LiveAnchorBizPanelApi.class)).queryAnchorBiz(j).timeout(2L, TimeUnit.SECONDS).retry(3L);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        Observable map = observableRetry.compose(new C945080aal()).map(new AFunctionS439S0100000_3((Function1) AFLambdaS355S0000000_3.get$arr$(4), 2));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    public static Observable LJII(long j) {
        Observable<C12M5<SubmitSuggestResponseData>> observableSubmitSuggestInfo = ((LiveAnchorBizPanelApi) LiveClient.get().getService(LiveAnchorBizPanelApi.class)).submitSuggestInfo(j);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        Observable map = observableSubmitSuggestInfo.compose(new C945080aal()).map(new AFunctionS439S0100000_3((Function1) AFLambdaS355S0000000_3.get$arr$(5), 2));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    public final List<RoomStats> LJ(IndicatorTitleType titleType) {
        List<RoomStatsPanel> roomStatsPanelList;
        Intrinsics.checkNotNullParameter(titleType, "titleType");
        AnchorBizPanelData anchorBizPanelData = this.LIZ;
        if (anchorBizPanelData != null && (roomStatsPanelList = anchorBizPanelData.getRoomStatsPanelList()) != null) {
            if (roomStatsPanelList.size() > titleType.getIndex()) {
                return roomStatsPanelList.get(titleType.getIndex()).getRoomStats();
            }
            return LIZIZ();
        }
        return null;
    }
}
