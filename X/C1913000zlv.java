package X;

import android.view.View;

/* renamed from: X.0zlv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1913000zlv {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(View view) {
        boolean z;
        boolean z2;
        if (view == null) {
            return false;
        }
        if (!view.canScrollVertically(-1) && !view.canScrollVertically(1)) {
            z = false;
        } else {
            z = true;
        }
        if (!view.canScrollHorizontally(-1) && !view.canScrollHorizontally(1)) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (!z && !z2) {
            return false;
        }
        return true;
    }
}
