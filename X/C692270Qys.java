package X;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0Qys, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C692270Qys {
    public static final Keva LIZ = Keva.getRepo("friends_daily_keva");

    public static int LIZ() {
        Keva keva = LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("friends_daily_mask_shown_count");
        sb.append(C2317371Fga.LJIJI.getCurrentUserID());
        return keva.getInt(StringBuilderCache.release(sb), 0);
    }
}
