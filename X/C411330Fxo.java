package X;

import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.profile.api.EnterpriseSupplementaryApi;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fxo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C411330Fxo {
    public static final /* synthetic */ C411330Fxo LIZ = new C411330Fxo();

    @JvmStatic
    public static EnterpriseSupplementaryApi LIZ() {
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(EnterpriseSupplementaryApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (EnterpriseSupplementaryApi) objCreate;
    }
}
