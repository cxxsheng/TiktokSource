package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import org.json.JSONObject;

/* renamed from: X.0Kt0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C535750Kt0 {
    public static long LIZ;
    public static final /* synthetic */ int LIZIZ = 0;

    public static void LIZIZ(int i, long j) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("duration", j);
            jSONObject.put("shot_mv_phrase", "phrase1");
            jSONObject.put("shot_mv_pic_gen_mode", i);
            TerminalMonitor.monitorDuration("aweme_mv_source_gen", new JSONObject().put("duration", 0), jSONObject);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mv.mvp", "moprbit", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static void LIZ(Long l, boolean z) {
        long jCurrentTimeMillis;
        int i;
        if (l != null) {
            jCurrentTimeMillis = l.longValue();
        } else {
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        long j = jCurrentTimeMillis - LIZ;
        if (z) {
            i = 2;
        } else {
            i = 1;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("duration", j);
            jSONObject.put("shot_mv_phrase", "phrase2");
            jSONObject.put("shot_mv_pic_gen_mode", i);
            TerminalMonitor.monitorDuration("aweme_mv_source_gen", new JSONObject().put("duration", 0), jSONObject);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mv.mvp", "momvfirfrati", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
