package X;

import android.text.TextUtils;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.JsonUtil;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0rwb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1612100rwb {
    public static final /* synthetic */ int LIZ = 0;

    public static int LIZIZ(String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                Intrinsics.checkNotNull(str);
                return Integer.parseInt(str);
            }
            return -1;
        } catch (NumberFormatException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.r.nav.use1.ut.lab3", "gfli1tyfstr2", "java/lang/NumberFormatException", ProfileManager.VERSION);
            ALogger.e("LabelParseUtil", e);
            return -1;
        }
    }

    public static int LIZJ(JSONObject contentJson, IRoom iRoom) {
        Intrinsics.checkNotNullParameter(contentJson, "contentJson");
        String strOptString = contentJson.optString("degrade_tab_type");
        try {
            if (!TextUtils.isEmpty(strOptString) && iRoom != null) {
                Map<String, String> mapJsonObjectToMap = JsonUtil.jsonObjectToMap(new JSONObject(strOptString));
                if (mapJsonObjectToMap.size() > 0) {
                    return LIZIZ(mapJsonObjectToMap.get(String.valueOf(iRoom.getAnchorTabType())));
                }
                return LIZIZ(contentJson.optString("fallback_tab_type"));
            }
            return -1;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.r.nav.use1.ut.lab3", "gnefli1ty", "org/json/JSONException", ProfileManager.VERSION);
            ALogger.e("LabelParseUtil", e);
            return -1;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:82:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int LIZ(int r7, com.bytedance.ies.sdk.widgets.DataCenter r8) {
        /*
            Method dump skipped, instructions count: 231
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1612100rwb.LIZ(int, com.bytedance.ies.sdk.widgets.DataCenter):int");
    }
}
