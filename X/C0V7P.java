package X;

import com.ss.android.ugc.aweme.account.business.phone.smslogin.AccountSmsInputCodeContainerFragment;
import com.ss.android.ugc.aweme.account.business.ui.AccountPadThemeComponent;
import com.ss.android.ugc.aweme.account.saas.impl.arch.di.DIContainer;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.0V7P, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0V7P<T, V> implements ReadOnlyProperty {
    public final /* synthetic */ C0V2S a;
    public final /* synthetic */ AccountSmsInputCodeContainerFragment b;

    public C0V7P(C0V2S c0v2s, AccountSmsInputCodeContainerFragment accountSmsInputCodeContainerFragment) {
        this.a = c0v2s;
        this.b = accountSmsInputCodeContainerFragment;
    }

    @Override // kotlin.properties.ReadOnlyProperty
    public final Object getValue(Object obj, KProperty kProperty) {
        Intrinsics.checkNotNullParameter(obj, "<unused var>");
        Intrinsics.checkNotNullParameter(kProperty, "<unused var>");
        DIContainer dIContainerBH = this.a.BH();
        if (dIContainerBH != null) {
            if (dIContainerBH.LJ().containsKey(AccountPadThemeComponent.class.getSimpleName())) {
                InterfaceC799830VJa<?, ?> interfaceC799830VJa = dIContainerBH.LJ().get(AccountPadThemeComponent.class.getSimpleName());
                if (interfaceC799830VJa instanceof AccountPadThemeComponent) {
                    return interfaceC799830VJa;
                }
            } else {
                AccountPadThemeComponent accountPadThemeComponent = new AccountPadThemeComponent(dIContainerBH);
                if (!this.b.KV()) {
                    accountPadThemeComponent = null;
                }
                if (accountPadThemeComponent instanceof AccountPadThemeComponent) {
                    dIContainerBH.LIZ(accountPadThemeComponent);
                    return accountPadThemeComponent;
                }
            }
        }
        return null;
    }
}
