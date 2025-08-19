package X;

import android.content.ComponentName;
import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0j3O, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1270350j3O {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(ComponentName componentName, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(componentName, "componentName");
        context.getPackageManager().setComponentEnabledSetting(componentName, 2, 1);
    }

    public static void LIZIZ(ComponentName componentName, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(componentName, "componentName");
        context.getPackageManager().setComponentEnabledSetting(componentName, 1, 1);
    }

    public static boolean LIZJ(ComponentName componentName, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(componentName, "componentName");
        if (context.getPackageManager().getComponentEnabledSetting(componentName) == 1) {
            return true;
        }
        return false;
    }
}
