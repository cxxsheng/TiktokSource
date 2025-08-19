package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.discover.model.ISearchBusinessModel;
import com.ss.android.ugc.aweme.discover.model.QueryCorrectInfo;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Z1p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C897220Z1p {
    public static void LIZ(ISearchBusinessModel data) {
        String imprId;
        String imprId2;
        Intrinsics.checkNotNullParameter(data, "data");
        String str = "";
        if (TextUtils.isEmpty(data.getRequestId())) {
            LogPbBean logPb = data.getLogPb();
            if (logPb == null || (imprId2 = logPb.getImprId()) == null) {
                imprId2 = "";
            }
            data.setRequestId(imprId2);
        }
        C1972707hK.LIZ.LJII(data.getLogPb(), data.getRequestId());
        QueryCorrectInfo queryCorrectInfo = data.getQueryCorrectInfo();
        if (queryCorrectInfo != null) {
            queryCorrectInfo.setRequestId(data.getRequestId());
            LogPbBean logPb2 = data.getLogPb();
            if (logPb2 != null && (imprId = logPb2.getImprId()) != null) {
                str = imprId;
            }
            queryCorrectInfo.setSearchId(str);
        }
    }
}
