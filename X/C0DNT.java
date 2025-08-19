package X;

import android.view.View;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DNT, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DNT {
    public static WeakReference<View> LIZ;
    public static WeakReference<View> LIZIZ;

    public static void LIZ(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        LIZ = new WeakReference<>(view);
    }
}
