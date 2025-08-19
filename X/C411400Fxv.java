package X;

import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.bizmodule.common.tabnotice.RecommendAfterApi;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fxv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C411400Fxv {
    public static RecommendAfterApi.IRecommendInsertRetrofitApi LIZ() {
        List<Interceptor> list = RecommendAfterApi.LIZ;
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(RecommendAfterApi.LIZ);
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).addInterceptors(arrayList).build().create(RecommendAfterApi.IRecommendInsertRetrofitApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (RecommendAfterApi.IRecommendInsertRetrofitApi) objCreate;
    }
}
