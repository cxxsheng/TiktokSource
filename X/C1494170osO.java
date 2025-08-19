package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.launch.PoiLynxTemplatePredecodeTask;
import com.ss.android.ugc.aweme.poi.experiment.PoiPredecodeExperimentV2;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;

/* renamed from: X.0osO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1494170osO {
    public static List LIZ() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (String str : PoiLynxTemplatePredecodeTask.b) {
            for (String str2 : PoiLynxTemplatePredecodeTask.a) {
                arrayList2.addAll(PoiPredecodeExperimentV2.LIZLLL(str, str2));
                arrayList3.addAll(PoiPredecodeExperimentV2.LIZJ(str, str2));
            }
        }
        arrayList.addAll(arrayList2);
        arrayList.addAll(arrayList3);
        return arrayList;
    }

    public static void LIZIZ() {
        try {
            RunnableC1494250osW runnableC1494250osW = new RunnableC1494250osW(LIZ(), false, false);
            runnableC1494250osW.e.schedule(runnableC1494250osW, runnableC1494250osW.d, TimeUnit.MILLISECONDS);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.lau.poi170", "sch3idlta", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
