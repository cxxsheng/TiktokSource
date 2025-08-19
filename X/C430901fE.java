package X;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;

/* renamed from: X.01fE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C430901fE {
    public static final /* synthetic */ int LIZ = 0;

    public static Keva LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("share_panel_add_relation_");
        sb.append(AccountProxyService.userService().getCurUserId());
        return Keva.getRepo(StringBuilderCache.release(sb));
    }
}
