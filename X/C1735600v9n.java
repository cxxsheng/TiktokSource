package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;

/* renamed from: X.0v9n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1735600v9n {
    public static void LIZ(InterfaceC1735590v9m interfaceC1735590v9m, int i) {
        int iLJFF = interfaceC1735590v9m.LJFF();
        if (iLJFF <= i) {
            return;
        }
        int i2 = iLJFF - i;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("trimUsageDb2Size ,maxCacheCount=");
        sb.append(i);
        sb.append(",dataLines=");
        sb.append(iLJFF);
        sb.append(",需要删除");
        sb.append(i2);
        sb.append("行数据");
        IMLog.i("AutoEmojiCache", StringBuilderCache.release(sb));
        interfaceC1735590v9m.LIZ(i2);
    }
}
