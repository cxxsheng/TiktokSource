package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* renamed from: X.0l1r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1346280l1r {
    public static boolean LIZ(Aweme aweme) {
        List<ImageUrlStruct> list;
        List<ImageUrlStruct> list2;
        ImageUrlStruct imageUrlStruct;
        if (C21629519e6.LJJJLL(aweme) || (aweme != null && aweme.getAwemeType() == 68 && (list = aweme.images) != null && list.size() == 1 && (list2 = aweme.images) != null && (imageUrlStruct = (ImageUrlStruct) CollectionsKt___CollectionsKt.firstOrNull((List) list2)) != null && imageUrlStruct.clipType == 5)) {
            return true;
        }
        return false;
    }
}
