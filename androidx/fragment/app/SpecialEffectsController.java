package androidx.fragment.app;

import X.C1E9F;
import X.C2280751E8w;
import X.C567980M9h;
import X.InterfaceC19525711Kq;
import X.InterfaceC567990M9i;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.SpecialEffectsController;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes46.dex */
public abstract class SpecialEffectsController {
    public final ViewGroup LIZ;
    public final ArrayList<Operation> LIZIZ = new ArrayList<>();
    public final ArrayList<Operation> LIZJ = new ArrayList<>();
    public boolean LIZLLL = false;
    public boolean LJ = false;

    public abstract void LIZIZ(List<Operation> list, boolean z);

    public static class Operation {
        public State LIZ;
        public LifecycleImpact LIZIZ;
        public final Fragment LIZJ;
        public final List<Runnable> LIZLLL = new ArrayList();
        public final HashSet<C567980M9h> LJ = new HashSet<>();
        public boolean LJFF = false;
        public boolean LJI = false;

        public enum LifecycleImpact {
            NONE,
            ADDING,
            REMOVING
        }

        public void LIZLLL() {
        }

        public final void LIZ() {
            if (this.LJFF) {
                return;
            }
            this.LJFF = true;
            if (this.LJ.isEmpty()) {
                LIZIZ();
                return;
            }
            Iterator it = new ArrayList(this.LJ).iterator();
            while (it.hasNext()) {
                ((C567980M9h) it.next()).LIZ();
            }
        }

        public void LIZIZ() {
            if (this.LJI) {
                return;
            }
            FragmentManager.isLoggingEnabled(2);
            this.LJI = true;
            Iterator<Runnable> it = this.LIZLLL.iterator();
            while (it.hasNext()) {
                it.next().run();
            }
        }

        public final String toString() {
            return "Operation {" + Integer.toHexString(System.identityHashCode(this)) + "} {mFinalState = " + this.LIZ + "} {mLifecycleImpact = " + this.LIZIZ + "} {mFragment = " + this.LIZJ + "}";
        }

        public enum State {
            REMOVED,
            VISIBLE,
            GONE,
            INVISIBLE;

            public static State from(View view) {
                if (view.getAlpha() == 0.0f && view.getVisibility() == 0) {
                    return INVISIBLE;
                }
                return from(view.getVisibility());
            }

            public static State from(int i) {
                if (i != 0) {
                    if (i != 4) {
                        if (i == 8) {
                            return GONE;
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Unknown visibility ");
                        sb.append(i);
                        throw new IllegalArgumentException(StringBuilderCache.release(sb));
                    }
                    return INVISIBLE;
                }
                return VISIBLE;
            }

            public void applyState(View view) {
                int i = C1E9F.LIZ[ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i == 4) {
                                FragmentManager.isLoggingEnabled(2);
                                view.setVisibility(4);
                                return;
                            }
                            return;
                        }
                        FragmentManager.isLoggingEnabled(2);
                        view.setVisibility(8);
                        return;
                    }
                    FragmentManager.isLoggingEnabled(2);
                    view.setVisibility(0);
                    return;
                }
                ViewGroup viewGroup = (ViewGroup) view.getParent();
                if (viewGroup == null) {
                    return;
                }
                FragmentManager.isLoggingEnabled(2);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view);
            }
        }

        public final void LIZJ(State state, LifecycleImpact lifecycleImpact) {
            int i = C1E9F.LIZIZ[lifecycleImpact.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3 && this.LIZ != State.REMOVED) {
                        FragmentManager.isLoggingEnabled(2);
                        this.LIZ = state;
                        return;
                    }
                    return;
                }
                FragmentManager.isLoggingEnabled(2);
                this.LIZ = State.REMOVED;
                this.LIZIZ = LifecycleImpact.REMOVING;
                return;
            }
            if (this.LIZ != State.REMOVED) {
                return;
            }
            FragmentManager.isLoggingEnabled(2);
            this.LIZ = State.VISIBLE;
            this.LIZIZ = LifecycleImpact.ADDING;
        }

        public Operation(State state, LifecycleImpact lifecycleImpact, Fragment fragment, C567980M9h c567980M9h) {
            this.LIZ = state;
            this.LIZIZ = lifecycleImpact;
            this.LIZJ = fragment;
            c567980M9h.LIZJ(new InterfaceC567990M9i() { // from class: X.1EA2
                @Override // X.InterfaceC567990M9i
                public final void onCancel() {
                    this.LIZ.LIZ();
                }
            });
        }
    }

    public final void LJII() {
        synchronized (this.LIZIZ) {
            LJIIIIZZ();
            this.LJ = false;
            int size = this.LIZIZ.size() - 1;
            while (true) {
                if (size < 0) {
                    break;
                }
                Operation operation = this.LIZIZ.get(size);
                Operation.State stateFrom = Operation.State.from(operation.LIZJ.mView);
                Operation.State state = operation.LIZ;
                Operation.State state2 = Operation.State.VISIBLE;
                if (state != state2 || stateFrom == state2) {
                    size--;
                } else {
                    this.LJ = operation.LIZJ.isPostponed();
                    break;
                }
            }
        }
    }

    public final void LJIIIIZZ() {
        Iterator<Operation> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            Operation next = it.next();
            if (next.LIZIZ == Operation.LifecycleImpact.ADDING) {
                next.LIZJ(Operation.State.from(next.LIZJ.requireView().getVisibility()), Operation.LifecycleImpact.NONE);
            }
        }
    }

    public void LIZJ() {
        if (this.LJ) {
            return;
        }
        if (!ViewCompat.isAttachedToWindow(this.LIZ)) {
            LJ();
            this.LIZLLL = false;
            return;
        }
        synchronized (this.LIZIZ) {
            if (!this.LIZIZ.isEmpty()) {
                ArrayList arrayList = new ArrayList(this.LIZJ);
                this.LIZJ.clear();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    Operation operation = (Operation) it.next();
                    FragmentManager.isLoggingEnabled(2);
                    operation.LIZ();
                    if (!operation.LJI) {
                        this.LIZJ.add(operation);
                    }
                }
                LJIIIIZZ();
                ArrayList arrayList2 = new ArrayList(this.LIZIZ);
                this.LIZIZ.clear();
                this.LIZJ.addAll(arrayList2);
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    ((Operation) it2.next()).LIZLLL();
                }
                LIZIZ(arrayList2, this.LIZLLL);
                this.LIZLLL = false;
            }
        }
    }

    public final void LJ() {
        String strRelease;
        String strRelease2;
        boolean zIsAttachedToWindow = ViewCompat.isAttachedToWindow(this.LIZ);
        synchronized (this.LIZIZ) {
            LJIIIIZZ();
            Iterator<Operation> it = this.LIZIZ.iterator();
            while (it.hasNext()) {
                it.next().LIZLLL();
            }
            Iterator it2 = new ArrayList(this.LIZJ).iterator();
            while (it2.hasNext()) {
                Operation operation = (Operation) it2.next();
                if (FragmentManager.isLoggingEnabled(2)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("SpecialEffectsController: ");
                    if (!zIsAttachedToWindow) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("Container ");
                        sb2.append(this.LIZ);
                        sb2.append(" is not attached to window. ");
                        strRelease2 = StringBuilderCache.release(sb2);
                    } else {
                        strRelease2 = "";
                    }
                    sb.append(strRelease2);
                    sb.append("Cancelling running operation ");
                    sb.append(operation);
                    StringBuilderCache.release(sb);
                }
                operation.LIZ();
            }
            Iterator it3 = new ArrayList(this.LIZIZ).iterator();
            while (it3.hasNext()) {
                Operation operation2 = (Operation) it3.next();
                if (FragmentManager.isLoggingEnabled(2)) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("SpecialEffectsController: ");
                    if (!zIsAttachedToWindow) {
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("Container ");
                        sb4.append(this.LIZ);
                        sb4.append(" is not attached to window. ");
                        strRelease = StringBuilderCache.release(sb4);
                    } else {
                        strRelease = "";
                    }
                    sb3.append(strRelease);
                    sb3.append("Cancelling pending operation ");
                    sb3.append(operation2);
                    StringBuilderCache.release(sb3);
                }
                operation2.LIZ();
            }
        }
    }

    public SpecialEffectsController(ViewGroup viewGroup) {
        this.LIZ = viewGroup;
    }

    public final Operation LIZLLL(Fragment fragment) {
        Iterator<Operation> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            Operation next = it.next();
            if (next.LIZJ.equals(fragment) && !next.LJFF) {
                return next;
            }
        }
        return null;
    }

    public static SpecialEffectsController LJFF(ViewGroup viewGroup, FragmentManager fragmentManager) {
        return LJI(viewGroup, fragmentManager.getSpecialEffectsControllerFactory());
    }

    public static SpecialEffectsController LJI(ViewGroup viewGroup, InterfaceC19525711Kq interfaceC19525711Kq) {
        Object tag = viewGroup.getTag(R.id.yrq);
        if (tag instanceof SpecialEffectsController) {
            return (SpecialEffectsController) tag;
        }
        SpecialEffectsController specialEffectsControllerLIZ = interfaceC19525711Kq.LIZ(viewGroup);
        viewGroup.setTag(R.id.yrq, specialEffectsControllerLIZ);
        return specialEffectsControllerLIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.1E94, androidx.fragment.app.SpecialEffectsController$Operation, java.lang.Object] */
    public final void LIZ(final Operation.State state, final Operation.LifecycleImpact lifecycleImpact, final C2280751E8w c2280751E8w) {
        synchronized (this.LIZIZ) {
            final C567980M9h c567980M9h = new C567980M9h();
            Operation operationLIZLLL = LIZLLL(c2280751E8w.LIZJ);
            if (operationLIZLLL != null) {
                operationLIZLLL.LIZJ(state, lifecycleImpact);
                return;
            }
            final ?? r2 = new Operation(state, lifecycleImpact, c2280751E8w, c567980M9h) { // from class: X.1E94
                public final C2280751E8w LJII;

                @Override // androidx.fragment.app.SpecialEffectsController.Operation
                public final void LIZIZ() {
                    super.LIZIZ();
                    this.LJII.LJIIJJI();
                }

                @Override // androidx.fragment.app.SpecialEffectsController.Operation
                public final void LIZLLL() {
                    if (this.LIZIZ == SpecialEffectsController.Operation.LifecycleImpact.ADDING) {
                        Fragment fragment = this.LJII.LIZJ;
                        View viewFindFocus = fragment.mView.findFocus();
                        if (viewFindFocus != null) {
                            fragment.setFocusedView(viewFindFocus);
                            FragmentManager.isLoggingEnabled(2);
                        }
                        View viewRequireView = this.LIZJ.requireView();
                        if (viewRequireView.getParent() == null) {
                            this.LJII.LIZIZ();
                            viewRequireView.setAlpha(0.0f);
                        }
                        if (viewRequireView.getAlpha() == 0.0f && viewRequireView.getVisibility() == 0) {
                            viewRequireView.setVisibility(4);
                        }
                        viewRequireView.setAlpha(fragment.getPostOnViewCreatedAlpha());
                    }
                }

                {
                    Fragment fragment = c2280751E8w.LIZJ;
                    this.LJII = c2280751E8w;
                }
            };
            this.LIZIZ.add(r2);
            ((ArrayList) r2.LIZLLL).add(new Runnable() { // from class: X.1E9D
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (this.b.LIZIZ.contains(r2)) {
                        C1E94 c1e94 = r2;
                        c1e94.LIZ.applyState(c1e94.LIZJ.mView);
                    }
                }
            });
            ((ArrayList) r2.LIZLLL).add(new Runnable() { // from class: X.1E9e
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.b.LIZIZ.remove(r2);
                    this.b.LIZJ.remove(r2);
                }
            });
        }
    }
}
