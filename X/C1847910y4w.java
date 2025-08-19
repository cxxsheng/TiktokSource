package X;

import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.ies.im.core.api.exp.ImSharePanelDataOpt;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.model.UserCertInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0y4w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1847910y4w {
    public static final /* synthetic */ int LIZ = 0;

    public static int LIZ(String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper()) && ImSharePanelDataOpt.LIZ()) {
            return C0FQE.LIZIZ().getFriendCount();
        }
        C194974119t.LJIILLIIL().getClass();
        return C194974119t.LJIILIIL(source);
    }

    public static boolean LIZIZ(IMUser toUser) {
        boolean z;
        boolean z2;
        Integer numIsBizAccount;
        Integer numIsBizAccount2;
        Intrinsics.checkNotNullParameter(toUser, "toUser");
        User userLIZIZ = C0FQE.LIZIZ();
        UserCertInfo accountCertInfoStruct = userLIZIZ.getAccountCertInfoStruct();
        if ((accountCertInfoStruct != null && (numIsBizAccount2 = accountCertInfoStruct.isBizAccount()) != null && numIsBizAccount2.intValue() == 1) || userLIZIZ.isUserEnterprise()) {
            z = true;
        } else {
            z = false;
        }
        UserCertInfo certInfo = toUser.getCertInfo();
        if ((certInfo != null && (numIsBizAccount = certInfo.isBizAccount()) != null && numIsBizAccount.intValue() == 1) || toUser.isEnterprise()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z && !z2) {
            return false;
        }
        return true;
    }
}
