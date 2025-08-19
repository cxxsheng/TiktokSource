package X;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0Kac, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C524350Kac {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_private_flashback_");
        sb.append(C2268221DjV.LIZ().getAccountService().getCurrentSecUserID());
        return StringBuilderCache.release(sb);
    }

    public static int LIZ(int i) {
        Keva keva = C535270KsE.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(LIZIZ());
        sb2.append("_click_cnt_of_today");
        sb.append(StringBuilderCache.release(sb2));
        sb.append('_');
        sb.append(i);
        return keva.getInt(StringBuilderCache.release(sb), 0);
    }
}
