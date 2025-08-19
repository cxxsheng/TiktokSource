package X;

import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.commercialize.log.IAdLogService;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import kotlin.jvm.JvmStatic;
import org.json.JSONObject;

/* renamed from: X.0YSh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C878680YSh {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZ(AwemeRawAd awemeRawAd, String str, String str2, String str3, JSONObject jSONObject) {
        String string;
        if (awemeRawAd == null) {
            return;
        }
        IAdLogService iAdLogServiceLIZIZ = C21400218iD.LIZIZ();
        String creativeIdStr = awemeRawAd.getCreativeIdStr();
        if (creativeIdStr == null) {
            creativeIdStr = "0";
        }
        String logExtra = awemeRawAd.getLogExtra();
        Long groupId = awemeRawAd.getGroupId();
        if (groupId == null || (string = groupId.toString()) == null) {
            string = "";
        }
        C19818112Zc c19818112ZcLIZ = iAdLogServiceLIZIZ.LIZ("draw_ad", "search_ad_client_AI_trace", creativeIdStr, logExtra, string, null);
        c19818112ZcLIZ.LIZJ("feedbar_words", Scene.SCENE_SERVICE);
        c19818112ZcLIZ.LIZJ(str3, "message");
        c19818112ZcLIZ.LIZJ(str, "status");
        c19818112ZcLIZ.LIZJ(str2, "code");
        c19818112ZcLIZ.LIZJ(jSONObject, "pty_params");
        c19818112ZcLIZ.LJIIIZ();
    }
}
