package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08Dv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2124408Dv {
    public static final String LIZ(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(AccountProxyService.userService().getCurUserId());
        return StringBuilderCache.release(sb);
    }
}
