package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.04Zw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1162504Zw {
    public static C1677950teo LIZ(LifecycleOwner lifecycleOwner) {
        FragmentActivity fragmentActivity;
        Fragment fragment;
        C1677950teo c1677950teo;
        try {
            if ((lifecycleOwner instanceof Fragment) && (fragment = (Fragment) lifecycleOwner) != null && (c1677950teo = (C1677950teo) ViewModelProviders.of(fragment).get(C1677950teo.class)) != null) {
                return c1677950teo;
            }
            if (!(lifecycleOwner instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) lifecycleOwner) == null) {
                return null;
            }
            return (C1677950teo) ViewModelProviders.of(fragmentActivity).get(C1677950teo.class);
        } catch (IllegalStateException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fa.fri2.car.vie1.sto28", "gvmod", "java/lang/IllegalStateException", ProfileManager.VERSION);
            return null;
        }
    }
}
