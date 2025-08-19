package X;

import android.content.Context;
import android.content.ContextWrapper;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.141f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C202396141f {
    public final Context LIZ;
    public final LifecycleOwner LIZIZ;
    public final AnonymousClass1422 LIZJ;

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

    public C202396141f(FragmentActivity ctx, Fragment lifecycleOwner, AnonymousClass1417 containerAbility) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(containerAbility, "containerAbility");
        this.LIZ = ctx;
        this.LIZIZ = lifecycleOwner;
        this.LIZJ = containerAbility;
    }
}
