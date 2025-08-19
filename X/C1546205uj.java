package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.05uj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1546205uj {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(int i, long j) {
        boolean z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("gameId = ");
        sb.append(j);
        sb.append(" gameKind = ");
        sb.append(i);
        sb.append(", 主播游戏状态为 ");
        if (j > 0 && i != 6) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        ALogger.d("AnchorGameState", StringBuilderCache.release(sb));
        if (j > 0 && i != 6) {
            return true;
        }
        return false;
    }
}
