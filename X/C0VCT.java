package X;

import com.ss.android.ugc.aweme.account.business.ui.AccountRootComponent;
import com.ss.android.ugc.aweme.account.saas.impl.arch.di.DIContainer;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.0VCT, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VCT<T, V> implements ReadOnlyProperty {
    public final /* synthetic */ C0V2S a;

    public C0VCT(C0V2S c0v2s) {
        this.a = c0v2s;
    }

    @Override // kotlin.properties.ReadOnlyProperty
    public final Object getValue(Object obj, KProperty kProperty) {
        Intrinsics.checkNotNullParameter(obj, "<unused var>");
        Intrinsics.checkNotNullParameter(kProperty, "<unused var>");
        DIContainer dIContainerBH = this.a.BH();
        if (dIContainerBH != null) {
            if (dIContainerBH.LJ().containsKey(AccountRootComponent.class.getSimpleName())) {
                InterfaceC799830VJa<?, ?> interfaceC799830VJa = dIContainerBH.LJ().get(AccountRootComponent.class.getSimpleName());
                if (interfaceC799830VJa instanceof AccountRootComponent) {
                    return interfaceC799830VJa;
                }
            } else {
                AccountRootComponent accountRootComponent = new AccountRootComponent(dIContainerBH);
                dIContainerBH.LIZ(accountRootComponent);
                return accountRootComponent;
            }
        }
        return null;
    }
}
