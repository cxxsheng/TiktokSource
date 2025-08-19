package X;

import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.ugc.aweme.commerce.sdk.portfolio.api.PortfolioApi;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VEC, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VEC {
    public static final PortfolioApi LIZ;

    static {
        new C0VEC();
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create("https://aweme.snssdk.com/").create(PortfolioApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        LIZ = (PortfolioApi) objCreate;
    }
}
