package X;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AbW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2186831AbW {
    public static Context LIZ;

    public static boolean LIZ() {
        String packageName;
        Context context = LIZ;
        if (context != null) {
            packageName = context.getPackageName();
        } else {
            packageName = null;
        }
        return Intrinsics.areEqual(packageName, "com.bytedance.ies.clonex");
    }
}
