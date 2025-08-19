package X;

import com.bytedance.android.livesdk.log.model.LiveShareLog;
import java.util.Map;

/* renamed from: X.17NS, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17NS extends AbstractC1816306xC<LiveShareLog> {
    @Override // X.AbstractC1816306xC, com.bytedance.android.livesdk.log.filter.ILiveLogFilter
    public final void setData(Object obj) {
        String fromUserId;
        LiveShareLog liveShareLog = (LiveShareLog) obj;
        if (liveShareLog != null && (fromUserId = liveShareLog.getFromUserId()) != null) {
            this.LIZ.put("from_user_id", fromUserId);
        }
    }

    @Override // X.AbstractC1816306xC, com.bytedance.android.livesdk.log.filter.ILiveLogFilter
    public final void filter(Map map, Object obj) {
        String fromUserId;
        LiveShareLog liveShareLog = (LiveShareLog) obj;
        super.filter(map, liveShareLog);
        if (liveShareLog != null && (fromUserId = liveShareLog.getFromUserId()) != null && map != null) {
            map.put("from_user_id", fromUserId);
        }
    }
}
