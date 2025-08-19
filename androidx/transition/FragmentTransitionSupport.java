package androidx.transition;

import X.C1CHZ;
import X.C1E9R;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.transition.Transition;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes43.dex */
public class FragmentTransitionSupport extends C1E9R {
    @Override // X.C1E9R
    public boolean canHandle(Object obj) {
        return obj instanceof Transition;
    }

    @Override // X.C1E9R
    public Object cloneTransition(Object obj) {
        if (obj != null) {
            return ((Transition) obj).mo86clone();
        }
        return null;
    }

    @Override // X.C1E9R
    public Object wrapTransitionInSet(Object obj) {
        if (obj == null) {
            return null;
        }
        TransitionSet transitionSet = new TransitionSet();
        transitionSet.addTransition((Transition) obj);
        return transitionSet;
    }

    public static boolean hasSimpleTarget(Transition transition) {
        if (C1E9R.isNullOrEmpty(transition.getTargetIds()) && C1E9R.isNullOrEmpty(transition.getTargetNames()) && C1E9R.isNullOrEmpty(transition.getTargetTypes())) {
            return false;
        }
        return true;
    }

    @Override // X.C1E9R
    public void addTarget(Object obj, View view) {
        if (obj != null) {
            ((Transition) obj).addTarget(view);
        }
    }

    @Override // X.C1E9R
    public void beginDelayedTransition(ViewGroup viewGroup, Object obj) {
        TransitionManager.beginDelayedTransition(viewGroup, (Transition) obj);
    }

    @Override // X.C1E9R
    public void removeTarget(Object obj, View view) {
        if (obj != null) {
            ((Transition) obj).removeTarget(view);
        }
    }

    @Override // X.C1E9R
    public void setEpicenter(Object obj, final Rect rect) {
        if (obj != null) {
            ((Transition) obj).setEpicenterCallback(new C1CHZ() { // from class: X.1CHY
                @Override // X.C1CHZ
                public final Rect LIZ() {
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
    public void setEpicenter(Object obj, View view) {
        if (view != null) {
            final Rect rect = new Rect();
            getBoundsOnScreen(view, rect);
            ((Transition) obj).setEpicenterCallback(new C1CHZ() { // from class: X.1CHa
                @Override // X.C1CHZ
                public final Rect LIZ() {
                    return rect;
                }
            });
        }
    }

    @Override // X.C1E9R
    public void addTargets(Object obj, ArrayList<View> arrayList) {
        Transition transition = (Transition) obj;
        if (transition == null) {
            return;
        }
        int i = 0;
        if (transition instanceof TransitionSet) {
            TransitionSet transitionSet = (TransitionSet) transition;
            int size = transitionSet.a.size();
            while (i < size) {
                addTargets(transitionSet.LIZIZ(i), arrayList);
                i++;
            }
            return;
        }
        if (!hasSimpleTarget(transition) && C1E9R.isNullOrEmpty(transition.getTargets())) {
            int size2 = arrayList.size();
            while (i < size2) {
                transition.addTarget(arrayList.get(i));
                i++;
            }
        }
    }

    @Override // X.C1E9R
    public void scheduleHideFragmentView(Object obj, final View view, final ArrayList<View> arrayList) {
        ((Transition) obj).addListener(new Transition.TransitionListener() { // from class: X.1CH2
            @Override // androidx.transition.Transition.TransitionListener
            public final void onTransitionCancel(Transition transition) {
            }

            @Override // androidx.transition.Transition.TransitionListener
            public final void onTransitionPause(Transition transition) {
            }

            @Override // androidx.transition.Transition.TransitionListener
            public final void onTransitionResume(Transition transition) {
            }

            @Override // androidx.transition.Transition.TransitionListener
            public final void onTransitionStart(Transition transition) {
            }

            @Override // androidx.transition.Transition.TransitionListener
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
    public Object mergeTransitionsTogether(Object obj, Object obj2, Object obj3) {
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
    public void swapSharedElementTargets(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2) {
        Transition transition = (Transition) obj;
        if (transition != null) {
            transition.getTargets().clear();
            transition.getTargets().addAll(arrayList2);
            replaceTargets(transition, arrayList, arrayList2);
        }
    }

    @Override // X.C1E9R
    public Object mergeTransitionsInSequence(Object obj, Object obj2, Object obj3) {
        Transition transition = (Transition) obj;
        Transition transition2 = (Transition) obj2;
        Transition transition3 = (Transition) obj3;
        Transition transition4 = transition;
        if (transition != null) {
            if (transition2 != null) {
                TransitionSet transitionSet = new TransitionSet();
                transitionSet.addTransition(transition);
                TransitionSet transitionSet2 = transitionSet;
                transitionSet2.addTransition(transition2);
                transitionSet2.setOrdering(1);
                transition4 = transitionSet2;
            }
        } else if (transition2 != null) {
            transition4 = transition2;
        } else {
            transition4 = null;
        }
        if (transition3 != null) {
            TransitionSet transitionSet3 = new TransitionSet();
            if (transition4 != null) {
                transitionSet3.addTransition(transition4);
            }
            transitionSet3.addTransition(transition3);
            return transitionSet3;
        }
        return transition4;
    }

    @Override // X.C1E9R
    public void setSharedElementTargets(Object obj, View view, ArrayList<View> arrayList) {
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
    public void replaceTargets(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2) {
        Transition transition = (Transition) obj;
        int i = 0;
        if (transition instanceof TransitionSet) {
            TransitionSet transitionSet = (TransitionSet) transition;
            int size = transitionSet.a.size();
            while (i < size) {
                replaceTargets(transitionSet.LIZIZ(i), arrayList, arrayList2);
                i++;
            }
            return;
        }
        if (!hasSimpleTarget(transition)) {
            List<View> targets = transition.getTargets();
            if (targets.size() == arrayList.size() && targets.containsAll(arrayList)) {
                if (arrayList2 != null) {
                    int size2 = arrayList2.size();
                    while (i < size2) {
                        transition.addTarget(arrayList2.get(i));
                        i++;
                    }
                }
                int size3 = arrayList.size();
                while (true) {
                    size3--;
                    if (size3 >= 0) {
                        transition.removeTarget(arrayList.get(size3));
                    } else {
                        return;
                    }
                }
            }
        }
    }

    @Override // X.C1E9R
    public void scheduleRemoveTargets(Object obj, final Object obj2, final ArrayList<View> arrayList, final Object obj3, final ArrayList<View> arrayList2, final Object obj4, final ArrayList<View> arrayList3) {
        ((Transition) obj).addListener(new Transition.TransitionListener() { // from class: X.1CHX
            @Override // androidx.transition.Transition.TransitionListener
            public final void onTransitionCancel(Transition transition) {
            }

            @Override // androidx.transition.Transition.TransitionListener
            public final void onTransitionEnd(Transition transition) {
            }

            @Override // androidx.transition.Transition.TransitionListener
            public final void onTransitionPause(Transition transition) {
            }

            @Override // androidx.transition.Transition.TransitionListener
            public final void onTransitionResume(Transition transition) {
            }

            @Override // androidx.transition.Transition.TransitionListener
            public final void onTransitionStart(Transition transition) {
                Object obj5 = obj2;
                if (obj5 != null) {
                    this.g.replaceTargets(obj5, arrayList, null);
                }
                Object obj6 = obj3;
                if (obj6 != null) {
                    this.g.replaceTargets(obj6, arrayList2, null);
                }
                Object obj7 = obj4;
                if (obj7 != null) {
                    this.g.replaceTargets(obj7, arrayList3, null);
                }
            }
        });
    }
}
