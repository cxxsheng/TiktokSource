package X;

import com.bytedance.android.monitorV2.HybridMultiMonitor;
import com.bytedance.android.monitorV2.util.JsonUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.behavior.LynxContext;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1GZA, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1GZA extends C1GZC {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1GZA(int i, LynxContext lynxContext) {
        super(lynxContext, i);
        Intrinsics.checkNotNullParameter(lynxContext, "lynxContext");
    }

    public final void LIZJ(boolean z, int i, String playerType, String message, Integer num, String str) throws JSONException {
        boolean z2;
        JSONObject jSONObject;
        Intrinsics.checkNotNullParameter(playerType, "playerType");
        Intrinsics.checkNotNullParameter(message, "message");
        JSONObject jSONObject2 = new JSONObject();
        C1GZC.LIZ(jSONObject2, "code", String.valueOf(i));
        C1GZC.LIZ(jSONObject2, "playerType", playerType);
        C1GZC.LIZ(jSONObject2, "autoPlay", String.valueOf(z));
        C1GZC.LIZ(jSONObject2, "message", message);
        if (str != null) {
            C1GZC.LIZ(jSONObject2, "src", str);
        }
        if (num != null) {
            C1GZC.LIZ(jSONObject2, "playStatus", String.valueOf(num.intValue()));
        }
        try {
            String str2 = this.LIZJ;
            if (str2 == null || str2.length() == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            String string = null;
            if (z2) {
                jSONObject = null;
            } else {
                jSONObject = new JSONObject();
                JsonUtils.safePut(jSONObject, "virtual_aid", this.LIZJ);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("eventName: ");
            sb.append(this.LIZ);
            sb.append(", common: ");
            if (jSONObject != null) {
                string = jSONObject.toString(4);
            }
            sb.append(string);
            sb.append(", category: ");
            sb.append(jSONObject2.toString(4));
            StringBuilderCache.release(sb);
            HybridMultiMonitor.getInstance().customReport("", "", this.LIZ, jSONObject2, null, null, jSONObject, 2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.xe.com.BaseAudioMonitor", "cusr", "java/lang/Exception", ProfileManager.VERSION);
            C2349701Grd.LIZ.LIZIZ("AUDIO_MONITOR_TAG", e.getMessage());
        }
        LIZIZ(jSONObject2);
    }
}
