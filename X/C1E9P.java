package X;

import android.graphics.Rect;
import android.transition.Transition;
import android.transition.TransitionManager;
import android.transition.TransitionSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.collection.RenamedArrayMap;
import androidx.core.app.SharedElementCallback;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* renamed from: X.1E9P, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1E9P {
    public static final int[] LIZ = {0, 3, 0, 1, 5, 4, 7, 6, 9, 8, 10};
    public static final C2280811E9c LIZIZ = new C1E9R() { // from class: X.1E9c
        @Override // X.C1E9R
        public final boolean canHandle(Object obj) {
            return obj instanceof Transition;
        }

        @Override // X.C1E9R
        public final Object cloneTransition(Object obj) {
            if (obj != null) {
                return ((Transition) obj).clone();
            }
            return null;
        }

        @Override // X.C1E9R
        public final Object wrapTransitionInSet(Object obj) {
            if (obj == null) {
                return null;
            }
            TransitionSet transitionSet = new TransitionSet();
            transitionSet.addTransition((Transition) obj);
            return transitionSet;
        }

        public static boolean LIZ(Transition transition) {
            if (C1E9R.isNullOrEmpty(transition.getTargetIds()) && C1E9R.isNullOrEmpty(transition.getTargetNames()) && C1E9R.isNullOrEmpty(transition.getTargetTypes())) {
                return false;
            }
            return true;
        }

        @Override // X.C1E9R
        public final void addTarget(Object obj, View view) {
            if (obj != null) {
                ((Transition) obj).addTarget(view);
            }
        }

        @Override // X.C1E9R
        public final void beginDelayedTransition(ViewGroup viewGroup, Object obj) {
            TransitionManager.beginDelayedTransition(viewGroup, (Transition) obj);
        }

        @Override // X.C1E9R
        public final void removeTarget(Object obj, View view) {
            if (obj != null) {
                ((Transition) obj).removeTarget(view);
            }
        }

        @Override // X.C1E9R
        public final void setEpicenter(Object obj, final Rect rect) {
            if (obj != null) {
                ((Transition) obj).setEpicenterCallback(new Transition.EpicenterCallback() { // from class: X.1EA1
                    @Override // android.transition.Transition.EpicenterCallback
                    public final Rect onGetEpicenter(Transition transition) {
                        Rect rect2 = rect;
                        if (rect2 != null && !rect2.isEmpty()) {
                            return rect;
                        }
                        return null;
                    }
                });
            }
        }

        @Override // X.C1E9R
        public final void setEpicenter(Object obj, View view) {
            if (view != null) {
                final Rect rect = new Rect();
                getBoundsOnScreen(view, rect);
                ((Transition) obj).setEpicenterCallback(new Transition.EpicenterCallback() { // from class: X.1EA0
                    @Override // android.transition.Transition.EpicenterCallback
                    public final Rect onGetEpicenter(Transition transition) {
                        return rect;
                    }
                });
            }
        }

        @Override // X.C1E9R
        public final void addTargets(Object obj, ArrayList<View> arrayList) {
            Transition transition = (Transition) obj;
            if (transition == null) {
                return;
            }
            int i = 0;
            if (transition instanceof TransitionSet) {
                TransitionSet transitionSet = (TransitionSet) transition;
                int transitionCount = transitionSet.getTransitionCount();
                while (i < transitionCount) {
                    addTargets(transitionSet.getTransitionAt(i), arrayList);
                    i++;
                }
                return;
            }
            if (!LIZ(transition) && C1E9R.isNullOrEmpty(transition.getTargets())) {
                int size = arrayList.size();
                while (i < size) {
                    transition.addTarget(arrayList.get(i));
                    i++;
                }
            }
        }

        @Override // X.C1E9R
        public final void scheduleHideFragmentView(Object obj, final View view, final ArrayList<View> arrayList) {
            ((Transition) obj).addListener(new Transition.TransitionListener() { // from class: X.08aa
                @Override // android.transition.Transition.TransitionListener
                public final void onTransitionCancel(Transition transition) {
                }

                @Override // android.transition.Transition.TransitionListener
                public final void onTransitionPause(Transition transition) {
                }

                @Override // android.transition.Transition.TransitionListener
                public final void onTransitionResume(Transition transition) {
                }

                @Override // android.transition.Transition.TransitionListener
                public final void onTransitionStart(Transition transition) {
                    transition.removeListener(this);
                    transition.addListener(this);
                }

                @Override // android.transition.Transition.TransitionListener
                public final void onTransitionEnd(Transition transition) {
                    transition.removeListener(this);
                    view.setVisibility(8);
                    int size = arrayList.size();
                    for (int i = 0; i < size; i++) {
                        ((View) arrayList.get(i)).setVisibility(0);
                    }
                }
            });
        }

        @Override // X.C1E9R
        public final Object mergeTransitionsTogether(Object obj, Object obj2, Object obj3) {
            TransitionSet transitionSet = new TransitionSet();
            if (obj != null) {
                transitionSet.addTransition((Transition) obj);
            }
            if (obj2 != null) {
                transitionSet.addTransition((Transition) obj2);
            }
            if (obj3 != null) {
                transitionSet.addTransition((Transition) obj3);
            }
            return transitionSet;
        }

        @Override // X.C1E9R
        public final void swapSharedElementTargets(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2) {
            Transition transition = (Transition) obj;
            if (transition != null) {
                transition.getTargets().clear();
                transition.getTargets().addAll(arrayList2);
                replaceTargets(transition, arrayList, arrayList2);
            }
        }

        @Override // X.C1E9R
        public final Object mergeTransitionsInSequence(Object obj, Object obj2, Object obj3) {
            Transition ordering = (Transition) obj;
            Transition transition = (Transition) obj2;
            Transition transition2 = (Transition) obj3;
            if (ordering != null) {
                if (transition != null) {
                    ordering = new TransitionSet().addTransition(ordering).addTransition(transition).setOrdering(1);
                }
            } else if (transition != null) {
                ordering = transition;
            } else {
                ordering = null;
            }
            if (transition2 != null) {
                TransitionSet transitionSet = new TransitionSet();
                if (ordering != null) {
                    transitionSet.addTransition(ordering);
                }
                transitionSet.addTransition(transition2);
                return transitionSet;
            }
            return ordering;
        }

        @Override // X.C1E9R
        public final void setSharedElementTargets(Object obj, View view, ArrayList<View> arrayList) {
            Transition transition = (Transition) obj;
            List<View> targets = transition.getTargets();
            targets.clear();
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                C1E9R.bfsAddViewChildren(targets, arrayList.get(i));
            }
            targets.add(view);
            arrayList.add(view);
            addTargets(transition, arrayList);
        }

        @Override // X.C1E9R
        public final void replaceTargets(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2) {
            List<View> targets;
            Transition transition = (Transition) obj;
            int i = 0;
            if (transition instanceof TransitionSet) {
                TransitionSet transitionSet = (TransitionSet) transition;
                int transitionCount = transitionSet.getTransitionCount();
                while (i < transitionCount) {
                    replaceTargets(transitionSet.getTransitionAt(i), arrayList, arrayList2);
                    i++;
                }
                return;
            }
            if (!LIZ(transition) && (targets = transition.getTargets()) != null && targets.size() == arrayList.size() && targets.containsAll(arrayList)) {
                if (arrayList2 != null) {
                    int size = arrayList2.size();
                    while (i < size) {
                        transition.addTarget(arrayList2.get(i));
                        i++;
                    }
                }
                int size2 = arrayList.size();
                while (true) {
                    size2--;
                    if (size2 >= 0) {
                        transition.removeTarget(arrayList.get(size2));
                    } else {
                        return;
                    }
                }
            }
        }

        @Override // X.C1E9R
        public final void setListenerForTransitionEnd(Fragment fragment, Object obj, C567980M9h c567980M9h, final Runnable runnable) {
            ((Transition) obj).addListener(new Transition.TransitionListener() { // from class: X.18kW
                @Override // android.transition.Transition.TransitionListener
                public final void onTransitionCancel(Transition transition) {
                }

                @Override // android.transition.Transition.TransitionListener
                public final void onTransitionPause(Transition transition) {
                }

                @Override // android.transition.Transition.TransitionListener
                public final void onTransitionResume(Transition transition) {
                }

                @Override // android.transition.Transition.TransitionListener
                public final void onTransitionStart(Transition transition) {
                }

                @Override // android.transition.Transition.TransitionListener
                public final void onTransitionEnd(Transition transition) {
                    runnable.run();
                }
            });
        }

        @Override // X.C1E9R
        public final void scheduleRemoveTargets(Object obj, final Object obj2, final ArrayList<View> arrayList, final Object obj3, final ArrayList<View> arrayList2, final Object obj4, final ArrayList<View> arrayList3) {
            ((Transition) obj).addListener(new Transition.TransitionListener() { // from class: X.1E9o
                @Override // android.transition.Transition.TransitionListener
                public final void onTransitionCancel(Transition transition) {
                }

                @Override // android.transition.Transition.TransitionListener
                public final void onTransitionPause(Transition transition) {
                }

                @Override // android.transition.Transition.TransitionListener
                public final void onTransitionResume(Transition transition) {
                }

                @Override // android.transition.Transition.TransitionListener
                public final void onTransitionEnd(Transition transition) {
                    transition.removeListener(this);
                }

                @Override // android.transition.Transition.TransitionListener
                public final void onTransitionStart(Transition transition) {
                    Object obj5 = obj2;
                    if (obj5 != null) {
                        replaceTargets(obj5, arrayList, null);
                    }
                    Object obj6 = obj3;
                    if (obj6 != null) {
                        replaceTargets(obj6, arrayList2, null);
                    }
                    Object obj7 = obj4;
                    if (obj7 != null) {
                        replaceTargets(obj7, arrayList3, null);
                    }
                }
            });
        }
    };
    public static final C1E9R LIZJ;

    /* JADX WARN: Type inference failed for: r0v2, types: [X.1E9c] */
    static {
        C1E9R c1e9r;
        try {
            c1e9r = (C1E9R) GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("androidx.transition.FragmentTransitionSupport").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            c1e9r = null;
        }
        LIZJ = c1e9r;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static String LJII(String str, RenamedArrayMap renamedArrayMap) {
        int size = renamedArrayMap.size();
        for (int i = 0; i < size; i++) {
            if (str.equals(renamedArrayMap.valueAt(i))) {
                return (String) renamedArrayMap.keyAt(i);
            }
        }
        return null;
    }

    public static void LJIIJJI(int i, ArrayList arrayList) {
        if (arrayList == null) {
            return;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((View) arrayList.get(size)).setVisibility(i);
        }
    }

    public static C1E9R LJFF(Fragment fragment, Fragment fragment2) {
        ArrayList arrayList = new ArrayList();
        if (fragment != null) {
            Object exitTransition = fragment.getExitTransition();
            if (exitTransition != null) {
                arrayList.add(exitTransition);
            }
            Object returnTransition = fragment.getReturnTransition();
            if (returnTransition != null) {
                arrayList.add(returnTransition);
            }
            Object sharedElementReturnTransition = fragment.getSharedElementReturnTransition();
            if (sharedElementReturnTransition != null) {
                arrayList.add(sharedElementReturnTransition);
            }
        }
        if (fragment2 != null) {
            Object enterTransition = fragment2.getEnterTransition();
            if (enterTransition != null) {
                arrayList.add(enterTransition);
            }
            Object reenterTransition = fragment2.getReenterTransition();
            if (reenterTransition != null) {
                arrayList.add(reenterTransition);
            }
            Object sharedElementEnterTransition = fragment2.getSharedElementEnterTransition();
            if (sharedElementEnterTransition != null) {
                arrayList.add(sharedElementEnterTransition);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        C2280811E9c c2280811E9c = LIZIZ;
        if (c2280811E9c != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (c2280811E9c.canHandle(arrayList.get(i))) {
                }
            }
            return c2280811E9c;
        }
        C1E9R c1e9r = LIZJ;
        if (c1e9r != null) {
            int size2 = arrayList.size();
            for (int i2 = 0; i2 < size2; i2++) {
                if (c1e9r.canHandle(arrayList.get(i2))) {
                }
            }
            return c1e9r;
        }
        if (c2280811E9c == null && c1e9r == null) {
            return null;
        }
        throw new IllegalArgumentException("Invalid Transition types");
    }

    public static void LIZ(ArrayList<View> arrayList, RenamedArrayMap<String, View> renamedArrayMap, Collection<String> collection) {
        int size = renamedArrayMap.size();
        while (true) {
            size--;
            if (size >= 0) {
                View viewValueAt = renamedArrayMap.valueAt(size);
                if (collection.contains(ViewCompat.getTransitionName(viewValueAt))) {
                    arrayList.add(viewValueAt);
                }
            } else {
                return;
            }
        }
    }

    public static View LJIIIIZZ(RenamedArrayMap<String, View> renamedArrayMap, C2280791E9a c2280791E9a, Object obj, boolean z) {
        ArrayList<String> arrayList;
        String str;
        C2280761E8x c2280761E8x = c2280791E9a.LIZJ;
        if (obj != null && renamedArrayMap != null && (arrayList = c2280761E8x.mSharedElementSourceNames) != null && !arrayList.isEmpty()) {
            if (z) {
                str = c2280761E8x.mSharedElementSourceNames.get(0);
            } else {
                str = c2280761E8x.mSharedElementTargetNames.get(0);
            }
            return renamedArrayMap.get(str);
        }
        return null;
    }

    public static RenamedArrayMap<String, View> LJ(C1E9R c1e9r, RenamedArrayMap<String, String> renamedArrayMap, Object obj, C2280791E9a c2280791E9a) {
        SharedElementCallback exitTransitionCallback;
        ArrayList<String> arrayList;
        if (!renamedArrayMap.isEmpty() && obj != null) {
            Fragment fragment = c2280791E9a.LIZLLL;
            RenamedArrayMap<String, View> renamedArrayMap2 = new RenamedArrayMap<>();
            c1e9r.findNamedViews(renamedArrayMap2, fragment.requireView());
            C2280761E8x c2280761E8x = c2280791E9a.LJFF;
            if (c2280791E9a.LJ) {
                exitTransitionCallback = fragment.getEnterTransitionCallback();
                arrayList = c2280761E8x.mSharedElementTargetNames;
            } else {
                exitTransitionCallback = fragment.getExitTransitionCallback();
                arrayList = c2280761E8x.mSharedElementSourceNames;
            }
            if (arrayList != null) {
                renamedArrayMap2.retainAll(arrayList);
            }
            if (exitTransitionCallback != null) {
                exitTransitionCallback.onMapSharedElements(arrayList, renamedArrayMap2);
                int size = arrayList.size();
                while (true) {
                    size--;
                    if (size < 0) {
                        break;
                    }
                    String str = arrayList.get(size);
                    View view = renamedArrayMap2.get(str);
                    if (view == null) {
                        renamedArrayMap.remove(str);
                    } else if (!str.equals(ViewCompat.getTransitionName(view))) {
                        renamedArrayMap.put(ViewCompat.getTransitionName(view), renamedArrayMap.remove(str));
                    }
                }
            } else {
                renamedArrayMap.retainAll(renamedArrayMap2.keySet());
            }
            return renamedArrayMap2;
        }
        renamedArrayMap.clear();
        return null;
    }

    public static RenamedArrayMap<String, View> LIZLLL(C1E9R c1e9r, RenamedArrayMap<String, String> renamedArrayMap, Object obj, C2280791E9a c2280791E9a) {
        SharedElementCallback enterTransitionCallback;
        ArrayList<String> arrayList;
        String strLJII;
        Fragment fragment = c2280791E9a.LIZ;
        View view = fragment.getView();
        if (!renamedArrayMap.isEmpty() && obj != null && view != null) {
            RenamedArrayMap<String, View> renamedArrayMap2 = new RenamedArrayMap<>();
            c1e9r.findNamedViews(renamedArrayMap2, view);
            C2280761E8x c2280761E8x = c2280791E9a.LIZJ;
            if (c2280791E9a.LIZIZ) {
                enterTransitionCallback = fragment.getExitTransitionCallback();
                arrayList = c2280761E8x.mSharedElementSourceNames;
            } else {
                enterTransitionCallback = fragment.getEnterTransitionCallback();
                arrayList = c2280761E8x.mSharedElementTargetNames;
            }
            if (arrayList != null) {
                renamedArrayMap2.retainAll(arrayList);
                renamedArrayMap2.retainAll(renamedArrayMap.values());
            }
            if (enterTransitionCallback != null) {
                enterTransitionCallback.onMapSharedElements(arrayList, renamedArrayMap2);
                int size = arrayList.size();
                while (true) {
                    size--;
                    if (size < 0) {
                        break;
                    }
                    String str = arrayList.get(size);
                    View view2 = renamedArrayMap2.get(str);
                    if (view2 == null) {
                        String strLJII2 = LJII(str, renamedArrayMap);
                        if (strLJII2 != null) {
                            renamedArrayMap.remove(strLJII2);
                        }
                    } else if (!str.equals(ViewCompat.getTransitionName(view2)) && (strLJII = LJII(str, renamedArrayMap)) != null) {
                        renamedArrayMap.put(strLJII, ViewCompat.getTransitionName(view2));
                    }
                }
            } else {
                int size2 = renamedArrayMap.size();
                while (true) {
                    size2--;
                    if (size2 < 0) {
                        break;
                    }
                    if (!renamedArrayMap2.containsKey(renamedArrayMap.valueAt(size2))) {
                        renamedArrayMap.removeAt(size2);
                    }
                }
            }
            return renamedArrayMap2;
        }
        renamedArrayMap.clear();
        return null;
    }

    public static void LIZJ(Fragment fragment, Fragment fragment2, boolean z, RenamedArrayMap<String, View> renamedArrayMap, boolean z2) {
        SharedElementCallback enterTransitionCallback;
        if (z) {
            enterTransitionCallback = fragment2.getEnterTransitionCallback();
        } else {
            enterTransitionCallback = fragment.getEnterTransitionCallback();
        }
        if (enterTransitionCallback != null) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            if (renamedArrayMap != null) {
                int size = renamedArrayMap.size();
                for (int i = 0; i < size; i++) {
                    arrayList2.add(renamedArrayMap.keyAt(i));
                    arrayList.add(renamedArrayMap.valueAt(i));
                }
            }
            if (z2) {
                enterTransitionCallback.onSharedElementStart(arrayList2, arrayList, null);
            } else {
                enterTransitionCallback.onSharedElementEnd(arrayList2, arrayList, null);
            }
        }
    }

    public static ArrayList<View> LJI(C1E9R c1e9r, Object obj, Fragment fragment, ArrayList<View> arrayList, View view) {
        if (obj != null) {
            ArrayList<View> arrayList2 = new ArrayList<>();
            View view2 = fragment.getView();
            if (view2 != null) {
                c1e9r.captureTransitioningViews(arrayList2, view2);
            }
            if (arrayList != null) {
                arrayList2.removeAll(arrayList);
            }
            if (!arrayList2.isEmpty()) {
                arrayList2.add(view);
                c1e9r.addTargets(obj, arrayList2);
            }
            return arrayList2;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x00e2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(X.C2280761E8x r9, X.C1E9B r10, android.util.SparseArray<X.C2280791E9a> r11, boolean r12, boolean r13) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 238
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1E9P.LIZIZ(X.1E8x, X.1E9B, android.util.SparseArray, boolean, boolean):void");
    }

    public static Object LJIIIZ(C1E9R c1e9r, Object obj, Object obj2, Object obj3, Fragment fragment, boolean z) {
        boolean allowEnterTransitionOverlap;
        if (obj != null && obj2 != null && fragment != null) {
            if (z) {
                allowEnterTransitionOverlap = fragment.getAllowReturnTransitionOverlap();
            } else {
                allowEnterTransitionOverlap = fragment.getAllowEnterTransitionOverlap();
            }
            if (!allowEnterTransitionOverlap) {
                return c1e9r.mergeTransitionsInSequence(obj2, obj, obj3);
            }
        }
        return c1e9r.mergeTransitionsTogether(obj2, obj, obj3);
    }

    public static void LJIIJ(C1E9R c1e9r, Object obj, Object obj2, RenamedArrayMap<String, View> renamedArrayMap, boolean z, C2280761E8x c2280761E8x) {
        String str;
        ArrayList<String> arrayList = c2280761E8x.mSharedElementSourceNames;
        if (arrayList != null && !arrayList.isEmpty()) {
            if (z) {
                str = c2280761E8x.mSharedElementTargetNames.get(0);
            } else {
                str = c2280761E8x.mSharedElementSourceNames.get(0);
            }
            View view = renamedArrayMap.get(str);
            c1e9r.setEpicenter(obj, view);
            if (obj2 != null) {
                c1e9r.setEpicenter(obj2, view);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:74:0x0193  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIIL(android.content.Context r46, X.AbstractC2258381DKv r47, java.util.ArrayList<X.C2280761E8x> r48, java.util.ArrayList<java.lang.Boolean> r49, int r50, int r51, boolean r52, X.C1EA6 r53) {
        /*
            Method dump skipped, instructions count: 1036
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1E9P.LJIIL(android.content.Context, X.1DKv, java.util.ArrayList, java.util.ArrayList, int, int, boolean, X.1EA6):void");
    }
}
