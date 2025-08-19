package X;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12qH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19921412qH {
    public static String LIZIZ = AccountProxyService.userService().getCurUserId();
    public static C19921412qH LIZJ;
    public final Keva LIZ;

    public C19921412qH() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WaterMarkSettingKeva");
        sb.append(LIZIZ);
        Keva repo = Keva.getRepo(StringBuilderCache.release(sb));
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        this.LIZ = repo;
    }
}
