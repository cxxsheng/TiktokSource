package X;

import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.utils.RelationLog;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.103E, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C103E {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ() {
        boolean z = LIZJ().getBoolean("key_force_try_auto_grant_path_flag", false);
        LIZJ().erase("key_force_try_auto_grant_path_flag");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("consumeForceTryAutoGrantPathFlag: flag=");
        sb.append(z);
        RelationLog.i("AutoGrantContactUidPermissionKeva", StringBuilderCache.release(sb));
        return z;
    }

    public static boolean LIZIZ() {
        boolean z = LIZJ().getBoolean("key_use_new_grant_strategy_path_flag", false);
        LIZJ().erase("key_use_new_grant_strategy_path_flag");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("consumeUseNewStrategyPathFlag: flag=");
        sb.append(z);
        RelationLog.i("AutoGrantContactUidPermissionKeva", StringBuilderCache.release(sb));
        return z;
    }

    public static Keva LIZJ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("auto_grant_contact_uid_permission_helper_");
        sb.append(AccountProxyService.userService().getCurUserId());
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo(StringBuilderCache.release(sb), 1);
        Intrinsics.checkNotNullExpressionValue(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo, "getRepo(...)");
        return kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo;
    }
}
