package X;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.ss.android.ugc.aweme.ml.impl.profile.SmartUserPageReqCntConfig;

@ABKey("smart_user_page_req_cnt")
/* renamed from: X.12yh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19973612yh {
    public static SmartUserPageReqCntConfig LIZ;
    public static boolean LIZIZ;

    public static Integer LIZ(String str) {
        JsonObject cntConfig;
        SmartUserPageReqCntConfig smartUserPageReqCntConfig = LIZ;
        if (smartUserPageReqCntConfig != null && (cntConfig = smartUserPageReqCntConfig.getCntConfig()) != null) {
            if (str == null) {
                str = "default";
            }
            JsonPrimitive asJsonPrimitive = cntConfig.getAsJsonPrimitive(str);
            if (asJsonPrimitive != null) {
                return Integer.valueOf(asJsonPrimitive.getAsInt());
            }
            return null;
        }
        return null;
    }
}
