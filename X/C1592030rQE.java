package X;

import android.text.TextUtils;
import com.bytedance.android.livesdk.log.model.LinkCrossRoomLog;
import com.bytedance.common.utility.StringUtils;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;

/* renamed from: X.0rQE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1592030rQE extends AbstractC1816306xC<LinkCrossRoomLog> {
    @Override // X.AbstractC1816306xC, com.bytedance.android.livesdk.log.filter.ILiveLogFilter
    public final void filter(Map map, Object obj) {
        LinkCrossRoomLog linkCrossRoomLog = (LinkCrossRoomLog) obj;
        if (linkCrossRoomLog != null) {
            long j = linkCrossRoomLog.LIZ;
            if (j > 0) {
                map.put("channel_id", String.valueOf(j));
            }
            if (linkCrossRoomLog.getGuestUserId() != null && !linkCrossRoomLog.getGuestUserId().isEmpty()) {
                map.put("right_user_id", linkCrossRoomLog.getGuestUserId());
            }
            map.put("is_oncemore", String.valueOf(linkCrossRoomLog.LJI));
            int i = linkCrossRoomLog.LIZJ;
            if (i > 0) {
                map.put("pk_time", String.valueOf(i));
                map.put("connection_type", linkCrossRoomLog.LIZLLL);
                map.put("match_type", null);
                long j2 = linkCrossRoomLog.LJ;
                if (j2 > 0) {
                    map.put("pk_id", String.valueOf(j2));
                }
                if (StringUtils.isEmpty(linkCrossRoomLog.LJFF)) {
                    map.put(MiPushMessage.KEY_TITLE, linkCrossRoomLog.LJFF);
                }
            } else {
                map.put("connection_type", linkCrossRoomLog.LIZLLL);
            }
            map.put("request_page", null);
            map.put("is_reinvite", String.valueOf(linkCrossRoomLog.LJII));
            if (!TextUtils.isEmpty(linkCrossRoomLog.LJIIIIZZ)) {
                map.put("request_id", linkCrossRoomLog.LJIIIIZZ);
            }
            map.put("linkmic_timestamp", String.valueOf(System.currentTimeMillis()));
        }
    }
}
