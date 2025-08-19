package X;

import android.view.View;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.ui.AccountPrivacyProtocolComponent;
import com.ss.android.ugc.aweme.account.saas.impl.arch.di.DIContainer;
import kotlin.jvm.internal.ALambdaS34S0001000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.0VAO, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VAO<T, V> implements ReadOnlyProperty {
    public final /* synthetic */ C0V2S a;

    public C0VAO(C0V2S c0v2s) {
        this.a = c0v2s;
    }

    @Override // kotlin.properties.ReadOnlyProperty
    public final Object getValue(Object obj, KProperty kProperty) {
        View viewLIZ;
        Intrinsics.checkNotNullParameter(obj, "<unused var>");
        Intrinsics.checkNotNullParameter(kProperty, "<unused var>");
        DIContainer dIContainerBH = this.a.BH();
        if (dIContainerBH != null) {
            if (dIContainerBH.LJFF().containsKey(Integer.valueOf(R.id.u4t)) && (dIContainerBH.LJFF().get(Integer.valueOf(R.id.u4t)) instanceof AccountPrivacyProtocolComponent)) {
                View view = dIContainerBH.LJFF().get(Integer.valueOf(R.id.u4t));
                if (view instanceof AccountPrivacyProtocolComponent) {
                    return view;
                }
            } else {
                View view2 = dIContainerBH.LIZ;
                if (view2 != null && (viewLIZ = C511630JvC.LIZ(view2, new ALambdaS34S0001000_19(R.id.u4t, 18))) != null) {
                    dIContainerBH.LIZIZ(R.id.u4t, viewLIZ);
                    if (viewLIZ instanceof AccountPrivacyProtocolComponent) {
                        return viewLIZ;
                    }
                }
            }
        }
        return null;
    }
}
