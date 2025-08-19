package X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XUD, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XUD {
    public static final <VM extends ViewModel> VM LIZ(Context context, Class<VM> vmClass) {
        Intrinsics.checkNotNullParameter(vmClass, "vmClass");
        if (context == null || !(context instanceof FragmentActivity)) {
            return null;
        }
        return (VM) ViewModelProviders.of((FragmentActivity) context).get(vmClass);
    }
}
