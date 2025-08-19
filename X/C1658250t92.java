package X;

import com.bytedance.apm.ApmAgent;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0t92, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1658250t92 implements InterfaceC1658660t9h {
    public static final C1658250t92 LIZ = new C1658250t92();
    public static long LIZIZ;

    @Override // X.InterfaceC1658660t9h
    public final void log(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    @Override // X.InterfaceC1658660t9h
    public final void LJ() {
        LIZIZ = System.currentTimeMillis();
    }

    @Override // X.InterfaceC1658660t9h
    public final void LIZLLL() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("status", 1);
        ApmAgent.monitorEvent("story_experiment_not_right", jSONObject, null, null);
    }

    @Override // X.InterfaceC1658660t9h
    public final void LIZJ() throws JSONException {
        if (LIZIZ == 0) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - LIZIZ;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("duration", jCurrentTimeMillis);
        ApmAgent.monitorEvent("story_player_delay_time_in_profile", jSONObject, null, null);
        LIZIZ = 0L;
    }

    @Override // X.InterfaceC1658660t9h
    public final void LIZIZ(int i, int i2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("status", i);
        jSONObject.put("type", i2);
        ApmAgent.monitorEvent("story_play_failed", jSONObject, null, null);
    }

    @Override // X.InterfaceC1658660t9h
    public final void LIZ(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(tag);
        sb.append(' ');
        sb.append(msg);
        CrashlyticsWrapper.log(4, "StoryPlayer", StringBuilderCache.release(sb));
    }
}
