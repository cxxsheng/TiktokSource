package X;

import android.util.LruCache;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;

/* renamed from: X.03A9, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03A9 {
    public static final LruCache<String, C114M> LIZ = new LruCache<>(4);

    public static String LIZ(String str) {
        String curUserId = AccountProxyService.get().userService().getCurUserId();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(curUserId);
        sb.append('_');
        sb.append(str);
        return StringBuilderCache.release(sb);
    }
}
