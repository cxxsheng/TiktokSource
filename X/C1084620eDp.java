package X;

import android.app.Activity;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eDp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1084620eDp {
    @JvmStatic
    public static final boolean LIZ(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (activity.getResources().getConfiguration().orientation == 2) {
            return true;
        }
        return false;
    }
}
