package X;

import android.content.Context;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SYK, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SYK {
    public static Context LIZ() {
        Context context = C0SYL.LIZ;
        if (context != null) {
            return context;
        }
        Intrinsics.throwUninitializedPropertyAccessException("application");
        return null;
    }

    @JvmStatic
    public static void LIZIZ(Context application) {
        Intrinsics.checkNotNullParameter(application, "application");
        C0SYL.LIZ = application;
    }
}
