package X;

import com.bytedance.apm.ApmAgent;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.09EM, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C09EM {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(int i, String logId) {
        Pair pair;
        Intrinsics.checkNotNullParameter(logId, "logId");
        if (i != 401) {
            if (i != 601) {
                if (i != 502) {
                    if (i != 503) {
                        if (i != 603) {
                            if (i != 604) {
                                pair = new Pair(0, "unkonw");
                            } else {
                                pair = new Pair(6, "paid_refresh_getpaylink_nonpositive");
                            }
                        } else {
                            pair = new Pair(6, "paid_refresh_getpaylink_dismatch");
                        }
                    } else {
                        pair = new Pair(5, "manual_close_pannel");
                    }
                } else {
                    pair = new Pair(5, "payment_fail");
                }
            } else {
                pair = new Pair(6, "paid_refresh_getpaylink_null");
            }
        } else {
            pair = new Pair(4, "pay_pannel_error");
        }
        int iIntValue = ((Number) pair.getFirst()).intValue();
        Object second = pair.getSecond();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("album_id", (Object) null);
        jSONObject.put("episode_id", (Object) null);
        jSONObject.put("status", 1);
        jSONObject.put("logid", logId);
        jSONObject.put("enter_from", (Object) null);
        jSONObject.put("error_code", i);
        jSONObject.put(PushMessageHelper.ERROR_TYPE, iIntValue);
        jSONObject.put("error_desc", second);
        ApmAgent.monitorEvent("pay_lvideo_payment_success_monitor", jSONObject, jSONObject, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00fe  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(com.ss.android.ugc.aweme.feed.model.Aweme r15, java.lang.String r16) {
        /*
            Method dump skipped, instructions count: 257
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C09EM.LIZIZ(com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String):void");
    }
}
