package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.utils.PolarisKevaHelper;

/* renamed from: X.0fV8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1133790fV8 {
    public static int LIZ = PolarisKevaHelper.LIZ("key_widget_enable", 0);

    public static boolean LIZ(int i, int i2) {
        if (i == 1) {
            return true;
        }
        if (i != 2) {
            return i2 > 0 ? i2 == 1 : i != 4;
        }
        return false;
    }

    public static boolean LIZIZ(int i) {
        int iLIZ = PolarisKevaHelper.LIZ("key_lucky_bag_enable", 0);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkCanShowLuckyBag:");
        sb.append(i);
        sb.append(',');
        sb.append(iLIZ);
        ALog.i("CoinEntranceManager", StringBuilderCache.release(sb));
        return LIZ(i, iLIZ);
    }
}
