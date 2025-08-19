package X;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.11AY, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C11AY {
    public static String LIZ;
    public static final String LIZIZ;
    public static final String LIZJ;
    public static final String LIZLLL;
    public static final Keva LJ;
    public static boolean LJFF;
    public static boolean LJI;

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C10W6.LIZJ().getUid());
        sb.append("_format_exit_data");
        String strRelease = StringBuilderCache.release(sb);
        LIZIZ = "douyin_avatar_h5";
        LIZJ = "show_count";
        LIZLLL = "click_count";
        LJ = Keva.getRepo(strRelease);
    }
}
