package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aha.util.coroutines.ResultKt;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.bizmodule.common.commonresource.NearbyCouponApi;
import com.ss.android.ugc.aweme.bizmodule.common.commonresource.NearbyCouponApiRetryInterceptor;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.MediaType;
import okhttp3.RequestBody;

/* renamed from: X.18RJ, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18RJ {
    public static C09I5 LIZ(String couponInfo) {
        Intrinsics.checkNotNullParameter(couponInfo, "couponInfo");
        try {
            Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).addInterceptors(CollectionsKt__CollectionsJVMKt.listOf(new NearbyCouponApiRetryInterceptor())).build().create(NearbyCouponApi.ICouponRetrofitApi.class);
            Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
            RequestBody requestBodyCreate = RequestBody.create(MediaType.parse("application/json;charset=UTF-8"), couponInfo);
            Intrinsics.checkNotNullExpressionValue(requestBodyCreate, "create(...)");
            return ResultKt.LIZIZ(((NearbyCouponApi.ICouponRetrofitApi) objCreate).request(requestBodyCreate));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.com.com16.nea98", "recou1", "java/lang/Exception", ProfileManager.VERSION);
            return new C09IA(e);
        }
    }
}
