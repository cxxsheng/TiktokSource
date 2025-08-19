package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.14v4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20460714v4 {
    public static void LIZIZ(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("fail_type", str);
        LIZ(0, jSONObject);
    }

    public static void LIZ(int i, JSONObject jSONObject) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("report status:");
        sb.append(i);
        sb.append(",json:");
        sb.append(jSONObject);
        CrashlyticsWrapper.log(3, "NoticeSessionManager", StringBuilderCache.release(sb));
        PlatformAbility.LIZIZ.getMobEvent().LIZIZ("aweme_notice_sync_last_notice", jSONObject, null, null, i, false);
    }

    public static void LIZJ(String str, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append('/');
        sb.append(str2);
        jSONObject.put("msg", StringBuilderCache.release(sb));
        LIZ(1, jSONObject);
    }
}
