package X;

import android.app.Activity;
import com.ss.android.ugc.tools.utils.KeyboardMonitor;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GX6, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GX6 {
    public static KeyboardMonitor LIZ(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return new KeyboardMonitor(activity);
    }
}
