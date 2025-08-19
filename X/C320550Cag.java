package X;

import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.utils.GsonUtil;
import com.bytedance.android.shopping.anchorv3.repository.dto.PromotionProductDetailStruct;
import com.bytedance.android.shopping.anchorv4.dto.business.ComponentDTO;
import com.bytedance.android.shopping.anchorv4.dto.business.VO;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cag, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C320550Cag {
    public static C0CWZ LIZ(ComponentDTO componentDTO) {
        Object objCreateFailure;
        JsonObject display;
        Intrinsics.checkNotNullParameter(componentDTO, "componentDTO");
        Object obj = null;
        try {
            VO vo = componentDTO.getVo();
            if (vo != null) {
                display = vo.getDisplay();
            } else {
                display = null;
            }
            PromotionProductDetailStruct promotionProductDetailStruct = (PromotionProductDetailStruct) GsonUtil.fromJson(display, PromotionProductDetailStruct.class);
            if (promotionProductDetailStruct != null) {
                objCreateFailure = C319090CWa.LIZ(promotionProductDetailStruct);
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.anc1.vo.det20.anc77", "pa", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            ECExceptionMonitor.ensureNotReachHere(thM1869exceptionOrNullimpl);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (C0CWZ) obj;
    }
}
