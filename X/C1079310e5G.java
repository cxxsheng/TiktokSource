package X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.ViewModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0e5G, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1079310e5G extends ViewModel implements InterfaceC1079350e5K {
    public static final /* synthetic */ int d = 0;
    public final FragmentManager a;
    public final List<InterfaceC1079350e5K> b;
    public final C1079340e5J c;

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        this.a.unregisterFragmentLifecycleCallbacks(this.c);
        super.onCleared();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.0e5J, androidx.fragment.app.FragmentManager$FragmentLifecycleCallbacks] */
    public C1079310e5G(FragmentActivity fragmentActivity) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        this.a = supportFragmentManager;
        ArrayList arrayList = new ArrayList();
        this.b = arrayList;
        ?? r1 = new FragmentManager.FragmentLifecycleCallbacks() { // from class: X.0e5J
            @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
            public final void onFragmentDetached(FragmentManager fm, Fragment f) {
                Intrinsics.checkNotNullParameter(fm, "fm");
                Intrinsics.checkNotNullParameter(f, "f");
                super.onFragmentDetached(fm, f);
                C1079310e5G c1079310e5G = this.a;
                if (f instanceof InterfaceC1079350e5K) {
                    if (((ArrayList) c1079310e5G.b).contains(f)) {
                        ((ArrayList) c1079310e5G.b).remove(f);
                        return;
                    }
                    return;
                }
                c1079310e5G.getClass();
            }

            @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
            public final void onFragmentAttached(FragmentManager fm, Fragment f, Context context) {
                Intrinsics.checkNotNullParameter(fm, "fm");
                Intrinsics.checkNotNullParameter(f, "f");
                Intrinsics.checkNotNullParameter(context, "context");
                super.onFragmentAttached(fm, f, context);
                C1079310e5G c1079310e5G = this.a;
                if (f instanceof InterfaceC1079350e5K) {
                    if (((ArrayList) c1079310e5G.b).contains(f)) {
                        ((ArrayList) c1079310e5G.b).remove(f);
                    }
                    ((ArrayList) c1079310e5G.b).add(0, f);
                    return;
                }
                c1079310e5G.getClass();
            }
        };
        this.c = r1;
        supportFragmentManager.registerFragmentLifecycleCallbacks(r1, true);
        fragmentActivity = fragmentActivity instanceof InterfaceC1079350e5K ? fragmentActivity : null;
        if (fragmentActivity != null) {
            if (arrayList.contains(fragmentActivity)) {
                arrayList.remove(fragmentActivity);
            }
            arrayList.add(0, fragmentActivity);
        }
        ArrayList arrayList2 = new ArrayList();
        List<Fragment> fragments = supportFragmentManager.getFragments();
        Intrinsics.checkNotNullExpressionValue(fragments, "getFragments(...)");
        arrayList2.addAll(fragments);
        int i = 0;
        while (i < arrayList2.size()) {
            int i2 = i + 1;
            Object obj = arrayList2.get(i);
            Fragment fragment = (Fragment) (((Fragment) obj).isAdded() ? obj : null);
            if (fragment != null) {
                if (fragment instanceof InterfaceC1079350e5K) {
                    if (((ArrayList) this.b).contains(fragment)) {
                        ((ArrayList) this.b).remove(fragment);
                    }
                    ((ArrayList) this.b).add(0, fragment);
                }
                List<Fragment> fragments2 = fragment.getChildFragmentManager().getFragments();
                Intrinsics.checkNotNullExpressionValue(fragments2, "getFragments(...)");
                arrayList2.addAll(fragments2);
            }
            i = i2;
        }
    }

    @Override // X.InterfaceC1079350e5K
    public final InterfaceC1067450dm8 hQ0(String str, String str2) {
        Iterator<T> it = this.b.iterator();
        while (it.hasNext()) {
            InterfaceC1067450dm8 interfaceC1067450dm8HQ0 = ((InterfaceC1079350e5K) it.next()).hQ0(str, str2);
            if (interfaceC1067450dm8HQ0 != null) {
                return interfaceC1067450dm8HQ0;
            }
        }
        return null;
    }
}
