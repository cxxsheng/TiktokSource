package X;

import com.bytedance.ies.ugc.aweme.network.IRetrofit;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.monitor.network.PoiConnectMonitorInterceptor;
import com.ss.android.ugc.aweme.prefetch.newsdk.PrefetchManager;
import com.ss.android.ugc.aweme.trade.goods.net.dynamic.DynamicRequestApi;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zeo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1908590zeo {
    public static final /* synthetic */ C1908590zeo LIZ = new C1908590zeo();

    public static DynamicRequestApi LIZ(boolean z) {
        C02NN<C2321981Fo1> c02nn = PrefetchManager.LIZ;
        String API_URL_PREFIX_SI = CommonConstants.LIZIZ;
        Intrinsics.checkNotNullExpressionValue(API_URL_PREFIX_SI, "API_URL_PREFIX_SI");
        C1908600zep c1908600zepLIZ = PrefetchManager.LIZ(API_URL_PREFIX_SI, z, new C1903660zWr("goods_detail_page_dynamic"));
        c1908600zepLIZ.LIZ.addInterceptor(new PoiConnectMonitorInterceptor());
        IRetrofit iRetrofitBuild = c1908600zepLIZ.LIZ.build();
        Intrinsics.checkNotNullExpressionValue(iRetrofitBuild, "build(...)");
        return (DynamicRequestApi) iRetrofitBuild.create(DynamicRequestApi.class);
    }
}
