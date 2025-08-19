package X;

import com.ss.android.ugc.aweme.im.WebcastSpInfo;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;

/* renamed from: X.0uuF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1725960uuF {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(int i, IMUser iMUser) {
        WebcastSpInfo webcastSpInfo;
        if (iMUser != null) {
            if (C1858710yMM.LIZIZ == i) {
                return iMUser.getNickName();
            }
            if (C1858710yMM.LIZ == i && (webcastSpInfo = iMUser.getWebcastSpInfo()) != null) {
                return webcastSpInfo.getSpName();
            }
            return "";
        }
        IMLog.LIZJ("getName user invalid");
        return "";
    }
}
