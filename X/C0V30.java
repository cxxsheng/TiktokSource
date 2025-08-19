package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.ViewModelProviders;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0V30, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0V30 {
    public static MediatorLiveData LIZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return ((C0V5P) ViewModelProviders.of(activity).get(C0V5P.class)).a;
    }

    public static MediatorLiveData LIZIZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return ((C0V5P) ViewModelProviders.of(activity).get(C0V5P.class)).b;
    }
}
