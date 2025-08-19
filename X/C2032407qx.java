package X;

import com.ss.android.ugc.aweme.profile.model.User;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07qx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2032407qx {
    public static final boolean LIZ(List<User> list, List<User> list2) {
        if (list2 != null && list != null) {
            if (list2.size() != list.size()) {
                return true;
            }
            int size = list2.size();
            for (int i = 0; i < size; i++) {
                if (!Intrinsics.areEqual(list2.get(i).getUid(), list.get(i).getUid())) {
                    return true;
                }
            }
        }
        return false;
    }
}
