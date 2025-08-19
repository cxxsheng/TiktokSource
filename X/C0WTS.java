package X;

import android.graphics.Rect;
import android.view.View;

/* renamed from: X.0WTS, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WTS {
    public static final boolean LIZ(View view) {
        if (view.isShown() && view.getGlobalVisibleRect(new Rect())) {
            return true;
        }
        return false;
    }
}
