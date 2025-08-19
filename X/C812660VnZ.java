package X;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.ContextThemeWrapper;
import androidx.fragment.app.FragmentActivity;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VnZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C812660VnZ {
    public static final FragmentActivity LIZ(Context context) {
        Context baseContext;
        ContextWrapper contextWrapper;
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(context, "context");
        if (!(context instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) context) == null) {
            if ((context instanceof ContextThemeWrapper) && (contextWrapper = (ContextWrapper) context) != null) {
                baseContext = contextWrapper.getBaseContext();
            } else {
                baseContext = null;
            }
            if (!(baseContext instanceof FragmentActivity)) {
                return null;
            }
            return (FragmentActivity) baseContext;
        }
        return fragmentActivity;
    }
}
