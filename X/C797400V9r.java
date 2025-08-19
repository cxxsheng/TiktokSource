package X;

import android.view.View;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.ui.DuxAccountActionButton;
import com.ss.android.ugc.aweme.account.saas.impl.arch.di.DIContainer;
import kotlin.jvm.internal.ALambdaS31S0001000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.0V9r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C797400V9r<T, V> implements ReadOnlyProperty {
    public final /* synthetic */ C0V2S a;

    public C797400V9r(C0V2S c0v2s) {
        this.a = c0v2s;
    }

    @Override // kotlin.properties.ReadOnlyProperty
    public final Object getValue(Object obj, KProperty kProperty) {
        View viewLIZ;
        Intrinsics.checkNotNullParameter(obj, "<unused var>");
        Intrinsics.checkNotNullParameter(kProperty, "<unused var>");
        DIContainer dIContainerBH = this.a.BH();
        if (dIContainerBH != null) {
            if (dIContainerBH.LJFF().containsKey(Integer.valueOf(R.id.login))) {
                View view = dIContainerBH.LJFF().get(Integer.valueOf(R.id.login));
                if (view instanceof DuxAccountActionButton) {
                    return view;
                }
            } else {
                View view2 = dIContainerBH.LIZ;
                if (view2 != null && (viewLIZ = C511630JvC.LIZ(view2, new ALambdaS31S0001000_16(R.id.login, 0))) != null) {
                    dIContainerBH.LIZIZ(R.id.login, viewLIZ);
                    if (viewLIZ instanceof DuxAccountActionButton) {
                        return viewLIZ;
                    }
                }
            }
        }
        return null;
    }
}
