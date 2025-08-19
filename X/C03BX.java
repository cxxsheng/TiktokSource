package X;

import com.ss.android.ugc.aweme.comment.model.Comment;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03BX, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03BX {
    public static final Map<Integer, Integer> LIZ;

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{1, 10, 224, 228, 305});
        List listListOf2 = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{2, 225, 229, 306});
        linkedHashMap.put(304, 0);
        Iterator it = listListOf.iterator();
        while (it.hasNext()) {
            linkedHashMap.put(Integer.valueOf(((Number) it.next()).intValue()), 1);
        }
        Iterator it2 = listListOf2.iterator();
        while (it2.hasNext()) {
            linkedHashMap.put(Integer.valueOf(((Number) it2.next()).intValue()), 2);
        }
        LIZ = linkedHashMap;
    }

    public static final int LIZ(Comment comment) {
        Intrinsics.checkNotNullParameter(comment, "<this>");
        Integer num = (Integer) ((LinkedHashMap) LIZ).get(Integer.valueOf(comment.getCommentType()));
        if (num != null) {
            return num.intValue();
        }
        return 1;
    }
}
