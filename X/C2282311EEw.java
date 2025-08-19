package X;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;

/* renamed from: X.1EEw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2282311EEw {
    public static final /* synthetic */ int LIZ = 0;

    public static Activity LIZ(Context context) {
        if (context == null) {
            return null;
        }
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (!(context instanceof ContextWrapper)) {
            return null;
        }
        return LIZ(((ContextWrapper) context).getBaseContext());
    }
}
