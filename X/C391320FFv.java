package X;

import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.utils.RelationLog;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FFv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C391320FFv {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ() {
        RelationLog.i("Social_Friends_MateApplyKeva", "getApplyMsg");
        Keva kevaLIZIZ = LIZIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("apply_msg_");
        sb.append(AccountProxyService.userService().getCurUserId());
        String string = kevaLIZIZ.getString(StringBuilderCache.release(sb), "");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("getApplyMsg, result: ");
        sb2.append(string);
        RelationLog.i("Social_Friends_MateApplyKeva", StringBuilderCache.release(sb2));
        Intrinsics.checkNotNull(string);
        return string;
    }

    public static Keva LIZIZ() {
        String curUserId = AccountProxyService.userService().getCurUserId();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getKeva, userId: ");
        sb.append(curUserId);
        RelationLog.i("Social_Friends_MateApplyKeva", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("mate_apply_keva");
        sb2.append(curUserId);
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo(StringBuilderCache.release(sb2), 1);
        Intrinsics.checkNotNullExpressionValue(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo, "getRepo(...)");
        return kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo;
    }
}
