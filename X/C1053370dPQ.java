package X;

import Y.AObjectS162S0100000_24;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dPQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1053370dPQ {
    public final Fragment LIZ;
    public final FragmentActivity LIZIZ;
    public final C1050390dKc LIZJ;
    public final C1043750d9u LIZLLL;

    public C1053370dPQ(FragmentActivity activity, Fragment fragment) {
        C1043750d9u c1043750d9uLIZIZ;
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ = fragment;
        this.LIZIZ = activity;
        C1050390dKc c1050390dKcLIZ = C1063240dfL.LIZ(activity);
        this.LIZJ = c1050390dKcLIZ;
        if (fragment != null) {
            c1043750d9uLIZIZ = C1037980d0b.LIZ(fragment);
        } else {
            c1043750d9uLIZIZ = C1037980d0b.LIZIZ(activity);
        }
        this.LIZLLL = c1043750d9uLIZIZ;
        AObjectS162S0100000_24 aObjectS162S0100000_24 = new AObjectS162S0100000_24(this, 45);
        c1050390dKcLIZ.getClass();
        c1050390dKcLIZ.p.observe(activity, aObjectS162S0100000_24);
    }
}
