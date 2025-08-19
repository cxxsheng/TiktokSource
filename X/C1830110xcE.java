package X;

import android.widget.ImageView;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.AccountVerifyInfo;
import com.ss.android.ugc.aweme.account.service.VerifyStyleParams;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0xcE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1830110xcE {
    public static void LIZ(ImageView imageView, User user, final boolean z) {
        if (user != null && imageView != null) {
            AccountVerifyInfo accountVerifyInfoFromUser = AccountProxyService.accountPrivilegesService().getAccountVerifyInfoFromUser(user, new Function1() { // from class: X.0xcF
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    ((VerifyStyleParams) obj).setNeedCircleBg(z);
                    return Unit.INSTANCE;
                }
            });
            if (accountVerifyInfoFromUser != null && accountVerifyInfoFromUser.getIcon() >= 0) {
                imageView.setImageResource(accountVerifyInfoFromUser.getIcon());
                imageView.setVisibility(0);
            } else {
                imageView.setVisibility(8);
            }
        }
    }
}
