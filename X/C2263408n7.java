package X;

import com.ss.android.ugc.aweme.poi.ui.PoiSkinMode;

/* renamed from: X.08n7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2263408n7 {
    public static final PoiSkinMode LIZ(int i) {
        PoiSkinMode poiSkinMode = PoiSkinMode.FORCE_WHITE;
        if (i != poiSkinMode.getMode()) {
            PoiSkinMode poiSkinMode2 = PoiSkinMode.FORCE_NIGHT;
            if (i != poiSkinMode2.getMode()) {
                return PoiSkinMode.AUTO_SKIN;
            }
            return poiSkinMode2;
        }
        return poiSkinMode;
    }
}
