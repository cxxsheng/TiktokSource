package X;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.List;

/* renamed from: X.0vBy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1736950vBy {
    public static void LJ() {
        Activity[] activityStack = ActivityStack.getActivityStack();
        int length = activityStack.length;
        while (true) {
            length--;
            if (length >= 0 && !LJI(activityStack[length], false, false) && !C1865790yXm.LJIILIIL(activityStack[length])) {
                activityStack[length].finish();
            } else {
                return;
            }
        }
    }

    public static void LJFF() {
        Activity[] activityStack = ActivityStack.getActivityStack();
        int length = activityStack.length;
        while (true) {
            length--;
            if (length >= 0) {
                if (!C1754270vdu.LIZIZ().LJZL(activityStack[length]) && !C1865790yXm.LJIILIIL(activityStack[length])) {
                    activityStack[length].finish();
                } else {
                    return;
                }
            } else {
                return;
            }
        }
    }

    public static Fragment LIZJ(Activity activity) {
        return C1754270vdu.LIZIZ().LJJJJJ(activity);
    }

    public static boolean LJIIIIZZ(FragmentActivity fragmentActivity) {
        Fragment fragmentLIZIZ = LIZIZ(fragmentActivity);
        if (fragmentLIZIZ != null && fragmentLIZIZ.isVisible()) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static LifecycleOwner LIZ(Context context) {
        if (context instanceof LifecycleOwner) {
            return (LifecycleOwner) context;
        }
        if (context instanceof ContextWrapper) {
            return LIZ(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }

    public static LifecycleOwner LIZLLL(Activity activity) {
        Fragment fragmentLIZJ;
        if (LJI(activity, true, true) && (fragmentLIZJ = LIZJ(activity)) != null) {
            return fragmentLIZJ;
        }
        return LIZ(activity);
    }

    public static boolean LJIIIZ(Activity activity) {
        Fragment fragmentFindFragmentByTag;
        if (activity != null) {
            if (PlatformAbility.LIZIZ.getGlobalPlane().LJ(ZoomUtils.LJII(activity))) {
                return true;
            }
            if ((activity instanceof FragmentActivity) && (fragmentFindFragmentByTag = ((FragmentActivity) activity).getSupportFragmentManager().findFragmentByTag("message_fragment5_real")) != null && C1754270vdu.LJI().LJIIZILJ(fragmentFindFragmentByTag)) {
                return fragmentFindFragmentByTag.isVisible();
            }
            return false;
        }
        return false;
    }

    public static Fragment LIZIZ(FragmentActivity fragmentActivity) {
        Fragment fragmentLIZ;
        if (fragmentActivity != null && !C1754270vdu.LIZIZ().LJJZZIII(fragmentActivity)) {
            List<Fragment> fragments = fragmentActivity.getSupportFragmentManager().getFragments();
            if (!fragments.isEmpty()) {
                Fragment fragment = fragments.get(0);
                if (fragment.isAdded() && !fragment.getChildFragmentManager().getFragments().isEmpty()) {
                    C1865850yXs c1865850yXsA1 = PlatformAbility.LIZIZ.getAwemeMain().a1(fragment.getChildFragmentManager().getFragments().get(0));
                    if (c1865850yXsA1 != null && (fragmentLIZ = c1865850yXsA1.LIZ()) != null) {
                        if (C1754270vdu.LJI().LJIJI(fragmentLIZ)) {
                            return fragmentLIZ;
                        }
                        if (C1754270vdu.LJI().LJIIL(fragmentLIZ)) {
                            return fragmentLIZ.getParentFragmentManager().findFragmentByTag("message_fragment3_real");
                        }
                        if (C1754270vdu.LJI().LJJ(fragmentLIZ)) {
                            return fragmentLIZ.getChildFragmentManager().findFragmentByTag("message_fragment3_real_pad_mode");
                        }
                        return null;
                    }
                    return null;
                }
                return null;
            }
            return null;
        }
        return null;
    }

    public static boolean LJII(Activity activity, boolean z) {
        return C1754270vdu.LIZIZ().LLIILZL(activity, z);
    }

    public static boolean LJI(Activity activity, boolean z, boolean z2) {
        return C1754270vdu.LIZIZ().LJLJJL(activity, z, z2);
    }
}
