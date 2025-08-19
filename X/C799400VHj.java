package X;

import com.ss.android.ugc.aweme.account.business.common.BaseLoginMethod;
import com.ss.android.ugc.aweme.account.business.lark.EnterpriseUserKeva;
import java.io.UnsupportedEncodingException;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VHj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C799400VHj {
    public static C799410VHk LIZ(BaseLoginMethod loginMethod) throws UnsupportedEncodingException {
        Intrinsics.checkNotNullParameter(loginMethod, "loginMethod");
        String strLIZ = C0HV3.LIZ(loginMethod.getUid());
        String userAvatarUrl = loginMethod.getUserAvatarUrl();
        String username = loginMethod.getUsername();
        Lazy lazy = EnterpriseUserKeva.LIZ;
        return new C799410VHk(strLIZ, userAvatarUrl, username, EnterpriseUserKeva.LIZJ(loginMethod.getUid()), EnterpriseUserKeva.LIZ(loginMethod.getUid()), loginMethod.getCommonUserInfo().getSecUid());
    }
}
