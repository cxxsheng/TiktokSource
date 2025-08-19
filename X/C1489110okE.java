package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.poi.model.PoiExtJsonStruct;
import com.ss.android.ugc.aweme.poi.model.PoiItemAnchorInfo;
import com.ss.android.ugc.aweme.poi.model.PoiItemExtStruct;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0okE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1489110okE {
    public static final boolean LIZ(Aweme aweme) {
        PoiExtJsonStruct poiExtJsonStruct;
        PoiItemExtStruct poiItemExtStruct;
        PoiItemAnchorInfo poiItemAnchorInfo;
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        PoiStruct poiStruct = aweme.getPoiStruct();
        if (poiStruct == null || (poiExtJsonStruct = poiStruct.poiJsonStruct) == null || (poiItemExtStruct = poiExtJsonStruct.getPoiItemExtStruct()) == null || (poiItemAnchorInfo = poiItemExtStruct.getPoiItemAnchorInfo()) == null || !poiItemAnchorInfo.getHasMpSpu()) {
            return false;
        }
        return true;
    }

    public static final boolean LIZIZ(Aweme aweme) {
        PoiExtJsonStruct poiExtJsonStruct;
        PoiItemExtStruct poiItemExtStruct;
        PoiItemAnchorInfo poiItemAnchorInfo;
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        PoiStruct poiAnchorStructV2 = aweme.getPoiAnchorStructV2();
        if (poiAnchorStructV2 == null || (poiExtJsonStruct = poiAnchorStructV2.poiJsonStruct) == null || (poiItemExtStruct = poiExtJsonStruct.getPoiItemExtStruct()) == null || (poiItemAnchorInfo = poiItemExtStruct.getPoiItemAnchorInfo()) == null || !poiItemAnchorInfo.getHasMpSpu()) {
            return false;
        }
        return true;
    }
}
