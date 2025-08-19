package X;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.memories.settings.MemoriesPlayerPermissionTimeLimit;

/* renamed from: X.0lwh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1381520lwh {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_player_");
        sb.append(C2268221DjV.LIZ().getAccountService().getCurrentSecUserID());
        return StringBuilderCache.release(sb);
    }

    public static boolean LIZ() {
        boolean z;
        Keva keva = C535270KsE.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LIZIZ());
        sb.append("_has_request_permission_last_time");
        long j = keva.getLong(StringBuilderCache.release(sb), 0L);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[MemoriesRepo] last request permission:");
        sb2.append(j);
        sb2.append(" cur:");
        sb2.append(System.currentTimeMillis());
        sb2.append(" can show:");
        long j2 = 60;
        if (System.currentTimeMillis() - j >= MemoriesPlayerPermissionTimeLimit.LIZ() * j2 * j2 * 1000) {
            z = true;
        } else {
            z = false;
        }
        sb2.append(z);
        C1387700m6f.LIZ(StringBuilderCache.release(sb2));
        if (System.currentTimeMillis() - j >= MemoriesPlayerPermissionTimeLimit.LIZ() * j2 * j2 * 1000) {
            return true;
        }
        return false;
    }
}
