package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YT3, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YT3 {
    public static C901840ZJj LIZ(Fragment fragment, Boolean bool) {
        if (fragment != null) {
            C901840ZJj c901840ZJj = (C901840ZJj) ViewModelProviders.of(fragment).get(C901840ZJj.class);
            if (!Intrinsics.areEqual(bool, Boolean.TRUE) && !c901840ZJj.a) {
                return null;
            }
            return c901840ZJj;
        }
        return new C901840ZJj();
    }
}
