package X;

import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.GsonHelper;
import com.bytedance.android.ec.model.sku.SkuParams;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.shopping.sku.common.monitor.error.SkuErrorMonitorType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ddm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C347950Ddm {
    public final SkuParams LIZ;
    public final Map<String, Object> LIZIZ;
    public final C347960Ddn LIZJ;

    public C347950Ddm(SkuParams skuParams, Map<String, ? extends Object> businessParamsMap) throws Exception {
        Object objCreateFailure;
        C349910Dgw c349910Dgw;
        String message;
        Intrinsics.checkNotNullParameter(skuParams, "skuParams");
        Intrinsics.checkNotNullParameter(businessParamsMap, "businessParamsMap");
        this.LIZ = skuParams;
        this.LIZIZ = businessParamsMap;
        C349920Dgx c349920DgxLIZIZ = C349900Dgv.LIZIZ(skuParams.getMonitorId());
        try {
            objCreateFailure = (C347960Ddn) GsonHelper.get().fromJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(C599702Fk.LIZIZ(businessParamsMap)), C347960Ddn.class);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.sk.ou.bu.con82.sku32", "matcon13p", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            if (c349920DgxLIZIZ != null && (c349910Dgw = c349920DgxLIZIZ.LIZLLL) != null) {
                SkuErrorMonitorType skuErrorMonitorType = SkuErrorMonitorType.SERVER_BUSINESS_ERROR;
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                c349910Dgw.LIZ(skuErrorMonitorType, (thM1869exceptionOrNullimpl == null || (message = thM1869exceptionOrNullimpl.getMessage()) == null) ? "" : message, null);
            }
            if (ECAppInfoService.INSTANCE.isDebugOrLocalTest()) {
                Throwable thM1869exceptionOrNullimpl2 = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl2 == null) {
                    throw new Exception("mapToConfirmParams数据解析失败");
                }
                throw thM1869exceptionOrNullimpl2;
            }
        }
        C347960Ddn c347960Ddn = (C347960Ddn) (Result.m1872isFailureimpl(objCreateFailure) ? null : objCreateFailure);
        this.LIZJ = c347960Ddn == null ? new C347960Ddn(null, null, null, null, null, null) : c347960Ddn;
    }
}
