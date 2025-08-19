package X;

import android.content.Context;
import com.bytedance.bpea.cert.token.TokenCert;
import com.ss.android.ugc.aweme.location.model.AVLocationBundle;
import com.ss.android.ugc.aweme.property.EnableUseMCCRegionInfo;
import com.ss.android.ugc.aweme.utils.CreativeSecurityMonitorUtils;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GAI, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1GAI {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(int i) {
        CreativeSecurityMonitorUtils.LIZ(i, "get_city_code");
        if (!C3169014q.LIZ()) {
            return "";
        }
        String currentCityCode = C2268221DjV.LIZ().getLocationService().getCurrentCityCode();
        Intrinsics.checkNotNullExpressionValue(currentCityCode, "getCurrentCityCode(...)");
        return currentCityCode;
    }

    public static String LIZLLL(int i) {
        CreativeSecurityMonitorUtils.LIZ(i, "get_location");
        if (!C3169014q.LIZ()) {
            return null;
        }
        return C2268221DjV.LIZ().getLocationService().getLocationString(LJFF(i));
    }

    public static String LJ(int i) {
        int[] iArr;
        CreativeSecurityMonitorUtils.LIZ(i, "get_region");
        if (!C3169014q.LIZ() || (iArr = (int[]) EnableUseMCCRegionInfo.LIZIZ.getValue()) == null || !ArraysKt___ArraysKt.contains(iArr, i)) {
            return "";
        }
        String region = C2268221DjV.LIZ().getLocationService().getRegion();
        Intrinsics.checkNotNullExpressionValue(region, "getRegion(...)");
        return region;
    }

    public static TokenCert LJFF(int i) {
        if (4 == i) {
            return TokenCert.Companion.with("bpea-poi_tools_record_effect_data");
        }
        if (1 != i && 2 != i) {
            if (8 != i && 9 != i) {
                if (6 == i) {
                    return TokenCert.Companion.with("bpea-tools_template_mv_location");
                }
                return null;
            }
            return TokenCert.Companion.with("bpea-tools_avserviceproxy_get_string_location_cache");
        }
        return TokenCert.Companion.with("bpea-poi_tools_publish_video_data");
    }

    public static AVLocationBundle LIZIZ(int i, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        CreativeSecurityMonitorUtils.LIZ(i, "get_location");
        if (!C3169014q.LIZ()) {
            return null;
        }
        return C2268221DjV.LIZ().getLocationService().getLocation(context, LJFF(i));
    }

    public static void LIZJ(Context context, C1A0U c1a0u) {
        CreativeSecurityMonitorUtils.LIZ(4, "get_location_asyn");
        if (!C3169014q.LIZ()) {
            c1a0u.LIZ(null);
        } else {
            C2268221DjV.LIZ().getLocationService().getLocationAsynchronously(context, c1a0u, LJFF(4));
        }
    }

    public static void LJI(Context context, C1A0X c1a0x) {
        CreativeSecurityMonitorUtils.LIZ(4, "request_permission");
        if (!C3169014q.LIZ()) {
            c1a0x.LIZ();
        } else {
            C2268221DjV.LIZ().getLocationService().requestLocationPermission(context, c1a0x, TokenCert.Companion.with("bpea-poi_tools_record_effect_request_permission"));
        }
    }
}
