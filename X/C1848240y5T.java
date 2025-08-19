package X;

import com.ss.android.ugc.aweme.im.sdk.relations.core.active.UserActiveStatusManager;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0y5T, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1848240y5T {
    public static final C1848360y5f LIZ = new Object() { // from class: X.0y5f
    };
    public static volatile C1848240y5T LIZIZ;

    public static boolean LIZ(List list, List list2) {
        if (list == null && list2 == null) {
            return true;
        }
        if (list == null || list2 == null || list.size() != list2.size()) {
            return false;
        }
        return list.containsAll(list2);
    }

    public static void LIZIZ(int i, List list, C1848210y5Q callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        UserActiveStatusManager.LJJI(i, list, callback, 0, 24);
    }
}
