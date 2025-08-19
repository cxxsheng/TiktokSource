package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.search.SearchAnchorInfo;
import com.ss.android.ugc.aweme.feed.model.search.SearchAnchorStruct;
import com.ss.android.ugc.aweme.feed.model.search.SearchExtraStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Y1E, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Y1E {
    public static boolean LIZ(Aweme aweme) {
        String anchorType;
        SearchExtraStruct searchExtraStruct;
        SearchAnchorStruct searchAnchorStruct;
        SearchAnchorInfo anchorInfo;
        SearchAnchorStruct searchAnchorStruct2;
        SearchExtraStruct searchExtraStruct2 = aweme.getSearchExtraStruct();
        if (searchExtraStruct2 != null && (searchAnchorStruct2 = searchExtraStruct2.getSearchAnchorStruct()) != null) {
            anchorType = searchAnchorStruct2.getAnchorType();
        } else {
            anchorType = null;
        }
        if (!Intrinsics.areEqual(anchorType, "aweme_poi_anchor") || (searchExtraStruct = aweme.getSearchExtraStruct()) == null || (searchAnchorStruct = searchExtraStruct.getSearchAnchorStruct()) == null || (anchorInfo = searchAnchorStruct.getAnchorInfo()) == null || anchorInfo.getSearchStyle() != 0 || !C0Y1D.LIZ) {
            return false;
        }
        return true;
    }
}
