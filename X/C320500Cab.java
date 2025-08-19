package X;

import com.bytedance.android.ec.core.utils.GsonUtil;
import com.bytedance.android.shopping.anchorv4.dto.business.ComponentDTO;
import com.bytedance.android.shopping.anchorv4.dto.business.VO;
import com.bytedance.android.shopping.anchorv4.voavhs.kolevaluation.AnchorV4KolEvaluationDisplay;
import com.bytedance.android.shopping.anchorv4.voavhs.kolevaluation.AnchorV4KolEvaluationMeta;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cab, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C320500Cab {
    public static C0CWL LIZ(ComponentDTO componentDTO) {
        Object objCreateFailure;
        JsonObject display;
        JsonObject meta;
        Intrinsics.checkNotNullParameter(componentDTO, "componentDTO");
        Object obj = null;
        try {
            new C0CWL(null, null, null);
            VO vo = componentDTO.getVo();
            if (vo != null) {
                display = vo.getDisplay();
            } else {
                display = null;
            }
            AnchorV4KolEvaluationDisplay anchorV4KolEvaluationDisplay = (AnchorV4KolEvaluationDisplay) GsonUtil.fromJson(display, AnchorV4KolEvaluationDisplay.class);
            VO vo2 = componentDTO.getVo();
            if (vo2 != null) {
                meta = vo2.getMeta();
            } else {
                meta = null;
            }
            objCreateFailure = new C0CWL(anchorV4KolEvaluationDisplay, (AnchorV4KolEvaluationMeta) GsonUtil.fromJson(meta, AnchorV4KolEvaluationMeta.class), componentDTO);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.anc1.vo.kol1.anc74", "pa", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (C0CWL) obj;
    }
}
