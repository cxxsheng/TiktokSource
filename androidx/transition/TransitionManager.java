package androidx.transition;

import X.ViewTreeObserverOnPreDrawListenerC854180XWb;
import android.view.ViewGroup;
import androidx.collection.RenamedArrayMap;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes14.dex */
public class TransitionManager {
    public static final AutoTransition LIZ = new AutoTransition();
    public static final ThreadLocal<WeakReference<RenamedArrayMap<ViewGroup, ArrayList<Transition>>>> LIZIZ = new ThreadLocal<>();
    public static final ArrayList<ViewGroup> LIZJ = new ArrayList<>();

    public TransitionManager() {
        new RenamedArrayMap();
        new RenamedArrayMap();
    }

    public static RenamedArrayMap<ViewGroup, ArrayList<Transition>> LIZIZ() {
        RenamedArrayMap<ViewGroup, ArrayList<Transition>> renamedArrayMap;
        ThreadLocal<WeakReference<RenamedArrayMap<ViewGroup, ArrayList<Transition>>>> threadLocal = LIZIZ;
        WeakReference<RenamedArrayMap<ViewGroup, ArrayList<Transition>>> weakReference = threadLocal.get();
        if (weakReference != null && (renamedArrayMap = weakReference.get()) != null) {
            return renamedArrayMap;
        }
        RenamedArrayMap<ViewGroup, ArrayList<Transition>> renamedArrayMap2 = new RenamedArrayMap<>();
        threadLocal.set(new WeakReference<>(renamedArrayMap2));
        return renamedArrayMap2;
    }

    public static void beginDelayedTransition(ViewGroup viewGroup) {
        beginDelayedTransition(viewGroup, null);
    }

    public static void LIZ(ViewGroup viewGroup) {
        LIZJ.remove(viewGroup);
        ArrayList<Transition> arrayList = LIZIZ().get(viewGroup);
        if (arrayList != null && !arrayList.isEmpty()) {
            ArrayList arrayList2 = new ArrayList(arrayList);
            for (int size = arrayList2.size() - 1; size >= 0; size--) {
                ((Transition) arrayList2.get(size)).forceToEnd(viewGroup);
            }
        }
    }

    public static void LIZJ(ViewGroup viewGroup, Transition transition) {
        ArrayList<Transition> arrayList = LIZIZ().get(viewGroup);
        if (arrayList != null && arrayList.size() > 0) {
            Iterator<Transition> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().pause(viewGroup);
            }
        }
        if (transition != null) {
            transition.captureValues(viewGroup, true);
        }
        Scene scene = (Scene) viewGroup.getTag(R.id._05n_res_0x7f0ab073);
        if (scene != null) {
            scene.LIZIZ.getTag(R.id._05n_res_0x7f0ab073);
        }
    }

    public static void beginDelayedTransition(ViewGroup viewGroup, Transition transition) {
        ArrayList<ViewGroup> arrayList = LIZJ;
        if (!arrayList.contains(viewGroup) && ViewCompat.isLaidOut(viewGroup)) {
            arrayList.add(viewGroup);
            if (transition == null) {
                transition = LIZ;
            }
            Transition transitionMo86clone = transition.mo86clone();
            LIZJ(viewGroup, transitionMo86clone);
            viewGroup.setTag(R.id._05n_res_0x7f0ab073, null);
            if (transitionMo86clone != null) {
                ViewTreeObserverOnPreDrawListenerC854180XWb viewTreeObserverOnPreDrawListenerC854180XWb = new ViewTreeObserverOnPreDrawListenerC854180XWb(viewGroup, transitionMo86clone);
                viewGroup.addOnAttachStateChangeListener(viewTreeObserverOnPreDrawListenerC854180XWb);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(viewGroup.getViewTreeObserver(), viewTreeObserverOnPreDrawListenerC854180XWb);
            }
        }
    }
}
