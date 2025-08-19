package X;

import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.poi.rate.api.PoiRateApi;
import com.ss.android.ugc.aweme.services.RetrofitService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dtB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1071820dtB {
    public static final /* synthetic */ C1071820dtB LIZ = new C1071820dtB();

    public static PoiRateApi LIZ() {
        Object objCreate = RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(CommonConstants.LIZIZ).create(PoiRateApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (PoiRateApi) objCreate;
    }
}
