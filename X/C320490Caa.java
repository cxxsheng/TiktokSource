package X;

import com.bytedance.android.ec.core.utils.GsonUtil;
import com.bytedance.android.shopping.anchorv4.dto.business.ComponentDTO;
import com.bytedance.android.shopping.anchorv4.dto.business.VO;
import com.bytedance.android.shopping.anchorv4.voavhs.receivingnotice.AnchorV4ReceivingNoticeDisplay;
import com.bytedance.android.shopping.anchorv4.voavhs.receivingnotice.AnchorV4ReceivingNoticeMeta;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Caa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C320490Caa {
    public static C0CWH LIZ(ComponentDTO componentDTO) {
        Object obj;
        JsonObject display;
        JsonObject meta;
        Intrinsics.checkNotNullParameter(componentDTO, "componentDTO");
        Object obj2 = null;
        try {
            C0CWH c0cwh = new C0CWH(0);
            VO vo = componentDTO.getVo();
            if (vo != null) {
                display = vo.getDisplay();
            } else {
                display = null;
            }
            c0cwh.b = (AnchorV4ReceivingNoticeDisplay) GsonUtil.fromJson(display, AnchorV4ReceivingNoticeDisplay.class);
            VO vo2 = componentDTO.getVo();
            if (vo2 != null) {
                meta = vo2.getMeta();
            } else {
                meta = null;
            }
            c0cwh.c = (AnchorV4ReceivingNoticeMeta) GsonUtil.fromJson(meta, AnchorV4ReceivingNoticeMeta.class);
            c0cwh.d = componentDTO;
            Result.m1866constructorimpl(c0cwh);
            obj = c0cwh;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.anc1.vo.rec98.anc63", "pa", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            obj = objCreateFailure;
        }
        if (!Result.m1872isFailureimpl(obj)) {
            obj2 = obj;
        }
        return (C0CWH) obj2;
    }
}
