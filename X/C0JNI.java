package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0JNI, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0JNI {
    public final JSONObject LIZ;

    public C0JNI() {
        this.LIZ = new JSONObject();
        this.LIZ = new JSONObject();
    }

    public final JSONObject LIZ() {
        try {
            return new JSONObject(this.LIZ.optString("data"));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.min1.ubasicbase.uc.se.req27", "gd", "java/lang/Exception", ProfileManager.VERSION);
            return new JSONObject();
        }
    }

    public final String LIZIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("statusCode = ");
        sb.append(this.LIZ.optInt("statusCode"));
        sb.append(" , getErrMsg = ");
        String strOptString = this.LIZ.optString(BgAudioManagerClient.API_CALLBACK_ERRMSG);
        Intrinsics.checkNotNullExpressionValue(strOptString, "build().optString(\"errMsg\")");
        sb.append(strOptString);
        sb.append(", data = ");
        sb.append(LIZ());
        return StringBuilderCache.release(sb);
    }
}
