package X;

import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.ugc.aweme.GoldBoosterKtxKt;
import com.ss.android.ugc.aweme.feed.Feed0VVManagerUtils;
import com.ss.android.ugc.aweme.goldbooster.GoldBoosterDowngradeImpl;
import com.ss.android.ugc.aweme.goldbooster.api.ILuckDrawRequest;
import com.ss.android.ugc.aweme.goldbooster.api.LuckDrawRequest$getRequestTag$buildBDNetworkTag$1;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import io.reactivex.Observable;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fiv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1142340fiv {
    public static boolean LIZ = true;
    public static final ILuckDrawRequest LIZIZ;

    static {
        new HashMap();
        LIZIZ = (ILuckDrawRequest) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(GoldBoosterKtxKt.LIZ).build().create(ILuckDrawRequest.class);
    }

    public static Observable LIZ(String enterFrom, boolean z) {
        int i;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (LIZ && Feed0VVManagerUtils.isFirstInstallAndFirstLaunch().booleanValue()) {
            i = 1;
        } else {
            i = 0;
        }
        LIZ = false;
        ILuckDrawRequest iLuckDrawRequest = LIZIZ;
        String launchMethod = GoldBoosterDowngradeImpl.LIZ().getLaunchMethod();
        Object second = BDNetworkTagManager.getInstance().buildBDNetworkTag(new LuckDrawRequest$getRequestTag$buildBDNetworkTag$1(z)).second;
        Intrinsics.checkNotNullExpressionValue(second, "second");
        return iLuckDrawRequest.getLuckDraw(enterFrom, launchMethod, i, (String) second);
    }
}
