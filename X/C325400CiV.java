package X;

import com.bytedance.android.ec.core.data.Action;
import com.bytedance.android.ec.core.utils.GsonUtil;
import com.bytedance.android.shopping.anchorv4.bottom.BottomButtonVO;
import com.bytedance.android.shopping.anchorv4.dto.business.ComponentDTO;
import com.bytedance.android.shopping.anchorv4.dto.business.VO;
import com.bytedance.android.shopping.anchorv4.params.V4NativeParams;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import kotlin.Result;
import kotlin.ResultKt;

/* renamed from: X.0CiV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C325400CiV {
    public static BottomButtonVO LIZ(ComponentDTO componentDTO, V4NativeParams v4NativeParams, BottomButtonVO bottomButtonVO) {
        JsonObject display;
        Action<C332350Cti> showSkuAction;
        C332350Cti c332350CtiPeekContent;
        Integer numLIZIZ;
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
            Object objFromJson = GsonUtil.fromJson(display, (Class<Object>) BottomButtonVO.class);
            BottomButtonVO bottomButtonVO2 = (BottomButtonVO) objFromJson;
            int showSkuPanel = 0;
            if (v4NativeParams != null && v4NativeParams.getShowSkuPanel() > 0 && ((bottomButtonVO == null || (showSkuAction = bottomButtonVO.getShowSkuAction()) == null || (c332350CtiPeekContent = showSkuAction.peekContent()) == null || (numLIZIZ = c332350CtiPeekContent.LIZIZ()) == null || numLIZIZ.intValue() <= 0) && v4NativeParams != null)) {
                showSkuPanel = v4NativeParams.getShowSkuPanel();
            }
            bottomButtonVO2.setShowSkuAction(new Action<>(new C332350Cti(null, Integer.valueOf(showSkuPanel), null, null)));
            bottomButtonVO2.setComponent(componentDTO);
            return (BottomButtonVO) objFromJson;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.anc1.bot.bot15", "pa", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return null;
        }
    }
}
