package X;

import Y.ARunnableS0S0310100_27;
import android.view.View;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0ipJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1261620ipJ {
    public final Map<Integer, Boolean> LIZ = new ConcurrentHashMap();

    public final boolean LIZJ(Fragment fragment) {
        if (fragment == null) {
            return false;
        }
        int iHashCode = fragment.hashCode();
        Boolean bool = (Boolean) ((ConcurrentHashMap) this.LIZ).get(Integer.valueOf(iHashCode));
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public final void LIZ(Fragment fragment) {
        if (C1261570ipE.LIZIZ() && LIZJ(fragment)) {
            ((ConcurrentHashMap) this.LIZ).put(Integer.valueOf(fragment.hashCode()), Boolean.FALSE);
            LIZLLL(fragment, false);
            Iterator<Fragment> it = fragment.getChildFragmentManager().getFragments().iterator();
            while (it.hasNext()) {
                LIZ(it.next());
            }
        }
    }

    public final void LIZIZ(Fragment fragment) {
        View view;
        if (C1261570ipE.LIZIZ()) {
            Fragment parentFragment = fragment.getParentFragment();
            if ((parentFragment == null || LIZJ(parentFragment)) && fragment.isResumed() && !fragment.isHidden() && fragment.getUserVisibleHint() && (view = fragment.getView()) != null && view.getVisibility() == 0 && !LIZJ(fragment)) {
                ((ConcurrentHashMap) this.LIZ).put(Integer.valueOf(fragment.hashCode()), Boolean.TRUE);
                LIZLLL(fragment, true);
                Iterator<Fragment> it = fragment.getChildFragmentManager().getFragments().iterator();
                while (it.hasNext()) {
                    LIZIZ(it.next());
                }
            }
        }
    }

    public static void LIZLLL(Fragment fragment, boolean z) {
        C1261230iog.LIZ();
        if (!(fragment instanceof DialogFragment) && C1261570ipE.LIZIZ() && C1261510ip8.LIZLLL) {
            C440490H8y.LIZJ().post(new ARunnableS0S0310100_27(System.currentTimeMillis(), new WeakReference(fragment), z, 3));
        }
    }
}
