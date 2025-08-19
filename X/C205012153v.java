package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;

/* renamed from: X.153v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C205012153v {
    public long LIZ;
    public long LIZIZ;
    public long LIZJ;

    public final long LIZ(int i) {
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("getMemorySize error mem type ");
                    sb.append(i);
                    LuckyDogLogger.i("PageMemCollectManager", StringBuilderCache.release(sb));
                    return this.LIZIZ;
                }
                return this.LIZJ;
            }
            return this.LIZ;
        }
        return this.LIZIZ;
    }
}
