package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.ViewModelProviders;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BE8, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BE8 {
    public static MediatorLiveData LIZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return ((C0BEA) ViewModelProviders.of(activity).get(C0BEA.class)).c;
    }
}
