package X;

import android.text.format.DateUtils;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;

/* renamed from: X.0W3k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C821250W3k {
    public static final /* synthetic */ int LIZ = 0;

    public static int LIZ() {
        if (!DateUtils.isToday(LIZIZ().getLong("launch_upload_contacts_start_time", 0L))) {
            return 0;
        }
        return LIZIZ().getInt("launch_upload_contacts_today_count", 0);
    }

    public static Keva LIZIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("contacts_upload_kv_");
        sb.append(AccountProxyService.userService().getCurUserId());
        return Keva.getRepo(StringBuilderCache.release(sb));
    }
}
