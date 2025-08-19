package X;

import com.bytedance.android.ec.core.utils.GsonUtil;
import com.bytedance.android.shopping.anchorv4.dto.business.ComponentDTO;
import com.bytedance.android.shopping.anchorv4.dto.business.VO;
import com.bytedance.android.shopping.anchorv4.nav.controls.TopRightControlsVO;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import kotlin.Result;
import kotlin.ResultKt;

/* renamed from: X.0Caj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C320580Caj {
    public static TopRightControlsVO LIZ(ComponentDTO componentDTO) {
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
            Object objFromJson = GsonUtil.fromJson(display, (Class<Object>) TopRightControlsVO.class);
            ((TopRightControlsVO) objFromJson).setComponent(componentDTO);
            return (TopRightControlsVO) objFromJson;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.anc1.nav2.con28.top16", "pa", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return null;
        }
    }
}
