package X;

import android.app.Activity;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0i90, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1235390i90 {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(Activity activity) {
        if (activity != null) {
            String hexString = Integer.toHexString(System.identityHashCode(activity));
            Intrinsics.checkExpressionValueIsNotNull(hexString, "Integer.toHexString(System.identityHashCode(page))");
            return hexString;
        }
        return "no_found_page";
    }

    public static Pair LIZIZ(Function0 function0) {
        return new Pair(function0.invoke(), Long.valueOf((System.nanoTime() - System.nanoTime()) / 1000));
    }
}
