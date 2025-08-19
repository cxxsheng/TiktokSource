package X;

import android.view.MotionEvent;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenDelegate;
import com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.genre.comment.CommentContainerCallback;
import com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.genre.compilation_inner.CompilationInnerContainerCallback;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19hD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public abstract class AbstractC21648819hD implements InterfaceC2266061Dg1 {
    public final FragmentActivity LIZ;
    public final InterfaceC2265901Dfl LIZIZ;
    public Fragment LIZJ;
    public final String LIZLLL;

    @Override // X.InterfaceC2266061Dg1
    public boolean Y() {
        return false;
    }

    @Override // X.InterfaceC2266061Dg1
    public boolean Z() {
        return !(this instanceof CommentContainerCallback);
    }

    @Override // X.InterfaceC2266061Dg1
    public boolean a0() {
        return this instanceof C21649019hF;
    }

    @Override // X.InterfaceC2266061Dg1
    public boolean c0(MotionEvent event, float f, float f2, float f3) {
        Intrinsics.checkNotNullParameter(event, "event");
        return false;
    }

    @Override // X.InterfaceC2266061Dg1
    public boolean d0() {
        return true;
    }

    @Override // X.InterfaceC2266061Dg1
    public void g0(Aweme aweme, String str, String str2) {
    }

    @Override // X.InterfaceC2266061Dg1
    public boolean h0() {
        return this instanceof C21649119hG;
    }

    @Override // X.InterfaceC2266061Dg1
    public boolean j0() {
        return this instanceof CompilationInnerContainerCallback;
    }

    @Override // X.InterfaceC2266061Dg1
    public boolean k0(Aweme aweme) {
        return false;
    }

    @Override // X.InterfaceC2266061Dg1
    public boolean l0() {
        return this instanceof CompilationInnerContainerCallback;
    }

    @Override // X.InterfaceC2266061Dg1
    public boolean m0() {
        return this instanceof C21649019hF;
    }

    @Override // X.InterfaceC2266061Dg1
    public boolean n0() {
        return this instanceof CommentContainerCallback;
    }

    @Override // X.InterfaceC2266061Dg1
    public void o0(Aweme aweme, String str) {
    }

    public FragmentActivity LIZIZ() {
        return this.LIZ;
    }

    @Override // X.InterfaceC2266061Dg1
    public Fragment getFragment() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC2266061Dg1
    public String p0() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC2266061Dg1
    public final Fragment X() {
        return getFragment();
    }

    @Override // X.InterfaceC2266061Dg1
    public void LIZ() {
        IPadMultiScreenDelegate.INSTANCE.LIZJ(LIZIZ(), true, null, null);
    }

    @Override // X.InterfaceC2266061Dg1
    public void setFragment(Fragment fragment) {
        this.LIZJ = fragment;
    }

    @Override // X.InterfaceC2266061Dg1
    public final void i0(View drawerView) {
        Intrinsics.checkNotNullParameter(drawerView, "drawerView");
    }

    @Override // X.InterfaceC2266061Dg1
    public void onDrawerOpened(View drawerView) {
        Intrinsics.checkNotNullParameter(drawerView, "drawerView");
    }

    @Override // X.InterfaceC2266061Dg1
    public void b0(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        setFragment(fragment);
    }

    @Override // X.InterfaceC2266061Dg1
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad8.mul2.mul2.int137.abs124", "odra5clo3", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public AbstractC21648819hD(FragmentActivity activity, InterfaceC2265901Dfl containerFragment, Fragment fragment, String splitScreenType) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(containerFragment, "containerFragment");
        Intrinsics.checkNotNullParameter(splitScreenType, "splitScreenType");
        this.LIZ = activity;
        this.LIZIZ = containerFragment;
        this.LIZJ = fragment;
        this.LIZLLL = splitScreenType;
    }
}
