package X;

import android.view.View;
import androidx.constraintlayout.widget.Guideline;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.saas.impl.arch.di.DIContainer;
import kotlin.jvm.internal.ALambdaS21S0001000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.0VJe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C799870VJe<T, V> implements ReadOnlyProperty {
    public final /* synthetic */ C0V2S a;

    public C799870VJe(C0V2S c0v2s) {
        this.a = c0v2s;
    }

    @Override // kotlin.properties.ReadOnlyProperty
    public final Object getValue(Object obj, KProperty kProperty) {
        View viewLIZ;
        Intrinsics.checkNotNullParameter(obj, "<unused var>");
        Intrinsics.checkNotNullParameter(kProperty, "<unused var>");
        DIContainer dIContainerBH = this.a.BH();
        if (dIContainerBH != null) {
            if (dIContainerBH.LJFF().containsKey(Integer.valueOf(R.id.k6x))) {
                View view = dIContainerBH.LJFF().get(Integer.valueOf(R.id.k6x));
                if (view instanceof Guideline) {
                    return view;
                }
            } else {
                View view2 = dIContainerBH.LIZ;
                if (view2 != null && (viewLIZ = C511630JvC.LIZ(view2, new ALambdaS21S0001000_4(R.id.k6x, 3))) != null) {
                    dIContainerBH.LIZIZ(R.id.k6x, viewLIZ);
                    if (viewLIZ instanceof Guideline) {
                        return viewLIZ;
                    }
                }
            }
        }
        return null;
    }
}
