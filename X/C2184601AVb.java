package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import kotlin.jvm.JvmStatic;

/* renamed from: X.1AVb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2184601AVb {
    @JvmStatic
    public static C2184721AVn LIZ(Fragment fragment) {
        if (fragment == null) {
            return null;
        }
        return (C2184721AVn) ViewModelProviders.of(fragment).get("GoldInteractionCommentViewModel", C2184721AVn.class);
    }
}
