package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dFl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1047380dFl {
    @JvmStatic
    public static C1055180dSL LIZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return (C1055180dSL) ViewModelProviders.of(activity).get("CommentInputContentViewModel", C1055180dSL.class);
    }
}
