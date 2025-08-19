package X;

import com.ss.android.ugc.aweme.feed.bean.FamiliarFeed;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.List;

/* renamed from: X.0341, reason: invalid class name */
/* loaded from: classes12.dex */
public final class AnonymousClass0341 {
    public static final boolean LIZIZ(FamiliarFeed familiarFeed) {
        String strLIZIZ;
        AnonymousClass0340 anonymousClass0340LJJLIIJ;
        if (familiarFeed != null && (anonymousClass0340LJJLIIJ = familiarFeed.LJJLIIJ()) != null) {
            strLIZIZ = anonymousClass0340LJJLIIJ.LIZIZ();
        } else {
            strLIZIZ = null;
        }
        return StringExtKt.isNotNullOrEmpty(strLIZIZ);
    }

    public static final int LIZ(FamiliarFeed familiarFeed, String str) {
        AnonymousClass0340 anonymousClass0340LJJLIIJ;
        List<String> listLIZ;
        if (LIZIZ(familiarFeed) && familiarFeed != null && (anonymousClass0340LJJLIIJ = familiarFeed.LJJLIIJ()) != null && (listLIZ = anonymousClass0340LJJLIIJ.LIZ()) != null && listLIZ.contains(str)) {
            return 0;
        }
        return 8;
    }
}
