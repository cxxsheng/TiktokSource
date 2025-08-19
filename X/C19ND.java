package X;

import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.feed.recommend.util.XiGuaDiversionCacheHelper;
import com.ss.android.ugc.aweme.feed.recommend.util.XiGuaDiversionHelper;
import com.ss.android.ugc.aweme.feed.recommend.util.XiGuaMiddleRelativeVideoHelper;
import com.ss.ugc.aweme.RelatedVideoStruct;
import com.ss.ugc.aweme.XiguaRelatedBarStruct;
import kotlin.Triple;

/* renamed from: X.19ND, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19ND {
    public static Keva LIZIZ() {
        return XiGuaMiddleRelativeVideoHelper.LIZLLL.getValue();
    }

    public static Triple LIZ(RelatedVideoStruct relatedVideoStruct, XiguaRelatedBarStruct xiguaRelatedBarStruct) {
        boolean z;
        boolean zLIZJ;
        boolean zLIZJ2 = XiGuaDiversionCacheHelper.LIZJ();
        boolean z2 = false;
        if (XiGuaDiversionCacheHelper.LIZ()) {
            z = zLIZJ2;
        } else {
            z = LIZIZ().getBoolean("xg_native_lv_diversion_checked", false);
        }
        if (z) {
            zLIZJ = XiGuaDiversionHelper.LIZJ(relatedVideoStruct, xiguaRelatedBarStruct);
            if (zLIZJ) {
            }
            return new Triple(Boolean.valueOf(z2), Boolean.valueOf(zLIZJ), Boolean.valueOf(zLIZJ2));
        }
        zLIZJ = false;
        z2 = true;
        return new Triple(Boolean.valueOf(z2), Boolean.valueOf(zLIZJ), Boolean.valueOf(zLIZJ2));
    }
}
