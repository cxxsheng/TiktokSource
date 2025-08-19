package X;

import android.view.View;
import com.bytedance.ies.dmt.ui.widget.DmtEditText;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.saas.impl.arch.di.DIContainer;
import kotlin.jvm.internal.ALambdaS28S0001000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.0VAT, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VAT<T, V> implements ReadOnlyProperty {
    public final /* synthetic */ C0V2S a;

    public C0VAT(C0V2S c0v2s) {
        this.a = c0v2s;
    }

    @Override // kotlin.properties.ReadOnlyProperty
    public final Object getValue(Object obj, KProperty kProperty) {
        View viewLIZ;
        Intrinsics.checkNotNullParameter(obj, "<unused var>");
        Intrinsics.checkNotNullParameter(kProperty, "<unused var>");
        DIContainer dIContainerBH = this.a.BH();
        if (dIContainerBH != null) {
            if (dIContainerBH.LJFF().containsKey(Integer.valueOf(R.id.s_j_res_0x7f0a7f0c))) {
                View view = dIContainerBH.LJFF().get(Integer.valueOf(R.id.s_j_res_0x7f0a7f0c));
                if (view instanceof DmtEditText) {
                    return view;
                }
            } else {
                View view2 = dIContainerBH.LIZ;
                if (view2 != null && (viewLIZ = C511630JvC.LIZ(view2, new ALambdaS28S0001000_13(R.id.s_j_res_0x7f0a7f0c, 1))) != null) {
                    dIContainerBH.LIZIZ(R.id.s_j_res_0x7f0a7f0c, viewLIZ);
                    if (viewLIZ instanceof DmtEditText) {
                        return viewLIZ;
                    }
                }
            }
        }
        return null;
    }
}
