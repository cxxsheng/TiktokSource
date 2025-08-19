package X;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import java.lang.ref.WeakReference;

/* renamed from: X.0KwS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C537890KwS {
    public static Activity LIZ(WeakReference<Context> weakReference) {
        if (weakReference == null) {
            return null;
        }
        for (Context baseContext = weakReference.get(); baseContext != null; baseContext = ((ContextWrapper) baseContext).getBaseContext()) {
            if (baseContext instanceof Activity) {
                return (Activity) baseContext;
            }
            if (!(baseContext instanceof ContextWrapper)) {
                break;
            }
        }
        return null;
    }

    public static Context LIZIZ(Context context) {
        while (context != null) {
            if (context instanceof Activity) {
                return context;
            }
            if (context instanceof ContextWrapper) {
                context = ((ContextWrapper) context).getBaseContext();
            } else {
                return context;
            }
        }
        return null;
    }

    public static Context LIZJ(WeakReference<Context> weakReference) {
        if (weakReference == null) {
            return null;
        }
        for (Context baseContext = weakReference.get(); baseContext != null; baseContext = ((ContextWrapper) baseContext).getBaseContext()) {
            if (baseContext instanceof Activity) {
                return baseContext;
            }
            if (!(baseContext instanceof ContextWrapper)) {
                return baseContext;
            }
        }
        return null;
    }
}
