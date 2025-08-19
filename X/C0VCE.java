package X;

import com.ss.android.ugc.aweme.account.business.common.BaseLoginMethod;
import com.ss.android.ugc.aweme.account.business.common.LoginMethodName;
import com.ss.android.ugc.aweme.account.business.trusted.TrustedEnvFragmentConfig;
import com.ss.android.ugc.aweme.account.model.CommonUserInfo;
import java.util.Date;

/* renamed from: X.0VCE, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VCE {
    public static TrustedEnvFragmentConfig LIZ() {
        return new TrustedEnvFragmentConfig("", "", "", "", new BaseLoginMethod("", LoginMethodName.DEFAULT, new CommonUserInfo("", "", ""), new Date(System.currentTimeMillis() + 2592000000L)));
    }
}
