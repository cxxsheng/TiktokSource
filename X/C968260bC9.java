package X;

import com.bytedance.pia.core.misc.LRUCache;
import com.ss.android.ugc.aweme.comment.model.RelatedSearchViewStruct;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bC9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C968260bC9 {
    public static final List<C968250bC8> LIZ = new ArrayList();
    public static final List<C968250bC8> LIZIZ = new ArrayList();
    public static final LRUCache<String, RelatedSearchViewStruct> LIZJ = new LRUCache<>(58);

    public static boolean LIZIZ(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        List<C968250bC8> list = LIZ;
        if ((list instanceof Collection) && ((ArrayList) list).isEmpty()) {
            return false;
        }
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(((C968250bC8) it.next()).LIZJ, str)) {
                return true;
            }
        }
        return false;
    }

    public static boolean LIZ(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        List<C968250bC8> list = LIZIZ;
        if ((list instanceof Collection) && ((ArrayList) list).isEmpty()) {
            return false;
        }
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            C968250bC8 c968250bC8 = (C968250bC8) it.next();
            if (Intrinsics.areEqual(c968250bC8.LIZJ, str) && !Intrinsics.areEqual(c968250bC8.LIZLLL, "comment_related_search")) {
                return true;
            }
        }
        return false;
    }
}
