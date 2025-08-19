package androidx.fragment.app;

import X.C1254780ieH;
import X.C1E9B;
import X.C1E9P;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewCompat;
import androidx.lifecycle.Lifecycle;
import com.bytedance.memoryx.StringBuilderCache;
import java.lang.reflect.Modifier;
import java.util.ArrayList;

/* loaded from: classes46.dex */
public abstract class FragmentTransaction {
    public boolean mAddToBackStack;
    public boolean mAllowAddToBackStack;
    public int mBreadCrumbShortTitleRes;
    public CharSequence mBreadCrumbShortTitleText;
    public int mBreadCrumbTitleRes;
    public CharSequence mBreadCrumbTitleText;
    public final ClassLoader mClassLoader;
    public ArrayList<Runnable> mCommitRunnables;
    public int mEnterAnim;
    public int mExitAnim;
    public final FragmentFactory mFragmentFactory;
    public String mName;
    public ArrayList<C1E9B> mOps;
    public int mPopEnterAnim;
    public int mPopExitAnim;
    public boolean mReorderingAllowed;
    public ArrayList<String> mSharedElementSourceNames;
    public ArrayList<String> mSharedElementTargetNames;
    public int mTransition;

    public abstract int commit();

    public abstract int commitAllowingStateLoss();

    public abstract void commitNow();

    public abstract void commitNowAllowingStateLoss();

    public FragmentTransaction setTransitionStyle(int i) {
        return this;
    }

    public boolean isAddToBackStackAllowed() {
        return this.mAllowAddToBackStack;
    }

    public boolean isEmpty() {
        return this.mOps.isEmpty();
    }

    public FragmentTransaction disallowAddToBackStack() {
        if (!this.mAddToBackStack) {
            this.mAllowAddToBackStack = false;
            return this;
        }
        throw new IllegalStateException("This transaction is already being added to the back stack");
    }

    public FragmentTransaction() {
        this.mOps = new ArrayList<>();
        this.mAllowAddToBackStack = true;
        this.mReorderingAllowed = false;
        this.mFragmentFactory = null;
        this.mClassLoader = null;
    }

    public FragmentTransaction setReorderingAllowed(boolean z) {
        this.mReorderingAllowed = z;
        return this;
    }

    public FragmentTransaction setTransition(int i) {
        this.mTransition = i;
        return this;
    }

    public FragmentTransaction setAllowOptimization(boolean z) {
        setReorderingAllowed(z);
        return this;
    }

    public FragmentTransaction setBreadCrumbShortTitle(int i) {
        this.mBreadCrumbShortTitleRes = i;
        this.mBreadCrumbShortTitleText = null;
        return this;
    }

    public FragmentTransaction setBreadCrumbTitle(int i) {
        this.mBreadCrumbTitleRes = i;
        this.mBreadCrumbTitleText = null;
        return this;
    }

    public FragmentTransaction attach(Fragment fragment) {
        addOp(new C1E9B(7, fragment));
        return this;
    }

    public FragmentTransaction detach(Fragment fragment) {
        addOp(new C1E9B(6, fragment));
        return this;
    }

    public FragmentTransaction hide(Fragment fragment) {
        addOp(new C1E9B(4, fragment));
        return this;
    }

    public FragmentTransaction remove(Fragment fragment) {
        addOp(new C1E9B(3, fragment));
        return this;
    }

    public FragmentTransaction setBreadCrumbShortTitle(CharSequence charSequence) {
        this.mBreadCrumbShortTitleRes = 0;
        this.mBreadCrumbShortTitleText = charSequence;
        return this;
    }

    public FragmentTransaction setBreadCrumbTitle(CharSequence charSequence) {
        this.mBreadCrumbTitleRes = 0;
        this.mBreadCrumbTitleText = charSequence;
        return this;
    }

    public FragmentTransaction setPrimaryNavigationFragment(Fragment fragment) {
        addOp(new C1E9B(8, fragment));
        return this;
    }

    public FragmentTransaction show(Fragment fragment) {
        addOp(new C1E9B(5, fragment));
        return this;
    }

    public void addOp(C1E9B c1e9b) {
        this.mOps.add(c1e9b);
        c1e9b.LIZJ = this.mEnterAnim;
        c1e9b.LIZLLL = this.mExitAnim;
        c1e9b.LJ = this.mPopEnterAnim;
        c1e9b.LJFF = this.mPopExitAnim;
    }

    public FragmentTransaction addToBackStack(String str) {
        if (this.mAllowAddToBackStack) {
            this.mAddToBackStack = true;
            this.mName = str;
            return this;
        }
        throw new IllegalStateException("This FragmentTransaction is not allowed to be added to the back stack.");
    }

    public FragmentTransaction runOnCommit(Runnable runnable) {
        disallowAddToBackStack();
        if (this.mCommitRunnables == null) {
            this.mCommitRunnables = new ArrayList<>();
        }
        this.mCommitRunnables.add(runnable);
        return this;
    }

    public FragmentTransaction replace(int i, Fragment fragment) {
        replace(i, fragment, (String) null);
        return this;
    }

    public FragmentTransaction setCustomAnimations(int i, int i2) {
        setCustomAnimations(i, i2, 0, 0);
        return this;
    }

    public FragmentTransaction setMaxLifecycle(Fragment fragment, Lifecycle.State state) {
        addOp(new C1E9B(fragment, state));
        return this;
    }

    public FragmentTransaction(FragmentFactory fragmentFactory, ClassLoader classLoader) {
        this.mOps = new ArrayList<>();
        this.mAllowAddToBackStack = true;
        this.mReorderingAllowed = false;
        this.mFragmentFactory = fragmentFactory;
        this.mClassLoader = classLoader;
    }

    private Fragment createFragment(Class<? extends Fragment> cls, Bundle bundle) {
        FragmentFactory fragmentFactory = this.mFragmentFactory;
        if (fragmentFactory != null) {
            ClassLoader classLoader = this.mClassLoader;
            if (classLoader != null) {
                Fragment fragmentInstantiate = fragmentFactory.instantiate(classLoader, cls.getName());
                if (bundle != null) {
                    fragmentInstantiate.setArguments(bundle);
                }
                return fragmentInstantiate;
            }
            throw new IllegalStateException("The FragmentManager must be attached to itshost to create a Fragment");
        }
        throw new IllegalStateException("Creating a Fragment requires that this FragmentTransaction was built with FragmentManager.beginTransaction()");
    }

    public FragmentTransaction addSharedElement(View view, String str) {
        if (C1E9P.LIZIZ != null || C1E9P.LIZJ != null) {
            String transitionName = ViewCompat.getTransitionName(view);
            if (transitionName != null) {
                if (this.mSharedElementSourceNames == null) {
                    this.mSharedElementSourceNames = new ArrayList<>();
                    this.mSharedElementTargetNames = new ArrayList<>();
                } else if (!this.mSharedElementTargetNames.contains(str)) {
                    if (this.mSharedElementSourceNames.contains(transitionName)) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("A shared element with the source name '");
                        sb.append(transitionName);
                        sb.append("' has already been added to the transaction.");
                        throw new IllegalArgumentException(StringBuilderCache.release(sb));
                    }
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("A shared element with the target name '");
                    sb2.append(str);
                    sb2.append("' has already been added to the transaction.");
                    throw new IllegalArgumentException(StringBuilderCache.release(sb2));
                }
                this.mSharedElementSourceNames.add(transitionName);
                this.mSharedElementTargetNames.add(str);
            } else {
                throw new IllegalArgumentException("Unique transitionNames are required for all sharedElements");
            }
        }
        return this;
    }

    public FragmentTransaction add(int i, Fragment fragment) {
        INVOKEVIRTUAL_androidx_fragment_app_FragmentTransaction_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$FragmentLancet_doAddOp(this, i, fragment, null, 1);
        return this;
    }

    public FragmentTransaction add(Fragment fragment, String str) {
        INVOKEVIRTUAL_androidx_fragment_app_FragmentTransaction_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$FragmentLancet_doAddOp(this, 0, fragment, str, 1);
        return this;
    }

    public FragmentTransaction add(int i, Fragment fragment, String str) {
        INVOKEVIRTUAL_androidx_fragment_app_FragmentTransaction_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$FragmentLancet_doAddOp(this, i, fragment, str, 1);
        return this;
    }

    public FragmentTransaction add(ViewGroup viewGroup, Fragment fragment, String str) {
        fragment.mContainer = viewGroup;
        add(viewGroup.getId(), fragment, str);
        return this;
    }

    public final FragmentTransaction replace(int i, Class<? extends Fragment> cls, Bundle bundle) {
        replace(i, cls, bundle, null);
        return this;
    }

    public final FragmentTransaction add(Class<? extends Fragment> cls, Bundle bundle, String str) {
        add(createFragment(cls, bundle), str);
        return this;
    }

    public FragmentTransaction replace(int i, Fragment fragment, String str) {
        if (i != 0) {
            INVOKEVIRTUAL_androidx_fragment_app_FragmentTransaction_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$FragmentLancet_doAddOp(this, i, fragment, str, 2);
            return this;
        }
        throw new IllegalArgumentException("Must use non-zero containerViewId");
    }

    public final FragmentTransaction add(int i, Class<? extends Fragment> cls, Bundle bundle) {
        add(i, createFragment(cls, bundle));
        return this;
    }

    public final FragmentTransaction replace(int i, Class<? extends Fragment> cls, Bundle bundle, String str) {
        replace(i, createFragment(cls, bundle), str);
        return this;
    }

    public FragmentTransaction setCustomAnimations(int i, int i2, int i3, int i4) {
        this.mEnterAnim = i;
        this.mExitAnim = i2;
        this.mPopEnterAnim = i3;
        this.mPopExitAnim = i4;
        return this;
    }

    public final FragmentTransaction add(int i, Class<? extends Fragment> cls, Bundle bundle, String str) {
        add(i, createFragment(cls, bundle), str);
        return this;
    }

    public void doAddOp(int i, Fragment fragment, String str, int i2) {
        Class<?> cls = fragment.getClass();
        int modifiers = cls.getModifiers();
        if (!cls.isAnonymousClass() && Modifier.isPublic(modifiers) && (!cls.isMemberClass() || Modifier.isStatic(modifiers))) {
            if (str != null) {
                String str2 = fragment.mTag;
                if (str2 != null && !str.equals(str2)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Can't change tag of fragment ");
                    sb.append(fragment);
                    sb.append(": was ");
                    sb.append(fragment.mTag);
                    sb.append(" now ");
                    sb.append(str);
                    throw new IllegalStateException(StringBuilderCache.release(sb));
                }
                fragment.mTag = str;
            }
            if (i != 0) {
                if (i != -1) {
                    int i3 = fragment.mFragmentId;
                    if (i3 != 0 && i3 != i) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("Can't change container ID of fragment ");
                        sb2.append(fragment);
                        sb2.append(": was ");
                        sb2.append(fragment.mFragmentId);
                        sb2.append(" now ");
                        sb2.append(i);
                        throw new IllegalStateException(StringBuilderCache.release(sb2));
                    }
                    fragment.mFragmentId = i;
                    fragment.mContainerId = i;
                } else {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("Can't add fragment ");
                    sb3.append(fragment);
                    sb3.append(" with tag ");
                    sb3.append(str);
                    sb3.append(" to container view with no id");
                    throw new IllegalArgumentException(StringBuilderCache.release(sb3));
                }
            }
            addOp(new C1E9B(i2, fragment));
            return;
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("Fragment ");
        sb4.append(cls.getCanonicalName());
        sb4.append(" must be a public static class to be  properly recreated from instance state.");
        throw new IllegalStateException(StringBuilderCache.release(sb4));
    }

    public static void INVOKEVIRTUAL_androidx_fragment_app_FragmentTransaction_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$FragmentLancet_doAddOp(FragmentTransaction fragmentTransaction, int i, Fragment fragment, String str, int i2) {
        C1254780ieH.LIZJ(fragment);
        fragmentTransaction.doAddOp(i, fragment, str, i2);
    }
}
