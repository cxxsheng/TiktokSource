package X;

import android.app.Activity;
import android.content.Context;
import io.reactivex.disposables.Disposable;

/* renamed from: X.1AjI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2191651AjI {
    public static Disposable LIZ;

    public static boolean LIZ(Context context) {
        Activity activity;
        boolean z = context instanceof Activity;
        if (z) {
            Activity activity2 = (Activity) context;
            if (activity2 != null && activity2.isFinishing()) {
                return true;
            }
            if (z && (activity = (Activity) context) != null && activity.isDestroyed()) {
                return true;
            }
            return false;
        }
        return false;
    }
}
