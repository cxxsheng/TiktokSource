package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;

/* renamed from: X.0aD2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C930370aD2 {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        if (!CommonAdDataBaseUtils.LJJJJZ(aweme) || !SettingsManager.getInstance().getBooleanValue("reward_draw_ad_system_show_once", false) || ((awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && awemeRawAdLIZIZ.isFirstShow)) {
            return false;
        }
        return true;
    }
}
