package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.poi.settings.PoiSetting;

/* renamed from: X.167U, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C167U {
    public static String LIZ(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        try {
            PoiSetting poiSettingLIZ = C16KL.LIZ();
            if (poiSettingLIZ != null && poiSettingLIZ.LJJJJIZL() && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
                return String.valueOf(awemeRawAdLIZIZ.getGroupId());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.ut.poi216", "ggrid", "java/lang/Exception", ProfileManager.VERSION);
        }
        return aweme.getGroupId();
    }

    public static String LIZIZ(Aweme aweme) {
        if (aweme != null) {
            if (AwemeRawAdExtensions.LIZIZ(aweme) == null || AwemeRawAdExtensions.LIZIZ(aweme).getSystemOrigin() != 1 || (aweme.isAd() && AwemeRawAdExtensions.LIZIZ(aweme).getAdType() == 1)) {
                if (AwemeRawAdExtensions.LIZIZ(aweme) != null) {
                    return "effective_ad";
                }
                return "";
            }
            return "dou_plus";
        }
        return "";
    }
}
