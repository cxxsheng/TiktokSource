package X;

import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.GsonHelper;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.ec.model.sku.SkuParams;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.shopping.sku.common.monitor.error.SkuErrorMonitorType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.0Ddl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C347940Ddl {
    public final SkuParams LIZ;
    public final Map<String, Object> LIZIZ;
    public final C347970Ddo LIZJ;
    public final String LIZLLL;
    public final Integer LJ;

    public final Map<String, String> LIZIZ() {
        return this.LIZ.getEventParams();
    }

    public final String LIZ() {
        String strLIZ;
        String strTakeIfNotEmpty;
        C347970Ddo c347970Ddo = this.LIZJ;
        if (c347970Ddo == null || (strLIZ = c347970Ddo.LIZ()) == null || (strTakeIfNotEmpty = StringUtilsKt.takeIfNotEmpty(strLIZ)) == null) {
            return this.LIZ.getDetailUrl();
        }
        return strTakeIfNotEmpty;
    }

    public C347940Ddl(SkuParams skuParams, Map<String, ? extends Object> businessParamsMap) throws Exception {
        Object objCreateFailure;
        String strLIZ;
        String strLIZIZ;
        C349910Dgw c349910Dgw;
        String message;
        Intrinsics.checkNotNullParameter(skuParams, "skuParams");
        Intrinsics.checkNotNullParameter(businessParamsMap, "businessParamsMap");
        this.LIZ = skuParams;
        this.LIZIZ = businessParamsMap;
        C349920Dgx c349920DgxLIZIZ = C349900Dgv.LIZIZ(skuParams.getMonitorId());
        try {
            objCreateFailure = (C347970Ddo) GsonHelper.get().fromJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(C599702Fk.LIZIZ(businessParamsMap)), C347970Ddo.class);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.sk.ou.bu.an.anc85", "matancp", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Integer intOrNull = null;
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            if (c349920DgxLIZIZ != null && (c349910Dgw = c349920DgxLIZIZ.LIZLLL) != null) {
                SkuErrorMonitorType skuErrorMonitorType = SkuErrorMonitorType.SERVER_BUSINESS_ERROR;
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                c349910Dgw.LIZ(skuErrorMonitorType, (thM1869exceptionOrNullimpl == null || (message = thM1869exceptionOrNullimpl.getMessage()) == null) ? "" : message, null);
            }
            if (ECAppInfoService.INSTANCE.isDebugOrLocalTest()) {
                Throwable thM1869exceptionOrNullimpl2 = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl2 == null) {
                    throw new Exception("mapToAnchorParams数据解析失败");
                }
                throw thM1869exceptionOrNullimpl2;
            }
        }
        C347970Ddo c347970Ddo = (C347970Ddo) (Result.m1872isFailureimpl(objCreateFailure) ? null : objCreateFailure);
        c347970Ddo = c347970Ddo == null ? new C347970Ddo(null, null, null) : c347970Ddo;
        this.LIZJ = c347970Ddo;
        C347980Ddp c347980DdpLIZIZ = c347970Ddo.LIZIZ();
        if (c347980DdpLIZIZ != null) {
            strLIZ = c347980DdpLIZIZ.LIZ();
        } else {
            strLIZ = null;
        }
        this.LIZLLL = strLIZ;
        C347980Ddp c347980DdpLIZIZ2 = c347970Ddo.LIZIZ();
        if (c347980DdpLIZIZ2 != null && (strLIZIZ = c347980DdpLIZIZ2.LIZIZ()) != null) {
            intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(strLIZIZ);
        }
        this.LJ = intOrNull;
    }
}
