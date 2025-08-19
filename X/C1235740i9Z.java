package X;

import android.app.Activity;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0i9Z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1235740i9Z {
    public static final C1235750i9a LIZ(Activity activity) {
        String name = activity.getClass().getName();
        Intrinsics.checkExpressionValueIsNotNull(name, "page.javaClass.name");
        return new C1235750i9a(name, C1235390i90.LIZ(activity), new WeakReference(activity));
    }
}
