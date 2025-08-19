package X;

import com.bytedance.common.utility.StringUtils;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;

/* renamed from: X.179p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C210258179p extends AbstractC1816306xC<C210259179q> {
    @Override // X.AbstractC1816306xC, com.bytedance.android.livesdk.log.filter.ILiveLogFilter
    public final void filter(Map map, Object obj) {
        C210259179q c210259179q = (C210259179q) obj;
        super.filter(map, c210259179q);
        if (c210259179q != null) {
            long j = c210259179q.LIZIZ;
            if (j > 0) {
                map.put("invitee_id", String.valueOf(j));
            }
            long j2 = c210259179q.LIZ;
            if (j2 > 0) {
                map.put("inviter_id", String.valueOf(j2));
            }
            if (!StringUtils.isEmpty(null)) {
                map.put("match_type", null);
            }
            if (!StringUtils.isEmpty(c210259179q.LIZJ)) {
                map.put("end_type", c210259179q.LIZJ);
            }
            if (!StringUtils.isEmpty(c210259179q.LIZLLL)) {
                map.put("connection_time", c210259179q.LIZLLL);
            }
            if (!StringUtils.isEmpty(c210259179q.LJ)) {
                map.put("invitee_list", c210259179q.LJ);
            }
            if (!StringUtils.isEmpty(c210259179q.LJFF)) {
                map.put("is_rematch", c210259179q.LJFF);
            }
            int i = c210259179q.LJIIIIZZ;
            if (i != 0) {
                map.put("pk_time", String.valueOf(i));
            }
            if (!StringUtils.isEmpty(c210259179q.LJI)) {
                map.put("connection_type", c210259179q.LJI);
                if (c210259179q.LJI.equals("pk")) {
                    if (!StringUtils.isEmpty(c210259179q.LJII)) {
                        map.put(MiPushMessage.KEY_TITLE, c210259179q.LJII);
                    }
                    int i2 = c210259179q.LJIIIIZZ;
                    if (i2 > 0) {
                        map.put("pk_time", String.valueOf(i2));
                    }
                }
            }
        }
    }
}
