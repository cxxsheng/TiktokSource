package X;

import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0x3Y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1808610x3Y {
    public static boolean LIZIZ(String expireTime) {
        Intrinsics.checkNotNullParameter(expireTime, "expireTime");
        try {
            if (System.currentTimeMillis() > Long.parseLong(expireTime) * 1000) {
                return true;
            }
            return false;
        } catch (NumberFormatException e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.gam.ann3.be.anc38", "haexp1", "java/lang/NumberFormatException", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("expireTime parse error:");
            sb.append(expireTime);
            BdpLogger.e("AncModel", StringBuilderCache.release(sb));
            return false;
        }
    }

    public static C1808600x3X LIZJ(String str) {
        if (str == null || TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return LIZ(new JSONObject(str));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.gam.ann3.be.anc38", "paanc4mod", "org/json/JSONException", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("parseAncModel JSONException :");
            sb.append(str);
            BdpLogger.e("AncModel", StringBuilderCache.release(sb));
            return null;
        }
    }

    public static C1808600x3X LIZ(JSONObject jsonObject) {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        String announcementId = jsonObject.optString("announcement_id", "");
        if (TextUtils.isEmpty(announcementId)) {
            return null;
        }
        Intrinsics.checkNotNullExpressionValue(announcementId, "announcementId");
        int iOptInt = jsonObject.optInt("type", 1);
        int iOptInt2 = jsonObject.optInt("frequency", 0);
        String strOptString = jsonObject.optString(MiPushMessage.KEY_TITLE, "");
        Intrinsics.checkNotNullExpressionValue(strOptString, "jsonObject.optString(\"title\", \"\")");
        String strOptString2 = jsonObject.optString("body", "");
        Intrinsics.checkNotNullExpressionValue(strOptString2, "jsonObject.optString(\"body\", \"\")");
        String strOptString3 = jsonObject.optString("btn_text", "");
        Intrinsics.checkNotNullExpressionValue(strOptString3, "jsonObject.optString(\"btn_text\", \"\")");
        String strOptString4 = jsonObject.optString("redirect_btn_text", "");
        Intrinsics.checkNotNullExpressionValue(strOptString4, "jsonObject.optString(\"redirect_btn_text\", \"\")");
        String strOptString5 = jsonObject.optString("redirect_url", "");
        Intrinsics.checkNotNullExpressionValue(strOptString5, "jsonObject.optString(\"redirect_url\", \"\")");
        String strOptString6 = jsonObject.optString("expire_time", "");
        Intrinsics.checkNotNullExpressionValue(strOptString6, "jsonObject.optString(\"expire_time\", \"\")");
        String strOptString7 = jsonObject.optString("protocol_text", "");
        Intrinsics.checkNotNullExpressionValue(strOptString7, "jsonObject.optString(\"protocol_text\", \"\")");
        String strOptString8 = jsonObject.optString("protocol_link", "");
        Intrinsics.checkNotNullExpressionValue(strOptString8, "jsonObject.optString(\"protocol_link\", \"\")");
        return new C1808600x3X(announcementId, strOptString, strOptString2, iOptInt, iOptInt2, jsonObject.optInt("btn_interact_type", 0), strOptString3, strOptString4, jsonObject.optInt("show_kind", 1), strOptString5, strOptString6, strOptString7, strOptString8);
    }
}
