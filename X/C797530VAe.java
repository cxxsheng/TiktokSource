package X;

import com.ss.android.ugc.aweme.account.business.ui.AccountErrorComponent;
import com.ss.android.ugc.aweme.account.saas.impl.arch.di.DIContainer;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.0VAe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C797530VAe<T, V> implements ReadOnlyProperty {
    public final /* synthetic */ C0V2S a;

    public C797530VAe(C0V2S c0v2s) {
        this.a = c0v2s;
    }

    @Override // kotlin.properties.ReadOnlyProperty
    public final Object getValue(Object obj, KProperty kProperty) {
        Intrinsics.checkNotNullParameter(obj, "<unused var>");
        Intrinsics.checkNotNullParameter(kProperty, "<unused var>");
        DIContainer dIContainerBH = this.a.BH();
        if (dIContainerBH != null) {
            if (dIContainerBH.LJ().containsKey(AccountErrorComponent.class.getSimpleName())) {
                InterfaceC799830VJa<?, ?> interfaceC799830VJa = dIContainerBH.LJ().get(AccountErrorComponent.class.getSimpleName());
                if (interfaceC799830VJa instanceof AccountErrorComponent) {
                    return interfaceC799830VJa;
                }
            } else {
                AccountErrorComponent accountErrorComponent = new AccountErrorComponent(dIContainerBH);
                dIContainerBH.LIZ(accountErrorComponent);
                return accountErrorComponent;
            }
        }
        return null;
    }
}
