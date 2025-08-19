package X;

import android.os.Bundle;
import android.util.SparseArray;
import android.view.View;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.ss.android.ugc.aweme.feed.pioneer.FollowPageState;
import com.ss.android.ugc.aweme.feed.pioneer.component.childfragment.ChildFragmentVO;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.140p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C202380140p implements InterfaceC202383140s {
    public WeakReference<InterfaceC202449143g> a;
    public int c;
    public Fragment d;
    public Bundle e;
    public final SparseArray<ChildFragmentVO> b = new SparseArray<>();
    public final C202381140q f = new FragmentManager.FragmentLifecycleCallbacks() { // from class: X.140q
        @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
        public final void onFragmentDestroyed(FragmentManager fm, Fragment f) {
            Intrinsics.checkNotNullParameter(fm, "fm");
            Intrinsics.checkNotNullParameter(f, "f");
            super.onFragmentDestroyed(fm, f);
            C202375140k c202375140kLIZJ = this.a.LIZJ(f);
            if (c202375140kLIZJ != null) {
                c202375140kLIZJ.LIZ(FollowPageState.ON_DESTROY, null, null);
            }
        }

        @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
        public final void onFragmentPaused(FragmentManager fm, Fragment f) {
            Intrinsics.checkNotNullParameter(fm, "fm");
            Intrinsics.checkNotNullParameter(f, "f");
            super.onFragmentPaused(fm, f);
            C202375140k c202375140kLIZJ = this.a.LIZJ(f);
            if (c202375140kLIZJ != null) {
                c202375140kLIZJ.LIZ(FollowPageState.ON_PAUSE, null, null);
            }
        }

        @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
        public final void onFragmentResumed(FragmentManager fm, Fragment f) {
            Intrinsics.checkNotNullParameter(fm, "fm");
            Intrinsics.checkNotNullParameter(f, "f");
            super.onFragmentResumed(fm, f);
            C202375140k c202375140kLIZJ = this.a.LIZJ(f);
            if (c202375140kLIZJ != null) {
                c202375140kLIZJ.LIZ(FollowPageState.ON_RESUME, null, null);
            }
        }

        @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
        public final void onFragmentStopped(FragmentManager fm, Fragment f) {
            Intrinsics.checkNotNullParameter(fm, "fm");
            Intrinsics.checkNotNullParameter(f, "f");
            super.onFragmentStopped(fm, f);
            C202375140k c202375140kLIZJ = this.a.LIZJ(f);
            if (c202375140kLIZJ != null) {
                c202375140kLIZJ.LIZ(FollowPageState.ON_STOP, null, null);
            }
        }

        @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
        public final void onFragmentViewDestroyed(FragmentManager fm, Fragment f) {
            Intrinsics.checkNotNullParameter(fm, "fm");
            Intrinsics.checkNotNullParameter(f, "f");
            super.onFragmentViewDestroyed(fm, f);
            C202375140k c202375140kLIZJ = this.a.LIZJ(f);
            if (c202375140kLIZJ != null) {
                c202375140kLIZJ.LIZ(FollowPageState.ON_DESTROY_VIEW, null, null);
            }
        }

        @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
        public final void onFragmentCreated(FragmentManager fm, Fragment f, Bundle bundle) {
            Intrinsics.checkNotNullParameter(fm, "fm");
            Intrinsics.checkNotNullParameter(f, "f");
            super.onFragmentCreated(fm, f, bundle);
            C202375140k c202375140kLIZJ = this.a.LIZJ(f);
            if (c202375140kLIZJ != null) {
                c202375140kLIZJ.LIZ(FollowPageState.ON_CREATE, bundle, null);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
        public final void onFragmentViewCreated(FragmentManager fm, Fragment f, View v, Bundle bundle) {
            InterfaceC202449143g interfaceC202449143g;
            InterfaceC202384140t interfaceC202384140t;
            Intrinsics.checkNotNullParameter(fm, "fm");
            Intrinsics.checkNotNullParameter(f, "f");
            Intrinsics.checkNotNullParameter(v, "v");
            super.onFragmentViewCreated(fm, f, v, bundle);
            WeakReference<InterfaceC202449143g> weakReference = this.a.a;
            if (weakReference != null && (interfaceC202449143g = weakReference.get()) != null && (f instanceof InterfaceC202384140t) && (interfaceC202384140t = (InterfaceC202384140t) f) != null) {
                interfaceC202384140t.Pf(interfaceC202449143g);
            }
            v.setBackground(null);
            C202375140k c202375140kLIZJ = this.a.LIZJ(f);
            if (c202375140kLIZJ != null) {
                c202375140kLIZJ.LJ(v);
            }
            C202375140k c202375140kLIZJ2 = this.a.LIZJ(f);
            if (c202375140kLIZJ2 != null) {
                c202375140kLIZJ2.LIZ(FollowPageState.ON_VIEW_CREATED, bundle, null);
            }
        }
    };

    public final C1B2O LIZ() {
        ChildFragmentVO childFragmentVOLIZIZ = LIZIZ();
        if (childFragmentVOLIZIZ != null) {
            return childFragmentVOLIZIZ.LIZLLL();
        }
        return null;
    }

    public final ChildFragmentVO LIZIZ() {
        return this.b.get(this.c);
    }

    @Override // X.InterfaceC202383140s
    public final View I5() {
        InterfaceC202383140s interfaceC202383140s;
        ActivityResultCaller activityResultCallerLIZ = LIZ();
        if (!(activityResultCallerLIZ instanceof InterfaceC202383140s) || (interfaceC202383140s = (InterfaceC202383140s) activityResultCallerLIZ) == null) {
            return null;
        }
        return interfaceC202383140s.I5();
    }

    @Override // X.InterfaceC202383140s
    public final View v8() {
        InterfaceC202383140s interfaceC202383140s;
        ActivityResultCaller activityResultCallerLIZ = LIZ();
        if (!(activityResultCallerLIZ instanceof InterfaceC202383140s) || (interfaceC202383140s = (InterfaceC202383140s) activityResultCallerLIZ) == null) {
            return null;
        }
        return interfaceC202383140s.v8();
    }

    @Override // X.InterfaceC202383140s
    public final void K9(boolean z) {
        InterfaceC202383140s interfaceC202383140s;
        ActivityResultCaller activityResultCallerLIZ = LIZ();
        if ((activityResultCallerLIZ instanceof InterfaceC202383140s) && (interfaceC202383140s = (InterfaceC202383140s) activityResultCallerLIZ) != null) {
            interfaceC202383140s.K9(z);
        }
    }

    public final C202375140k LIZJ(Fragment fragment) {
        int size = this.b.size();
        int i = 0;
        while (true) {
            C1B2O c1b2oLIZLLL = null;
            if (i >= size) {
                return null;
            }
            ChildFragmentVO childFragmentVO = this.b.get(i);
            if (childFragmentVO != null) {
                c1b2oLIZLLL = childFragmentVO.LIZLLL();
            }
            if (c1b2oLIZLLL == fragment) {
                return this.b.get(i).LIZJ();
            }
            i++;
        }
    }

    public final void LIZLLL(int i, ChildFragmentVO vo) {
        Intrinsics.checkNotNullParameter(vo, "vo");
        this.b.put(i, vo);
    }
}
