package X;

import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.monitor.network.PoiConnectMonitorInterceptor;
import com.ss.android.ugc.aweme.poi.dou.api.PoiDouDiscountApi;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zeq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1908610zeq {
    public static final /* synthetic */ C1908610zeq LIZ = new C1908610zeq();

    public static PoiDouDiscountApi LIZ() {
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).addInterceptor(new PoiConnectMonitorInterceptor()).build().create(PoiDouDiscountApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (PoiDouDiscountApi) objCreate;
    }
}
