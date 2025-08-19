package X;

import android.text.TextUtils;
import java.util.Map;

/* renamed from: X.17Lq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21057117Lq extends AbstractC1816306xC<C21057317Ls> {
    @Override // X.AbstractC1816306xC, com.bytedance.android.livesdk.log.filter.ILiveLogFilter
    public final void filter(Map map, Object obj) {
        C21057317Ls c21057317Ls = (C21057317Ls) obj;
        super.filter(map, c21057317Ls);
        if (c21057317Ls != null) {
            map.put("channel_id", String.valueOf(c21057317Ls.LIZJ));
            long j = c21057317Ls.LIZLLL;
            if (j > 0) {
                map.put("invitee_id", String.valueOf(j));
            }
            map.put("invitee_list", c21057317Ls.LJ);
            map.put("connection_type", c21057317Ls.LIZ);
            map.put("is_oncemore", String.valueOf(c21057317Ls.LIZIZ));
            map.put("anchor_connect_status", String.valueOf(c21057317Ls.LJFF));
            if (!TextUtils.isEmpty(c21057317Ls.LJI)) {
                map.put("request_id", c21057317Ls.LJI);
            }
            map.put("inviter_id", String.valueOf(c21057317Ls.LJII));
            map.put("linkmic_timestamp", String.valueOf(System.currentTimeMillis()));
            map.put("right_user_id", String.valueOf(c21057317Ls.LIZLLL));
            map.put("to_user_id", String.valueOf(c21057317Ls.LIZLLL));
            map.put("is_rematch", String.valueOf(c21057317Ls.LJIIIIZZ));
            map.put("match_time", String.valueOf(c21057317Ls.LJIIIZ));
        }
    }
}
