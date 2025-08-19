package X;

import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.core.monitor.trace.TraceMonitor;
import com.bytedance.android.live.profit.format.voicechat.trace.VoiceChatTraceStep;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.17wL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21233017wL {
    public static String LIZ = "";
    public static final Map<String, String> LIZIZ = new LinkedHashMap();

    public static void LIZ(Map map, JSONObject jSONObject) throws JSONException {
        for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
            jSONObject.put((String) entry.getKey(), entry.getValue());
        }
    }

    public static void LIZIZ(VoiceChatTraceStep step, JSONObject category, JSONObject extra, int i) throws JSONException {
        String strRelease;
        Intrinsics.checkNotNullParameter(step, "step");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(extra, "extra");
        if (!((Boolean) C0QE9.LJI.getValue(null, C0QE9.LIZ[5])).booleanValue()) {
            return;
        }
        Map<String, String> map = LIZIZ;
        LIZ(map, category);
        LIZ(map, extra);
        if (i != -1) {
            if (i != 0) {
                if (i == 1) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(step.getStep());
                    sb.append("_success");
                    strRelease = StringBuilderCache.release(sb);
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("status: ");
                    sb2.append(i);
                    sb2.append(" not supported!");
                    throw new Error(StringBuilderCache.release(sb2));
                }
            } else {
                strRelease = step.getStep();
            }
        } else {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(step.getStep());
            sb3.append("_failed");
            strRelease = StringBuilderCache.release(sb3);
        }
        String str = LIZ;
        String name = LiveTracingMonitor.EventModule.VOICE_CHAT.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        C929660aBt c929660aBtLIZ = C929670aBu.LIZ("ttlive_format_voice_chat", name);
        c929660aBtLIZ.LIZJ = str;
        c929660aBtLIZ.LJ = "webcast_client_revenue_format";
        c929660aBtLIZ.LJIIIIZZ = ((InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class)).getCurrentUserId();
        c929660aBtLIZ.LJII = (String) ((LinkedHashMap) map).get("format_owner_id");
        c929660aBtLIZ.LJFF = strRelease;
        TraceMonitor.LJI(c929660aBtLIZ.LIZ(), category, null, extra);
    }
}
