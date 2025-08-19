package X;

import android.content.Context;
import android.content.ContextWrapper;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.112J, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C112J {
    public static final C112K LIZJ = new C112K();
    public final Context LIZ;
    public final LifecycleOwner LIZIZ;

    public final Context LIZLLL() {
        Context applicationContext = this.LIZ.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        return applicationContext;
    }

    public final Fragment LJ() {
        LifecycleOwner lifecycleOwner = this.LIZIZ;
        if (lifecycleOwner instanceof Fragment) {
            return (Fragment) lifecycleOwner;
        }
        return null;
    }

    public final FragmentActivity LIZJ() {
        FragmentActivity activity;
        FragmentActivity fragmentActivity;
        LifecycleOwner lifecycleOwner = this.LIZIZ;
        if (!(lifecycleOwner instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) lifecycleOwner) == null) {
            Fragment fragmentLJ = LJ();
            if (fragmentLJ == null || (activity = fragmentLJ.getActivity()) == null) {
                return LIZ(this.LIZ);
            }
            return activity;
        }
        return fragmentActivity;
    }

    public C112J(C112I c112i) {
        this.LIZ = c112i.LIZ;
        this.LIZIZ = c112i.LIZIZ;
    }

    public static FragmentActivity LIZ(Context context) {
        ContextWrapper contextWrapper;
        Context baseContext;
        if (context instanceof FragmentActivity) {
            return (FragmentActivity) context;
        }
        if (!(context instanceof ContextWrapper) || (contextWrapper = (ContextWrapper) context) == null || (baseContext = contextWrapper.getBaseContext()) == null) {
            return null;
        }
        return LIZ(baseContext);
    }

    @JvmStatic
    public static final C112J LIZIZ(Context context, LifecycleOwner owner) {
        C112K c112k = LIZJ;
        c112k.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(owner, "owner");
        return C112K.LIZ(c112k, context, owner);
    }
}
