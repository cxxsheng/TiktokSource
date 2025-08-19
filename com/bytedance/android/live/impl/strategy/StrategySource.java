package com.bytedance.android.live.impl.strategy;

import X.C1621630sBy;
import X.C1631590sS2;
import X.C923710a2I;
import X.C923840a2V;
import X.C923850a2W;
import Y.AConsumerS109S0100000_22;
import android.util.Base64;
import android.util.Pair;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.api.IUtilsCommonService;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.utility.SharedPrefHelper;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import io.reactivex.schedulers.Schedulers;
import java.io.ByteArrayInputStream;
import java.io.ObjectInputStream;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS49S0100100_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class StrategySource {
    public static volatile boolean LJ;
    public static int LIZ = -1;
    public static String LIZIZ = "";
    public static long LIZJ = -1;
    public static long LIZLLL = -1;
    public static final C923710a2I LJFF = new SettingKey<C923710a2I>() { // from class: X.0a2K
        {
            new C923710a2I();
            new C923710a2I();
        }
    }.getValue();

    public static Strategy LIZ() {
        if (Intrinsics.areEqual(C923840a2V.LIZ.getValue(), Boolean.FALSE) || LJ) {
            return null;
        }
        LJ = true;
        String strLJII = SharedPrefHelper.LIZIZ(C1621630sBy.LJI()).LJII("ttlivesdk_strategy_data_v2", "");
        if (strLJII == null || strLJII.length() == 0) {
            return null;
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(Base64.decode(strLJII, 2));
        ObjectInputStream objectInputStream = new ObjectInputStream(byteArrayInputStream);
        byteArrayInputStream.close();
        objectInputStream.close();
        LIZ = 1010;
        Object object = objectInputStream.readObject();
        Intrinsics.checkNotNull(object, "null cannot be cast to non-null type com.bytedance.android.live.impl.strategy.Strategy");
        return (Strategy) object;
    }

    public static void LIZIZ(Function1 init) {
        String str;
        Intrinsics.checkNotNullParameter(init, "init");
        long jCurrentTimeMillis = System.currentTimeMillis();
        SharedPrefHelper sharedPrefHelperLIZIZ = SharedPrefHelper.LIZIZ(C1621630sBy.LJI());
        String str2 = GeckoXAdapter.INVALID_BUCKET_ID;
        String strLJII = sharedPrefHelperLIZIZ.LJII("ttlivesdk_strategy_hash", GeckoXAdapter.INVALID_BUCKET_ID);
        Intrinsics.checkNotNullExpressionValue(strLJII, "getString(...)");
        Boolean boolValueOf = Boolean.valueOf(SharedPrefHelper.LIZIZ(C1621630sBy.LJI()).LJ("ttlivesdk_strategy_sp_last_v2", false));
        C923840a2V c923840a2V = C923840a2V.LIZ;
        if (!Intrinsics.areEqual(boolValueOf, c923840a2V.getValue())) {
            SharedPrefHelper.LIZIZ(C1621630sBy.LJI()).LJIIIZ(c923840a2V.getValue(), "ttlivesdk_strategy_sp_last_v2");
        } else {
            str2 = strLJII;
        }
        Pair<String, String> pairBuildBDNetworkTag = BDNetworkTagManager.getInstance().buildBDNetworkTag(new BDNetworkTagContextProviderAdapter() { // from class: com.bytedance.android.live.impl.strategy.StrategySource$fetchSource$requestTag$1
            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
            public final int triggerType() {
                return 0;
            }
        });
        if (pairBuildBDNetworkTag == null || (str = (String) pairBuildBDNetworkTag.second) == null) {
            str = "";
        }
        ((C1631590sS2) ((StrategyPlatformApi) ((IUtilsCommonService) ServiceManager.LJIIJ(IUtilsCommonService.class)).liveClientGetService(StrategyPlatformApi.class)).fetchStrategySource(str, str2).as(new C923850a2W())).LJI(3L).subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS49S0100100_22(jCurrentTimeMillis, (long) init, (Function1<? super Strategy, Unit>) 0), 17), new AConsumerS109S0100000_22((Function1) new ALambdaS49S0100100_22(jCurrentTimeMillis, (long) init, (Function1<? super Strategy, Unit>) 1), 17));
    }
}
