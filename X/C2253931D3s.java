package X;

import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.utils.SocialLog;

/* renamed from: X.1D3s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2253931D3s {
    public static final Keva LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync("familiar_tab_back_to_bottom_guide", 1);
    public static int LIZIZ;

    public static String LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("show_count_");
        sb.append(AccountProxyService.userService().getCurUserId());
        return StringBuilderCache.release(sb);
    }

    public static void LIZIZ(boolean z) {
        SocialLog socialLog = SocialLog.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setForceShow: ");
        sb.append(z);
        socialLog.LIZLLL("FamiliarTabBackToBottomGuideManager", StringBuilderCache.release(sb));
        Keva keva = LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("force_show_");
        sb2.append(AccountProxyService.userService().getCurUserId());
        keva.storeBoolean(StringBuilderCache.release(sb2), z);
    }

    public static void LIZJ(int i) {
        SocialLog socialLog = SocialLog.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setPosition = ");
        sb.append(i);
        socialLog.LIZLLL("FamiliarTabBackToBottomGuideManager", StringBuilderCache.release(sb));
        if (LIZIZ != i) {
            LIZIZ = i;
            Keva keva = LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("position_");
            sb2.append(AccountProxyService.userService().getCurUserId());
            keva.storeInt(StringBuilderCache.release(sb2), i);
        }
    }
}
