package X;

import android.content.Context;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import bolts.Task;
import com.ss.android.ugc.aweme.commercialize.egg.impl.view.CommerceEggLayout;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.199P, reason: invalid class name */
/* loaded from: classes40.dex */
public abstract class C199P {
    public final FrameLayout LIZ;
    public final Context LIZIZ;
    public C199L LIZJ;
    public InterfaceC1899660zQP LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;

    public void LIZIZ(Function0<? extends Fragment> function0) {
    }

    public abstract void LIZJ();

    public C199P(CommerceEggLayout eggLayout) {
        Intrinsics.checkNotNullParameter(eggLayout, "eggLayout");
        this.LIZ = eggLayout;
        Context context = eggLayout.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.LIZIZ = context;
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 210));
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 211));
    }

    public final void LIZ(String str, boolean z) {
        C199L c199l = this.LIZJ;
        if (c199l != null) {
            C21416018kl.LIZLLL("show_result", c199l.LJIIL, !z ? 1 : 0, str);
            C21416118km c21416118km = c199l.LJIIL;
            if (c21416118km != null) {
                Task.call(new CallableC21416218kn(z, c199l, c21416118km, "aweme_ad_egg_show_error_rate"), MobClickHelper.getExecutorService());
            }
        }
    }
}
