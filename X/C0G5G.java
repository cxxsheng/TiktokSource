package X;

import com.ss.android.ugc.aweme.profile.model.User;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* renamed from: X.0G5G, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0G5G {
    public static final void LIZIZ(int i, C0G5H<User> c0g5h, C0G5H<User> c0g5h2) {
        if (i == 0) {
            if (c0g5h != null) {
                c0g5h.onLoading();
            }
        } else {
            if (c0g5h2 == null) {
                return;
            }
            c0g5h2.onLoading();
        }
    }

    public static final void LIZ(int i, Throwable th, C0G5H<User> c0g5h, C0G5H<User> c0g5h2) {
        if (i == 0) {
            if (c0g5h != null) {
                c0g5h.onError(th);
            }
        } else {
            if (c0g5h2 == null) {
                return;
            }
            c0g5h2.onError(th);
        }
    }

    public static final void LIZJ(int i, List<? extends User> list, boolean z, C0G5H<User> c0g5h, C0G5H<User> c0g5h2) {
        List<User> mutableList = null;
        if (i == 0) {
            if (c0g5h != null) {
                if (list != null) {
                    mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
                }
                c0g5h.LIZ(mutableList, z);
                return;
            }
            return;
        }
        if (c0g5h2 == null) {
            return;
        }
        if (list != null) {
            mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
        }
        c0g5h2.LIZ(mutableList, z);
    }
}
