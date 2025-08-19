package X;

import com.bytedance.android.ec.core.utils.GsonUtil;
import com.bytedance.android.shopping.anchorv4.dto.business.ComponentDTO;
import com.bytedance.android.shopping.anchorv4.dto.business.VO;
import com.bytedance.android.shopping.anchorv4.voavhs.ComponentIDs;
import com.bytedance.android.shopping.anchorv4.voavhs.VOIdentifier;
import com.bytedance.android.shopping.anchorv4.voavhs.head.AnchorV4HeadVO;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cac, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C320510Cac {
    public static AnchorV4HeadVO LIZ(ComponentDTO componentDTO) {
        JsonObject display;
        Intrinsics.checkNotNullParameter(componentDTO, "componentDTO");
        try {
            VO vo = componentDTO.getVo();
            if (vo != null) {
                display = vo.getDisplay();
            } else {
                display = null;
            }
            Object objFromJson = GsonUtil.fromJson(display, (Class<Object>) AnchorV4HeadVO.class);
            AnchorV4HeadVO anchorV4HeadVO = (AnchorV4HeadVO) objFromJson;
            anchorV4HeadVO.setComponent(componentDTO);
            VOIdentifier.scrollConfig$default(anchorV4HeadVO, ComponentIDs.HEAD_SLIDES.getId(), 0, 2, null);
            return (AnchorV4HeadVO) objFromJson;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.anc1.vo.hea5.anc42", "pa", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return null;
        }
    }
}
