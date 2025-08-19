package X;

import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.GsonHelper;
import com.bytedance.android.ec.model.ECAdLogExtra;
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
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0DdW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C347790DdW {
    public final SkuParams LIZ;
    public final String LIZIZ;
    public final Map<String, Object> LIZJ;
    public final boolean LIZLLL;
    public final C347810DdY LJ;

    public final ECAdLogExtra LIZ() {
        return this.LIZ.getAdLogExtra();
    }

    public final Map<String, String> LIZLLL() {
        return this.LIZ.getEventParams();
    }

    public final String LIZIZ() {
        C339000DAp c339000DApLJIIJ;
        C347810DdY c347810DdY = this.LJ;
        if (c347810DdY != null && (c339000DApLJIIJ = c347810DdY.LJIIJ()) != null) {
            return c339000DApLJIIJ.LJII();
        }
        return null;
    }

    public final Long LIZJ() {
        String strLIZ;
        C347810DdY c347810DdY = this.LJ;
        if (c347810DdY != null && (strLIZ = c347810DdY.LIZ()) != null) {
            return StringsKt__StringNumberConversionsKt.toLongOrNull(strLIZ);
        }
        return null;
    }

    public final String LJ() {
        String strLJFF;
        if (this.LIZLLL) {
            return this.LIZ.getH5Url();
        }
        C347810DdY c347810DdY = this.LJ;
        if (c347810DdY != null && (strLJFF = c347810DdY.LJFF()) != null && (!StringsKt__StringsKt.isBlank(strLJFF))) {
            return strLJFF;
        }
        return this.LIZ.getH5Url();
    }

    public final String LJFF() {
        C349910Dgw c349910Dgw;
        if (this.LIZLLL) {
            return this.LIZ.getProductId();
        }
        C349920Dgx c349920DgxLIZIZ = C349900Dgv.LIZIZ(this.LIZ.getMonitorId());
        String strLJII = null;
        if (c349920DgxLIZIZ != null) {
            c349910Dgw = c349920DgxLIZIZ.LIZLLL;
        } else {
            c349910Dgw = null;
        }
        C347810DdY c347810DdY = this.LJ;
        if (c347810DdY != null) {
            strLJII = c347810DdY.LJII();
        }
        return (String) C348050Ddw.LIZIZ(c349910Dgw, "提单   product_id", strLJII, this.LIZ.getProductId());
    }

    public final String LJI() {
        C349910Dgw c349910Dgw;
        if (this.LIZLLL) {
            return this.LIZ.getPromotionId();
        }
        C349920Dgx c349920DgxLIZIZ = C349900Dgv.LIZIZ(this.LIZ.getMonitorId());
        String strLJIIIZ = null;
        if (c349920DgxLIZIZ != null) {
            c349910Dgw = c349920DgxLIZIZ.LIZLLL;
        } else {
            c349910Dgw = null;
        }
        C347810DdY c347810DdY = this.LJ;
        if (c347810DdY != null) {
            strLJIIIZ = c347810DdY.LJIIIZ();
        }
        String str = (String) C348050Ddw.LIZIZ(c349910Dgw, "提单   promotion_id", strLJIIIZ, this.LIZ.getPromotionId());
        if (str != null) {
            return str;
        }
        return "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C347790DdW(SkuParams skuParams, String str, Map<String, ? extends Object> map, boolean z) throws Exception {
        C347810DdY c347810DdY;
        C349910Dgw c349910Dgw;
        String message;
        Intrinsics.checkNotNullParameter(skuParams, "skuParams");
        this.LIZ = skuParams;
        this.LIZIZ = str;
        this.LIZJ = map;
        this.LIZLLL = z;
        C349920Dgx c349920DgxLIZIZ = C349900Dgv.LIZIZ(skuParams.getMonitorId());
        if (map != null) {
            try {
                C347810DdY c347810DdY2 = (C347810DdY) GsonHelper.get().fromJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(C599702Fk.LIZIZ(map)), C347810DdY.class);
                Result.m1866constructorimpl(c347810DdY2);
                c347810DdY = c347810DdY2;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.sk.ou.bu.buy.sku18", "matskubuynowp", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
                c347810DdY = objCreateFailure;
            }
            if (Result.m1872isFailureimpl(c347810DdY)) {
                if (c349920DgxLIZIZ != null && (c349910Dgw = c349920DgxLIZIZ.LIZLLL) != null) {
                    SkuErrorMonitorType skuErrorMonitorType = SkuErrorMonitorType.SERVER_BUSINESS_ERROR;
                    Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(c347810DdY);
                    c349910Dgw.LIZ(skuErrorMonitorType, (thM1869exceptionOrNullimpl == null || (message = thM1869exceptionOrNullimpl.getMessage()) == null) ? "" : message, null);
                }
                if (ECAppInfoService.INSTANCE.isDebugOrLocalTest()) {
                    Throwable thM1869exceptionOrNullimpl2 = Result.m1869exceptionOrNullimpl(c347810DdY);
                    if (thM1869exceptionOrNullimpl2 == null) {
                        throw new Exception("mapToSkuBuyNowParams数据解析失败");
                    }
                    throw thM1869exceptionOrNullimpl2;
                }
            }
            c347810DdY = Result.m1872isFailureimpl(c347810DdY) ? null : c347810DdY;
        }
        this.LJ = c347810DdY;
    }
}
