package X;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;

/* renamed from: X.01ez, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C429401ez {
    public static final Keva LIZ;

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cmt_manager_control_V2_");
        sb.append(AccountProxyService.userService().getCurUserId());
        LIZ = Keva.getRepo(StringBuilderCache.release(sb));
    }
}
