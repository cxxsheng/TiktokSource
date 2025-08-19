package X;

import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.01fq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C434701fq {
    public final String LIZ = "new_moment_publish_permission_cache_version";
    public final String LIZIZ = "";
    public final boolean LIZJ = true;
    public final Function0<Integer> LIZLLL = null;

    public final Keva LIZ() {
        String repoName = this.LIZIZ;
        boolean z = this.LIZJ;
        Intrinsics.checkNotNullParameter(repoName, "repoName");
        if (StringsKt__StringsKt.isBlank(repoName)) {
            repoName = "moment_keva_v1";
        }
        String curUserId = AccountProxyService.userService().getCurUserId();
        if (curUserId == null) {
            curUserId = "";
        }
        if (z && (!StringsKt__StringsKt.isBlank(curUserId))) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(repoName);
            sb.append('_');
            sb.append(curUserId);
            repoName = StringBuilderCache.release(sb);
        }
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo(repoName, 1);
        Intrinsics.checkNotNullExpressionValue(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo, "getRepo(...)");
        return kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo;
    }
}
