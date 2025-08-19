package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.common.applog.AppLog;
import com.ss.android.ugc.aweme.base.share.ShareInfo;

/* renamed from: X.15p4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20678315p4 {
    public static void LIZ(ShareInfo shareInfo, String str, String str2, int i) {
        String strReplaceAll;
        if (!TextUtils.isEmpty(str2) && !str2.contains("utm_source")) {
            C1440650nU4 c1440650nU4 = new C1440650nU4(str2);
            c1440650nU4.LIZLLL("utm_source", str);
            c1440650nU4.LIZLLL("utm_campaign", "client_share");
            c1440650nU4.LIZLLL("utm_medium", "android");
            c1440650nU4.LIZLLL("app", "aweme");
            if (i != -1) {
                c1440650nU4.LIZIZ("scheme_type", i);
            }
            if (!C20679615pH.LIZ()) {
                c1440650nU4.LIZLLL("iid", AppLog.getInstallId());
            }
            strReplaceAll = c1440650nU4.LJ();
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("utm_source=");
            sb.append(str);
            strReplaceAll = str2.replaceAll("utm_source=\\w*_?\\w?", StringBuilderCache.release(sb));
        }
        if (shareInfo != null) {
            shareInfo.setShareUrl(strReplaceAll);
        }
    }
}
