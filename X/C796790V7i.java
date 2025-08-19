package X;

import android.view.View;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.ui.AccountPrivacyView;
import com.ss.android.ugc.aweme.account.saas.impl.arch.di.DIContainer;
import kotlin.jvm.internal.ALambdaS34S0001000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.0V7i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C796790V7i<T, V> implements ReadOnlyProperty {
    public final /* synthetic */ C0V2S a;

    public C796790V7i(C0V2S c0v2s) {
        this.a = c0v2s;
    }

    @Override // kotlin.properties.ReadOnlyProperty
    public final Object getValue(Object obj, KProperty kProperty) {
        View viewLIZ;
        Intrinsics.checkNotNullParameter(obj, "<unused var>");
        Intrinsics.checkNotNullParameter(kProperty, "<unused var>");
        DIContainer dIContainerBH = this.a.BH();
        if (dIContainerBH != null) {
            if (dIContainerBH.LJFF().containsKey(Integer.valueOf(R.id.uom))) {
                View view = dIContainerBH.LJFF().get(Integer.valueOf(R.id.uom));
                if (view instanceof AccountPrivacyView) {
                    return view;
                }
            } else {
                View view2 = dIContainerBH.LIZ;
                if (view2 != null && (viewLIZ = C511630JvC.LIZ(view2, new ALambdaS34S0001000_19(R.id.uom, 12))) != null) {
                    dIContainerBH.LIZIZ(R.id.uom, viewLIZ);
                    if (viewLIZ instanceof AccountPrivacyView) {
                        return viewLIZ;
                    }
                }
            }
        }
        return null;
    }
}
