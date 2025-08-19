package X;

import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.profile.experiment.ProfilePostTabFilterGuideCountSettings;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10TL, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10TL {
    public static String LIZIZ = AccountProxyService.userService().getCurUserId();
    public static C10TL LIZJ;
    public final Keva LIZ;

    public C10TL() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("profile_guide");
        sb.append(LIZIZ);
        Keva repo = Keva.getRepo(StringBuilderCache.release(sb));
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        this.LIZ = repo;
        Intrinsics.checkNotNullExpressionValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("profile_guide", 1), "getRepo(...)");
    }

    public final void LIZ() {
        Keva keva = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("profile_guide_post_tab_filter_show_time");
        sb.append(LIZIZ);
        int i = keva.getInt(StringBuilderCache.release(sb), 0);
        Lazy lazy = ProfilePostTabFilterGuideCountSettings.LIZ;
        if (i < ((Number) lazy.getValue()).intValue()) {
            Keva keva2 = this.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("profile_guide_post_tab_filter_show_time");
            sb2.append(LIZIZ);
            int i2 = keva2.getInt(StringBuilderCache.release(sb2), 0) + ((Number) lazy.getValue()).intValue();
            Keva keva3 = this.LIZ;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("profile_guide_post_tab_filter_show_time");
            sb3.append(LIZIZ);
            keva3.storeInt(StringBuilderCache.release(sb3), i2);
        }
    }
}
