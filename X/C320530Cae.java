package X;

import com.bytedance.android.ec.core.utils.GsonUtil;
import com.bytedance.android.shopping.anchorv4.dto.business.ComponentDTO;
import com.bytedance.android.shopping.anchorv4.dto.business.VO;
import com.bytedance.android.shopping.anchorv4.leftpan.LeftPanGuideVO;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import kotlin.Result;
import kotlin.ResultKt;

/* renamed from: X.0Cae, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C320530Cae {
    public static LeftPanGuideVO LIZ(ComponentDTO componentDTO) {
        JsonObject display;
        if (componentDTO == null) {
            return null;
        }
        try {
            VO vo = componentDTO.getVo();
            if (vo != null) {
                display = vo.getDisplay();
            } else {
                display = null;
            }
            Object objFromJson = GsonUtil.fromJson(display, (Class<Object>) LeftPanGuideVO.class);
            ((LeftPanGuideVO) objFromJson).setComponent(componentDTO);
            return (LeftPanGuideVO) objFromJson;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.anc1.lef.lef2", "pa", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return null;
        }
    }
}
