package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.ies.ugc.aweme.hangout.settings.StaggeredRequestData;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;

@SettingsKey("hangout_staggered_request_config")
/* renamed from: X.0zxj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1920320zxj {
    public static final int LIZ;
    public static final int LIZIZ;
    public static final int LIZJ;
    public static final int LIZLLL;

    static {
        int i;
        if (IPadCommonServiceDelegate.INSTANCE.LJII()) {
            i = 12;
        } else {
            i = 6;
        }
        StaggeredRequestData staggeredRequestData = new StaggeredRequestData(i, 12, 12, 12, 6);
        StaggeredRequestData staggeredRequestData2 = (StaggeredRequestData) SettingsManager.getInstance().getValueSafely("hangout_staggered_request_config", StaggeredRequestData.class, staggeredRequestData);
        if (staggeredRequestData2 != null) {
            staggeredRequestData = staggeredRequestData2;
        }
        LIZ = staggeredRequestData.getFirstReqCnt();
        LIZIZ = staggeredRequestData.getRefreshReqCnt();
        LIZJ = staggeredRequestData.getLoadMoreReqCnt();
        staggeredRequestData.getPageSize();
        LIZLLL = staggeredRequestData.getPrefetchDistance();
    }
}
