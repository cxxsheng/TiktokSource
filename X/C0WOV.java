package X;

import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.thread.ThreadPoolOptions;
import com.ss.android.ugc.aweme.thread.ThreadPoolType;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;

/* renamed from: X.0WOV, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WOV {
    public static ExecutorService LIZ;
    public static C0WOX LIZIZ;

    public static ExecutorService LIZIZ() {
        if (LIZ == null) {
            ThreadPoolOptions.Builder builderNewBuilder = ThreadPoolOptions.newBuilder(ThreadPoolType.FIXED);
            builderNewBuilder.nThread(1);
            builderNewBuilder.LIZIZ = "scalpel_scene_thread";
            LIZ = ThreadPoolHelper.createExecutor(builderNewBuilder.build());
        }
        return LIZ;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x006d, code lost:
    
        if (r0 != null) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static androidx.fragment.app.Fragment LIZJ(java.util.List<androidx.fragment.app.Fragment> r5) {
        /*
            java.util.ArrayList r5 = (java.util.ArrayList) r5
            boolean r0 = r5.isEmpty()
            r4 = 0
            if (r0 != 0) goto L71
            r3 = 0
            r2 = 0
        Lb:
            int r0 = r5.size()
            if (r2 >= r0) goto L67
            java.lang.Object r0 = r5.get(r2)
            androidx.fragment.app.Fragment r0 = (androidx.fragment.app.Fragment) r0
            android.view.View r1 = r0.getView()
            if (r1 == 0) goto L64
            android.view.View r1 = r0.getView()
            android.view.ViewParent r1 = r1.getParent()
            if (r1 == 0) goto L64
            android.view.View r1 = r0.getView()
            android.view.ViewParent r1 = r1.getParent()
            android.view.View r1 = (android.view.View) r1
            int r1 = r1.getVisibility()
            if (r1 != 0) goto L64
        L37:
            java.lang.Object r1 = r0.getHost()
            if (r1 == 0) goto L70
            java.lang.Object r1 = r0.getHost()
            if (r1 == 0) goto L70
            androidx.fragment.app.FragmentManager r1 = r0.getChildFragmentManager()
            if (r1 == 0) goto L70
            androidx.fragment.app.FragmentManager r1 = r0.getChildFragmentManager()
            java.util.List r1 = r1.getFragments()
            int r1 = r1.size()
            if (r1 <= 0) goto L70
            androidx.fragment.app.FragmentManager r0 = r0.getChildFragmentManager()
            java.util.List r0 = r0.getFragments()
            androidx.fragment.app.Fragment r0 = LIZ(r0)
            return r0
        L64:
            int r2 = r2 + 1
            goto Lb
        L67:
            java.lang.Object r0 = r5.get(r3)
            androidx.fragment.app.Fragment r0 = (androidx.fragment.app.Fragment) r0
            if (r0 == 0) goto L71
            goto L37
        L70:
            return r0
        L71:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0WOV.LIZJ(java.util.List):androidx.fragment.app.Fragment");
    }

    public static Fragment LIZLLL(List<Fragment> list) {
        int i = 0;
        while (true) {
            ArrayList arrayList = (ArrayList) list;
            if (i >= arrayList.size()) {
                return null;
            }
            Fragment fragment = (Fragment) arrayList.get(i);
            if (fragment.getTag() != null && fragment.getTag().startsWith("android:switcher:") && fragment.getUserVisibleHint() && fragment.getHost() != null) {
                if (fragment.getHost() != null && fragment.getChildFragmentManager() != null) {
                    List<Fragment> fragments = fragment.getChildFragmentManager().getFragments();
                    if (fragments.size() > 0) {
                        return LIZ(fragments);
                    }
                    return fragment;
                }
                return fragment;
            }
            i++;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:79:0x00d8, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static androidx.fragment.app.Fragment LIZ(java.util.List<androidx.fragment.app.Fragment> r8) {
        /*
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            r7 = 0
            r5 = 0
            r4 = 0
        Ld:
            int r0 = r8.size()
            if (r7 >= r0) goto L40
            java.lang.Object r3 = r8.get(r7)
            androidx.fragment.app.Fragment r3 = (androidx.fragment.app.Fragment) r3
            boolean r0 = r3.isAdded()
            if (r0 == 0) goto L37
            boolean r0 = r3.isHidden()
            if (r0 != 0) goto L37
            java.lang.String r1 = r3.getTag()
            if (r1 == 0) goto L3a
            java.lang.String r0 = "android:switcher:"
            boolean r0 = r1.startsWith(r0)
            if (r0 == 0) goto L3a
            r4 = 1
        L34:
            r2.add(r3)
        L37:
            int r7 = r7 + 1
            goto Ld
        L3a:
            r6.add(r3)
            int r5 = r5 + 1
            goto L34
        L40:
            if (r5 != 0) goto L47
            androidx.fragment.app.Fragment r0 = LIZLLL(r2)
            return r0
        L47:
            r8 = 0
            if (r4 == 0) goto Le6
            r7 = 0
        L4b:
            int r0 = r6.size()
            if (r7 >= r0) goto Le1
            java.lang.Object r3 = r6.get(r7)
            androidx.fragment.app.Fragment r3 = (androidx.fragment.app.Fragment) r3
            android.view.View r5 = r3.getView()
            if (r5 == 0) goto Ld8
            X.0WOX r0 = X.C0WOV.LIZIZ
            if (r0 != 0) goto L6e
            X.0j8G r0 = X.C1273370j8G.LIZ
            r0.getClass()
            boolean r0 = X.C1273370j8G.LIZJ
            if (r0 == 0) goto Ld6
            X.0WOX r0 = X.C1273370j8G.LIZIZ
        L6c:
            X.C0WOV.LIZIZ = r0
        L6e:
            boolean r0 = r5 instanceof android.view.ViewGroup
            if (r0 == 0) goto Ld8
            r4 = 0
        L73:
            r1 = r5
            android.view.ViewGroup r1 = (android.view.ViewGroup) r1
            int r0 = r1.getChildCount()
            if (r4 >= r0) goto Ld8
            android.view.View r0 = r1.getChildAt(r4)
            boolean r0 = r0 instanceof androidx.viewpager.widget.ViewPager
            if (r0 != 0) goto La4
            X.0WOX r0 = X.C0WOV.LIZIZ
            if (r0 == 0) goto Ld3
            boolean r0 = r0.LIZ()
            if (r0 == 0) goto Ld3
            android.view.View r0 = r1.getChildAt(r4)
            if (r0 == 0) goto Ld3
            java.lang.Class r0 = r0.getClass()
            java.lang.String r1 = r0.getSimpleName()
            java.lang.String r0 = "ViewPager"
            boolean r0 = r1.contains(r0)
            if (r0 == 0) goto Ld3
        La4:
            java.lang.Object r0 = r3.getHost()
            if (r0 == 0) goto Ldc
            java.lang.Object r0 = r3.getHost()
            if (r0 == 0) goto Ldc
            androidx.fragment.app.FragmentManager r0 = r3.getChildFragmentManager()
            if (r0 == 0) goto Ldc
            androidx.fragment.app.FragmentManager r0 = r3.getChildFragmentManager()
            java.util.List r0 = r0.getFragments()
            int r0 = r0.size()
            if (r0 <= 0) goto Ldc
            androidx.fragment.app.FragmentManager r0 = r3.getChildFragmentManager()
            java.util.List r0 = r0.getFragments()
            androidx.fragment.app.Fragment r0 = LIZ(r0)
            if (r0 == 0) goto Ldc
            return r0
        Ld3:
            int r4 = r4 + 1
            goto L73
        Ld6:
            r0 = r8
            goto L6c
        Ld8:
            int r7 = r7 + 1
            goto L4b
        Ldc:
            androidx.fragment.app.Fragment r0 = LIZLLL(r2)
            return r0
        Le1:
            androidx.fragment.app.Fragment r0 = LIZJ(r6)
            return r0
        Le6:
            int r0 = r2.size()
            if (r0 <= 0) goto Lf0
            androidx.fragment.app.Fragment r8 = LIZJ(r2)
        Lf0:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0WOV.LIZ(java.util.List):androidx.fragment.app.Fragment");
    }
}
