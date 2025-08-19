package X;

import com.bytedance.android.ec.core.utils.GsonUtil;
import com.bytedance.android.ec.core.utils.ProductPoiInfoHelper;
import com.bytedance.android.ec.model.sku.SkuPoiInfo;
import com.bytedance.android.shopping.anchorv4.dto.business.ComponentDTO;
import com.bytedance.android.shopping.anchorv4.dto.business.VO;
import com.bytedance.android.shopping.anchorv4.voavhs.car.AnchorV4CarAddressBusinessMeta;
import com.bytedance.android.shopping.anchorv4.voavhs.car.AnchorV4CarAddressDisplay;
import com.bytedance.android.shopping.anchorv4.voavhs.car.AnchorV4CarAddressMeta;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CaV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C320440CaV {
    public static C0CWM LIZ(ComponentDTO componentDTO) {
        Object obj;
        JsonObject display;
        JsonObject meta;
        SkuPoiInfo poiInfo;
        AnchorV4CarAddressBusinessMeta businessMeta;
        Intrinsics.checkNotNullParameter(componentDTO, "componentDTO");
        Object obj2 = null;
        try {
            C0CWM c0cwm = new C0CWM(0);
            VO vo = componentDTO.getVo();
            if (vo != null) {
                display = vo.getDisplay();
            } else {
                display = null;
            }
            c0cwm.b = (AnchorV4CarAddressDisplay) GsonUtil.fromJson(display, AnchorV4CarAddressDisplay.class);
            VO vo2 = componentDTO.getVo();
            if (vo2 != null) {
                meta = vo2.getMeta();
            } else {
                meta = null;
            }
            AnchorV4CarAddressMeta anchorV4CarAddressMeta = (AnchorV4CarAddressMeta) GsonUtil.fromJson(meta, AnchorV4CarAddressMeta.class);
            c0cwm.c = anchorV4CarAddressMeta;
            c0cwm.d = componentDTO;
            ProductPoiInfoHelper productPoiInfoHelper = ProductPoiInfoHelper.INSTANCE;
            if (anchorV4CarAddressMeta != null && (businessMeta = anchorV4CarAddressMeta.getBusinessMeta()) != null) {
                poiInfo = businessMeta.getPoiInfo();
            } else {
                poiInfo = null;
            }
            productPoiInfoHelper.setSkuPoiInfoForAnchorApi(poiInfo);
            Result.m1866constructorimpl(c0cwm);
            obj = c0cwm;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.anc1.vo.car24.anc56", "pa", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            obj = objCreateFailure;
        }
        if (!Result.m1872isFailureimpl(obj)) {
            obj2 = obj;
        }
        return (C0CWM) obj2;
    }
}
