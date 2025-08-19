package X;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0m4I, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1386230m4I {
    public static final Keva LIZ = Keva.getRepo("friends_daily_repo");

    public static int LIZ() {
        Keva keva = LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("friends_daily_hint_shown_count");
        sb.append(C2317371Fga.LJIJI.getCurrentUserID());
        return keva.getInt(StringBuilderCache.release(sb), 0);
    }

    public static int LIZIZ() {
        Keva keva = LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("friends_daily_last_guide_version");
        sb.append(C2317371Fga.LJIJI.getCurrentUserID());
        return keva.getInt(StringBuilderCache.release(sb), 0);
    }

    public static long LIZJ() {
        Keva keva = LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("friends_daily_hint_last_shown_time");
        sb.append(C2317371Fga.LJIJI.getCurrentUserID());
        return keva.getLong(StringBuilderCache.release(sb), 0L);
    }

    public static void LIZLLL(int i) {
        Keva keva = LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("friends_daily_hint_shown_count");
        sb.append(C2317371Fga.LJIJI.getCurrentUserID());
        keva.storeInt(StringBuilderCache.release(sb), i);
    }
}
