package X;

import android.app.Activity;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS558S0200000_33;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0u9d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public abstract class AbstractC1697060u9d<T> {
    public final Lazy LIZ;

    public abstract void LIZ(T t2);

    public abstract void LIZIZ();

    public abstract DmtTextView LIZLLL();

    public abstract void LJ();

    public final View LIZJ() {
        Object value = this.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (View) value;
    }

    public AbstractC1697060u9d(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS558S0200000_33((Activity) activity, (Activity) this, (AbstractC1697060u9d<Object>) 12));
    }
}
