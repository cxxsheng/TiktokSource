package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.group.api.model.dispatch.PasswordDetail;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;

/* renamed from: X.0xqe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1839050xqe {
    public static final boolean LIZ(PasswordDetail passwordDetail) {
        long jLongValue;
        long jLongValue2;
        long jLongValue3;
        boolean z;
        if (passwordDetail == null) {
            return true;
        }
        Integer type = passwordDetail.getType();
        int iLJJI = C1839270xr0.LIZIZ.LJJI();
        if (type == null || type.intValue() != iLJJI) {
            return true;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        Long localUpdateTimeMs = passwordDetail.getLocalUpdateTimeMs();
        long jLongValue4 = 0;
        if (localUpdateTimeMs != null) {
            jLongValue = localUpdateTimeMs.longValue();
        } else {
            jLongValue = 0;
        }
        long j = (jCurrentTimeMillis - jLongValue) + 86400000;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("currentLocalTime:");
        sb.append(jCurrentTimeMillis);
        sb.append(", timePassed: ");
        sb.append(j);
        sb.append(",expireIntervalMs: ");
        Long expireIntervalMs = passwordDetail.getExpireIntervalMs();
        if (expireIntervalMs != null) {
            jLongValue2 = expireIntervalMs.longValue();
        } else {
            jLongValue2 = 0;
        }
        sb.append(jLongValue2);
        sb.append(", is expired:");
        Long expireIntervalMs2 = passwordDetail.getExpireIntervalMs();
        if (expireIntervalMs2 != null) {
            jLongValue3 = expireIntervalMs2.longValue();
        } else {
            jLongValue3 = 0;
        }
        if (j >= jLongValue3) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        IMLog.i("PasswordDetail", StringBuilderCache.release(sb));
        Long expireIntervalMs3 = passwordDetail.getExpireIntervalMs();
        if (expireIntervalMs3 != null) {
            jLongValue4 = expireIntervalMs3.longValue();
        }
        if (j >= jLongValue4) {
            return true;
        }
        return false;
    }
}
