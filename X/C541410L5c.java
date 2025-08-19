package X;

import android.util.LruCache;
import android.view.View;

/* renamed from: X.0L5c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C541410L5c {
    public static final /* synthetic */ int LIZ = 0;

    static {
        new LruCache(50);
    }

    public static void LIZ(View view, boolean z) {
        if (view == null) {
            return;
        }
        if (z) {
            view.animate().alpha(0.3f).setDuration(300L).start();
        } else {
            view.setAlpha(1.0f);
        }
    }
}
