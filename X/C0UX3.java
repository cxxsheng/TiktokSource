package X;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;

/* renamed from: X.0UX3, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UX3 {
    public static final Keva LIZ = Keva.getRepo("keva_familiar_extensions_config");

    public static String LIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("item_clicked_");
        sb.append(str);
        sb.append('_');
        sb.append(AccountProxyService.userService().getCurUserId());
        return StringBuilderCache.release(sb);
    }
}
