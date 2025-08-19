package X;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0Ske, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C734410Ske {
    public static final String LIZ;
    public static final String LIZIZ;
    public static final String LIZJ;
    public static final String LIZLLL;
    public static final Keva LJ;
    public static boolean LJFF;

    static {
        String currentUserID = C2268221DjV.LIZ().getAccountService().getCurrentUserID();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("text_sticker_bubble_show_time_expire_");
        sb.append(currentUserID);
        LIZ = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("text_sticker_bubble_show_time_forever_");
        sb2.append(currentUserID);
        LIZIZ = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("text_sticker_bubble_show_time_cur_time_");
        sb3.append(currentUserID);
        LIZJ = StringBuilderCache.release(sb3);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("text_sticker_bubble_dont_show_forever_");
        sb4.append(currentUserID);
        LIZLLL = StringBuilderCache.release(sb4);
        LJ = Keva.getRepo("text_sticker_bubble");
    }
}
