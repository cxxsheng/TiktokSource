package X;

import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ElY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C378250ElY {
    public static final /* synthetic */ int LIZ = 0;

    public static Keva LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("social_contact_im_");
        sb.append(AccountProxyService.userService().getCurUserId());
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo(StringBuilderCache.release(sb), 1);
    }

    public static int LIZIZ(String version) {
        Intrinsics.checkNotNullParameter(version, "version");
        Keva kevaLIZ = LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fill_version_count_");
        sb.append(version);
        return kevaLIZ.getInt(StringBuilderCache.release(sb), 0);
    }
}
