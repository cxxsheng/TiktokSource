package X;

import android.view.View;
import com.ss.android.ugc.aweme.account.business.ui.AccountSmsPasswordTabComponent;
import com.ss.android.ugc.aweme.account.saas.impl.arch.di.DIContainer;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.0VAb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C797500VAb<T, V> implements ReadOnlyProperty {
    public final /* synthetic */ C0V2S a;

    public C797500VAb(C0V2S c0v2s) {
        this.a = c0v2s;
    }

    @Override // kotlin.properties.ReadOnlyProperty
    public final Object getValue(Object obj, KProperty kProperty) {
        Object objLIZ;
        Intrinsics.checkNotNullParameter(obj, "<unused var>");
        Intrinsics.checkNotNullParameter(kProperty, "<unused var>");
        DIContainer dIContainerBH = this.a.BH();
        if (dIContainerBH != null) {
            if (dIContainerBH.LJ().containsKey("AccountSmsPasswordTabComponent")) {
                InterfaceC799830VJa<?, ?> interfaceC799830VJa = dIContainerBH.LJ().get("AccountSmsPasswordTabComponent");
                if (interfaceC799830VJa instanceof AccountSmsPasswordTabComponent) {
                    return interfaceC799830VJa;
                }
            } else {
                View view = dIContainerBH.LIZ;
                if (view != null) {
                    objLIZ = C511630JvC.LIZ(view, AFLambdaS365S0000000_12.get$arr$(130));
                } else {
                    objLIZ = null;
                }
                if (objLIZ instanceof AccountSmsPasswordTabComponent) {
                    InterfaceC799830VJa<?, ?> interfaceC799830VJa2 = (InterfaceC799830VJa) objLIZ;
                    dIContainerBH.LIZ(interfaceC799830VJa2);
                    return interfaceC799830VJa2;
                }
            }
        }
        return null;
    }
}
