package X;

import O.O;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19hB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public class C21648619hB extends AbstractC21648819hD {
    public final FragmentActivity LJ;
    public final InterfaceC2265901Dfl LJFF;
    public Fragment LJI;
    public final String LJII;

    @Override // X.InterfaceC2266061Dg1
    public void e0() {
    }

    @Override // X.AbstractC21648819hD
    public FragmentActivity LIZIZ() {
        return this.LJ;
    }

    @Override // X.AbstractC21648819hD, X.InterfaceC2266061Dg1
    public Fragment getFragment() {
        return this.LJI;
    }

    @Override // X.AbstractC21648819hD, X.InterfaceC2266061Dg1
    public String p0() {
        return this.LJII;
    }

    @Override // X.AbstractC21648819hD, X.InterfaceC2266061Dg1
    public void setFragment(Fragment fragment) {
        this.LJI = fragment;
    }

    @Override // X.AbstractC21648819hD, X.InterfaceC2266061Dg1
    public void f0(View drawerView, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(drawerView, "drawerView");
        if (!Z()) {
            return;
        }
        try {
            Fragment fragment = getFragment();
            if (fragment != null) {
                FragmentTransaction fragmentTransactionBeginTransaction = fragment.getParentFragmentManager().beginTransaction();
                fragmentTransactionBeginTransaction.remove(fragment);
                fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.mul2.mul2.gen6.deb.def29", "odra5clo3", "java/lang/Exception", ProfileManager.VERSION);
            C109X.LIZIZ("DefaultContainerCallback", O.C("remove fragment error:", e.getMessage()));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21648619hB(FragmentActivity activity, InterfaceC2265901Dfl containerFragment, Fragment fragment, String splitScreenType) {
        super(activity, containerFragment, fragment, splitScreenType);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(containerFragment, "containerFragment");
        Intrinsics.checkNotNullParameter(splitScreenType, "splitScreenType");
        this.LJ = activity;
        this.LJFF = containerFragment;
        this.LJI = fragment;
        this.LJII = splitScreenType;
    }
}
