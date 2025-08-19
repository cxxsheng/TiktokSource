package X;

import com.bytedance.android.ec.core.utils.GsonUtil;
import com.bytedance.android.shopping.anchorv4.dto.base.ImageModel;
import com.bytedance.android.shopping.anchorv4.dto.business.ComponentDTO;
import com.bytedance.android.shopping.anchorv4.dto.business.VO;
import com.bytedance.android.shopping.anchorv4.dto.elements.MediaBoxElement;
import com.bytedance.android.shopping.anchorv4.monitor.ImageMonitorMeta;
import com.bytedance.android.shopping.anchorv4.voavhs.shop.AnchorV4ShopAndStoreDisplay;
import com.bytedance.android.shopping.anchorv4.voavhs.shop.AnchorV4ShopAndStoreMeta;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Caf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C320540Caf {
    public static C319280CWt LIZ(ComponentDTO componentDTO) {
        Object obj;
        JsonObject display;
        JsonObject meta;
        MediaBoxElement shopAvatar;
        ImageModel imageModel;
        Intrinsics.checkNotNullParameter(componentDTO, "componentDTO");
        Object obj2 = null;
        try {
            C319280CWt c319280CWt = new C319280CWt(null, null, null, null);
            VO vo = componentDTO.getVo();
            if (vo != null) {
                display = vo.getDisplay();
            } else {
                display = null;
            }
            c319280CWt.b = (AnchorV4ShopAndStoreDisplay) GsonUtil.fromJson(display, AnchorV4ShopAndStoreDisplay.class);
            VO vo2 = componentDTO.getVo();
            if (vo2 != null) {
                meta = vo2.getMeta();
            } else {
                meta = null;
            }
            c319280CWt.c = (AnchorV4ShopAndStoreMeta) GsonUtil.fromJson(meta, AnchorV4ShopAndStoreMeta.class);
            c319280CWt.e = componentDTO;
            C320540Caf c320540Caf = C319280CWt.f;
            AnchorV4ShopAndStoreDisplay anchorV4ShopAndStoreDisplay = c319280CWt.b;
            c320540Caf.getClass();
            if (anchorV4ShopAndStoreDisplay != null && (shopAvatar = anchorV4ShopAndStoreDisplay.getShopAvatar()) != null && (imageModel = shopAvatar.getImageModel()) != null) {
                imageModel.setImageMonitorMeta(new ImageMonitorMeta("ec_detail", "ec_store_logo_image"));
            }
            Result.m1866constructorimpl(c319280CWt);
            obj = c319280CWt;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.anc1.vo.sho1.anc50", "pa", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            obj = objCreateFailure;
        }
        if (!Result.m1872isFailureimpl(obj)) {
            obj2 = obj;
        }
        return (C319280CWt) obj2;
    }
}
