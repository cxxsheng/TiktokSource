package X;

import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.ugc.aweme.music.util.KevaUtils;
import com.ss.android.ugc.musicprovider.dependencies.IMusicExternalServiceKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0knI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1337250knI {
    @JvmStatic
    public static boolean LIZ(Boolean bool) {
        boolean zBooleanValue = false;
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoFromSp = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoFromSp(IMusicExternalServiceKt.LIZ().LIZIZ().getApplication(), "TOOLS_PUBLISH_REPO_NAME", 0);
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        }
        return kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoFromSp.getBoolean("last_single_photo_publish_music_status_new", zBooleanValue);
    }

    @JvmStatic
    public static int LIZIZ(Integer num, String key, String repo) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(repo, "repo");
        int iIntValue = 0;
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoFromSp = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoFromSp(IMusicExternalServiceKt.LIZ().LIZIZ().getApplication(), repo, 0);
        if (num != null) {
            iIntValue = num.intValue();
        }
        return kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoFromSp.getInt(key, iIntValue);
    }

    @JvmStatic
    public static long LIZJ(Long l, String key, String repo) {
        long jLongValue;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(repo, "repo");
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoFromSp = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoFromSp(IMusicExternalServiceKt.LIZ().LIZIZ().getApplication(), repo, 1);
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        return kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoFromSp.getLong(key, jLongValue);
    }

    @JvmStatic
    public static void LIZLLL(Object obj, String key, String repo) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(repo, "repo");
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoFromSp = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoFromSp(IMusicExternalServiceKt.LIZ().LIZIZ().getApplication(), repo, 0);
        if (obj instanceof String) {
            kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoFromSp.storeString(key, (String) obj);
            return;
        }
        if (obj instanceof Boolean) {
            kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoFromSp.storeBoolean(key, ((Boolean) obj).booleanValue());
            return;
        }
        if (obj instanceof Integer) {
            kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoFromSp.storeInt(key, ((Number) obj).intValue());
            return;
        }
        if (obj instanceof Long) {
            kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoFromSp.storeLong(key, ((Number) obj).longValue());
        } else if (obj instanceof Float) {
            kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoFromSp.storeFloat(key, ((Number) obj).floatValue());
        } else {
            kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoFromSp.storeString(key, GsonProtectorUtils.toJson(KevaUtils.LIZ, obj));
        }
    }
}
