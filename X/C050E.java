package X;

import android.app.Activity;
import java.lang.ref.WeakReference;

/* renamed from: X.050E, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C050E {
    public static WeakReference<Activity> LIZ;

    public static Activity LIZ() {
        WeakReference<Activity> weakReference = LIZ;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }
}
