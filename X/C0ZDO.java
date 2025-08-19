package X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;

/* renamed from: X.0ZDO, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0ZDO {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(Context context) {
        FragmentActivity fragmentActivity;
        if (context instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) context;
        } else {
            fragmentActivity = null;
        }
        if (fragmentActivity == null) {
            return false;
        }
        AbstractC1177540gdh abstractC1177540gdhAl1 = C0ZIJ.LIZIZ(fragmentActivity).al1();
        if (abstractC1177540gdhAl1 == null) {
            C0Z8X.LIZ(null);
        } else if (abstractC1177540gdhAl1.G10()) {
            return true;
        }
        return false;
    }
}
