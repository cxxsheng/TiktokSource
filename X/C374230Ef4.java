package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QStateViewModel;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* renamed from: X.0Ef4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C374230Ef4 {
    public static final void LIZ(QStateViewModel qStateViewModel, LifecycleOwner lifecycleOwner, PropertyReference1Impl prop1, Function2 action) {
        Intrinsics.checkNotNullParameter(qStateViewModel, "<this>");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(prop1, "prop1");
        Intrinsics.checkNotNullParameter(action, "action");
        qStateViewModel.b.LIZ(lifecycleOwner, Lifecycle.State.RESUMED, prop1, action);
    }

    public static final void LIZIZ(QStateViewModel qStateViewModel, LifecycleOwner lifecycleOwner, PropertyReference1Impl prop1, PropertyReference1Impl prop2, Function3 action) {
        Intrinsics.checkNotNullParameter(qStateViewModel, "<this>");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(prop1, "prop1");
        Intrinsics.checkNotNullParameter(prop2, "prop2");
        Intrinsics.checkNotNullParameter(action, "action");
        qStateViewModel.b.LIZIZ(lifecycleOwner, Lifecycle.State.RESUMED, prop1, prop2, action);
    }
}
