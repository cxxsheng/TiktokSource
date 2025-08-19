package X;

import com.bytedance.android.ec.adapter.api.IAdapterService;
import com.bytedance.android.ec.adapter.api.IVideoFloatWindowAdapter;
import com.bytedance.android.ec.core.utils.GsonUtil;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.shopping.anchorv4.components.SmallVideoWindowVO;
import com.bytedance.android.shopping.anchorv4.dto.business.ComponentDTO;
import com.bytedance.android.shopping.anchorv4.dto.business.VO;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import kotlin.Result;
import kotlin.ResultKt;

/* renamed from: X.0Cdw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C322570Cdw {
    public static SmallVideoWindowVO LIZ(ComponentDTO componentDTO) {
        IAdapterService iAdapterService;
        JsonObject display;
        IVideoFloatWindowAdapter liveWindowService;
        if (componentDTO == null || ((iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class)) != null && (liveWindowService = iAdapterService.getLiveWindowService()) != null && liveWindowService.checkWindowConflict())) {
            return null;
        }
        try {
            VO vo = componentDTO.getVo();
            if (vo != null) {
                display = vo.getDisplay();
            } else {
                display = null;
            }
            Object objFromJson = GsonUtil.fromJson(display, (Class<Object>) SmallVideoWindowVO.class);
            ((SmallVideoWindowVO) objFromJson).setComponent(componentDTO);
            return (SmallVideoWindowVO) objFromJson;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.anc1.com7.sma39", "pa", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return null;
        }
    }
}
