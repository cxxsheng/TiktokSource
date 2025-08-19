package X;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import java.lang.ref.WeakReference;

/* renamed from: X.0KWa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C522930KWa {
    public static final /* synthetic */ int LIZ = 0;

    public static Activity LIZ(WeakReference weakReference) {
        if (weakReference == null) {
            return null;
        }
        for (Context baseContext = (Context) weakReference.get(); baseContext != null; baseContext = ((ContextWrapper) baseContext).getBaseContext()) {
            if (baseContext instanceof Activity) {
                return (Activity) baseContext;
            }
            if (!(baseContext instanceof ContextWrapper)) {
                break;
            }
        }
        return null;
    }
}
