package X;

import Y.ACallableS114S0200000_19;
import Y.ACallableS54S0300000_19;
import android.text.TextUtils;
import bolts.Task;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.account.shared.writer.AccountWriter;
import com.ss.android.ugc.aweme.account.shared.writer.AccountWriterHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VQm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C801770VQm implements IAccountUserService.IAccountUserChangeListener {
    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
    public final /* synthetic */ AccountListenerParam getListenerParam() {
        return IAccountUserService.IAccountUserChangeListener.CC.$default$getListenerParam(this);
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
    public final String getListenerTag() {
        return "SharedUserChangedListener";
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
    public final void onUserLogin(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        Task.callInBackground(new ACallableS114S0200000_19(user, this, 12));
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
    public final void onUserLogout(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        Task.callInBackground(new Callable() { // from class: X.0VQn
            @Override // java.util.concurrent.Callable
            public final Object call() {
                AccountWriter.LIZ();
                return Unit.INSTANCE;
            }
        });
    }

    public static String LIZ(User user) {
        List<String> urlList;
        String str;
        List<String> urlList2;
        String str2;
        if (user != null) {
            UrlModel avatarMedium = user.getAvatarMedium();
            if (avatarMedium == null || (urlList2 = avatarMedium.getUrlList()) == null || (str2 = (String) CollectionsKt___CollectionsKt.first((List) urlList2)) == null) {
                UrlModel avatarThumb = user.getAvatarThumb();
                if (avatarThumb != null && (urlList = avatarThumb.getUrlList()) != null && (str = (String) CollectionsKt___CollectionsKt.first((List) urlList)) != null) {
                    return str;
                }
            } else {
                return str2;
            }
        }
        return "";
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
    public final void onUserInfoUpdate(User user, User newUser) {
        Intrinsics.checkNotNullParameter(newUser, "newUser");
        Task.callInBackground(new ACallableS54S0300000_19(user, newUser, this, 3));
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
    public final void onUserSwitched(User oldUser, User newUser) {
        Intrinsics.checkNotNullParameter(oldUser, "oldUser");
        Intrinsics.checkNotNullParameter(newUser, "newUser");
        Task.callInBackground(new ACallableS54S0300000_19(oldUser, newUser, this, 2));
    }

    public static void LIZIZ(User user, User user2) {
        String nickname;
        String nickname2 = null;
        if (user != null) {
            nickname = user.getNickname();
        } else {
            nickname = null;
        }
        if (!TextUtils.isEmpty(nickname)) {
            if (user != null) {
                nickname2 = user.getNickname();
            }
            if (Intrinsics.areEqual(nickname2, user2.getNickname())) {
                return;
            }
        }
        int i = AccountWriterHelper.LIZ;
        String nickname3 = user2.getNickname();
        if (nickname3 == null) {
            nickname3 = "";
        }
        AccountWriterHelper.LIZ(nickname3);
    }
}
