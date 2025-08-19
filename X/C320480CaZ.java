package X;

import com.bytedance.android.ec.core.utils.GsonUtil;
import com.bytedance.android.shopping.anchorv4.dto.business.ComponentDTO;
import com.bytedance.android.shopping.anchorv4.dto.business.VO;
import com.bytedance.android.shopping.anchorv4.voavhs.logistics.AnchorV4LogisticsAndCouponDisplay;
import com.bytedance.android.shopping.anchorv4.voavhs.logistics.AnchorV4LogisticsAndCouponMeta;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CaZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C320480CaZ {
    public static C0CWO LIZ(ComponentDTO componentDTO) {
        Object obj;
        JsonObject display;
        JsonObject meta;
        Intrinsics.checkNotNullParameter(componentDTO, "componentDTO");
        Object obj2 = null;
        try {
            C0CWO c0cwo = new C0CWO(0);
            VO vo = componentDTO.getVo();
            if (vo != null) {
                display = vo.getDisplay();
            } else {
                display = null;
            }
            c0cwo.b = (AnchorV4LogisticsAndCouponDisplay) GsonUtil.fromJson(display, AnchorV4LogisticsAndCouponDisplay.class);
            VO vo2 = componentDTO.getVo();
            if (vo2 != null) {
                meta = vo2.getMeta();
            } else {
                meta = null;
            }
            c0cwo.c = (AnchorV4LogisticsAndCouponMeta) GsonUtil.fromJson(meta, AnchorV4LogisticsAndCouponMeta.class);
            c0cwo.d = componentDTO;
            Result.m1866constructorimpl(c0cwo);
            obj = c0cwo;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.anc1.vo.log11.anc101", "pa", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            obj = objCreateFailure;
        }
        if (!Result.m1872isFailureimpl(obj)) {
            obj2 = obj;
        }
        return (C0CWO) obj2;
    }
}
