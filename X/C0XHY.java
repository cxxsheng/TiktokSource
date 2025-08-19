package X;

import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.0XHY, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XHY implements ReadOnlyProperty<Object, Keva> {
    public final String a;
    public Keva b;
    public String c;

    public C0XHY(String baseRepoKey) {
        Intrinsics.checkNotNullParameter(baseRepoKey, "baseRepoKey");
        this.a = baseRepoKey;
        String curUserId = AccountProxyService.userService().getCurUserId();
        Intrinsics.checkNotNullExpressionValue(curUserId, "getCurUserId(...)");
        this.c = curUserId;
        AccountProxyService.get().addLoginOrLogoutListener(new IAccountService.ILoginOrLogoutListener() { // from class: X.0XHZ
            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final /* synthetic */ AccountListenerParam getListenerParam() {
                return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final String getListenerTag() {
                return "UidChangeableKevaRepo";
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final void onAccountResult(int i, boolean z, int i2, User user) {
                if (z) {
                    if (i == 1 || i == 3 || i == 2) {
                        C0XHY c0xhy = this.a;
                        String curUserId2 = AccountProxyService.userService().getCurUserId();
                        Intrinsics.checkNotNullExpressionValue(curUserId2, "getCurUserId(...)");
                        c0xhy.c = curUserId2;
                        C0XHY c0xhy2 = this.a;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(this.a.a);
                        sb.append('_');
                        sb.append(this.a.c);
                        c0xhy2.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo(StringBuilderCache.release(sb), 1);
                    }
                }
            }
        });
    }

    public final Keva LIZ(KProperty property) {
        Intrinsics.checkNotNullParameter(property, "property");
        Keva keva = this.b;
        if (keva == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.a);
            sb.append('_');
            sb.append(this.c);
            Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo(StringBuilderCache.release(sb), 1);
            this.b = kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo;
            Intrinsics.checkNotNullExpressionValue(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo, "also(...)");
            return kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo;
        }
        return keva;
    }

    @Override // kotlin.properties.ReadOnlyProperty
    public final /* bridge */ /* synthetic */ Keva getValue(Object obj, KProperty kProperty) {
        return LIZ(kProperty);
    }
}
