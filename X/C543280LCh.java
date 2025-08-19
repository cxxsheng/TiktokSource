package X;

import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.utils.SocialLog;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LCh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C543280LCh {
    public static final Keva LIZ;

    static {
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("social_text_file_repo", 1);
        Intrinsics.checkNotNullExpressionValue(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo, "getRepo(...)");
        LIZ = kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo;
    }

    public static String LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_current_show_color_int_");
        sb.append(AccountProxyService.get().userService().getCurUserId());
        return StringBuilderCache.release(sb);
    }

    public static String LIZIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_last_selected_color_int-");
        sb.append(AccountProxyService.get().userService().getCurUserId());
        return StringBuilderCache.release(sb);
    }

    public static String LIZJ() {
        String string = LIZ.getString("key_transparent_file", "");
        Intrinsics.checkNotNull(string);
        if (string.length() <= 0) {
            string = null;
        }
        SocialLog socialLog = SocialLog.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getTransparentFilePath result = ");
        sb.append(string);
        socialLog.LIZLLL("SocialTextFileKeva", StringBuilderCache.release(sb));
        return string;
    }
}
