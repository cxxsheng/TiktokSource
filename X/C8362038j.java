package X;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;

/* renamed from: X.038j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C8362038j {
    public static final Keva LIZ = Keva.getRepo("follow_rec_user_close");

    public static String LIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append('_');
        sb.append(AccountProxyService.userService().getCurUserId());
        return StringBuilderCache.release(sb);
    }
}
