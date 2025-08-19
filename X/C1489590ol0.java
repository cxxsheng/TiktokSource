package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;

/* renamed from: X.0ol0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1489590ol0 {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(PoiBundle poiBundle) {
        String str;
        if (!SimpleLocationHelper.Companion.isLocationPermissionsGranted()) {
            return GeckoXAdapter.INVALID_BUCKET_ID;
        }
        if (poiBundle != null) {
            str = poiBundle.cityCode;
        } else {
            str = null;
        }
        if (C160M.LIZJ(str)) {
            return ProfileManager.VERSION;
        }
        return "0";
    }
}
