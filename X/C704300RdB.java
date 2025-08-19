package X;

import android.app.Application;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RdB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C704300RdB {
    public static C0R5O LIZ;
    public static Application LIZIZ;

    public static Application LIZIZ() {
        Application application = LIZIZ;
        if (application != null) {
            return application;
        }
        Intrinsics.throwUninitializedPropertyAccessException("applicationContext");
        return null;
    }

    public static C0R5O LIZJ() {
        C0R5O c0r5o = LIZ;
        if (c0r5o != null) {
            return c0r5o;
        }
        Intrinsics.throwUninitializedPropertyAccessException("context");
        return null;
    }

    public static void LIZ(Application application) {
        Intrinsics.checkNotNullParameter(application, "application");
        LIZIZ = application;
    }
}
