package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.ViewModelProviders;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0V3o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C795810V3o {
    public static MediatorLiveData LIZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return ((C0V5L) ViewModelProviders.of(activity).get(C0V5L.class)).b;
    }

    public static MediatorLiveData LIZIZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return ((C0V5L) ViewModelProviders.of(activity).get(C0V5L.class)).a;
    }
}
