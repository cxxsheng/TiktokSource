package X;

import com.bytedance.android.ec.core.utils.GsonUtil;
import com.bytedance.android.shopping.anchorv4.dto.business.ComponentDTO;
import com.bytedance.android.shopping.anchorv4.dto.business.VO;
import com.bytedance.android.shopping.anchorv4.voavhs.deletedproducttip.AnchorV4DeletedProductTipDisplay;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cad, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C320520Cad {
    public static C0CWK LIZ(ComponentDTO componentDTO) {
        Object obj;
        JsonObject display;
        Intrinsics.checkNotNullParameter(componentDTO, "componentDTO");
        Object obj2 = null;
        try {
            C0CWK c0cwk = new C0CWK(0);
            VO vo = componentDTO.getVo();
            if (vo != null) {
                display = vo.getDisplay();
            } else {
                display = null;
            }
            c0cwk.b = (AnchorV4DeletedProductTipDisplay) GsonUtil.fromJson(display, AnchorV4DeletedProductTipDisplay.class);
            c0cwk.c = componentDTO;
            Result.m1866constructorimpl(c0cwk);
            obj = c0cwk;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.anc1.vo.del11.anc83", "pa", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            obj = objCreateFailure;
        }
        if (!Result.m1872isFailureimpl(obj)) {
            obj2 = obj;
        }
        return (C0CWK) obj2;
    }
}
