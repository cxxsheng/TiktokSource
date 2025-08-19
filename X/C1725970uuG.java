package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.WebcastSpInfo;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;

/* renamed from: X.0uuG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1725970uuG {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(Integer num, IMUser iMUser) {
        String nickName;
        if (iMUser != null && num != null) {
            if (num.intValue() == C1858710yMM.LIZ) {
                WebcastSpInfo webcastSpInfo = iMUser.getWebcastSpInfo();
                if (webcastSpInfo == null || (nickName = webcastSpInfo.getSpName()) == null) {
                    return "";
                }
            } else if (num.intValue() == C1858710yMM.LIZIZ) {
                nickName = iMUser.getNickName();
                if (nickName == null) {
                    return "";
                }
            } else {
                IMLog.LIZJ("role invalid");
                return "";
            }
            return nickName;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("user=");
        sb.append(iMUser);
        sb.append(", role=");
        sb.append(num);
        IMLog.LIZJ(StringBuilderCache.release(sb));
        return "";
    }
}
