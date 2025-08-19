package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0JeE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C501110JeE {
    public static String LIZ(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(AccountProxyService.userService().getCurUserId());
        sb.append('_');
        sb.append(uid);
        return StringBuilderCache.release(sb);
    }
}
