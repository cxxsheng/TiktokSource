package X;

import com.bytedance.android.ec.core.utils.GsonUtil;
import com.bytedance.android.shopping.anchorv4.dto.business.ComponentDTO;
import com.bytedance.android.shopping.anchorv4.dto.business.VO;
import com.bytedance.android.shopping.anchorv4.voavhs.offerrecord.AnchorV4OfferRecordsDisplay;
import com.bytedance.android.shopping.anchorv4.voavhs.offerrecord.AnchorV4OfferRecordsMeta;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CaX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C320460CaX {
    public static C0CWI LIZ(ComponentDTO componentDTO) {
        Object obj;
        JsonObject display;
        JsonObject meta;
        Intrinsics.checkNotNullParameter(componentDTO, "componentDTO");
        Object obj2 = null;
        try {
            C0CWI c0cwi = new C0CWI(0);
            VO vo = componentDTO.getVo();
            if (vo != null) {
                display = vo.getDisplay();
            } else {
                display = null;
            }
            c0cwi.b = (AnchorV4OfferRecordsDisplay) GsonUtil.fromJson(display, AnchorV4OfferRecordsDisplay.class);
            VO vo2 = componentDTO.getVo();
            if (vo2 != null) {
                meta = vo2.getMeta();
            } else {
                meta = null;
            }
            c0cwi.c = (AnchorV4OfferRecordsMeta) GsonUtil.fromJson(meta, AnchorV4OfferRecordsMeta.class);
            c0cwi.d = componentDTO;
            Result.m1866constructorimpl(c0cwi);
            obj = c0cwi;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.anc1.vo.off27.anc95", "pa", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            obj = objCreateFailure;
        }
        if (!Result.m1872isFailureimpl(obj)) {
            obj2 = obj;
        }
        return (C0CWI) obj2;
    }
}
