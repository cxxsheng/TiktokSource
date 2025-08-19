package X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Brm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C305670Brm {
    @JvmStatic
    public static C0VB8 LIZ(Context context) {
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(context, "context");
        if (!(context instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) context) == null) {
            return null;
        }
        return (C0VB8) ViewModelProviders.of(fragmentActivity).get(C0VB8.class);
    }
}
