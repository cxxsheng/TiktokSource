package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* renamed from: X.0qn2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1567730qn2 {
    public static boolean LIZIZ(String str) {
        return CollectionsKt___CollectionsKt.contains(C1567820qnB.g, str);
    }

    public static C1567820qnB LIZ(Fragment fragment) {
        ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(fragment, null, true);
        if (viewModelProviderLIZ == null) {
            return null;
        }
        return (C1567820qnB) viewModelProviderLIZ.get(C1567820qnB.class);
    }
}
