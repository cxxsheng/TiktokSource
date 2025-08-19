package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentFactory;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Lifecycle;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.PrintWriter;
import java.util.ArrayList;

/* renamed from: X.1E8x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2280761E8x extends FragmentTransaction implements FragmentManager.BackStackEntry, InterfaceC2280901E9l {
    public final FragmentManager LIZ;
    public boolean LIZIZ;
    public int LIZJ;

    @Override // androidx.fragment.app.FragmentManager.BackStackEntry
    public final int getId() {
        return this.LIZJ;
    }

    @Override // androidx.fragment.app.FragmentManager.BackStackEntry
    public final String getName() {
        return this.mName;
    }

    @Override // androidx.fragment.app.FragmentTransaction
    public final int commit() {
        return LIZJ(false);
    }

    @Override // androidx.fragment.app.FragmentTransaction
    public final int commitAllowingStateLoss() {
        return LIZJ(true);
    }

    @Override // androidx.fragment.app.FragmentTransaction
    public final boolean isEmpty() {
        return this.mOps.isEmpty();
    }

    @Override // androidx.fragment.app.FragmentTransaction
    public final void commitNow() {
        disallowAddToBackStack();
        this.LIZ.execSingleAction(this, false);
    }

    @Override // androidx.fragment.app.FragmentTransaction
    public final void commitNowAllowingStateLoss() {
        disallowAddToBackStack();
        this.LIZ.execSingleAction(this, true);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("BackStackEntry{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        if (this.LIZJ >= 0) {
            sb.append(" #");
            sb.append(this.LIZJ);
        }
        if (this.mName != null) {
            sb.append(" ");
            sb.append(this.mName);
        }
        sb.append("}");
        return sb.toString();
    }

    public final void LJ() {
        int size = this.mOps.size();
        for (int i = 0; i < size; i++) {
            C1E9B c1e9b = this.mOps.get(i);
            Fragment fragment = c1e9b.LIZIZ;
            if (fragment != null) {
                fragment.setPopDirection(false);
                fragment.setNextTransition(this.mTransition);
                fragment.setSharedElementNames(this.mSharedElementSourceNames, this.mSharedElementTargetNames);
            }
            switch (c1e9b.LIZ) {
                case 1:
                    fragment.setAnimations(c1e9b.LIZJ, c1e9b.LIZLLL, c1e9b.LJ, c1e9b.LJFF);
                    this.LIZ.setExitAnimationOrder(fragment, false);
                    this.LIZ.addFragment(fragment);
                    break;
                case 2:
                default:
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Unknown cmd: ");
                    sb.append(c1e9b.LIZ);
                    throw new IllegalArgumentException(StringBuilderCache.release(sb));
                case 3:
                    fragment.setAnimations(c1e9b.LIZJ, c1e9b.LIZLLL, c1e9b.LJ, c1e9b.LJFF);
                    this.LIZ.removeFragment(fragment);
                    break;
                case 4:
                    fragment.setAnimations(c1e9b.LIZJ, c1e9b.LIZLLL, c1e9b.LJ, c1e9b.LJFF);
                    this.LIZ.hideFragment(fragment);
                    break;
                case 5:
                    fragment.setAnimations(c1e9b.LIZJ, c1e9b.LIZLLL, c1e9b.LJ, c1e9b.LJFF);
                    this.LIZ.setExitAnimationOrder(fragment, false);
                    this.LIZ.showFragment(fragment);
                    break;
                case 6:
                    fragment.setAnimations(c1e9b.LIZJ, c1e9b.LIZLLL, c1e9b.LJ, c1e9b.LJFF);
                    this.LIZ.detachFragment(fragment);
                    break;
                case 7:
                    fragment.setAnimations(c1e9b.LIZJ, c1e9b.LIZLLL, c1e9b.LJ, c1e9b.LJFF);
                    this.LIZ.setExitAnimationOrder(fragment, false);
                    this.LIZ.attachFragment(fragment);
                    break;
                case 8:
                    this.LIZ.setPrimaryNavigationFragment(fragment);
                    break;
                case 9:
                    this.LIZ.setPrimaryNavigationFragment(null);
                    break;
                case 10:
                    this.LIZ.setMaxLifecycle(fragment, c1e9b.LJII);
                    break;
            }
            if (!this.mReorderingAllowed && c1e9b.LIZ != 1 && fragment != null && !FragmentManager.USE_STATE_MANAGER) {
                this.LIZ.moveFragmentToExpectedState(fragment);
            }
        }
        if (!this.mReorderingAllowed && !FragmentManager.USE_STATE_MANAGER) {
            FragmentManager fragmentManager = this.LIZ;
            fragmentManager.moveToState(fragmentManager.mCurState, true);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C2280761E8x(FragmentManager fragmentManager) {
        ClassLoader classLoader;
        FragmentFactory fragmentFactory = fragmentManager.getFragmentFactory();
        if (fragmentManager.getHost() != null) {
            classLoader = fragmentManager.getHost().b.getClassLoader();
        } else {
            classLoader = null;
        }
        super(fragmentFactory, classLoader);
        this.LIZJ = -1;
        this.LIZ = fragmentManager;
    }

    public static boolean LJIIIIZZ(C1E9B c1e9b) {
        Fragment fragment = c1e9b.LIZIZ;
        if (fragment != null && fragment.mAdded && fragment.mView != null && !fragment.mDetached && !fragment.mHidden && fragment.isPostponed()) {
            return true;
        }
        return false;
    }

    public final void LIZIZ(int i) {
        if (!this.mAddToBackStack) {
            return;
        }
        FragmentManager.isLoggingEnabled(2);
        int size = this.mOps.size();
        for (int i2 = 0; i2 < size; i2++) {
            Fragment fragment = this.mOps.get(i2).LIZIZ;
            if (fragment != null) {
                fragment.mBackStackNesting += i;
                FragmentManager.isLoggingEnabled(2);
            }
        }
    }

    public final int LIZJ(boolean z) {
        if (!this.LIZIZ) {
            if (FragmentManager.isLoggingEnabled(2)) {
                PrintWriter printWriter = new PrintWriter(new C21758219yr());
                LIZLLL("  ", printWriter, true);
                printWriter.close();
            }
            this.LIZIZ = true;
            if (this.mAddToBackStack) {
                this.LIZJ = this.LIZ.allocBackStackIndex();
            } else {
                this.LIZJ = -1;
            }
            this.LIZ.enqueueAction(this, z);
            return this.LIZJ;
        }
        throw new IllegalStateException("commit already called");
    }

    public final boolean LJI(int i) {
        int i2;
        int size = this.mOps.size();
        for (int i3 = 0; i3 < size; i3++) {
            Fragment fragment = this.mOps.get(i3).LIZIZ;
            if (fragment != null && (i2 = fragment.mContainerId) != 0 && i2 == i) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.fragment.app.FragmentTransaction
    public final FragmentTransaction detach(Fragment fragment) {
        FragmentManager fragmentManager = fragment.mFragmentManager;
        if (fragmentManager != null && fragmentManager != this.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Cannot detach Fragment attached to a different FragmentManager. Fragment ");
            sb.append(fragment.toString());
            sb.append(" is already attached to a FragmentManager.");
            throw new IllegalStateException(StringBuilderCache.release(sb));
        }
        super.detach(fragment);
        return this;
    }

    @Override // androidx.fragment.app.FragmentTransaction
    public final FragmentTransaction hide(Fragment fragment) {
        FragmentManager fragmentManager = fragment.mFragmentManager;
        if (fragmentManager != null && fragmentManager != this.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Cannot hide Fragment attached to a different FragmentManager. Fragment ");
            sb.append(fragment.toString());
            sb.append(" is already attached to a FragmentManager.");
            throw new IllegalStateException(StringBuilderCache.release(sb));
        }
        super.hide(fragment);
        return this;
    }

    @Override // androidx.fragment.app.FragmentTransaction
    public final FragmentTransaction remove(Fragment fragment) {
        FragmentManager fragmentManager = fragment.mFragmentManager;
        if (fragmentManager != null && fragmentManager != this.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Cannot remove Fragment attached to a different FragmentManager. Fragment ");
            sb.append(fragment.toString());
            sb.append(" is already attached to a FragmentManager.");
            throw new IllegalStateException(StringBuilderCache.release(sb));
        }
        super.remove(fragment);
        return this;
    }

    @Override // androidx.fragment.app.FragmentTransaction
    public final FragmentTransaction setPrimaryNavigationFragment(Fragment fragment) {
        FragmentManager fragmentManager;
        if (fragment != null && (fragmentManager = fragment.mFragmentManager) != null && fragmentManager != this.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Cannot setPrimaryNavigation for Fragment attached to a different FragmentManager. Fragment ");
            sb.append(fragment.toString());
            sb.append(" is already attached to a FragmentManager.");
            throw new IllegalStateException(StringBuilderCache.release(sb));
        }
        super.setPrimaryNavigationFragment(fragment);
        return this;
    }

    @Override // androidx.fragment.app.FragmentTransaction
    public final FragmentTransaction show(Fragment fragment) {
        FragmentManager fragmentManager = fragment.mFragmentManager;
        if (fragmentManager != null && fragmentManager != this.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Cannot show Fragment attached to a different FragmentManager. Fragment ");
            sb.append(fragment.toString());
            sb.append(" is already attached to a FragmentManager.");
            throw new IllegalStateException(StringBuilderCache.release(sb));
        }
        super.show(fragment);
        return this;
    }

    public final void LJFF(boolean z) {
        for (int size = this.mOps.size() - 1; size >= 0; size--) {
            C1E9B c1e9b = this.mOps.get(size);
            Fragment fragment = c1e9b.LIZIZ;
            if (fragment != null) {
                fragment.setPopDirection(true);
                fragment.setNextTransition(FragmentManager.reverseTransit(this.mTransition));
                fragment.setSharedElementNames(this.mSharedElementTargetNames, this.mSharedElementSourceNames);
            }
            switch (c1e9b.LIZ) {
                case 1:
                    fragment.setAnimations(c1e9b.LIZJ, c1e9b.LIZLLL, c1e9b.LJ, c1e9b.LJFF);
                    this.LIZ.setExitAnimationOrder(fragment, true);
                    this.LIZ.removeFragment(fragment);
                    break;
                case 2:
                default:
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Unknown cmd: ");
                    sb.append(c1e9b.LIZ);
                    throw new IllegalArgumentException(StringBuilderCache.release(sb));
                case 3:
                    fragment.setAnimations(c1e9b.LIZJ, c1e9b.LIZLLL, c1e9b.LJ, c1e9b.LJFF);
                    this.LIZ.addFragment(fragment);
                    break;
                case 4:
                    fragment.setAnimations(c1e9b.LIZJ, c1e9b.LIZLLL, c1e9b.LJ, c1e9b.LJFF);
                    this.LIZ.showFragment(fragment);
                    break;
                case 5:
                    fragment.setAnimations(c1e9b.LIZJ, c1e9b.LIZLLL, c1e9b.LJ, c1e9b.LJFF);
                    this.LIZ.setExitAnimationOrder(fragment, true);
                    this.LIZ.hideFragment(fragment);
                    break;
                case 6:
                    fragment.setAnimations(c1e9b.LIZJ, c1e9b.LIZLLL, c1e9b.LJ, c1e9b.LJFF);
                    this.LIZ.attachFragment(fragment);
                    break;
                case 7:
                    fragment.setAnimations(c1e9b.LIZJ, c1e9b.LIZLLL, c1e9b.LJ, c1e9b.LJFF);
                    this.LIZ.setExitAnimationOrder(fragment, true);
                    this.LIZ.detachFragment(fragment);
                    break;
                case 8:
                    this.LIZ.setPrimaryNavigationFragment(null);
                    break;
                case 9:
                    this.LIZ.setPrimaryNavigationFragment(fragment);
                    break;
                case 10:
                    this.LIZ.setMaxLifecycle(fragment, c1e9b.LJI);
                    break;
            }
            if (!this.mReorderingAllowed && c1e9b.LIZ != 3 && fragment != null && !FragmentManager.USE_STATE_MANAGER) {
                this.LIZ.moveFragmentToExpectedState(fragment);
            }
        }
        if (!this.mReorderingAllowed && z && !FragmentManager.USE_STATE_MANAGER) {
            FragmentManager fragmentManager = this.LIZ;
            fragmentManager.moveToState(fragmentManager.mCurState, true);
        }
    }

    @Override // X.InterfaceC2280901E9l
    public final boolean LIZ(ArrayList<C2280761E8x> arrayList, ArrayList<Boolean> arrayList2) {
        FragmentManager.isLoggingEnabled(2);
        arrayList.add(this);
        arrayList2.add(Boolean.FALSE);
        if (this.mAddToBackStack) {
            this.LIZ.addBackStackState(this);
            return true;
        }
        return true;
    }

    @Override // androidx.fragment.app.FragmentTransaction
    public final FragmentTransaction setMaxLifecycle(Fragment fragment, Lifecycle.State state) {
        if (fragment.mFragmentManager == this.LIZ) {
            if (state == Lifecycle.State.INITIALIZED && fragment.mState > -1) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Cannot set maximum Lifecycle to ");
                sb.append(state);
                sb.append(" after the Fragment has been created");
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
            }
            if (state != Lifecycle.State.DESTROYED) {
                super.setMaxLifecycle(fragment, state);
                return this;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Cannot set maximum Lifecycle to ");
            sb2.append(state);
            sb2.append(". Use remove() to remove the fragment from the FragmentManager and trigger its destruction.");
            throw new IllegalArgumentException(StringBuilderCache.release(sb2));
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("Cannot setMaxLifecycle for Fragment not attached to FragmentManager ");
        sb3.append(this.LIZ);
        throw new IllegalArgumentException(StringBuilderCache.release(sb3));
    }

    public final boolean LJII(ArrayList<C2280761E8x> arrayList, int i, int i2) {
        int i3;
        if (i2 == i) {
            return false;
        }
        int size = this.mOps.size();
        int i4 = -1;
        for (int i5 = 0; i5 < size; i5++) {
            Fragment fragment = this.mOps.get(i5).LIZIZ;
            if (fragment != null && (i3 = fragment.mContainerId) != 0 && i3 != i4) {
                for (int i6 = i; i6 < i2; i6++) {
                    C2280761E8x c2280761E8x = arrayList.get(i6);
                    int size2 = c2280761E8x.mOps.size();
                    for (int i7 = 0; i7 < size2; i7++) {
                        Fragment fragment2 = c2280761E8x.mOps.get(i7).LIZIZ;
                        if (fragment2 != null && fragment2.mContainerId == i3) {
                            return true;
                        }
                    }
                }
                i4 = i3;
            }
        }
        return false;
    }

    public final void LIZLLL(String str, PrintWriter printWriter, boolean z) {
        String strRelease;
        if (z) {
            printWriter.print(str);
            printWriter.print("mName=");
            printWriter.print(this.mName);
            printWriter.print(" mIndex=");
            printWriter.print(this.LIZJ);
            printWriter.print(" mCommitted=");
            printWriter.println(this.LIZIZ);
            if (this.mTransition != 0) {
                printWriter.print(str);
                printWriter.print("mTransition=#");
                printWriter.print(Integer.toHexString(this.mTransition));
            }
            if (this.mEnterAnim != 0 || this.mExitAnim != 0) {
                printWriter.print(str);
                printWriter.print("mEnterAnim=#");
                printWriter.print(Integer.toHexString(this.mEnterAnim));
                printWriter.print(" mExitAnim=#");
                printWriter.println(Integer.toHexString(this.mExitAnim));
            }
            if (this.mPopEnterAnim != 0 || this.mPopExitAnim != 0) {
                printWriter.print(str);
                printWriter.print("mPopEnterAnim=#");
                printWriter.print(Integer.toHexString(this.mPopEnterAnim));
                printWriter.print(" mPopExitAnim=#");
                printWriter.println(Integer.toHexString(this.mPopExitAnim));
            }
            if (this.mBreadCrumbTitleRes != 0 || this.mBreadCrumbTitleText != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbTitleRes=#");
                printWriter.print(Integer.toHexString(this.mBreadCrumbTitleRes));
                printWriter.print(" mBreadCrumbTitleText=");
                printWriter.println(this.mBreadCrumbTitleText);
            }
            if (this.mBreadCrumbShortTitleRes != 0 || this.mBreadCrumbShortTitleText != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbShortTitleRes=#");
                printWriter.print(Integer.toHexString(this.mBreadCrumbShortTitleRes));
                printWriter.print(" mBreadCrumbShortTitleText=");
                printWriter.println(this.mBreadCrumbShortTitleText);
            }
        }
        if (!this.mOps.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Operations:");
            int size = this.mOps.size();
            for (int i = 0; i < size; i++) {
                C1E9B c1e9b = this.mOps.get(i);
                switch (c1e9b.LIZ) {
                    case 0:
                        strRelease = "NULL";
                        break;
                    case 1:
                        strRelease = "ADD";
                        break;
                    case 2:
                        strRelease = "REPLACE";
                        break;
                    case 3:
                        strRelease = "REMOVE";
                        break;
                    case 4:
                        strRelease = "HIDE";
                        break;
                    case 5:
                        strRelease = "SHOW";
                        break;
                    case 6:
                        strRelease = "DETACH";
                        break;
                    case 7:
                        strRelease = "ATTACH";
                        break;
                    case 8:
                        strRelease = "SET_PRIMARY_NAV";
                        break;
                    case 9:
                        strRelease = "UNSET_PRIMARY_NAV";
                        break;
                    case 10:
                        strRelease = "OP_SET_MAX_LIFECYCLE";
                        break;
                    default:
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("cmd=");
                        sb.append(c1e9b.LIZ);
                        strRelease = StringBuilderCache.release(sb);
                        break;
                }
                printWriter.print(str);
                printWriter.print("  Op #");
                printWriter.print(i);
                printWriter.print(": ");
                printWriter.print(strRelease);
                printWriter.print(" ");
                printWriter.println(c1e9b.LIZIZ);
                if (z) {
                    if (c1e9b.LIZJ != 0 || c1e9b.LIZLLL != 0) {
                        printWriter.print(str);
                        printWriter.print("enterAnim=#");
                        printWriter.print(Integer.toHexString(c1e9b.LIZJ));
                        printWriter.print(" exitAnim=#");
                        printWriter.println(Integer.toHexString(c1e9b.LIZLLL));
                    }
                    if (c1e9b.LJ != 0 || c1e9b.LJFF != 0) {
                        printWriter.print(str);
                        printWriter.print("popEnterAnim=#");
                        printWriter.print(Integer.toHexString(c1e9b.LJ));
                        printWriter.print(" popExitAnim=#");
                        printWriter.println(Integer.toHexString(c1e9b.LJFF));
                    }
                }
            }
        }
    }

    @Override // androidx.fragment.app.FragmentTransaction
    public final void doAddOp(int i, Fragment fragment, String str, int i2) {
        C1254780ieH.LIZJ(fragment);
        super.doAddOp(i, fragment, str, i2);
        fragment.mFragmentManager = this.LIZ;
    }
}
