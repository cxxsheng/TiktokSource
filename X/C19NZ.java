package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;

@SettingsKey("landscape_feed_xigua_info")
/* renamed from: X.19NZ, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19NZ {
    public static C21570319Na LIZ;

    static {
        new C21570319Na("https://lf3-cdn-tos.douyinstatic.com/obj/aweme-client-static-resource/landscape_xigua_logo.png", 90, 24, "com.ss.android.article.video", "https://lf1-ttcdn-tos.pstatp.com/obj/rocketpackagebackup/inner_update/bXvSL1596512333VideoArticle_update_v4.7.0_1cf0371.apk", "snssdk32://pgcprofile", "snssdk32://detail", "https://z.ixigua.com/UJUM");
    }

    @JvmStatic
    public static final C21570319Na LIZ() {
        try {
            C21570319Na c21570319Na = LIZ;
            if (c21570319Na != null) {
                return c21570319Na;
            }
            C21570319Na c21570319Na2 = (C21570319Na) SettingsManager.getInstance().getValue("landscape_feed_xigua_info", C21570319Na.class);
            if (c21570319Na2 != null) {
                LIZ = c21570319Na2;
                return c21570319Na2;
            }
            return new C21570319Na("https://lf3-cdn-tos.douyinstatic.com/obj/aweme-client-static-resource/landscape_xigua_logo.png", 90, 24, "com.ss.android.article.video", "https://lf1-ttcdn-tos.pstatp.com/obj/rocketpackagebackup/inner_update/bXvSL1596512333VideoArticle_update_v4.7.0_1cf0371.apk", "snssdk32://pgcprofile", "snssdk32://detail", "https://z.ixigua.com/UJUM");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.lon.lan.hom.ex.lan24", "gxiguai", "java/lang/Throwable", ProfileManager.VERSION);
            return new C21570319Na("https://lf3-cdn-tos.douyinstatic.com/obj/aweme-client-static-resource/landscape_xigua_logo.png", 90, 24, "com.ss.android.article.video", "https://lf1-ttcdn-tos.pstatp.com/obj/rocketpackagebackup/inner_update/bXvSL1596512333VideoArticle_update_v4.7.0_1cf0371.apk", "snssdk32://pgcprofile", "snssdk32://detail", "https://z.ixigua.com/UJUM");
        }
    }
}
