package X;

import com.ss.android.ugc.aweme.account.business.ui.AccountFloatingKeyboardComponent;
import com.ss.android.ugc.aweme.account.saas.impl.arch.di.DIContainer;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.0VAg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C797550VAg<T, V> implements ReadOnlyProperty {
    public final /* synthetic */ C0V2S a;

    public C797550VAg(C0V2S c0v2s) {
        this.a = c0v2s;
    }

    @Override // kotlin.properties.ReadOnlyProperty
    public final Object getValue(Object obj, KProperty kProperty) {
        Intrinsics.checkNotNullParameter(obj, "<unused var>");
        Intrinsics.checkNotNullParameter(kProperty, "<unused var>");
        DIContainer dIContainerBH = this.a.BH();
        if (dIContainerBH != null) {
            if (dIContainerBH.LJ().containsKey(AccountFloatingKeyboardComponent.class.getSimpleName())) {
                InterfaceC799830VJa<?, ?> interfaceC799830VJa = dIContainerBH.LJ().get(AccountFloatingKeyboardComponent.class.getSimpleName());
                if (interfaceC799830VJa instanceof AccountFloatingKeyboardComponent) {
                    return interfaceC799830VJa;
                }
            } else {
                AccountFloatingKeyboardComponent accountFloatingKeyboardComponent = new AccountFloatingKeyboardComponent(dIContainerBH);
                dIContainerBH.LIZ(accountFloatingKeyboardComponent);
                return accountFloatingKeyboardComponent;
            }
        }
        return null;
    }
}
