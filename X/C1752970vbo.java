package X;

import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0vbo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1752970vbo {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZ(long j) {
        AhaUtil.Companion.getClass();
        C561410LtI c561410LtILIZ = C848150X8w.LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("time = ");
        sb.append(j);
        sb.append(", today start time = ");
        sb.append(c561410LtILIZ.LIZ);
        IMLog.i(StringBuilderCache.release(sb));
        if (j >= c561410LtILIZ.LIZ) {
            C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
            c1754050vdYLJ.LIZ.storeLong("key_custom_block_guide_show_until", c561410LtILIZ.LIZIZ);
        }
    }
}
