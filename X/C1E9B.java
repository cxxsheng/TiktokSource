package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;

/* renamed from: X.1E9B, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1E9B {
    public int LIZ;
    public Fragment LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public int LJ;
    public int LJFF;
    public Lifecycle.State LJI;
    public Lifecycle.State LJII;

    public C1E9B() {
    }

    public C1E9B(Fragment fragment, Lifecycle.State state) {
        this.LIZ = 10;
        this.LIZIZ = fragment;
        this.LJI = fragment.mMaxState;
        this.LJII = state;
    }

    public C1E9B(int i, Fragment fragment) {
        this.LIZ = i;
        this.LIZIZ = fragment;
        Lifecycle.State state = Lifecycle.State.RESUMED;
        this.LJI = state;
        this.LJII = state;
    }
}
