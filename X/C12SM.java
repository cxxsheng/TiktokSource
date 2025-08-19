package X;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.hamlet.impl.router.WorldLaunchData;
import com.ss.android.ugc.aweme.hamlet.impl.util.LogUtil;

/* renamed from: X.12SM, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12SM {
    public static WorldLaunchData LIZ(String str) {
        try {
            Uri uri = Uri.parse(str);
            WorldLaunchData worldLaunchData = new WorldLaunchData();
            worldLaunchData.setWorldId(uri.getQueryParameter("world_id"));
            worldLaunchData.setTrackFrom(uri.getQueryParameter("track_from"));
            worldLaunchData.setTrackDetail(uri.getQueryParameter("track_detail"));
            worldLaunchData.setBizData(uri.getQueryParameter("biz_data"));
            worldLaunchData.setApkUrl(uri.getQueryParameter("apk_url"));
            worldLaunchData.setCloudGameUrl(uri.getQueryParameter("cloud_game_url"));
            worldLaunchData.setEngineType(uri.getQueryParameter("engine_type"));
            worldLaunchData.setLynxSource(uri.getQueryParameter("lynx_source"));
            return worldLaunchData;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ham.im.ro.WorldLaunchData$Companion", "bu", "java/lang/Throwable", ProfileManager.VERSION);
            LogUtil.LIZJ("HamletWorldData", "build error", th);
            return new WorldLaunchData();
        }
    }
}
