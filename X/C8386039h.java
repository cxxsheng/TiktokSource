package X;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.039h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C8386039h {
    public static final /* synthetic */ int LIZ = 0;

    public static int LIZIZ() {
        return LIZ().getInt("life_follow_spu_card_switch_key", -1);
    }

    public static Keva LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("life_follow_spu_card_setting");
        sb.append(AccountProxyService.userService().getCurUserId());
        Keva repo = Keva.getRepo(StringBuilderCache.release(sb));
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        return repo;
    }
}
