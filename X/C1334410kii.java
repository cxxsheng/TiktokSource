package X;

import android.app.Activity;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.ss.android.ugc.aweme.poi.utils.backtopage.PageStackLifecycle;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kii, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1334410kii {
    public final WeakReference<Activity> LIZ;
    public final WeakReference<Fragment> LIZIZ;
    public String LIZJ;

    public final int hashCode() {
        int iHashCode;
        Fragment fragment;
        Activity activity;
        WeakReference<Activity> weakReference = this.LIZ;
        int iHashCode2 = 0;
        if (weakReference != null && (activity = weakReference.get()) != null) {
            iHashCode = activity.hashCode();
        } else {
            iHashCode = 0;
        }
        int i = iHashCode * 31;
        WeakReference<Fragment> weakReference2 = this.LIZIZ;
        if (weakReference2 != null && (fragment = weakReference2.get()) != null) {
            iHashCode2 = fragment.hashCode();
        }
        return i + iHashCode2;
    }

    public final void LIZ() {
        Activity activity;
        FragmentActivity fragmentActivity;
        FragmentManager supportFragmentManager;
        FragmentTransaction fragmentTransactionBeginTransaction;
        WeakReference<Activity> weakReference = this.LIZ;
        Fragment fragment = null;
        if (weakReference != null) {
            activity = weakReference.get();
        } else {
            activity = null;
        }
        WeakReference<Fragment> weakReference2 = this.LIZIZ;
        if (weakReference2 != null) {
            fragment = weakReference2.get();
        }
        if (activity != null) {
            if (fragment != null) {
                if (fragment instanceof DialogInterfaceOnCancelListenerC1334350kic) {
                    ((DialogInterfaceOnCancelListenerC1334350kic) fragment).dismissAllowingStateLoss();
                    return;
                }
                if (fragment instanceof DialogFragment) {
                    ((DialogFragment) fragment).dismissAllowingStateLoss();
                    return;
                }
                if (!(activity instanceof AppCompatActivity) || (fragmentActivity = (FragmentActivity) activity) == null || (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) == null || (fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction()) == null) {
                    return;
                }
                fragmentTransactionBeginTransaction.remove(fragment);
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                return;
            }
            activity.finish();
            return;
        }
        this.LIZJ = "";
    }

    public final boolean equals(Object obj) {
        Activity activity;
        Fragment fragment;
        Activity activity2;
        if (obj == null || !(obj instanceof C1334410kii)) {
            return false;
        }
        C1334410kii c1334410kii = (C1334410kii) obj;
        WeakReference<Activity> weakReference = c1334410kii.LIZ;
        Fragment fragment2 = null;
        if (weakReference != null) {
            activity = weakReference.get();
        } else {
            activity = null;
        }
        WeakReference<Fragment> weakReference2 = c1334410kii.LIZIZ;
        if (weakReference2 != null) {
            fragment = weakReference2.get();
        } else {
            fragment = null;
        }
        WeakReference<Activity> weakReference3 = this.LIZ;
        if (weakReference3 != null) {
            activity2 = weakReference3.get();
        } else {
            activity2 = null;
        }
        if (!Intrinsics.areEqual(activity, activity2)) {
            return false;
        }
        WeakReference<Fragment> weakReference4 = this.LIZIZ;
        if (weakReference4 != null) {
            fragment2 = weakReference4.get();
        }
        if (!Intrinsics.areEqual(fragment, fragment2)) {
            return false;
        }
        return true;
    }

    public C1334410kii(PageStackLifecycle pageStackLifecycle, Activity activity, Fragment fragment) {
        if (activity != null) {
            this.LIZ = new WeakReference<>(activity);
            this.LIZJ = (String) ((HashMap) pageStackLifecycle.c.getValue()).get(activity.getClass().getName());
        }
        if (fragment != null && activity != null) {
            this.LIZIZ = new WeakReference<>(fragment);
            String str = (String) ((HashMap) pageStackLifecycle.c.getValue()).get(fragment.getClass().getName());
            this.LIZJ = str == null ? "" : str;
        }
    }
}
