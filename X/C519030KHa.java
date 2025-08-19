package X;

import bytekn.foundation.logger.Log;
import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KHa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C519030KHa {
    public static final Keva LIZ;

    static {
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("social_camera_tab_related_repo", 1);
        Intrinsics.checkNotNullExpressionValue(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo, "getRepo(...)");
        LIZ = kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo;
    }

    public static int LIZ() {
        int i = LIZ.getInt("key_hint_shown_times", 0);
        Log log = Log.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getHintShownTimes result = ");
        sb.append(i);
        log.d("SocialCameraTabKeva", StringBuilderCache.release(sb));
        return i;
    }
}
