package X;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import java.text.SimpleDateFormat;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10ck, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19327910ck {
    public static String LIZJ = AccountProxyService.userService().getCurUserId();
    public static C19327910ck LIZLLL;
    public final Keva LIZ;
    public final SimpleDateFormat LIZIZ;

    public C19327910ck() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("recommmend_user_");
        sb.append(LIZJ);
        Keva repo = Keva.getRepo(StringBuilderCache.release(sb));
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        this.LIZ = repo;
        this.LIZIZ = new SimpleDateFormat("yyyy-MM-dd");
    }
}
