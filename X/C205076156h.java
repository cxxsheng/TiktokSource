package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;

/* renamed from: X.156h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C205076156h {
    public static void LIZ(int i, Integer num) {
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJIL(i, "group_id");
        C1866710yZG.LJFF("invalid_general_notice", c1849320y7D.builder());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("transformNoticeToSession -> error group type = ");
        sb.append(i);
        sb.append(", kind = ");
        sb.append(num);
        CrashlyticsWrapper.log(6, "Notice", StringBuilderCache.release(sb));
    }
}
