package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoUrlModel;
import java.util.HashMap;
import org.json.JSONObject;

/* renamed from: X.12lt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19894212lt {
    public final Aweme LIZ;

    public C19894212lt(Aweme aweme) {
        this.LIZ = aweme;
    }

    public static JSONObject LIZ(Aweme aweme) {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObjectLIZ = C1289620jYT.LIZ(aweme);
        if (jSONObjectLIZ != null) {
            jSONObject.put("ad_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLIZ));
        }
        if (jSONObject.length() <= 0) {
            return null;
        }
        return jSONObject;
    }

    public final void LIZIZ(HashMap<String, Object> map) {
        String aKVar;
        VideoUrlModel playAddr;
        Aweme aweme = this.LIZ;
        if (aweme != null) {
            map.put("current_video", C1289590jYQ.LJFF(aweme));
            Video video = aweme.getVideo();
            if (video != null && (playAddr = video.getPlayAddr()) != null) {
                aKVar = playAddr.getaK();
            } else {
                aKVar = null;
            }
            map.put("is_encrypt", Integer.valueOf(!TextUtils.isEmpty(aKVar) ? 1 : 0));
            map.put("is_ad", Integer.valueOf(aweme.isAd() ? 1 : 0));
            map.put("is_splash", Integer.valueOf(CommonAdDataBaseUtils.LJJJ(aweme) ? 1 : 0));
            JSONObject jSONObjectLIZ = LIZ(aweme);
            if (jSONObjectLIZ != null) {
                map.put("virtual_property", jSONObjectLIZ);
            }
        }
    }
}
