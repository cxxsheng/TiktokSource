package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.biz.experiment.LifeLynxOptExperiment;
import com.bytedance.locallife.biz.perf.PoiDynamicComponentLynxOptExperiment;
import com.bytedance.locallife.cube.Cube;
import com.bytedance.locallife.cube.api.i.ICubeGlobalListener;
import com.bytedance.locallife.cube.api.model.FileLoadOptions;
import com.bytedance.locallife.cube.api.model.TemplateBundleBuildOptions;
import com.bytedance.locallife.cube.decode.LynxTemplateDecodeImpl;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0osC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class RunnableC1494050osC implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ String a;
    public final /* synthetic */ String b;
    public final /* synthetic */ Function1<String, Boolean> c;

    /* JADX WARN: Multi-variable type inference failed */
    public RunnableC1494050osC(String str, String str2, Function1<? super String, Boolean> function1) {
        this.a = str;
        this.b = str2;
        this.c = function1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FileLoadOptions fileLoadOptions;
        List<String> listLIZJ = PoiDynamicComponentLynxOptExperiment.LIZJ(this.a, this.b);
        Function1<String, Boolean> function1 = this.c;
        String page = this.a;
        for (String str : listLIZJ) {
            Unit unit = null;
            templateBundleBuildOptions = null;
            templateBundleBuildOptions = null;
            TemplateBundleBuildOptions templateBundleBuildOptions = null;
            if (str != null) {
                try {
                    C1276160jCl<ICubeGlobalListener> c1276160jCl = Cube.LIZ;
                    boolean zBooleanValue = function1.invoke(str).booleanValue();
                    if (LifeLynxOptExperiment.LIZ().LIZIZ()) {
                        fileLoadOptions = new FileLoadOptions(true, true);
                    } else {
                        fileLoadOptions = new FileLoadOptions(false, false);
                    }
                    C1494060osD c1494060osD = C1494060osD.LIZLLL;
                    Intrinsics.checkNotNullParameter(page, "page");
                    C1490670omk c1490670omkLIZIZ = C1494060osD.LIZLLL.LIZIZ(page, null);
                    if (c1490670omkLIZIZ != null && c1490670omkLIZIZ.LIZIZ() != null && c1490670omkLIZIZ.LIZ() != null) {
                        templateBundleBuildOptions = new TemplateBundleBuildOptions(c1490670omkLIZIZ.LIZIZ().intValue(), c1490670omkLIZIZ.LIZ().booleanValue());
                    }
                    LynxTemplateDecodeImpl.INSTANCE.cacheTemplateBundleByUrl(str, zBooleanValue, fileLoadOptions, templateBundleBuildOptions, true);
                    unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.lo.biz.plu.LynxTemplateDecodePlugin$Companion$doDynamicComponentPreDecodeOrCodeCache$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
            Result.m1866constructorimpl(unit);
        }
    }
}
