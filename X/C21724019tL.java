package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.19tL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21724019tL {
    public final AtomicBoolean LIZ = new AtomicBoolean(false);

    /* JADX WARN: Removed duplicated region for block: B:48:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x012e A[Catch: all -> 0x0143, TRY_ENTER, TryCatch #1 {all -> 0x0143, blocks: (B:54:0x0134, B:53:0x012e), top: B:76:0x0127 }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0134 A[Catch: all -> 0x0143, TRY_LEAVE, TryCatch #1 {all -> 0x0143, blocks: (B:54:0x0134, B:53:0x012e), top: B:76:0x0127 }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x018b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(android.content.Context r23) {
        /*
            Method dump skipped, instructions count: 416
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21724019tL.LIZ(android.content.Context):void");
    }

    public static void LIZIZ(long j, String str, boolean z) throws JSONException {
        int i;
        long jCurrentTimeMillis = System.currentTimeMillis() - j;
        JSONObject jSONObject = new JSONObject();
        try {
            int i2 = 1;
            if (!TextUtils.isEmpty(str)) {
                i = 1;
            } else {
                i = 0;
            }
            JSONObject jSONObjectPut = jSONObject.put("param_valid", i);
            if (!z) {
                i2 = 0;
            }
            jSONObjectPut.put("result", i2).put("time_consume", jCurrentTimeMillis);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.dee.HuaWeiReferrerHelper", "sene", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        C21721319su.LIZ("zlink_huawei_refer_result", jSONObject);
    }
}
