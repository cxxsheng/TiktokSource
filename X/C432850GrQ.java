package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.NewMvItem;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS0S2002000_9;
import org.json.JSONObject;

/* renamed from: X.0GrQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C432850GrQ {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(int i, int i2, String str, String str2, boolean z) {
        int i3;
        Long lValueOf;
        String sourceUrl;
        String str3 = str2;
        C433190Gry c433190Gry = C433190Gry.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("keyname:");
        sb.append(str);
        sb.append(", code:");
        sb.append(i);
        sb.append(", cost time:");
        sb.append(i2);
        sb.append(", msg:");
        sb.append(str3);
        C1G59.LJI(c433190Gry, StringBuilderCache.release(sb));
        CreativeMonitorExperiment.LJII("cutsame_monitor", new ALambdaS0S2002000_9(i, str3, i2, str, 0));
        if (z) {
            i3 = 0;
        } else {
            i3 = 1;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("error_code", i);
            jSONObject.put("cost_time", i2);
            NewMvItem newMvItemLIZ = C432830GrO.LIZ();
            String sourceMd5 = null;
            if (newMvItemLIZ != null) {
                lValueOf = Long.valueOf(newMvItemLIZ.getId());
            } else {
                lValueOf = null;
            }
            jSONObject.put("mv_id", String.valueOf(lValueOf));
            NewMvItem newMvItemLIZ2 = C432830GrO.LIZ();
            if (newMvItemLIZ2 == null || (sourceUrl = newMvItemLIZ2.getSourceUrl()) == null) {
                sourceUrl = "";
            }
            jSONObject.put("mv_url", sourceUrl);
            NewMvItem newMvItemLIZ3 = C432830GrO.LIZ();
            if (newMvItemLIZ3 != null) {
                sourceMd5 = newMvItemLIZ3.getSourceMd5();
            }
            jSONObject.put("mv_md5", sourceMd5);
            if (str3 == null) {
                str3 = "";
            }
            jSONObject.put("error_msg", str3);
            TerminalMonitor.monitorStatusRate(str, i3, jSONObject);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.mv.cut1.cut17", "rbasi", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
