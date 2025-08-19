package X;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;
import java.util.Date;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GgV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C426080GgV {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LIZIZ());
        sb.append("_no_click_show_count");
        return StringBuilderCache.release(sb);
    }

    public static String LIZIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_prompt_publish_");
        sb.append(C2268221DjV.LIZ().getAccountService().getCurrentSecUserID());
        return StringBuilderCache.release(sb);
    }

    public static void LIZJ() {
        String str = C426110GgY.LIZ.format(new Date());
        Keva keva = C426110GgY.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LIZIZ());
        sb.append("_today_has_show_prompt_notice_%s");
        String str2 = String.format(StringBuilderCache.release(sb), Arrays.copyOf(new Object[]{str}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        keva.storeBoolean(str2, true);
    }
}
