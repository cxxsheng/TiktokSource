package X;

import com.GlobalProxyLancet;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.memoryx.StringBuilderCache;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0DFD, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DFD {
    public static volatile int LIZ;
    public static volatile int LIZIZ;

    public static void LIZIZ(int i) {
        LIZ++;
        LIZIZ += i;
        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("InnerFlowAdRequestHelper");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleResponse, ");
        sb.append(LIZ);
        sb.append(", ");
        sb.append(LIZIZ);
        eCLoggerTag.i(StringBuilderCache.release(sb));
    }

    public static String LIZ(JSONObject jSONObject, boolean z, boolean z2) throws JSONException {
        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("InnerFlowAdRequestHelper");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("appendAdCntParams, aggreSequence: ");
        sb.append(LIZ);
        sb.append(", preSendCnt: ");
        sb.append(LIZIZ);
        sb.append(", fromGuessULike: ");
        sb.append(z);
        sb.append(", preloadGuessULike: ");
        sb.append(z2);
        eCLoggerTag.i(StringBuilderCache.release(sb));
        if (!z) {
            if (jSONObject != null) {
                jSONObject.put("aggre_sequence", 0);
                jSONObject.put("pre_send_cnt", 0);
            } else {
                return null;
            }
        } else {
            if (z2) {
                LIZ = 0;
                LIZIZ = 1;
            }
            if (jSONObject != null) {
                jSONObject.put("aggre_sequence", LIZ);
                jSONObject.put("pre_send_cnt", LIZIZ);
            } else {
                return null;
            }
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
    }
}
