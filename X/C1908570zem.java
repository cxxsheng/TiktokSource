package X;

import androidx.collection.RenamedLruCache;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.monitor.network.PoiConnectMonitorInterceptor;
import com.ss.android.ugc.aweme.poi.ugc.LifeServiceRateApi;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zem, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1908570zem {
    public static final /* synthetic */ C1908570zem LIZ = new C1908570zem();

    public static LifeServiceRateApi LIZ(String uuid, boolean z) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        RenamedLruCache<String, C1016670cSE> renamedLruCache = C1016680cSF.LIZ;
        String API_URL_PREFIX_SI = CommonConstants.LIZIZ;
        Intrinsics.checkNotNullExpressionValue(API_URL_PREFIX_SI, "API_URL_PREFIX_SI");
        C1016710cSI c1016710cSILIZ = C1016680cSF.LIZ(API_URL_PREFIX_SI, z);
        c1016710cSILIZ.LIZ.addInterceptor(new C1903430zWU(uuid));
        c1016710cSILIZ.LIZ.addInterceptor(new PoiConnectMonitorInterceptor());
        return (LifeServiceRateApi) c1016710cSILIZ.LIZIZ().LIZ(LifeServiceRateApi.class);
    }
}
