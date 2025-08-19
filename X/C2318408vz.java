package X;

import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.payment.api.PaymentApi;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08vz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2318408vz {
    public static final /* synthetic */ C2318408vz LIZ = new C2318408vz();

    public static PaymentApi LIZ() {
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(Api.LIZIZ).build().create(PaymentApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (PaymentApi) objCreate;
    }
}
