package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.internal.utils.GsonUtil;
import com.bytedance.im.core.proto.ApplyStatusCode;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;

/* renamed from: X.0Lsy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C561210Lsy {
    public static int LIZ(String str) {
        if (str == null) {
            return ApplyStatusCode.INVALID.getValue();
        }
        try {
            JsonObject jsonObject = (JsonObject) GsonUtil.getGson().fromJson(str, JsonObject.class);
            if (jsonObject != null && jsonObject.get("apply_status") != null) {
                return jsonObject.get("apply_status").getAsInt();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.gr.rev3.ent44", "gstacod", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return ApplyStatusCode.INVALID.getValue();
    }
}
