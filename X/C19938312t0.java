package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.portrait.api.PortraitCenterService;
import com.ss.android.portrait.api.PortraitType;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartOutputData;
import com.ss.ugc.clientai.core.api.SmartService;
import java.util.HashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12t0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19938312t0 {
    public static final C19938212sz LIZ = new SmartService() { // from class: X.12sz
        public static final /* synthetic */ int e = 0;

        @Override // com.ss.ugc.clientai.core.api.SmartService
        public final SmartOutputData LJII() {
            return null;
        }

        @Override // com.ss.ugc.clientai.core.api.SmartService
        public final boolean enable() {
            Object objCreateFailure;
            try {
                objCreateFailure = Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "smart_cold_start_predict_service", 31744, false));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ml.im.cold_start.SmartColdStartPredictExperiment", "ena", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Boolean bool = Boolean.FALSE;
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = bool;
            }
            return ((Boolean) objCreateFailure).booleanValue();
        }

        @Override // com.ss.ugc.clientai.core.api.SmartService
        public final SmartOutputData runSync(SmartInputData smartInputData) {
            Map<String, Object> map;
            Object obj = null;
            if (!enable() || smartInputData == null || (map = smartInputData.LJ) == null) {
                return null;
            }
            Object obj2 = ((HashMap) map).get(Scene.SCENE_SERVICE);
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.String");
            PortraitCenterService.LJIIJ.getClass();
            float fLJII = C19929112rW.LIZ().LJII("default", (String) obj2, 1.0f, PortraitType.ALL, null);
            SmartOutputData smartOutputData = new SmartOutputData(obj);
            smartOutputData.LIZJ = Float.valueOf(fLJII);
            return smartOutputData;
        }
    };
}
