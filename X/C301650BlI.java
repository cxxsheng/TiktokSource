package X;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;

/* renamed from: X.0BlI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C301650BlI {
    public static final C301650BlI LIZ = new C301650BlI();

    public static Activity LIZ(Context context) {
        while (context != null) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
            if (context instanceof ContextWrapper) {
                context = ((ContextWrapper) context).getBaseContext();
            } else {
                return null;
            }
        }
        return null;
    }
}
