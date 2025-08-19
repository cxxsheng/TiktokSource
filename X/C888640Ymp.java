package X;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import java.lang.ref.WeakReference;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ymp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C888640Ymp {
    @JvmStatic
    public static C0ZDW LIZIZ() {
        Activity activity;
        WeakReference<Activity> weakReferenceQ = C1IUN.LIZJ.Q();
        if (weakReferenceQ == null || (activity = weakReferenceQ.get()) == null || !(activity instanceof FragmentActivity)) {
            return null;
        }
        return LIZ((FragmentActivity) activity);
    }

    @JvmStatic
    public static C0ZDW LIZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return (C0ZDW) ViewModelProviders.of(activity).get(C0ZDW.class);
    }
}
