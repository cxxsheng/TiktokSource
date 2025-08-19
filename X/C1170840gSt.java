package X;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import java.lang.ref.WeakReference;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gSt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1170840gSt {
    @JvmStatic
    public static C1175910gb4 LIZ() {
        Activity activity;
        WeakReference<Activity> weakReferenceQ = C1IUN.LIZJ.Q();
        if (weakReferenceQ == null || (activity = weakReferenceQ.get()) == null || !(activity instanceof FragmentActivity)) {
            return null;
        }
        FragmentActivity activity2 = (FragmentActivity) activity;
        Intrinsics.checkNotNullParameter(activity2, "activity");
        return (C1175910gb4) ViewModelProviders.of(activity2).get(C1175910gb4.class);
    }
}
