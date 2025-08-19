package X;

import Y.ACallableS418S0100000_31;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.preloadv2.PreloadV2;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.poi.anchor.ab.PoiVideoChannelPrefetch;
import com.ss.android.ugc.aweme.poi.anchor.settings.PoiVideoSetting;
import com.ss.android.ugc.aweme.poi.anchor.settings.VideoPredownloadGeckoConfig;
import com.ss.android.ugc.aweme.poi.model.AnchorPostRole;
import java.util.List;

/* renamed from: X.16XP, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16XP {
    public static volatile boolean LIZ;
    public static volatile boolean LIZIZ;
    public static volatile boolean LIZJ;

    public static void LIZ() {
        List<String> poiComboAnchorShow;
        try {
            if (PoiVideoChannelPrefetch.LIZIZ != 1 || LIZ) {
                return;
            }
            LIZ = true;
            ALog.d("PoiVideoGeckoResUtil", "tryUpdateComboAnchorRes");
            PoiVideoSetting.LIZ.getClass();
            VideoPredownloadGeckoConfig videoPredownloadGeckoConfigLJI = PoiVideoSetting.LJI();
            if (videoPredownloadGeckoConfigLJI != null && (poiComboAnchorShow = videoPredownloadGeckoConfigLJI.getPoiComboAnchorShow()) != null) {
                LIZJ(poiComboAnchorShow);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.uti.poi31", "trucom15ancres4", "java/lang/Throwable", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(th, "PoiVideoGeckoResUtil tryUpdateComboAnchorRes error");
        }
    }

    public static void LIZJ(List list) {
        if (list.isEmpty()) {
            return;
        }
        Task.call(new ACallableS418S0100000_31(list, (List<C1569400qpj>) 25), Task.BACKGROUND_EXECUTOR);
    }

    public static void LIZIZ(String str) {
        if (str == null) {
            return;
        }
        try {
            ALog.d("PoiVideoGeckoResUtil", "tryUpdateGoodsAnchorRes");
            PreloadV2.LIZ.getClass();
            PreloadV2.LJFF(str, "default_bid");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.uti.poi31", "trugooinnancres4", "java/lang/Throwable", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(th, "PoiVideoGeckoResUtil tryUpdateGoodsAnchorRes error");
        }
    }

    public static void LIZLLL(int i) {
        List<String> videoPublishNonUgc;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateLifeUserType, UserType = ");
        sb.append(i);
        ALog.d("PoiVideoGeckoResUtil", StringBuilderCache.release(sb));
        Keva repo = Keva.getRepo("poi_repo");
        if (repo != null) {
            repo.storeInt("life_user_type", i);
        }
        if (PoiVideoChannelPrefetch.LIZIZ != 1) {
            return;
        }
        AnchorPostRole.Companion.getClass();
        AnchorPostRole anchorPostRoleLIZ = C16XQ.LIZ(i);
        if (anchorPostRoleLIZ != AnchorPostRole.UGC && anchorPostRoleLIZ != AnchorPostRole.UNKNOWN && !LIZJ) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("tryUpdateVideoPublishNonUgc, UserType = ");
            sb2.append(anchorPostRoleLIZ.getLabel());
            ALog.d("PoiVideoGeckoResUtil", StringBuilderCache.release(sb2));
            LIZJ = true;
            PoiVideoSetting.LIZ.getClass();
            VideoPredownloadGeckoConfig videoPredownloadGeckoConfigLJI = PoiVideoSetting.LJI();
            if (videoPredownloadGeckoConfigLJI != null && (videoPublishNonUgc = videoPredownloadGeckoConfigLJI.getVideoPublishNonUgc()) != null) {
                LIZJ(videoPublishNonUgc);
            }
        }
    }
}
