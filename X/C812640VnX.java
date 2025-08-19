package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VnX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C812640VnX {
    public static C812650VnY LIZ(FragmentActivity fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        return (C812650VnY) ViewModelProviders.of(fragment).get(C812650VnY.class);
    }
}
