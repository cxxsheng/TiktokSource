package X;

import Y.AConsumerS112S0100000_25;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.compliance.business.guestmode.api.GuestModeApi;
import com.ss.android.ugc.aweme.services.RetrofitService;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0elA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1105290elA {
    public static final /* synthetic */ C1105290elA LIZ = new C1105290elA();
    public static final GuestModeApi LIZIZ;

    static {
        Object objCreate = RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(Api.LIZIZ).create(GuestModeApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        LIZIZ = (GuestModeApi) objCreate;
    }

    public static void LIZ(BDNetworkTagContextProviderAdapter provider, int i) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        String str = (String) BDNetworkTagManager.getInstance().buildBDNetworkTag(provider).second;
        GuestModeApi guestModeApi = LIZIZ;
        Intrinsics.checkNotNull(str);
        guestModeApi.reportGuestModeStatistics(str, i).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS112S0100000_25((Function1) AFLambdaS383S0000000_25.get$arr$(288), 38), new AConsumerS112S0100000_25((Function1) AFLambdaS383S0000000_25.get$arr$(289), 38));
    }
}
