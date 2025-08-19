package X;

import android.content.Context;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.log.IAdLogService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import kotlin.jvm.JvmStatic;
import org.json.JSONObject;

/* renamed from: X.12YX, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12YX {
    @JvmStatic
    public static final void LIZ(Context context, Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        C1033110csk c1033110csk = new C1033110csk();
        if (aweme != null) {
            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        } else {
            awemeRawAdLIZIZ = null;
        }
        c1033110csk.LIZ = awemeRawAdLIZIZ;
        c1033110csk.LIZJ = false;
        LIZJ(context, aweme, "click_cancel", c1033110csk.LIZ());
    }

    @JvmStatic
    public static final void LIZIZ(Context context, Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        C1033110csk c1033110csk = new C1033110csk();
        if (aweme != null) {
            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        } else {
            awemeRawAdLIZIZ = null;
        }
        c1033110csk.LIZ = awemeRawAdLIZIZ;
        c1033110csk.LIZJ = false;
        LIZJ(context, aweme, "load_fail", c1033110csk.LIZ());
    }

    public static void LIZJ(Context context, Aweme aweme, String str, JSONObject jSONObject) {
        AwemeRawAd awemeRawAdLIZIZ;
        String string;
        long jLongValue;
        Long groupId;
        Long creativeId;
        if (context != null && aweme != null && aweme.isAd()) {
            if (aweme != null) {
                awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            } else {
                awemeRawAdLIZIZ = null;
            }
            IAdLogService iAdLogServiceLJI = AdLogService.LJI();
            if (awemeRawAdLIZIZ == null || (creativeId = awemeRawAdLIZIZ.getCreativeId()) == null || (string = creativeId.toString()) == null) {
                string = "0";
            }
            if (awemeRawAdLIZIZ != null && (groupId = awemeRawAdLIZIZ.getGroupId()) != null) {
                jLongValue = groupId.longValue();
            } else {
                jLongValue = 0;
            }
            iAdLogServiceLJI.LIZLLL("feed_form", str, string, null, jLongValue, jSONObject);
        }
    }
}
