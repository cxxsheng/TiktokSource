package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.13UI, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13UI {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final boolean LIZLLL() {
        return C687002fR.LIZ();
    }

    @JvmStatic
    public static final void LIZJ(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (!C687002fR.LIZ()) {
            return;
        }
        CrashlyticsWrapper.log(6, tag, msg);
    }

    public static String LIZ(String eventName, JSONObject msg) throws JSONException {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(msg, "msg");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("event", eventName);
        jSONObject.put("data", msg);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNull(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    @JvmStatic
    public static final void LIZIZ(String eventName, JSONObject msg) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (!C687002fR.LIZ()) {
            return;
        }
        String msg2 = LIZ(eventName, msg);
        if (!TextUtils.isEmpty(msg2)) {
            Intrinsics.checkNotNullParameter(msg2, "msg");
            if (C687002fR.LIZ()) {
                CrashlyticsWrapper.log(3, "VideoPlayer_Log", msg2);
            }
        }
    }
}
