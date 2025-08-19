package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.cube.Cube;
import com.bytedance.ies.ugc.aweme.cube.api.i.ICubeGlobalListener;
import com.bytedance.ies.ugc.aweme.cube.api.i.TemplateBundleBuildOptions;
import com.bytedance.ies.ugc.aweme.cube.api.model.FileLoadOptions;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.experiment.LifeLynxOptExperiment;
import com.ss.android.ugc.aweme.poi.experiment.PoiPredecodeExperimentV2;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oml, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1490680oml {
    public static void LIZ(final String page, final String bizCode, final Function1 enableCodeCache) {
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(bizCode, "bizCode");
        Intrinsics.checkNotNullParameter(enableCodeCache, "enableCodeCache");
        ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: X.0omh
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                FileLoadOptions fileLoadOptions;
                List<String> listLIZLLL = PoiPredecodeExperimentV2.LIZLLL(page, bizCode);
                Function1<String, Boolean> function1 = enableCodeCache;
                String page2 = page;
                for (String str : listLIZLLL) {
                    Unit unit = null;
                    templateBundleBuildOptions = null;
                    templateBundleBuildOptions = null;
                    TemplateBundleBuildOptions templateBundleBuildOptions = null;
                    if (str != null) {
                        try {
                            ConcurrentHashSet<ICubeGlobalListener> concurrentHashSet = Cube.LIZ;
                            boolean zBooleanValue = function1.invoke(str).booleanValue();
                            if (((C1494310osc) LifeLynxOptExperiment.LIZIZ.getValue()).LIZIZ()) {
                                fileLoadOptions = new FileLoadOptions(true, true);
                            } else {
                                fileLoadOptions = new FileLoadOptions(false, false);
                            }
                            C1490650omi c1490650omi = C1490650omi.LIZLLL;
                            Intrinsics.checkNotNullParameter(page2, "page");
                            C1490660omj c1490660omjLIZIZ = C1490650omi.LIZLLL.LIZIZ(page2, null);
                            if (c1490660omjLIZIZ != null && c1490660omjLIZIZ.LIZIZ() != null && c1490660omjLIZIZ.LIZ() != null) {
                                templateBundleBuildOptions = new TemplateBundleBuildOptions(c1490660omjLIZIZ.LIZIZ().intValue(), c1490660omjLIZIZ.LIZ().booleanValue());
                            }
                            Cube.LIZJ(str, zBooleanValue, fileLoadOptions, templateBundleBuildOptions, false, 36);
                            unit = Unit.INSTANCE;
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.dit.plu.LynxTemplateDecodePlugin$Companion$doPreDecodeOrCodeCache$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th));
                        }
                    }
                    Result.m1866constructorimpl(unit);
                }
            }
        });
    }
}
