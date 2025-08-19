package X;

import Y.AConsumerS194S0000000_43;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.recharge.platform.business.model.exchange.IIncomeExchangeDataDy;
import com.bytedance.android.live.recharge.platform.service.IExchangeService;
import com.bytedance.android.live.revenue.platform.network.api.INetworkService;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Single;
import io.reactivex.functions.BiConsumer;
import java.util.LinkedHashMap;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.TypesJVMKt;

/* renamed from: X.17lh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21167017lh implements C07VH, IExchangeService {
    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    /* JADX WARN: Type inference failed for: r1v9, types: [X.17la] */
    @Override // com.bytedance.android.live.recharge.platform.service.IExchangeService
    public final void LJJIL(final C21170917mK exchangeParams, final C21167817lp entranceParams, final InterfaceC21186017ol callback) {
        Intrinsics.checkNotNullParameter(exchangeParams, "exchangeParams");
        Intrinsics.checkNotNullParameter(entranceParams, "entranceParams");
        Intrinsics.checkNotNullParameter(callback, "callback");
        int value = exchangeParams.LJ.getValue();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (exchangeParams.LJFF.length() > 0) {
            linkedHashMap.put("ug_exchange_version", exchangeParams.LJFF);
        }
        C17HY c17hy = C17HY.LIZ;
        C1643180skj c1643180skj = new C1643180skj();
        c17hy.getClass();
        C1635670sYc c1635670sYc = new C1635670sYc(c1643180skj.LIZIZ);
        c1635670sYc.LIZ("diamond_id", Long.valueOf(exchangeParams.LIZ.LIZIZ()).toString());
        c1635670sYc.LIZ("diamond_count", Integer.valueOf(exchangeParams.LIZ.LJ()).toString());
        c1635670sYc.LIZ("given_diamond_count", Integer.valueOf(exchangeParams.LIZ.LJII()).toString());
        c1635670sYc.LIZ("source", Integer.valueOf(exchangeParams.LIZIZ).toString());
        c1635670sYc.LIZ("currency", Integer.valueOf(exchangeParams.LIZJ).toString());
        c1635670sYc.LIZ("exchange_type", Integer.valueOf(value).toString());
        if (value == IExchangeService.ExchangeApiType.GOLD_BALANCE.getValue()) {
            c1635670sYc.LIZ("cash_amount", Integer.valueOf(C21175917n8.LIZ(exchangeParams.LIZ)).toString());
            c1635670sYc.LIZ("gold_amount", Integer.valueOf(C21175917n8.LIZIZ(exchangeParams.LIZ)).toString());
            Integer num = 0;
            c1635670sYc.LIZ("source", num.toString());
        }
        c1635670sYc.LIZ("allow_equivalent_cash", String.valueOf(exchangeParams.LJI));
        if (!linkedHashMap.isEmpty()) {
            c1635670sYc.LIZ(MiPushMessage.KEY_EXTRA, GsonProtectorUtils.toJson(GsonHelper.get(), linkedHashMap));
        }
        Single singleSingleOrError = ((INetworkService) C1486800ogV.LIZ(INetworkService.class)).LJJIZ(INetworkService.Biz.Revenue, "/webcast/wallet_api/income_exchange/", TypesJVMKt.getJavaType(Reflection.typeOf(IIncomeExchangeDataDy.class)), C21167717lo.class, c1643180skj.LIZLLL, c1643180skj.LIZ, c1643180skj.LIZIZ, c1643180skj.LIZJ).singleOrError();
        Intrinsics.checkNotNull(singleSingleOrError);
        Single singleDoOnSuccess = RxUtilKt.LJFF(singleSingleOrError).doOnSuccess(new AConsumerS194S0000000_43(4)).doOnSuccess(new AConsumerS194S0000000_43(5));
        final ?? r1 = new Function2() { // from class: X.17la
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:108:0x02b5 A[PHI: r6
              0x02b5: PHI (r6v6 java.lang.String) = (r6v2 java.lang.String), (r6v7 java.lang.String) binds: [B:107:0x02b3, B:105:0x02af] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:110:0x02b9 A[PHI: r6
              0x02b9: PHI (r6v5 java.lang.String) = (r6v2 java.lang.String), (r6v6 java.lang.String) binds: [B:107:0x02b3, B:109:0x02b7] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:114:0x02cd A[PHI: r3 r6
              0x02cd: PHI (r3v5 java.lang.String) = (r3v7 java.lang.String), (r3v8 java.lang.String) binds: [B:111:0x02bb, B:109:0x02b7] A[DONT_GENERATE, DONT_INLINE]
              0x02cd: PHI (r6v3 java.lang.String) = (r6v5 java.lang.String), (r6v6 java.lang.String) binds: [B:111:0x02bb, B:109:0x02b7] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:24:0x0043 A[PHI: r6
              0x0043: PHI (r6v15 java.lang.String) = (r6v11 java.lang.String), (r6v16 java.lang.String) binds: [B:23:0x0041, B:21:0x003d] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:26:0x0047 A[PHI: r6
              0x0047: PHI (r6v14 java.lang.String) = (r6v11 java.lang.String), (r6v15 java.lang.String) binds: [B:23:0x0041, B:25:0x0045] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:89:0x0279 A[PHI: r3 r6
              0x0279: PHI (r3v16 java.lang.String) = (r3v18 java.lang.String), (r3v19 java.lang.String) binds: [B:27:0x0049, B:25:0x0045] A[DONT_GENERATE, DONT_INLINE]
              0x0279: PHI (r6v12 java.lang.String) = (r6v14 java.lang.String), (r6v15 java.lang.String) binds: [B:27:0x0049, B:25:0x0045] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Type inference failed for: r10v0 */
            /* JADX WARN: Type inference failed for: r10v1, types: [int] */
            /* JADX WARN: Type inference failed for: r10v4 */
            @Override // kotlin.jvm.functions.Function2
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invoke(java.lang.Object r30, java.lang.Object r31) {
                /*
                    Method dump skipped, instructions count: 816
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C21166317la.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
            }
        };
        Intrinsics.checkNotNullExpressionValue(singleDoOnSuccess.subscribe(new BiConsumer() { // from class: X.17p0
            @Override // io.reactivex.functions.BiConsumer
            public final void accept(Object obj, Object obj2) {
                r1.invoke(obj, obj2);
            }
        }), "subscribe(...)");
    }
}
