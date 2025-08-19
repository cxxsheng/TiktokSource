package X;

import com.ss.android.ugc.aweme.poi.anchor.PoiAnchorType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16Wv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20831416Wv {
    public static final PoiAnchorType LIZ(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        PoiAnchorType poiAnchorType = PoiAnchorType.Location;
        if (!Intrinsics.areEqual(str, poiAnchorType.getLabel())) {
            PoiAnchorType poiAnchorType2 = PoiAnchorType.Store;
            if (!Intrinsics.areEqual(str, poiAnchorType2.getLabel())) {
                PoiAnchorType poiAnchorType3 = PoiAnchorType.Goods;
                if (!Intrinsics.areEqual(str, poiAnchorType3.getLabel())) {
                    PoiAnchorType poiAnchorType4 = PoiAnchorType.Category;
                    if (!Intrinsics.areEqual(str, poiAnchorType4.getLabel())) {
                        return PoiAnchorType.Other;
                    }
                    return poiAnchorType4;
                }
                return poiAnchorType3;
            }
            return poiAnchorType2;
        }
        return poiAnchorType;
    }
}
