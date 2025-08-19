package X;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.collection.RenamedArrayMap;
import androidx.transition.Transition;
import androidx.transition.TransitionListenerAdapter;
import androidx.transition.TransitionManager;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.0XWb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public class ViewTreeObserverOnPreDrawListenerC854180XWb implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {
    public final Transition a;
    public final ViewGroup b;

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(this.b.getViewTreeObserver(), this);
        this.b.removeOnAttachStateChangeListener(this);
        if (TransitionManager.LIZJ.remove(this.b)) {
            final RenamedArrayMap<ViewGroup, ArrayList<Transition>> renamedArrayMapLIZIZ = TransitionManager.LIZIZ();
            ArrayList<Transition> arrayList = renamedArrayMapLIZIZ.get(this.b);
            ArrayList arrayList2 = null;
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                renamedArrayMapLIZIZ.put(this.b, arrayList);
            } else if (arrayList.size() > 0) {
                arrayList2 = new ArrayList(arrayList);
            }
            arrayList.add(this.a);
            this.a.addListener(new TransitionListenerAdapter() { // from class: X.0XWc
                /* JADX WARN: Multi-variable type inference failed */
                @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.TransitionListener
                public final void onTransitionEnd(Transition transition) {
                    ((ArrayList) renamedArrayMapLIZIZ.get(this.b.b)).remove(transition);
                }
            });
            this.a.captureValues(this.b, false);
            if (arrayList2 != null) {
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    ((Transition) it.next()).resume(this.b);
                }
            }
            this.a.playTransition(this.b);
        }
        OnPreDrawLancet.cancelCount = 0;
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(this.b.getViewTreeObserver(), this);
        this.b.removeOnAttachStateChangeListener(this);
        TransitionManager.LIZJ.remove(this.b);
        ArrayList<Transition> arrayList = TransitionManager.LIZIZ().get(this.b);
        if (arrayList != null && arrayList.size() > 0) {
            Iterator<Transition> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().resume(this.b);
            }
        }
        this.a.clearValues(true);
    }

    public ViewTreeObserverOnPreDrawListenerC854180XWb(ViewGroup viewGroup, Transition transition) {
        this.a = transition;
        this.b = viewGroup;
    }
}
