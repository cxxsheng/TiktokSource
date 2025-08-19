package X;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.1DqV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2272561DqV {
    public final CopyOnWriteArrayList<C2272571DqW> LIZ = new CopyOnWriteArrayList<>();
    public final FragmentManager LIZIZ;

    public C2272561DqV(FragmentManager fragmentManager) {
        this.LIZIZ = fragmentManager;
    }

    public final void LIZIZ(Fragment fragment, boolean z) {
        Context context = this.LIZIZ.getHost().b;
        Fragment parent = this.LIZIZ.getParent();
        if (parent != null) {
            parent.getParentFragmentManager().getLifecycleCallbacksDispatcher().LIZIZ(fragment, true);
        }
        Iterator<C2272571DqW> it = this.LIZ.iterator();
        while (it.hasNext()) {
            C2272571DqW next = it.next();
            if (!z || next.LIZIZ) {
                next.LIZ.onFragmentAttached(this.LIZIZ, fragment, context);
            }
        }
    }

    public final void LIZLLL(Fragment fragment, boolean z) {
        Fragment parent = this.LIZIZ.getParent();
        if (parent != null) {
            parent.getParentFragmentManager().getLifecycleCallbacksDispatcher().LIZLLL(fragment, true);
        }
        Iterator<C2272571DqW> it = this.LIZ.iterator();
        while (it.hasNext()) {
            C2272571DqW next = it.next();
            if (!z || next.LIZIZ) {
                next.LIZ.onFragmentDestroyed(this.LIZIZ, fragment);
            }
        }
    }

    public final void LJ(Fragment fragment, boolean z) {
        Fragment parent = this.LIZIZ.getParent();
        if (parent != null) {
            parent.getParentFragmentManager().getLifecycleCallbacksDispatcher().LJ(fragment, true);
        }
        Iterator<C2272571DqW> it = this.LIZ.iterator();
        while (it.hasNext()) {
            C2272571DqW next = it.next();
            if (!z || next.LIZIZ) {
                next.LIZ.onFragmentDetached(this.LIZIZ, fragment);
            }
        }
    }

    public final void LJFF(Fragment fragment, boolean z) {
        Fragment parent = this.LIZIZ.getParent();
        if (parent != null) {
            parent.getParentFragmentManager().getLifecycleCallbacksDispatcher().LJFF(fragment, true);
        }
        Iterator<C2272571DqW> it = this.LIZ.iterator();
        while (it.hasNext()) {
            C2272571DqW next = it.next();
            if (!z || next.LIZIZ) {
                next.LIZ.onFragmentPaused(this.LIZIZ, fragment);
            }
        }
    }

    public final void LJI(Fragment fragment, boolean z) {
        Context context = this.LIZIZ.getHost().b;
        Fragment parent = this.LIZIZ.getParent();
        if (parent != null) {
            parent.getParentFragmentManager().getLifecycleCallbacksDispatcher().LJI(fragment, true);
        }
        Iterator<C2272571DqW> it = this.LIZ.iterator();
        while (it.hasNext()) {
            C2272571DqW next = it.next();
            if (!z || next.LIZIZ) {
                next.LIZ.onFragmentPreAttached(this.LIZIZ, fragment, context);
            }
        }
    }

    public final void LJIIIIZZ(Fragment fragment, boolean z) {
        Fragment parent = this.LIZIZ.getParent();
        if (parent != null) {
            parent.getParentFragmentManager().getLifecycleCallbacksDispatcher().LJIIIIZZ(fragment, true);
        }
        Iterator<C2272571DqW> it = this.LIZ.iterator();
        while (it.hasNext()) {
            C2272571DqW next = it.next();
            if (!z || next.LIZIZ) {
                next.LIZ.onFragmentResumed(this.LIZIZ, fragment);
            }
        }
    }

    public final void LJIIJ(Fragment fragment, boolean z) {
        Fragment parent = this.LIZIZ.getParent();
        if (parent != null) {
            parent.getParentFragmentManager().getLifecycleCallbacksDispatcher().LJIIJ(fragment, true);
        }
        Iterator<C2272571DqW> it = this.LIZ.iterator();
        while (it.hasNext()) {
            C2272571DqW next = it.next();
            if (!z || next.LIZIZ) {
                next.LIZ.onFragmentStarted(this.LIZIZ, fragment);
            }
        }
    }

    public final void LJIIJJI(Fragment fragment, boolean z) {
        Fragment parent = this.LIZIZ.getParent();
        if (parent != null) {
            parent.getParentFragmentManager().getLifecycleCallbacksDispatcher().LJIIJJI(fragment, true);
        }
        Iterator<C2272571DqW> it = this.LIZ.iterator();
        while (it.hasNext()) {
            C2272571DqW next = it.next();
            if (!z || next.LIZIZ) {
                next.LIZ.onFragmentStopped(this.LIZIZ, fragment);
            }
        }
    }

    public final void LJIILIIL(Fragment fragment, boolean z) {
        Fragment parent = this.LIZIZ.getParent();
        if (parent != null) {
            parent.getParentFragmentManager().getLifecycleCallbacksDispatcher().LJIILIIL(fragment, true);
        }
        Iterator<C2272571DqW> it = this.LIZ.iterator();
        while (it.hasNext()) {
            C2272571DqW next = it.next();
            if (!z || next.LIZIZ) {
                next.LIZ.onFragmentViewDestroyed(this.LIZIZ, fragment);
            }
        }
    }

    public final void LIZ(Fragment fragment, Bundle bundle, boolean z) {
        Fragment parent = this.LIZIZ.getParent();
        if (parent != null) {
            parent.getParentFragmentManager().getLifecycleCallbacksDispatcher().LIZ(fragment, bundle, true);
        }
        Iterator<C2272571DqW> it = this.LIZ.iterator();
        while (it.hasNext()) {
            C2272571DqW next = it.next();
            if (!z || next.LIZIZ) {
                next.LIZ.onFragmentActivityCreated(this.LIZIZ, fragment, bundle);
            }
        }
    }

    public final void LIZJ(Fragment fragment, Bundle bundle, boolean z) {
        Fragment parent = this.LIZIZ.getParent();
        if (parent != null) {
            parent.getParentFragmentManager().getLifecycleCallbacksDispatcher().LIZJ(fragment, bundle, true);
        }
        Iterator<C2272571DqW> it = this.LIZ.iterator();
        while (it.hasNext()) {
            C2272571DqW next = it.next();
            if (!z || next.LIZIZ) {
                next.LIZ.onFragmentCreated(this.LIZIZ, fragment, bundle);
            }
        }
    }

    public final void LJII(Fragment fragment, Bundle bundle, boolean z) {
        Fragment parent = this.LIZIZ.getParent();
        if (parent != null) {
            parent.getParentFragmentManager().getLifecycleCallbacksDispatcher().LJII(fragment, bundle, true);
        }
        Iterator<C2272571DqW> it = this.LIZ.iterator();
        while (it.hasNext()) {
            C2272571DqW next = it.next();
            if (!z || next.LIZIZ) {
                next.LIZ.onFragmentPreCreated(this.LIZIZ, fragment, bundle);
            }
        }
    }

    public final void LJIIIZ(Fragment fragment, Bundle bundle, boolean z) {
        Fragment parent = this.LIZIZ.getParent();
        if (parent != null) {
            parent.getParentFragmentManager().getLifecycleCallbacksDispatcher().LJIIIZ(fragment, bundle, true);
        }
        Iterator<C2272571DqW> it = this.LIZ.iterator();
        while (it.hasNext()) {
            C2272571DqW next = it.next();
            if (!z || next.LIZIZ) {
                next.LIZ.onFragmentSaveInstanceState(this.LIZIZ, fragment, bundle);
            }
        }
    }

    public final void LJIIL(Fragment fragment, View view, Bundle bundle, boolean z) {
        Fragment parent = this.LIZIZ.getParent();
        if (parent != null) {
            parent.getParentFragmentManager().getLifecycleCallbacksDispatcher().LJIIL(fragment, view, bundle, true);
        }
        Iterator<C2272571DqW> it = this.LIZ.iterator();
        while (it.hasNext()) {
            C2272571DqW next = it.next();
            if (!z || next.LIZIZ) {
                next.LIZ.onFragmentViewCreated(this.LIZIZ, fragment, view, bundle);
            }
        }
    }
}
