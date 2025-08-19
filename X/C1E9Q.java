package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.collection.RenamedArrayMap;
import androidx.core.app.SharedElementCallback;
import androidx.core.view.OneShotPreDrawListener;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.SpecialEffectsController;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import t.TimonTransmit;

/* renamed from: X.1E9Q, reason: invalid class name */
/* loaded from: classes46.dex */
public class C1E9Q extends SpecialEffectsController {
    public C1E9Q(ViewGroup viewGroup) {
        super(viewGroup);
    }

    public static void LJIIIZ(ArrayList arrayList, View view) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (C395660FWn.LIZIZ(viewGroup)) {
                if (!arrayList.contains(view)) {
                    arrayList.add(viewGroup);
                    return;
                }
                return;
            }
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                if (childAt.getVisibility() == 0) {
                    LJIIIZ(arrayList, childAt);
                }
            }
            return;
        }
        if (arrayList.contains(view)) {
            return;
        }
        arrayList.add(view);
    }

    public static void LJIIJ(RenamedArrayMap renamedArrayMap, View view) {
        String transitionName = ViewCompat.getTransitionName(view);
        if (transitionName != null) {
            renamedArrayMap.put(transitionName, view);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                if (childAt.getVisibility() == 0) {
                    LJIIJ(renamedArrayMap, childAt);
                }
            }
        }
    }

    public static void LJIIJJI(RenamedArrayMap renamedArrayMap, Collection collection) {
        Iterator it = renamedArrayMap.entrySet().iterator();
        while (it.hasNext()) {
            if (!collection.contains(ViewCompat.getTransitionName((View) ((Map.Entry) it.next()).getValue()))) {
                it.remove();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.SpecialEffectsController
    public final void LIZIZ(List<SpecialEffectsController.Operation> list, final boolean z) {
        boolean z2;
        boolean z3;
        SharedElementCallback enterTransitionCallback;
        SharedElementCallback exitTransitionCallback;
        int i;
        final View view;
        String strLJII;
        final boolean z4;
        boolean z5;
        ArrayList arrayList = (ArrayList) list;
        Iterator it = arrayList.iterator();
        final SpecialEffectsController.Operation operation = null;
        final SpecialEffectsController.Operation operation2 = null;
        while (it.hasNext()) {
            SpecialEffectsController.Operation operation3 = (SpecialEffectsController.Operation) it.next();
            SpecialEffectsController.Operation.State stateFrom = SpecialEffectsController.Operation.State.from(operation3.LIZJ.mView);
            int i2 = C1E9K.LIZ[operation3.LIZ.ordinal()];
            if (i2 != 1 && i2 != 2 && i2 != 3) {
                if (i2 == 4 && stateFrom != SpecialEffectsController.Operation.State.VISIBLE) {
                    operation2 = operation3;
                }
            } else if (stateFrom == SpecialEffectsController.Operation.State.VISIBLE && operation == null) {
                operation = operation3;
            }
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        final ArrayList arrayList4 = new ArrayList(list);
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            final SpecialEffectsController.Operation operation4 = (SpecialEffectsController.Operation) it2.next();
            final C567980M9h c567980M9h = new C567980M9h();
            operation4.LIZLLL();
            operation4.LJ.add(c567980M9h);
            arrayList2.add(new C1E9T(operation4, c567980M9h, z) { // from class: X.1E9W
                public final boolean LIZJ;
                public boolean LIZLLL;
                public C2280891E9k LJ;

                public final C2280891E9k LIZJ(Context context) {
                    boolean z6;
                    if (this.LIZLLL) {
                        return this.LJ;
                    }
                    SpecialEffectsController.Operation operation5 = this.LIZ;
                    Fragment fragment = operation5.LIZJ;
                    if (operation5.LIZ == SpecialEffectsController.Operation.State.VISIBLE) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    C2280891E9k c2280891E9kLIZ = C1E93.LIZ(context, fragment, z6, this.LIZJ);
                    this.LJ = c2280891E9kLIZ;
                    this.LIZLLL = true;
                    return c2280891E9kLIZ;
                }

                {
                    this.LIZJ = z;
                }
            });
            C567980M9h c567980M9h2 = new C567980M9h();
            operation4.LIZLLL();
            operation4.LJ.add(c567980M9h2);
            if (!z ? operation4 == operation2 : operation4 == operation) {
                z5 = true;
            } else {
                z5 = false;
            }
            arrayList3.add(new C1E9S(operation4, c567980M9h2, z, z5));
            ((ArrayList) operation4.LIZLLL).add(new Runnable() { // from class: X.1E9L
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (arrayList4.contains(operation4)) {
                        arrayList4.remove(operation4);
                        C1E9Q c1e9q = this.c;
                        SpecialEffectsController.Operation operation5 = operation4;
                        c1e9q.getClass();
                        operation5.LIZ.applyState(operation5.LIZJ.mView);
                    }
                }
            });
        }
        HashMap map = new HashMap();
        Iterator it3 = arrayList3.iterator();
        final C1E9R c1e9r = null;
        while (it3.hasNext()) {
            C1E9S c1e9s = (C1E9S) it3.next();
            if (!c1e9s.LIZIZ()) {
                C1E9R c1e9rLIZJ = c1e9s.LIZJ(c1e9s.LIZJ);
                C1E9R c1e9rLIZJ2 = c1e9s.LIZJ(c1e9s.LJ);
                if (c1e9rLIZJ != null) {
                    if (c1e9rLIZJ2 != null && c1e9rLIZJ != c1e9rLIZJ2) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Mixing framework transitions and AndroidX transitions is not allowed. Fragment ");
                        sb.append(c1e9s.LIZ.LIZJ);
                        sb.append(" returned Transition ");
                        sb.append(c1e9s.LIZJ);
                        sb.append(" which uses a different Transition  type than its shared element transition ");
                        sb.append(c1e9s.LJ);
                        throw new IllegalArgumentException(StringBuilderCache.release(sb));
                    }
                } else {
                    c1e9rLIZJ = c1e9rLIZJ2;
                }
                if (c1e9r == null) {
                    c1e9r = c1e9rLIZJ;
                } else if (c1e9rLIZJ != null && c1e9r != c1e9rLIZJ) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("Mixing framework transitions and AndroidX transitions is not allowed. Fragment ");
                    sb2.append(c1e9s.LIZ.LIZJ);
                    sb2.append(" returned Transition ");
                    sb2.append(c1e9s.LIZJ);
                    sb2.append(" which uses a different Transition  type than other Fragments.");
                    throw new IllegalArgumentException(StringBuilderCache.release(sb2));
                }
            }
        }
        if (c1e9r == null) {
            Iterator it4 = arrayList3.iterator();
            while (it4.hasNext()) {
                C1E9T c1e9t = (C1E9T) it4.next();
                map.put(c1e9t.LIZ, Boolean.FALSE);
                c1e9t.LIZ();
            }
        } else {
            View view2 = new View(this.LIZ.getContext());
            final Rect rect = new Rect();
            ArrayList<View> arrayList5 = new ArrayList<>();
            ArrayList<View> arrayList6 = new ArrayList<>();
            RenamedArrayMap renamedArrayMap = new RenamedArrayMap();
            Iterator it5 = arrayList3.iterator();
            Object objWrapTransitionInSet = null;
            View view3 = null;
            boolean z6 = false;
            while (it5.hasNext()) {
                Object obj = ((C1E9S) it5.next()).LJ;
                if (obj != null && operation != null && operation2 != null) {
                    objWrapTransitionInSet = c1e9r.wrapTransitionInSet(c1e9r.cloneTransition(obj));
                    ArrayList<String> sharedElementSourceNames = operation2.LIZJ.getSharedElementSourceNames();
                    ArrayList<String> sharedElementSourceNames2 = operation.LIZJ.getSharedElementSourceNames();
                    ArrayList<String> sharedElementTargetNames = operation.LIZJ.getSharedElementTargetNames();
                    for (int i3 = 0; i3 < sharedElementTargetNames.size(); i3++) {
                        int iIndexOf = sharedElementSourceNames.indexOf(sharedElementTargetNames.get(i3));
                        if (iIndexOf != -1) {
                            sharedElementSourceNames.set(iIndexOf, sharedElementSourceNames2.get(i3));
                        }
                    }
                    ArrayList<String> sharedElementTargetNames2 = operation2.LIZJ.getSharedElementTargetNames();
                    if (!z) {
                        enterTransitionCallback = operation.LIZJ.getExitTransitionCallback();
                        exitTransitionCallback = operation2.LIZJ.getEnterTransitionCallback();
                    } else {
                        enterTransitionCallback = operation.LIZJ.getEnterTransitionCallback();
                        exitTransitionCallback = operation2.LIZJ.getExitTransitionCallback();
                    }
                    int size = sharedElementSourceNames.size();
                    for (int i4 = 0; i4 < size; i4++) {
                        renamedArrayMap.put(sharedElementSourceNames.get(i4), sharedElementTargetNames2.get(i4));
                    }
                    RenamedArrayMap renamedArrayMap2 = new RenamedArrayMap();
                    LJIIJ(renamedArrayMap2, operation.LIZJ.mView);
                    renamedArrayMap2.retainAll(sharedElementSourceNames);
                    if (enterTransitionCallback != null) {
                        enterTransitionCallback.onMapSharedElements(sharedElementSourceNames, renamedArrayMap2);
                        for (int size2 = sharedElementSourceNames.size() - 1; size2 >= 0; size2--) {
                            String str = sharedElementSourceNames.get(size2);
                            View view4 = (View) renamedArrayMap2.get(str);
                            if (view4 == null) {
                                renamedArrayMap.remove(str);
                            } else if (!str.equals(ViewCompat.getTransitionName(view4))) {
                                renamedArrayMap.put(ViewCompat.getTransitionName(view4), renamedArrayMap.remove(str));
                            }
                        }
                    } else {
                        renamedArrayMap.retainAll(renamedArrayMap2.keySet());
                    }
                    final RenamedArrayMap renamedArrayMap3 = new RenamedArrayMap();
                    LJIIJ(renamedArrayMap3, operation2.LIZJ.mView);
                    renamedArrayMap3.retainAll(sharedElementTargetNames2);
                    renamedArrayMap3.retainAll(renamedArrayMap.values());
                    if (exitTransitionCallback != null) {
                        exitTransitionCallback.onMapSharedElements(sharedElementTargetNames2, renamedArrayMap3);
                        for (int size3 = sharedElementTargetNames2.size() - 1; size3 >= 0; size3--) {
                            String str2 = sharedElementTargetNames2.get(size3);
                            View view5 = (View) renamedArrayMap3.get(str2);
                            if (view5 == null) {
                                String strLJII2 = C1E9P.LJII(str2, renamedArrayMap);
                                if (strLJII2 != null) {
                                    renamedArrayMap.remove(strLJII2);
                                }
                            } else if (!str2.equals(ViewCompat.getTransitionName(view5)) && (strLJII = C1E9P.LJII(str2, renamedArrayMap)) != null) {
                                renamedArrayMap.put(strLJII, ViewCompat.getTransitionName(view5));
                            }
                        }
                    } else {
                        int[] iArr = C1E9P.LIZ;
                        int size4 = renamedArrayMap.size();
                        while (true) {
                            size4--;
                            if (size4 < 0) {
                                break;
                            } else if (!renamedArrayMap3.containsKey(renamedArrayMap.valueAt(size4))) {
                                renamedArrayMap.removeAt(size4);
                            }
                        }
                    }
                    LJIIJJI(renamedArrayMap2, renamedArrayMap.keySet());
                    LJIIJJI(renamedArrayMap3, renamedArrayMap.values());
                    if (renamedArrayMap.isEmpty()) {
                        arrayList5.clear();
                        arrayList6.clear();
                        objWrapTransitionInSet = null;
                    } else {
                        C1E9P.LIZJ(operation2.LIZJ, operation.LIZJ, z, renamedArrayMap2, true);
                        OneShotPreDrawListener.add(this.LIZ, new Runnable() { // from class: X.1E9d
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                C1E9P.LIZJ(operation2.LIZJ, operation.LIZJ, z, renamedArrayMap3, false);
                            }
                        });
                        arrayList5.addAll(renamedArrayMap2.values());
                        if (!sharedElementSourceNames.isEmpty()) {
                            i = 0;
                            view3 = (View) renamedArrayMap2.get(sharedElementSourceNames.get(0));
                            c1e9r.setEpicenter(objWrapTransitionInSet, view3);
                        } else {
                            i = 0;
                        }
                        arrayList6.addAll(renamedArrayMap3.values());
                        if (!sharedElementTargetNames2.isEmpty() && (view = (View) renamedArrayMap3.get(sharedElementTargetNames2.get(i))) != null) {
                            OneShotPreDrawListener.add(this.LIZ, new Runnable() { // from class: X.1CHf
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    c1e9r.getBoundsOnScreen(view, rect);
                                }
                            });
                            z6 = true;
                        }
                        c1e9r.setSharedElementTargets(objWrapTransitionInSet, view2, arrayList5);
                        c1e9r.scheduleRemoveTargets(objWrapTransitionInSet, null, null, null, null, objWrapTransitionInSet, arrayList6);
                        Boolean bool = Boolean.TRUE;
                        map.put(operation, bool);
                        map.put(operation2, bool);
                    }
                }
            }
            ArrayList arrayList7 = new ArrayList();
            Iterator it6 = arrayList3.iterator();
            Object objMergeTransitionsTogether = null;
            Object objMergeTransitionsTogether2 = null;
            while (it6.hasNext()) {
                C1E9S c1e9s2 = (C1E9S) it6.next();
                if (c1e9s2.LIZIZ()) {
                    map.put(c1e9s2.LIZ, Boolean.FALSE);
                    c1e9s2.LIZ();
                } else {
                    SpecialEffectsController.Operation operation5 = operation2;
                    Object objCloneTransition = c1e9r.cloneTransition(c1e9s2.LIZJ);
                    SpecialEffectsController.Operation operation6 = c1e9s2.LIZ;
                    if (objWrapTransitionInSet != null && (operation6 == operation || operation6 == operation2)) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (objCloneTransition == null) {
                        if (!z3) {
                            map.put(operation6, Boolean.FALSE);
                            c1e9s2.LIZ();
                        }
                    } else {
                        final ArrayList<View> arrayList8 = new ArrayList<>();
                        LJIIIZ(arrayList8, operation6.LIZJ.mView);
                        if (z3) {
                            if (operation6 == operation) {
                                arrayList8.removeAll(arrayList5);
                            } else {
                                arrayList8.removeAll(arrayList6);
                            }
                        }
                        if (arrayList8.isEmpty()) {
                            c1e9r.addTarget(objCloneTransition, view2);
                        } else {
                            c1e9r.addTargets(objCloneTransition, arrayList8);
                            c1e9r.scheduleRemoveTargets(objCloneTransition, objCloneTransition, arrayList8, null, null, null, null);
                            if (operation6.LIZ == SpecialEffectsController.Operation.State.GONE) {
                                arrayList4.remove(operation6);
                                ArrayList<View> arrayList9 = new ArrayList<>(arrayList8);
                                arrayList9.remove(operation6.LIZJ.mView);
                                c1e9r.scheduleHideFragmentView(objCloneTransition, operation6.LIZJ.mView, arrayList9);
                                OneShotPreDrawListener.add(this.LIZ, new Runnable() { // from class: X.1E9s
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        C1E9P.LJIIJJI(4, arrayList8);
                                    }
                                });
                            }
                        }
                        if (operation6.LIZ == SpecialEffectsController.Operation.State.VISIBLE) {
                            arrayList7.addAll(arrayList8);
                            if (z6) {
                                c1e9r.setEpicenter(objCloneTransition, rect);
                            }
                        } else {
                            c1e9r.setEpicenter(objCloneTransition, view3);
                        }
                        map.put(operation6, Boolean.TRUE);
                        if (c1e9s2.LIZLLL) {
                            objMergeTransitionsTogether2 = c1e9r.mergeTransitionsTogether(objMergeTransitionsTogether2, objCloneTransition, null);
                        } else {
                            objMergeTransitionsTogether = c1e9r.mergeTransitionsTogether(objMergeTransitionsTogether, objCloneTransition, null);
                        }
                    }
                    operation2 = operation5;
                }
            }
            Object objMergeTransitionsInSequence = c1e9r.mergeTransitionsInSequence(objMergeTransitionsTogether2, objMergeTransitionsTogether, objWrapTransitionInSet);
            Iterator it7 = arrayList3.iterator();
            while (it7.hasNext()) {
                final C1E9S c1e9s3 = (C1E9S) it7.next();
                if (!c1e9s3.LIZIZ()) {
                    Object obj2 = c1e9s3.LIZJ;
                    SpecialEffectsController.Operation operation7 = c1e9s3.LIZ;
                    if (objWrapTransitionInSet != null && (operation7 == operation || operation7 == operation2)) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (obj2 != null || z2) {
                        if (!ViewCompat.isLaidOut(this.LIZ)) {
                            FragmentManager.isLoggingEnabled(2);
                            c1e9s3.LIZ();
                        } else {
                            c1e9r.setListenerForTransitionEnd(c1e9s3.LIZ.LIZJ, objMergeTransitionsInSequence, c1e9s3.LIZIZ, new Runnable() { // from class: X.1E9t
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    c1e9s3.LIZ();
                                }
                            });
                        }
                    }
                }
            }
            if (ViewCompat.isLaidOut(this.LIZ)) {
                C1E9P.LJIIJJI(4, arrayList7);
                ArrayList<String> arrayListPrepareSetNameOverridesReordered = c1e9r.prepareSetNameOverridesReordered(arrayList6);
                c1e9r.beginDelayedTransition(this.LIZ, objMergeTransitionsInSequence);
                c1e9r.setNameOverridesReordered(this.LIZ, arrayList5, arrayList6, arrayListPrepareSetNameOverridesReordered, renamedArrayMap);
                C1E9P.LJIIJJI(0, arrayList7);
                c1e9r.swapSharedElementTargets(objWrapTransitionInSet, arrayList5, arrayList6);
            }
        }
        boolean zContainsValue = map.containsValue(Boolean.TRUE);
        final ViewGroup viewGroup = this.LIZ;
        Context context = viewGroup.getContext();
        ArrayList arrayList10 = new ArrayList();
        Iterator it8 = arrayList2.iterator();
        boolean z7 = false;
        while (it8.hasNext()) {
            final C1E9W c1e9w = (C1E9W) it8.next();
            if (c1e9w.LIZIZ()) {
                c1e9w.LIZ();
            } else {
                C2280891E9k c2280891E9kLIZJ = c1e9w.LIZJ(context);
                if (c2280891E9kLIZJ == null) {
                    c1e9w.LIZ();
                } else {
                    final Animator animator = c2280891E9kLIZJ.LIZIZ;
                    if (animator == null) {
                        arrayList10.add(c1e9w);
                    } else {
                        final SpecialEffectsController.Operation operation8 = c1e9w.LIZ;
                        Fragment fragment = operation8.LIZJ;
                        if (Boolean.TRUE.equals(map.get(operation8))) {
                            FragmentManager.isLoggingEnabled(2);
                            c1e9w.LIZ();
                        } else {
                            if (operation8.LIZ == SpecialEffectsController.Operation.State.GONE) {
                                z4 = true;
                                arrayList4.remove(operation8);
                            } else {
                                z4 = false;
                            }
                            final View view6 = fragment.mView;
                            viewGroup.startViewTransition(view6);
                            TimonTransmit.android_animation_Animator_addListener(animator, new AnimatorListenerAdapter() { // from class: X.1E9Y
                                public DelegateAnimatorListener _d_p;

                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                public final void onAnimationEnd(Animator animator2) {
                                    viewGroup.endViewTransition(view6);
                                    if (z4) {
                                        operation8.LIZ.applyState(view6);
                                    }
                                    LIZ();
                                }
                            });
                            animator.setTarget(view6);
                            animator.start();
                            c1e9w.LIZIZ.LIZJ(new InterfaceC567990M9i() { // from class: X.1EA3
                                @Override // X.InterfaceC567990M9i
                                public final void onCancel() {
                                    animator.end();
                                }
                            });
                            z7 = true;
                        }
                    }
                }
            }
        }
        Iterator it9 = arrayList10.iterator();
        while (it9.hasNext()) {
            final C1E9W c1e9w2 = (C1E9W) it9.next();
            SpecialEffectsController.Operation operation9 = c1e9w2.LIZ;
            Fragment fragment2 = operation9.LIZJ;
            if (zContainsValue) {
                FragmentManager.isLoggingEnabled(2);
                c1e9w2.LIZ();
            } else if (z7) {
                FragmentManager.isLoggingEnabled(2);
                c1e9w2.LIZ();
            } else {
                final View view7 = fragment2.mView;
                C2280891E9k c2280891E9kLIZJ2 = c1e9w2.LIZJ(context);
                c2280891E9kLIZJ2.getClass();
                Animation animation = c2280891E9kLIZJ2.LIZ;
                animation.getClass();
                if (operation9.LIZ != SpecialEffectsController.Operation.State.REMOVED) {
                    view7.startAnimation(animation);
                    c1e9w2.LIZ();
                } else {
                    viewGroup.startViewTransition(view7);
                    C1E9V c1e9v = new C1E9V(animation, viewGroup, view7);
                    c1e9v.setAnimationListener(new AnimationAnimationListenerC2280921E9n(view7, viewGroup, c1e9w2));
                    view7.startAnimation(c1e9v);
                }
                c1e9w2.LIZIZ.LIZJ(new InterfaceC567990M9i() { // from class: X.1E9i
                    @Override // X.InterfaceC567990M9i
                    public final void onCancel() {
                        view7.clearAnimation();
                        viewGroup.endViewTransition(view7);
                        LIZ();
                    }
                });
            }
        }
        Iterator it10 = arrayList4.iterator();
        while (it10.hasNext()) {
            SpecialEffectsController.Operation operation10 = (SpecialEffectsController.Operation) it10.next();
            operation10.LIZ.applyState(operation10.LIZJ.mView);
        }
        arrayList4.clear();
    }
}
