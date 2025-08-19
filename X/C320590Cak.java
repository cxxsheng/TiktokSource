package X;

import com.bytedance.android.ec.core.utils.GsonUtil;
import com.bytedance.android.shopping.anchorv4.components.ShopFloatEntryDisplay;
import com.bytedance.android.shopping.anchorv4.components.ShopFloatEntryVO;
import com.bytedance.android.shopping.anchorv4.dto.business.ComponentDTO;
import com.bytedance.android.shopping.anchorv4.dto.business.VO;
import com.bytedance.android.shopping.anchorv4.voavhs.shop.AnchorV4ShopAndStoreMeta;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import kotlin.Result;
import kotlin.ResultKt;

/* renamed from: X.0Cak, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C320590Cak {
    public static ShopFloatEntryVO LIZ(ComponentDTO componentDTO) {
        Object obj;
        JsonObject display;
        JsonObject meta;
        Object obj2 = null;
        if (componentDTO == null) {
            return null;
        }
        try {
            ShopFloatEntryVO shopFloatEntryVO = new ShopFloatEntryVO(null, null, null);
            VO vo = componentDTO.getVo();
            if (vo != null) {
                display = vo.getDisplay();
            } else {
                display = null;
            }
            shopFloatEntryVO.setDisplay((ShopFloatEntryDisplay) GsonUtil.fromJson(display, ShopFloatEntryDisplay.class));
            VO vo2 = componentDTO.getVo();
            if (vo2 != null) {
                meta = vo2.getMeta();
            } else {
                meta = null;
            }
            shopFloatEntryVO.setMeta((AnchorV4ShopAndStoreMeta) GsonUtil.fromJson(meta, AnchorV4ShopAndStoreMeta.class));
            shopFloatEntryVO.setComponent(componentDTO);
            Result.m1866constructorimpl(shopFloatEntryVO);
            obj = shopFloatEntryVO;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.anc1.com7.sho83", "pa", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            obj = objCreateFailure;
        }
        if (!Result.m1872isFailureimpl(obj)) {
            obj2 = obj;
        }
        return (ShopFloatEntryVO) obj2;
    }
}
