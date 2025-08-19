package X;

import android.R;
import android.app.Activity;
import android.graphics.Rect;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lRv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1362440lRv {
    public final Activity LIZ;
    public final View LIZIZ;
    public final C1372810lie LIZJ;
    public final C1372820lif LIZLLL;
    public final Rect LJ;
    public Function2<? super Integer, ? super Integer, Unit> LJFF;

    public C1362440lRv(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ = activity;
        View viewFindViewById = activity.findViewById(R.id.content);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "activity.findViewById(android.R.id.content)");
        this.LIZIZ = viewFindViewById;
        C1372810lie c1372810lie = new C1372810lie(activity);
        this.LIZJ = c1372810lie;
        C1372820lif c1372820lif = new C1372820lif(activity);
        this.LIZLLL = c1372820lif;
        this.LJ = new Rect();
        c1372810lie.LIZIZ = new ALambdaS860S0100000_29(this, 1175);
        c1372820lif.LIZIZ = new ALambdaS860S0100000_29(this, 1176);
    }
}
