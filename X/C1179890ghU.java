package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ghU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1179890ghU {
    public static C1179880ghT LIZ(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        return (C1179880ghT) ViewModelProviders.of(fragment).get(C1179880ghT.class);
    }
}
