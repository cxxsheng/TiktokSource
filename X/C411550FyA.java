package X;

import X.C19391710n2;
import X.C821320W3r;
import X.C855730Xaq;
import Y.AConsumerS97S0100000_9;
import Y.AFunctionS443S0100000_9;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.RetrofitService;
import com.ss.android.ugc.aweme.setting.repository.SecretAccountRepo;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS24S0001000_9;
import kotlin.jvm.internal.ALambdaS34S0001000_19;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FyA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C411550FyA {
    public static final /* synthetic */ C411550FyA LIZ = new C411550FyA();
    public static final SecretAccountRepo LIZIZ = (SecretAccountRepo) RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(CommonConstants.LIZIZ).create(SecretAccountRepo.class);

    public static Observable LIZ(final User user, final boolean z) {
        final int i;
        Intrinsics.checkNotNullParameter(user, "user");
        if (z) {
            i = 1;
        } else {
            i = 0;
        }
        Observable observableDoOnError = LIZIZ.setItem("secret", i).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).map(new AFunctionS443S0100000_9(new Function1<SecretAccountRepo.SecretAccountRepoBaseResponse, SecretAccountRepo.SecretAccountRepoBaseResponse>() { // from class: com.ss.android.ugc.aweme.setting.repository.SecretAccountRepo$Companion$setPrivateAccount$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ SecretAccountRepo.SecretAccountRepoBaseResponse invoke(SecretAccountRepo.SecretAccountRepoBaseResponse secretAccountRepoBaseResponse) {
                SecretAccountRepo.SecretAccountRepoBaseResponse it = secretAccountRepoBaseResponse;
                Intrinsics.checkNotNullParameter(it, "it");
                user.setSecret(z);
                User curUser = AccountProxyService.userService().getCurUser();
                Intrinsics.checkNotNullExpressionValue(curUser, "getCurUser(...)");
                if (Intrinsics.areEqual(curUser.getUid(), user.getUid())) {
                    AccountProxyService.userService().updateCurUser(user, "secret_account_setting");
                }
                PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
                int i2 = i;
                int i3 = 1;
                C821320W3r c821320W3r = new C821320W3r("awe_privacy_settings_change_result", 1, "private_account");
                c821320W3r.LIZLLL = i2;
                privacyPermissionService.LJJIFFI(c821320W3r.LIZ());
                C19391710n2.LIZIZ.LJII();
                C855730Xaq c855730Xaq = C855730Xaq.LIZJ;
                Integer notMateCanSee = it.getNotMateCanSee();
                if (notMateCanSee == null || notMateCanSee.intValue() != 1) {
                    i3 = 0;
                }
                c855730Xaq.LIZLLL(i3, "not_mate_can_see");
                return it;
            }
        }, 6)).doOnNext(new AConsumerS97S0100000_9((Function1) new ALambdaS24S0001000_9(i, 5), 49)).doOnError(new AConsumerS97S0100000_9((Function1) new ALambdaS34S0001000_19(i, 26), 49));
        Intrinsics.checkNotNullExpressionValue(observableDoOnError, "doOnError(...)");
        return observableDoOnError;
    }
}
