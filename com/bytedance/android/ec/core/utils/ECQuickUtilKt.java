package com.bytedance.android.ec.core.utils;

import X.AbstractC616570O0e;
import X.C0B0X;
import X.C616540O0b;
import X.C616550O0c;
import android.content.ComponentCallbacks2;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStoreOwner;
import com.bytedance.android.ec.core.utils.ECQuickUtilKt;
import com.bytedance.android.ec.sdk.plugin.PluginHelper;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECQuickUtilKt {
    public static final C616540O0b LIZ = new AbstractC616570O0e() { // from class: X.0O0b
        @Override // androidx.lifecycle.Lifecycle
        public final void addObserver(LifecycleObserver observer) {
            Intrinsics.checkNotNullParameter(observer, "observer");
        }

        @Override // androidx.lifecycle.Lifecycle
        public final void removeObserver(LifecycleObserver observer) {
            Intrinsics.checkNotNullParameter(observer, "observer");
        }

        @Override // X.AbstractC616570O0e
        public final Lifecycle.State LIZLLL() {
            return Lifecycle.State.DESTROYED;
        }
    };
    public static final C616550O0c LIZIZ = new C0B0X() { // from class: X.0O0c
        @Override // X.C0B0X
        public final Lifecycle bW() {
            return ECQuickUtilKt.LIZ;
        }

        @Override // androidx.lifecycle.LifecycleOwner
        public final Lifecycle getLifecycle() {
            return bW();
        }
    };

    public static final LifecycleOwner lifecycleOwnerSafe(QContext qContext) {
        LifecycleOwner lifecycleOwner;
        Intrinsics.checkNotNullParameter(qContext, "<this>");
        Fragment fragment = qContext.getFragment();
        if (fragment == null) {
            ComponentCallbacks2 activity = PluginHelper.getActivity(qContext.context());
            if (!(activity instanceof LifecycleOwner) || (lifecycleOwner = (LifecycleOwner) activity) == null) {
                return LIZIZ;
            }
            return lifecycleOwner;
        }
        return fragment;
    }

    public static final <T extends QViewModel> T vmOfActivitySafe(QContext qContext, Class<T> clazz) {
        ViewModelStoreOwner viewModelStoreOwner;
        Intrinsics.checkNotNullParameter(qContext, "<this>");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        ComponentCallbacks2 componentCallbacks2FindActivity = ECUIExtensionsKt.findActivity(qContext.context());
        QViewModelOwner qViewModelOwner = null;
        if (componentCallbacks2FindActivity instanceof ViewModelStoreOwner) {
            viewModelStoreOwner = (ViewModelStoreOwner) componentCallbacks2FindActivity;
        } else {
            viewModelStoreOwner = null;
        }
        if (componentCallbacks2FindActivity instanceof QViewModelOwner) {
            qViewModelOwner = (QViewModelOwner) componentCallbacks2FindActivity;
        }
        if (viewModelStoreOwner != null && qViewModelOwner != null) {
            return (T) new ViewModelProvider(viewModelStoreOwner, qViewModelOwner.getFactory()).get(clazz);
        }
        return (T) qContext.vmOfActivity(clazz);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <F extends androidx.fragment.app.Fragment> F uniqueFragment(com.ss.android.ugc.aweme.kiwi.presenter.QContext r4, java.lang.Class<F> r5) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r0 = "clazz"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            android.content.Context r0 = r4.context()
            androidx.fragment.app.FragmentActivity r3 = com.bytedance.android.ec.core.utils.ECUIExtensionsKt.findFragmentActivity(r0)
            r4 = 0
            if (r3 == 0) goto Lba
            androidx.fragment.app.FragmentManager r0 = r3.getSupportFragmentManager()
            if (r0 == 0) goto L42
            java.util.List r0 = r0.getFragments()
            if (r0 == 0) goto L42
            java.util.Iterator r2 = r0.iterator()
        L25:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L3e
            java.lang.Object r1 = r2.next()
            java.lang.Class r0 = r1.getClass()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r5)
            if (r0 == 0) goto L25
        L39:
            androidx.fragment.app.Fragment r1 = (androidx.fragment.app.Fragment) r1
            if (r1 == 0) goto L40
            return r1
        L3e:
            r1 = r4
            goto L39
        L40:
            if (r3 == 0) goto Lba
        L42:
            androidx.fragment.app.FragmentManager r0 = r3.getSupportFragmentManager()
            if (r0 == 0) goto Lba
            java.util.List r0 = r0.getFragments()
            if (r0 == 0) goto Lba
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Iterator r2 = r0.iterator()
        L57:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L6e
            java.lang.Object r1 = r2.next()
            r0 = r1
            androidx.fragment.app.Fragment r0 = (androidx.fragment.app.Fragment) r0
            java.lang.Object r0 = r0.getHost()
            if (r0 == 0) goto L57
            r3.add(r1)
            goto L57
        L6e:
            java.util.ArrayList r2 = new java.util.ArrayList
            r0 = 10
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r3, r0)
            r2.<init>(r0)
            java.util.Iterator r1 = r3.iterator()
        L7d:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L95
            java.lang.Object r0 = r1.next()
            androidx.fragment.app.Fragment r0 = (androidx.fragment.app.Fragment) r0
            androidx.fragment.app.FragmentManager r0 = r0.getChildFragmentManager()
            java.util.List r0 = r0.getFragments()
            r2.add(r0)
            goto L7d
        L95:
            java.util.List r0 = kotlin.collections.CollectionsKt.flatten(r2)
            if (r0 == 0) goto Lba
            java.util.Iterator r2 = r0.iterator()
        L9f:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto Lb8
            java.lang.Object r1 = r2.next()
            java.lang.Class r0 = r1.getClass()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r5)
            if (r0 == 0) goto L9f
        Lb3:
            androidx.fragment.app.Fragment r1 = (androidx.fragment.app.Fragment) r1
            if (r1 == 0) goto Lba
            return r1
        Lb8:
            r1 = r4
            goto Lb3
        Lba:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.core.utils.ECQuickUtilKt.uniqueFragment(com.ss.android.ugc.aweme.kiwi.presenter.QContext, java.lang.Class):androidx.fragment.app.Fragment");
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <T extends com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel, F extends androidx.fragment.app.Fragment & com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner> T vmOfFragmentOrActivitySafe(com.ss.android.ugc.aweme.kiwi.presenter.QContext r5, java.lang.Class<T> r6, java.lang.Class<F> r7) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "clazz"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "fragmentType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            android.content.Context r0 = r5.context()
            androidx.fragment.app.FragmentActivity r4 = com.bytedance.android.ec.core.utils.ECUIExtensionsKt.findFragmentActivity(r0)
            r3 = 0
            if (r4 == 0) goto Lc6
            androidx.fragment.app.FragmentManager r0 = r4.getSupportFragmentManager()
            if (r0 == 0) goto L4b
            java.util.List r0 = r0.getFragments()
            if (r0 == 0) goto L4b
            java.util.Iterator r2 = r0.iterator()
        L2a:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L47
            java.lang.Object r1 = r2.next()
            java.lang.Class r0 = r1.getClass()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r7)
            if (r0 == 0) goto L2a
        L3e:
            androidx.fragment.app.Fragment r1 = (androidx.fragment.app.Fragment) r1
            if (r1 == 0) goto L49
            com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel r0 = r5.vmOfFragment(r6, r1)
            return r0
        L47:
            r1 = r3
            goto L3e
        L49:
            if (r4 == 0) goto Lc6
        L4b:
            androidx.fragment.app.FragmentManager r0 = r4.getSupportFragmentManager()
            if (r0 == 0) goto Lc6
            java.util.List r0 = r0.getFragments()
            if (r0 == 0) goto Lc6
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.Iterator r2 = r0.iterator()
        L60:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L77
            java.lang.Object r1 = r2.next()
            r0 = r1
            androidx.fragment.app.Fragment r0 = (androidx.fragment.app.Fragment) r0
            java.lang.Object r0 = r0.getHost()
            if (r0 == 0) goto L60
            r4.add(r1)
            goto L60
        L77:
            java.util.ArrayList r2 = new java.util.ArrayList
            r0 = 10
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r4, r0)
            r2.<init>(r0)
            java.util.Iterator r1 = r4.iterator()
        L86:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L9e
            java.lang.Object r0 = r1.next()
            androidx.fragment.app.Fragment r0 = (androidx.fragment.app.Fragment) r0
            androidx.fragment.app.FragmentManager r0 = r0.getChildFragmentManager()
            java.util.List r0 = r0.getFragments()
            r2.add(r0)
            goto L86
        L9e:
            java.util.List r0 = kotlin.collections.CollectionsKt.flatten(r2)
            if (r0 == 0) goto Lc6
            java.util.Iterator r2 = r0.iterator()
        La8:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto Lbd
            java.lang.Object r1 = r2.next()
            java.lang.Class r0 = r1.getClass()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r7)
            if (r0 == 0) goto La8
            r3 = r1
        Lbd:
            androidx.fragment.app.Fragment r3 = (androidx.fragment.app.Fragment) r3
            if (r3 == 0) goto Lc6
            com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel r0 = r5.vmOfFragment(r6, r3)
            return r0
        Lc6:
            com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel r0 = vmOfActivitySafe(r5, r6)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.core.utils.ECQuickUtilKt.vmOfFragmentOrActivitySafe(com.ss.android.ugc.aweme.kiwi.presenter.QContext, java.lang.Class, java.lang.Class):com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel");
    }
}
