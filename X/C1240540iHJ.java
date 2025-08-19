package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.feed.experiment.FeedRestoreConfig;
import com.ss.android.ugc.aweme.feed.plato.business.experience.restore.bean.RestoreScene;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iHJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1240540iHJ {
    public static final /* synthetic */ int LIZ = 0;

    public static RestoreScene LIZ() {
        String string = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("ab_repo_cold_boot", 1).getString("restore_feed_video_scene", "");
        for (RestoreScene restoreScene : RestoreScene.values()) {
            if (TextUtils.equals(restoreScene.getScene(), string)) {
                return restoreScene;
            }
        }
        return null;
    }

    public static boolean LIZIZ() {
        String scene;
        long jCurrentTimeMillis = System.currentTimeMillis() - GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("ab_repo_cold_boot", 1).getLong("restore_feed_video_time", 0L);
        C967030bAA c967030bAA = FeedRestoreConfig.LIZ;
        RestoreScene restoreSceneLIZ = LIZ();
        if (restoreSceneLIZ != null) {
            scene = restoreSceneLIZ.getScene();
        } else {
            scene = null;
        }
        if (jCurrentTimeMillis > FeedRestoreConfig.LIZIZ(scene) * 60 * 1000) {
            return true;
        }
        return false;
    }

    public static void LIZJ(RestoreScene scene, String str) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("ab_repo_cold_boot", 1);
        kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeLong("restore_feed_video_time", System.currentTimeMillis());
        if (str == null) {
            str = "";
        }
        kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeString("restore_aweme_id", str);
        kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeString("restore_feed_video_scene", scene.getScene());
    }
}
