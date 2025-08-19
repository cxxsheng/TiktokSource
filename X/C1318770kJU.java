package X;

import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.model.collections.defaultimpl.DefaultXReadableMapImpl;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0kJU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1318770kJU {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(C1318380kIr timingCloseMsg) {
        Intrinsics.checkNotNullParameter(timingCloseMsg, "timingCloseMsg");
        long jCurrentTimeMillis = System.currentTimeMillis();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("totalCountdownTime", timingCloseMsg.LIZ);
        jSONObject.put("remainCountdownTime", timingCloseMsg.LIZIZ);
        jSONObject.put("isRunning", timingCloseMsg.LIZJ);
        jSONObject.put("timingCloseType", timingCloseMsg.LIZLLL);
        EventCenter.enqueueEvent(new Event("timingCloseStatusDidChange", jCurrentTimeMillis, new DefaultXReadableMapImpl(jSONObject)));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("通知前端倒计时信息 ");
        sb.append(timingCloseMsg);
        C1318880kJf.LIZ(StringBuilderCache.release(sb));
    }
}
