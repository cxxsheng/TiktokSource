package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0mZG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1405430mZG {
    public static final /* synthetic */ int LIZ = 0;

    public static List LIZ(String str) {
        List listListOf;
        if (str != null) {
            Aweme awemeLIZ = C809602zD.LIZ(str);
            if (awemeLIZ == null) {
                return CollectionsKt__CollectionsKt.emptyList();
            }
            listListOf = CollectionsKt__CollectionsJVMKt.listOf(awemeLIZ);
        } else {
            listListOf = null;
        }
        if (listListOf == null || listListOf.isEmpty()) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return listListOf;
    }
}
