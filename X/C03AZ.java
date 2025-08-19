package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03AZ, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03AZ {
    public static C032V LIZ(Fragment fragment) {
        if (fragment != null && fragment.isAdded()) {
            return (C032V) ViewModelProviders.of(fragment).get(C032V.class);
        }
        return null;
    }

    public static String LIZIZ(Fragment fragment) {
        C032V c032vLIZ = LIZ(fragment);
        if (c032vLIZ != null) {
            String str = c032vLIZ.b;
            c032vLIZ.b = c032vLIZ.a;
            if (str != null) {
                return str;
            }
        }
        return "";
    }

    public static void LIZJ(Fragment fragment, String actionType) {
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        C032V c032vLIZ = LIZ(fragment);
        if (c032vLIZ != null) {
            c032vLIZ.a = actionType;
        }
    }
}
