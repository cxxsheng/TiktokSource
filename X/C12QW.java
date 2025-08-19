package X;

import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12QW, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12QW {
    public static final /* synthetic */ int LIZ = 0;

    public static Keva LIZLLL() {
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("hamlet_rest_repo", 1);
        Intrinsics.checkNotNullExpressionValue(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo, "getRepo(...)");
        return kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo;
    }

    public static Keva LJ() {
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("hamlet_world_repo", 1);
        Intrinsics.checkNotNullExpressionValue(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo, "getRepo(...)");
        return kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo;
    }

    public static void LIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        LJ().erase(key);
    }

    public static boolean LIZIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return LJ().getBoolean(key, false);
    }

    public static String LIZJ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        String string = LJ().getString(key, "");
        if (string == null) {
            return "";
        }
        return string;
    }
}
