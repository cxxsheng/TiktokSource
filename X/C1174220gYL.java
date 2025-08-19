package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0gYL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1174220gYL {
    @JvmStatic
    public static C1174530gYq LIZ(Fragment fragment) {
        if (fragment != null && !fragment.isDetached() && fragment.getActivity() != null) {
            return (C1174530gYq) ViewModelProviders.of(fragment).get(C1174530gYq.class);
        }
        return null;
    }
}
