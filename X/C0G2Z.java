package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0G2Z, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0G2Z {
    public static String LIZ(String str) {
        if (str == null) {
            return "";
        }
        try {
            String string = JSONObjectProtectorUtils.getString(new JSONObject(str), "LinkLyricsStyle");
            Intrinsics.checkNotNull(string);
            return string;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.so.mu.mus78", "gexlinva", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return "";
        }
    }
}
