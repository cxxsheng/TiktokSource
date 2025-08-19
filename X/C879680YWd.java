package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0YWd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C879680YWd {
    @JvmStatic
    public static C890440Ypj LIZ(Fragment fragment) {
        if (fragment != null && !fragment.isDetached() && fragment.getActivity() != null) {
            return (C890440Ypj) ViewModelProviders.of(fragment).get(C890440Ypj.class);
        }
        return null;
    }
}
