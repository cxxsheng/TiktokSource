package X;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Lwr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C563620Lwr {
    public static Context LIZ;
    public static int LIZIZ = 1;

    public static Context LIZ() {
        Context context = LIZ;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appContext");
            return null;
        }
        return context;
    }
}
