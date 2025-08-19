package X;

import com.ss.android.ugc.aweme.poi.ui.PoiLoadingMode;

/* renamed from: X.08n6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2263308n6 {
    public static final PoiLoadingMode LIZ(int i) {
        PoiLoadingMode poiLoadingMode = PoiLoadingMode.LOCAL_LIFE_LOAD_MORE;
        if (i != poiLoadingMode.getMode()) {
            PoiLoadingMode poiLoadingMode2 = PoiLoadingMode.LOCAL_LIFE_FULL_SCREEN;
            if (i != poiLoadingMode2.getMode()) {
                return PoiLoadingMode.FORCE_DOUBLE_BALL;
            }
            return poiLoadingMode2;
        }
        return poiLoadingMode;
    }
}
