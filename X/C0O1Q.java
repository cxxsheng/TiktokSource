package X;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0O1Q, reason: invalid class name */
/* loaded from: classes7.dex */
public class C0O1Q {
    public static final C0O1Q LIZIZ = new C0O1Q();
    public static final C605410Ni4<Float> LIZJ = new C605410Ni4<>("constraint_option_horizontal_bias", new Float[0]);
    public static final C605410Ni4<Float> LIZLLL = new C605410Ni4<>("constraint_option_vertical_bias", new Float[0]);
    public static final C605410Ni4<Integer> LJ = new C605410Ni4<>("constraint_option_horizontal_chain_style", 2, 1, 0);
    public static final C605410Ni4<Integer> LJFF = new C605410Ni4<>("constraint_option_vertical_chain_style", 2, 1, 0);
    public static final C605410Ni4<Boolean> LJI;
    public static final C605410Ni4<Boolean> LJII;
    public final C606080Nj9 LIZ = new C606080Nj9();

    public void LIZ(ConstraintLayout.LayoutParams lp) {
        Intrinsics.checkNotNullParameter(lp, "lp");
    }

    static {
        Boolean bool = Boolean.TRUE;
        Boolean bool2 = Boolean.FALSE;
        LJI = new C605410Ni4<>("constraint_option_width_constrained", bool, bool2);
        LJII = new C605410Ni4<>("constraint_option_height_constrained", bool, bool2);
    }
}
