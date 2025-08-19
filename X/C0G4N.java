package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;

/* renamed from: X.0G4N, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0G4N {
    public static String LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("luna_permission_prompt_show_");
        sb.append(AccountProxyService.userService().getCurSecUserId());
        return StringBuilderCache.release(sb);
    }
}
