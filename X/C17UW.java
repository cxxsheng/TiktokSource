package X;

import X.AbstractC1443570nYm;
import X.C1443580nYn;
import X.C1579790r6U;
import X.C17RX;
import X.C17UW;
import X.C21072517Ro;
import Y.AFunctionS475S0100000_43;
import com.bytedance.android.live.base.exception.ApiException;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.core.utils.rxutils.RxCompatKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.live.profit.lottery.IGetLotteryInfoResult;
import com.bytedance.android.live.profit.lottery.ILotteryCondition;
import com.bytedance.android.live.profit.lottery.ILotteryInfo;
import com.bytedance.android.live.profit.lottery.ILotteryPrize;
import com.bytedance.android.live.profit.lottery.LotteryApi;
import com.bytedance.android.live.profit.lottery.LotteryTraceMonitor;
import com.bytedance.android.live.revenue.platform.network.api.INetworkService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import io.reactivex.Observable;
import io.reactivex.Single;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS380S0000000_22;
import kotlin.jvm.internal.ALambdaS980S0100000_43;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.TypesJVMKt;

/* renamed from: X.17UW, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17UW {
    public static final C21080017Ul LIZ = new C19872512iO() { // from class: X.17Ul
        @Override // X.C19872512iO
        public final boolean LIZ(int i, Throwable th) {
            if ((th instanceof ApiException) && ((ApiException) th).getErrorCode() == 43913) {
                return true;
            }
            return super.LIZ(i, th);
        }
    };

    public static C21072517Ro LIZIZ(ILotteryInfo iLotteryInfo, long j) {
        int type;
        Intrinsics.checkNotNullParameter(iLotteryInfo, "<this>");
        long lotteryId = iLotteryInfo.getLotteryId();
        int status = iLotteryInfo.getStatus();
        long j2 = 1000;
        long jLIZJ = C21072417Rn.LIZJ(iLotteryInfo.getCurrentTime() * j2, iLotteryInfo.getDrawTime() * j2, 0L, false) - j;
        ILotteryPrize prizeInfo = iLotteryInfo.getPrizeInfo();
        if (prizeInfo != null) {
            type = prizeInfo.getType();
        } else {
            type = -1;
        }
        long prizeCount = iLotteryInfo.getPrizeCount();
        List<ILotteryCondition> conditions = iLotteryInfo.getConditions();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(conditions, 10));
        Iterator<T> it = conditions.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((ILotteryCondition) it.next()).getType()));
        }
        return new C21072517Ro(lotteryId, status, jLIZJ, type, prizeCount, 0L, arrayList, iLotteryInfo.getUseNewDrawInteraction(), iLotteryInfo.getServerBizData(), iLotteryInfo.getUiConfig(), (C21072617Rp) GsonProtectorUtils.fromJson(C0E5W.LIZJ, iLotteryInfo.getExtra(), C21072617Rp.class));
    }

    public static Single LIZ(long j, boolean z, LotteryApi.QueryFrom queryFrom, int i) {
        long j2;
        LotteryApi.QueryFrom queryFrom2 = queryFrom;
        final boolean z2 = z;
        int i2 = 0;
        if ((i & 2) != 0) {
            z2 = false;
        }
        if ((i & 4) != 0) {
            i2 = 5;
        }
        if ((i & 8) != 0) {
            j2 = PageSessionHandleDelay.DEFAULT;
        } else {
            j2 = 0;
        }
        if ((i & 16) != 0) {
            queryFrom2 = LotteryApi.QueryFrom.Undefined;
        }
        Intrinsics.checkNotNullParameter(queryFrom2, "queryFrom");
        LotteryTraceMonitor.LIZ(LotteryTraceMonitor.EventName.lottery_init_api, "begin");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetchRoomLottery roomId=");
        sb.append(j);
        C21078917Ua c21078917Ua = new C21078917Ua("ttlive_lottery", StringBuilderCache.release(sb));
        c21078917Ua.LIZ("begin");
        long value = queryFrom2.getValue();
        C17HY c17hy = C17HY.LIZ;
        C1643180skj c1643180skj = new C1643180skj();
        c17hy.getClass();
        c1643180skj.LIZ(C21045617Hf.a);
        C1635670sYc c1635670sYc = new C1635670sYc(c1643180skj.LIZIZ);
        c1635670sYc.LIZ("room_id", Long.valueOf(j).toString());
        c1635670sYc.LIZ("query_from", Long.valueOf(value).toString());
        Observable observableOnErrorResumeNext = ((INetworkService) C1486800ogV.LIZ(INetworkService.class)).LJJIZ(INetworkService.Biz.Revenue, "/webcast/lottery/melon/lottery_info/", TypesJVMKt.getJavaType(Reflection.typeOf(IGetLotteryInfoResult.class)), Extra.class, c1643180skj.LIZLLL, c1643180skj.LIZ, c1643180skj.LIZIZ, c1643180skj.LIZJ).map(new AFunctionS475S0100000_43((Function1) new Function1<ExtraResponse<IGetLotteryInfoResult, Extra>, AbstractC1443570nYm<? extends C21072517Ro>>() { // from class: com.bytedance.android.live.profit.lottery.LotteryApiDataSource$fetchRoomLottery$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ AbstractC1443570nYm<? extends C21072517Ro> invoke(ExtraResponse<IGetLotteryInfoResult, Extra> extraResponse) {
                AbstractC1443570nYm<? extends C21072517Ro> abstractC1443570nYmLIZ;
                ExtraResponse<IGetLotteryInfoResult, Extra> response = extraResponse;
                Intrinsics.checkNotNullParameter(response, "response");
                ILotteryInfo lotteryInfo = response.LIZJ.getLotteryInfo();
                C21072517Ro c21072517RoLIZIZ = null;
                if (lotteryInfo != null) {
                    c21072517RoLIZIZ = C17UW.LIZIZ(lotteryInfo, 0L);
                }
                C17RX.LIZ(c21072517RoLIZIZ);
                if (c21072517RoLIZIZ == null || ((z2 && c21072517RoLIZIZ.LIZIZ != 1) || (abstractC1443570nYmLIZ = C1579790r6U.LIZ(c21072517RoLIZIZ)) == null)) {
                    return C1443580nYn.LIZ;
                }
                return abstractC1443570nYmLIZ;
            }
        }, 27)).onErrorResumeNext(new AFunctionS475S0100000_43((Function1) AFLambdaS380S0000000_22.get$arr$(55), 27));
        Intrinsics.checkNotNullExpressionValue(observableOnErrorResumeNext, "onErrorResumeNext(...)");
        Single singleDoOnEvent = RxUtilKt.LJ(RxCompatKt.LIZJ(observableOnErrorResumeNext, new C21080117Um(i2, j2))).singleOrError().doOnEvent(new C21080517Uq(new ALambdaS980S0100000_43(c21078917Ua, 26)));
        Intrinsics.checkNotNullExpressionValue(singleDoOnEvent, "doOnEvent(...)");
        return singleDoOnEvent;
    }
}
