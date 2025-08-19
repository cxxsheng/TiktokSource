package X;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Uk6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C785030Uk6 {
    public final Keva LIZ = Keva.getRepo("uma_store");

    public static String LIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        String curUserId = AccountProxyService.userService().getCurUserId();
        Intrinsics.checkNotNullExpressionValue(curUserId, "getCurUserId(...)");
        sb.append(curUserId);
        return StringBuilderCache.release(sb);
    }
}
