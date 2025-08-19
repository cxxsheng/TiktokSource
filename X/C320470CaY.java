package X;

import com.bytedance.android.ec.core.utils.GsonUtil;
import com.bytedance.android.shopping.anchorv4.dto.business.ComponentDTO;
import com.bytedance.android.shopping.anchorv4.dto.business.VO;
import com.bytedance.android.shopping.anchorv4.voavhs.processflow.AnchorV4ProcessFlowDisplay;
import com.bytedance.android.shopping.anchorv4.voavhs.processflow.AnchorV4ProcessFlowMeta;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CaY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C320470CaY {
    public static C0CWJ LIZ(ComponentDTO componentDTO) {
        Object obj;
        JsonObject display;
        JsonObject meta;
        Intrinsics.checkNotNullParameter(componentDTO, "componentDTO");
        Object obj2 = null;
        try {
            C0CWJ c0cwj = new C0CWJ(0);
            VO vo = componentDTO.getVo();
            if (vo != null) {
                display = vo.getDisplay();
            } else {
                display = null;
            }
            c0cwj.b = (AnchorV4ProcessFlowDisplay) GsonUtil.fromJson(display, AnchorV4ProcessFlowDisplay.class);
            VO vo2 = componentDTO.getVo();
            if (vo2 != null) {
                meta = vo2.getMeta();
            } else {
                meta = null;
            }
            c0cwj.c = (AnchorV4ProcessFlowMeta) GsonUtil.fromJson(meta, AnchorV4ProcessFlowMeta.class);
            c0cwj.d = componentDTO;
            Result.m1866constructorimpl(c0cwj);
            obj = c0cwj;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.anc1.vo.pro169.anc73", "pa", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            obj = objCreateFailure;
        }
        if (!Result.m1872isFailureimpl(obj)) {
            obj2 = obj;
        }
        return (C0CWJ) obj2;
    }
}
