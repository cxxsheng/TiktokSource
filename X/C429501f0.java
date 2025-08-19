package X;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;

/* renamed from: X.01f0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C429501f0 {
    public static Keva LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("recommend_insert_contact_");
        sb.append(AccountProxyService.userService().getCurUserId());
        return Keva.getRepo(StringBuilderCache.release(sb));
    }
}
