package X;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01f5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C430001f5 {
    public static final /* synthetic */ int LIZ = 0;

    public static Keva LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("recommend_feed_multi_stickers_card_keva_");
        sb.append(AccountProxyService.userService().getCurUserId());
        Keva repo = Keva.getRepo(StringBuilderCache.release(sb));
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        return repo;
    }

    public static void LIZIZ(Number interval) {
        Intrinsics.checkNotNullParameter(interval, "interval");
        LIZ().storeLong("next_insert_time", System.currentTimeMillis() + ((long) (interval.floatValue() * TimeUnit.DAYS.toMillis(1L))));
    }
}
