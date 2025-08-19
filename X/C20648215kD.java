package X;

import com.bytedance.android.ug.debugtools.DebugToastUtils;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.15kD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20648215kD {
    public int LIZ;
    public final Map<String, Long> LIZIZ = new LinkedHashMap();

    public C20648215kD(int i) {
        this.LIZ = i;
    }

    public final long LIZ(String str) {
        long jCurrentTimeMillis;
        Long l = (Long) ((LinkedHashMap) this.LIZIZ).get(str);
        if (l != null) {
            jCurrentTimeMillis = System.currentTimeMillis() - l.longValue();
        } else {
            jCurrentTimeMillis = 0;
        }
        this.LIZIZ.remove(str);
        return jCurrentTimeMillis;
    }

    public final void LIZJ(String eventName, String key) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(key, "key");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(eventName);
        sb.append(key);
        this.LIZIZ.put(StringBuilderCache.release(sb), Long.valueOf(System.currentTimeMillis()));
    }

    public static void LIZIZ(C20648215kD c20648215kD, String eventName, String key, int i) {
        if ((i & 2) != 0) {
            key = c20648215kD.toString();
        }
        c20648215kD.getClass();
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(eventName);
            sb.append(key);
            c20648215kD.LJFF(eventName, -1, c20648215kD.LIZ(StringBuilderCache.release(sb)), null);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bac.com9.apm3", "mefai1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static void LJ(C20648215kD c20648215kD, String eventName, String key, int i) {
        if ((i & 2) != 0) {
            key = c20648215kD.toString();
        }
        c20648215kD.getClass();
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(eventName);
            sb.append(key);
            c20648215kD.LJFF(eventName, 0, c20648215kD.LIZ(StringBuilderCache.release(sb)), null);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bac.com9.apm3", "mesu", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final void LJFF(String str, int i, long j, JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("schemaType", this.LIZ);
        jSONObject2.put("status", i);
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("time_cost", j);
        ApmAgent.monitorEvent(str, jSONObject2, jSONObject3, jSONObject);
        Lazy lazy = DebugToastUtils.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("当前上报的事件是 ");
        sb.append(str);
        sb.append(", schemaType ");
        sb.append(this.LIZ);
        sb.append(", 状态 ");
        sb.append(i);
        sb.append(", 耗时");
        sb.append(j);
        sb.append(" ms");
        DebugToastUtils.LIZIZ(StringBuilderCache.release(sb));
    }
}
