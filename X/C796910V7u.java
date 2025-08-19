package X;

import com.ss.android.ugc.aweme.account.business.phone.smslogin.AccountSmsInputPhoneContainerFragment;
import com.ss.android.ugc.aweme.account.business.ui.AccountPadThemeComponent;
import com.ss.android.ugc.aweme.account.saas.impl.arch.di.DIContainer;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.0V7u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C796910V7u<T, V> implements ReadOnlyProperty {
    public final /* synthetic */ C0V2S a;
    public final /* synthetic */ AccountSmsInputPhoneContainerFragment b;

    public C796910V7u(C0V2S c0v2s, AccountSmsInputPhoneContainerFragment accountSmsInputPhoneContainerFragment) {
        this.a = c0v2s;
        this.b = accountSmsInputPhoneContainerFragment;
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
