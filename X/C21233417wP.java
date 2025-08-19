package X;

import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.bytedance.android.live.core.utils.rxutils.rxlifecycle.LifecycleEvent;
import io.reactivex.Observable;
import io.reactivex.subjects.BehaviorSubject;

/* renamed from: X.17wP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21233417wP<V> {
    public final Observable<V> LIZ;

    public C21233417wP(BehaviorSubject behaviorSubject) {
        this.LIZ = behaviorSubject;
    }

    public static C21233417wP<LifecycleEvent> LIZ(FragmentManager fragmentManager) {
        C1EAW c1eaw = (C1EAW) fragmentManager.findFragmentByTag("_LIVE_LIFECYCLE_BINDING_FRAGMENT_");
        if (c1eaw == null) {
            c1eaw = new C1EAW();
            FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
            fragmentTransactionBeginTransaction.add(c1eaw, "_LIVE_LIFECYCLE_BINDING_FRAGMENT_");
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        } else if (c1eaw.isDetached()) {
            FragmentTransaction fragmentTransactionBeginTransaction2 = fragmentManager.beginTransaction();
            fragmentTransactionBeginTransaction2.attach(c1eaw);
            fragmentTransactionBeginTransaction2.commitAllowingStateLoss();
        }
        return new C21233417wP<>(c1eaw.c);
    }
}
