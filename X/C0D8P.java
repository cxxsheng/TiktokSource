package X;

import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.utils.GsonUtil;
import com.bytedance.android.ec.core.utils.SchemaUtilsKt;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.model.PromotionBenefitLabel;
import com.bytedance.android.ec.model.order.IOrderSchema;
import com.bytedance.android.ec.model.sku.SkuParams;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0D8P, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0D8P {
    public final Uri LIZ;
    public final IOrderSchema LIZIZ;
    public final Map<String, Object> LIZJ;
    public final SkuParams LIZLLL;

    public final String LIZIZ(String str) {
        IOrderSchema iOrderSchema = this.LIZIZ;
        if (iOrderSchema != null) {
            return iOrderSchema.getQueryParam(str);
        }
        return C0DZ4.LJIJI(this.LIZJ, str, null);
    }

    @Deprecated(message = "不建议使用，当uri中已有key值时会使前置加工失效")
    public final void LIZ(Uri.Builder builder, String str, String str2) {
        Uri uri = this.LIZ;
        if (uri != null && str2 != null) {
            try {
                if (TextUtils.isEmpty(uri.getQueryParameter(str))) {
                    builder.appendQueryParameter(str, str2);
                    return;
                }
                builder.clearQuery();
                for (String str3 : this.LIZ.getQueryParameterNames()) {
                    if (!Intrinsics.areEqual(str3, str)) {
                        Iterator<String> it = this.LIZ.getQueryParameters(str3).iterator();
                        while (it.hasNext()) {
                            builder.appendQueryParameter(str3, it.next());
                        }
                    } else {
                        builder.appendQueryParameter(str3, str2);
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.sk.inn1.ult.ult1", "aporrepp", "java/lang/Exception", ProfileManager.VERSION);
                ECExceptionMonitor.ensureNotReachHere(e, "error uri: " + this.LIZ);
            }
        }
    }

    public C0D8P(Uri uri, IOrderSchema iOrderSchema, int i) {
        HashMap<String, String> queryMap;
        List listEmptyList;
        IOrderSchema iOrderSchema2 = iOrderSchema;
        Uri uri2 = (i & 1) != 0 ? null : uri;
        iOrderSchema2 = (i & 2) != 0 ? null : iOrderSchema2;
        this.LIZ = uri2;
        this.LIZIZ = iOrderSchema2;
        if (uri2 != null) {
            queryMap = SchemaUtilsKt.getQueryMap(uri2);
        } else {
            queryMap = null;
        }
        this.LIZJ = queryMap;
        try {
            String strLIZIZ = LIZIZ("coupon_tags");
            listEmptyList = GsonUtil.toList(strLIZIZ == null ? "" : strLIZIZ, PromotionBenefitLabel[].class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.sk.inn1.ult.ult1", "geskup", "java/lang/Exception", ProfileManager.VERSION);
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        String strLIZIZ2 = LIZIZ("id");
        String strLIZIZ3 = LIZIZ("sku_promotion_id");
        String str = strLIZIZ3 != null ? strLIZIZ3 : "";
        int iLJIILJJIL = C337620D5h.LJIILJJIL(LIZIZ("scene_type"), 0);
        String strLIZIZ4 = LIZIZ("sku_session_id");
        String strLIZIZ5 = LIZIZ("detail_url");
        String strLIZIZ6 = LIZIZ("sku_enter_from");
        float fLJIIL = C337620D5h.LJIIL(0.5f, LIZIZ("mask_alpha"));
        int iLJIILJJIL2 = C337620D5h.LJIILJJIL(LIZIZ("height_percent"), 0);
        IOrderSchema iOrderSchema3 = this.LIZIZ;
        this.LIZLLL = new SkuParams(null, null, null, Boolean.FALSE, null, -1, null, null, null, false, false, "", 0, false, strLIZIZ2, str, null, true, null, null, "", "", "", null, null, false, 1, iLJIILJJIL, null, null, 0, strLIZIZ5, listEmptyList, null, null, null, 0, strLIZIZ6, null, null, null, 0, null, null, null, strLIZIZ4, false, 0, null, null, 0, null, Integer.valueOf(iLJIILJJIL2), null, fLJIIL, null, null, null, null, null, null, null, StringExtensionsKt.toJSONObjectOrNull(iOrderSchema3 != null ? iOrderSchema3.LJII() : null), MapsKt__MapsKt.emptyMap(), null, "", null, 0L, "UltimateBuySkuParamForSingle.generateSkuParams", null, null, null, null, null, false, null, null, null, null, null, null, MapsKt__MapsKt.emptyMap(), 0, 0, false, null, "", "", true, null, null, null, null, null, null, null, null);
    }
}
