package X;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.01fA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C430501fA {
    public static final /* synthetic */ int LIZ = 0;

    public static Keva LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("remind_follow_back_");
        sb.append(AccountProxyService.userService().getCurUserId());
        Keva repo = Keva.getRepo(StringBuilderCache.release(sb));
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        return repo;
    }

    public static int LIZIZ(String str) {
        if (str == null || StringsKt__StringsKt.isBlank(str)) {
            return 0;
        }
        Keva kevaLIZ = LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("_remind_times");
        return kevaLIZ.getInt(StringBuilderCache.release(sb), 0);
    }
}
