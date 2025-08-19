package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.util.Set;
import java.util.concurrent.LinkedBlockingQueue;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import org.json.JSONArray;

/* renamed from: X.0tYs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1674270tYs {
    public static volatile boolean LIZIZ;
    public static final C1674270tYs LIZ = new C1674270tYs();
    public static final LinkedBlockingQueue<JSONArray> LIZJ = new LinkedBlockingQueue<>();

    public final void onJsVideoInfoEvent(JSONArray jSONArray) {
        if (!LIZIZ) {
            return;
        }
        LIZIZ = false;
        try {
            CrashlyticsWrapper.log(4, "AwemeStatsItemListInjector", "onJsEventVideoInfo:" + jSONArray);
            LinkedBlockingQueue<JSONArray> linkedBlockingQueue = LIZJ;
            if (jSONArray == null) {
                jSONArray = new JSONArray();
            }
            linkedBlockingQueue.put(jSONArray);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.ali.tem.uti.sta28.awe47", "ojsviie", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static void LIZ(Aweme aweme, C1674280tYt c1674280tYt) {
        try {
            Set<String> set = C1675600tb1.LIZ;
            if (C1675600tb1.LJIIIZ(aweme)) {
                LIZIZ = true;
                LIZJ.clear();
                if (c1674280tYt != null) {
                    String aid = null;
                    c1674280tYt.LJIILIIL(c1674280tYt.LJIILJJIL("getDissimilationCardVideoInfo", null));
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("sendEventToFe, params:");
                    if (aweme != null) {
                        aid = aweme.getAid();
                    }
                    sb.append(aid);
                    CrashlyticsWrapper.log(4, "AwemeStatsItemListInjector", StringBuilderCache.release(sb));
                }
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.ali.tem.uti.sta28.awe47", "trsenviie", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
