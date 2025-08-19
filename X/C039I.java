package X;

import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.profile.model.User;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.039I, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C039I {
    public static CompositeDisposable LIZ;
    public static boolean LIZIZ;

    static {
        AccountProxyService.userService().addUserChangeListener(new C03XM() { // from class: X.03XL
            @Override // X.C03XM, com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final String getListenerTag() {
                return "MFObdStateUtils";
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserLogin(User user) {
                C039I.LIZIZ = false;
                CompositeDisposable compositeDisposable = C039I.LIZ;
                if (compositeDisposable != null) {
                    compositeDisposable.dispose();
                }
                C039I.LIZ = null;
            }

            @Override // X.C03XM, com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserLogout(User user) {
                Intrinsics.checkNotNullParameter(user, "user");
                C039I.LIZIZ = false;
                CompositeDisposable compositeDisposable = C039I.LIZ;
                if (compositeDisposable != null) {
                    compositeDisposable.dispose();
                }
                C039I.LIZ = null;
            }

            @Override // X.C03XM, com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserSwitched(User oldUser, User newUser) {
                Intrinsics.checkNotNullParameter(oldUser, "oldUser");
                Intrinsics.checkNotNullParameter(newUser, "newUser");
                C039I.LIZIZ = false;
                CompositeDisposable compositeDisposable = C039I.LIZ;
                if (compositeDisposable != null) {
                    compositeDisposable.dispose();
                }
                C039I.LIZ = null;
            }
        });
    }

    public static Keva LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("moment_fusion_");
        sb.append(AccountProxyService.userService().getCurUserId());
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo(StringBuilderCache.release(sb), 1);
    }
}
