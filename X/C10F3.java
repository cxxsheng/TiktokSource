package X;

import android.view.View;
import com.bytedance.ies.ugc.aweme.hangout.feed.context.PageContext;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS975S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10F3, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10F3 extends C10F4<Aweme> {
    public final PageContext LJ;
    public final Function1<View, Unit> LJFF;
    public final Function1<View, Unit> LJI;
    public final Function1<View, Unit> LJII;
    public final Function0<Unit> LJIIIIZZ;

    @Override // X.C10F4, X.C10F8
    public final C10F9<Aweme> LIZJ(View view, C2180481AFf<Aweme, ?, ?> manager) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(manager, "manager");
        if (this.LJ != null) {
            return new C10FA(view, manager, new C1AIX(this.LJ), this.LJIIIIZZ);
        }
        return new C10FA(view, manager, null, this.LJIIIIZZ);
    }

    public C10F3(Function1 function1, Function1 function12, Function0 function0) {
        super(R.layout.__res_0x7f0d216d);
        this.LJ = null;
        this.LJFF = null;
        this.LJI = function1;
        this.LJII = function12;
        this.LJIIIIZZ = function0;
        this.LIZLLL = new C784060UiX<>(R.id.ek7, 0, new ALambdaS975S0100000_38(this, 4));
        this.LIZJ = new C784060UiX<>(R.id.pwe, 1, new ALambdaS975S0100000_38(this, 5));
        this.LIZIZ = new C784060UiX<>(R.id.pwf, 2, new ALambdaS975S0100000_38(this, 6));
    }
}
