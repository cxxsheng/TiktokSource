package X;

import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.mate.guide.AddMateBannerScene;
import com.ss.android.ugc.aweme.mate.guide.ClearAddMateBannerFrequencySettings;
import com.ss.android.ugc.aweme.utils.RelationLog;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11BC, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C11BC {
    public static final /* synthetic */ int LIZ = 0;

    public static Keva LIZ() {
        String str = (String) ClearAddMateBannerFrequencySettings.LIZ.getValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("add_mate_banner_");
        sb.append(AccountProxyService.userService().getCurUserId());
        sb.append('_');
        sb.append(str);
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo(StringBuilderCache.release(sb), 1);
    }

    public static void LIZIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        RelationLog.i("add_mate_banner", msg);
    }

    public static String LIZJ(String str, AddMateBannerScene addMateBannerScene) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(addMateBannerScene.getId());
        sb.append('_');
        sb.append(str);
        return StringBuilderCache.release(sb);
    }
}
