package X;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.dito.common.experiment.PoiLynxOptExperiment;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.KotlinNothingValueException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zpV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1915220zpV extends PoiLynxOptExperiment<Integer> {
    public static final C1915220zpV LIZLLL = new C1915220zpV();

    @Override // com.bytedance.locallife.dito.common.experiment.PoiLynxOptExperiment
    public final String LIZJ() {
        return "poi_lynx_prefetch_image";
    }

    public C1915220zpV() {
        super(Integer.TYPE);
    }

    public static Boolean LIZLLL(String lynxUrl) {
        Intrinsics.checkNotNullParameter(lynxUrl, "lynxUrl");
        try {
            String queryParameter = Uri.parse(lynxUrl).getQueryParameter("enable_prefetch_image");
            if (queryParameter == null) {
                return null;
            }
            return C439930H6u.LIZ(queryParameter);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.biz.ex.poi100", "enafur", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                return Boolean.FALSE;
            }
            throw new KotlinNothingValueException();
        }
    }
}
