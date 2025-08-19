package X;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;

/* renamed from: X.0z5X, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1886720z5X {
    public static final Activity LIZ(Context context) {
        if (context == null || !(context instanceof ContextWrapper)) {
            return null;
        }
        if (context instanceof Activity) {
            return (Activity) context;
        }
        return LIZ(((ContextWrapper) context).getBaseContext());
    }
}
