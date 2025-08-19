package X;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;

/* renamed from: X.0W7e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C822230W7e {
    public static final Activity LIZ(View view) {
        if (view == null) {
            return null;
        }
        Context context = view.getContext();
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (!(context instanceof ContextWrapper)) {
            return null;
        }
        Context baseContext = ((ContextWrapper) context).getBaseContext();
        if (!(baseContext instanceof Activity)) {
            return null;
        }
        return (Activity) baseContext;
    }
}
