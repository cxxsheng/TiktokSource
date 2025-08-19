package X;

import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.payment.api.EntertainmentPredictApi;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FzG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C412230FzG {
    public static final /* synthetic */ C412230FzG LIZ = new C412230FzG();

    public static EntertainmentPredictApi LIZ() {
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(EntertainmentPredictApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (EntertainmentPredictApi) objCreate;
    }
}
