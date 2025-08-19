package X;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VpG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C813710VpG {
    public static final AtomicBoolean LIZ = new AtomicBoolean(false);

    @JvmStatic
    public static final void LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (LIZ.getAndSet(true)) {
            return;
        }
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type android.app.Application");
        ((Application) applicationContext).registerActivityLifecycleCallbacks(new C813730VpI() { // from class: X.0VpH
            @Override // X.C813730VpI, android.app.Application.ActivityLifecycleCallbacks
            public void onActivityCreated(Activity activity, Bundle bundle) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                C2273171DrU.LIZIZ(activity);
            }
        });
    }
}
