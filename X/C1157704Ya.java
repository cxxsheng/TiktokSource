package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.04Ya, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1157704Ya {
    public static final boolean LIZ(DataCenter dataCenter) {
        Integer num;
        if (dataCenter == null || (num = (Integer) dataCenter.get("ktv_feed_subScene", (String) (-1))) == null) {
            return false;
        }
        int iIntValue = num.intValue();
        if (iIntValue != 9) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("feedSubScene isn't ktv:");
            sb.append(iIntValue);
            ALogger.e("LinkMultiControlHelper", StringBuilderCache.release(sb));
            return false;
        }
        return true;
    }
}
