package X;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import java.lang.ref.WeakReference;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gZX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1174960gZX {
    @JvmStatic
    public static C1180540giX LIZIZ() {
        Activity activity;
        WeakReference<Activity> weakReferenceQ = C1IUN.LIZJ.Q();
        if (weakReferenceQ == null || (activity = weakReferenceQ.get()) == null || !(activity instanceof FragmentActivity)) {
            return null;
        }
        return LIZ((FragmentActivity) activity);
    }

    @JvmStatic
    public static C1180540giX LIZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return (C1180540giX) ViewModelProviders.of(activity).get(C1180540giX.class);
    }
}
