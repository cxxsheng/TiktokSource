package X;

import android.app.Application;
import android.content.Context;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0M9X, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0M9X {
    public static Function0<? extends Application> LIZ;
    public static C0I35 LIZIZ;
    public static C568030M9m LIZJ;

    public static C0I35 LIZIZ() {
        C0I35 c0i35 = LIZIZ;
        if (c0i35 == null) {
            return new C0I35() { // from class: X.0M9Y
                @Override // X.C0I35
                public final void LIZ(Throwable e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                }

                @Override // X.C0I35
                public final void d(String msg) {
                    Intrinsics.checkNotNullParameter(msg, "msg");
                }

                @Override // X.C0I35
                public final void e(String msg) {
                    Intrinsics.checkNotNullParameter(msg, "msg");
                }

                @Override // X.C0I35
                public final void i(String msg) {
                    Intrinsics.checkNotNullParameter(msg, "msg");
                }
            };
        }
        return c0i35;
    }

    public static Context LIZ() {
        Application applicationInvoke;
        Context applicationContext;
        Function0<? extends Application> function0 = LIZ;
        if (function0 != null && (applicationInvoke = function0.invoke()) != null && (applicationContext = applicationInvoke.getApplicationContext()) != null) {
            return applicationContext;
        }
        throw new RuntimeException("AlbumKit error, appContext cannot be null!");
    }
}
