package X;

import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aO0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C937170aO0 {
    public static final /* synthetic */ int LIZ = 0;

    public static Keva LIZIZ() {
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("statistic_logger_ab", 1);
        Intrinsics.checkNotNullExpressionValue(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo, "getRepo(...)");
        return kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo;
    }

    @JvmStatic
    public static final synchronized int LIZ() {
        int i;
        i = LIZIZ().getInt("live_event_index", 0);
        LIZIZ().storeInt("live_event_index", i + 1);
        return i;
    }
}
