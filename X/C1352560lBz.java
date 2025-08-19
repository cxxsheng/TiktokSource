package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lBz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1352560lBz {
    public static C1354570lFE LIZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return (C1354570lFE) ViewModelProviders.of(activity).get(C1354570lFE.class);
    }
}
