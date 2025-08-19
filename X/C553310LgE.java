package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.im.business.wallpapersettingpage.model.RecommendWallpaperResponse;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.0LgE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C553310LgE {
    public static RecommendWallpaperResponse LIZ() {
        try {
            return (RecommendWallpaperResponse) GsonUtil.LJ(RecommendWallpaperResponse.class, C1754050vdY.LJ().LIZIZ.getString("key_default_recommend_wallpaper_info", ""));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.ut.cha11", "gdefrec2wali", "java/lang/Throwable", ProfileManager.VERSION);
            C559630LqQ.LIZIZ("getDefaultRecommendWallpaperInfo error:" + th);
            return null;
        }
    }

    public static HashMap<String, C0IQS> LIZIZ() {
        try {
            return (HashMap) GsonUtil.LJFF(C1754050vdY.LJ().LIZ.getString("key_generate_emoji_local_fail_cache", ""), new TypeToken<HashMap<String, C0IQS>>() { // from class: X.0LgF
            }.getType());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.ut.cha11", "ggeemfaca", "java/lang/Exception", ProfileManager.VERSION);
            IMLog.e("getGenerateEmojiFailCache error:", e);
            return new HashMap<>();
        }
    }

    public static void LIZLLL(RecommendWallpaperResponse recommendWallpaperResponse) {
        try {
            C1754050vdY.LJ().LIZIZ.storeString("key_default_recommend_wallpaper_info", GsonUtil.LJIIJJI(recommendWallpaperResponse));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.ut.cha11", "sedefrec2wali", "java/lang/Throwable", ProfileManager.VERSION);
            C559630LqQ.LIZIZ("setDefaultRecommendWallpaperInfo error:" + th);
        }
    }

    public static void LJ(Map<String, C0IQS> map) {
        try {
            C1754050vdY.LJ().LIZ.storeString("key_generate_emoji_local_fail_cache", GsonUtil.LJIIJJI(map));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.ut.cha11", "segeemfaca", "java/lang/Exception", ProfileManager.VERSION);
            IMLog.e("setGenerateEmojiFailCache error:", e);
        }
    }

    public static RecommendWallpaperResponse LIZJ(String str) {
        try {
            return (RecommendWallpaperResponse) GsonUtil.LJ(RecommendWallpaperResponse.class, C1754050vdY.LJ().LIZIZ.getString("key_default_recommend_wallpaper_info" + str, ""));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.ut.cha11", "gtherec2wali", "java/lang/Throwable", ProfileManager.VERSION);
            C559630LqQ.LIZIZ("getDefaultRecommendWallpaperInfo error:" + th);
            return null;
        }
    }

    public static void LJFF(RecommendWallpaperResponse recommendWallpaperResponse, String str) {
        try {
            C1754050vdY.LJ().LIZIZ.storeString("key_default_recommend_wallpaper_info" + str, GsonUtil.LJIIJJI(recommendWallpaperResponse));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.ut.cha11", "setherec2wali", "java/lang/Throwable", ProfileManager.VERSION);
            C559630LqQ.LIZIZ("setDefaultRecommendWallpaperInfo error:" + th);
        }
    }
}
