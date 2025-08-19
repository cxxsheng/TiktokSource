package X;

import com.bytedance.android.livesdk.log.model.LiveEndPageLog;
import com.bytedance.common.utility.StringUtils;
import java.util.Map;

/* renamed from: X.0aTo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C940770aTo extends AbstractC1816306xC<LiveEndPageLog> {
    @Override // X.AbstractC1816306xC, com.bytedance.android.livesdk.log.filter.ILiveLogFilter
    public final void filter(Map map, Object obj) {
        LiveEndPageLog liveEndPageLog = (LiveEndPageLog) obj;
        super.filter(map, liveEndPageLog);
        if (liveEndPageLog != null) {
            if (!StringUtils.isEmpty(liveEndPageLog.getOrder()) && map != null) {
                map.put("order", liveEndPageLog.getOrder());
            }
            if (!StringUtils.isEmpty(liveEndPageLog.getFirstRequestPage()) && map != null) {
                map.put("first_request_page", liveEndPageLog.getFirstRequestPage());
            }
            if (!StringUtils.isEmpty(liveEndPageLog.isAutoPlay()) && map != null) {
                map.put("is_auto_play", liveEndPageLog.isAutoPlay());
            }
            LiveEndPageLog.Companion.pathLiveEndInsertedParams(liveEndPageLog, map);
        }
    }
}
