package X;

import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import java.text.SimpleDateFormat;
import java.util.Date;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KsF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C535280KsF {
    public static final SimpleDateFormat LIZ = new SimpleDateFormat("yyyy-MM-dd");

    public static String LIZJ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mob_follow_card_exit_info_date_");
        sb.append(LIZ.format(new Date(System.currentTimeMillis())));
        return StringBuilderCache.release(sb);
    }

    public static Keva LIZ() {
        if (SettingsManager.getInstance().getBooleanValue("rec_user_list_exit_keva_get_repo_support_multi_process", true)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("rec_user_list_exit_");
            sb.append(AccountProxyService.userService().getCurUserId());
            Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo(StringBuilderCache.release(sb), 1);
            Intrinsics.checkNotNull(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo);
            return kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("rec_user_list_exit_");
        sb2.append(AccountProxyService.userService().getCurUserId());
        Keva repo = Keva.getRepo(StringBuilderCache.release(sb2));
        Intrinsics.checkNotNull(repo);
        return repo;
    }

    public static String LIZIZ(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("click_close_times_");
        sb.append(i);
        return StringBuilderCache.release(sb);
    }
}
