package X;

import com.bytedance.android.ec.core.monitor.ECProcessMonitor;
import com.bytedance.android.ec.core.monitor.listener.ActionRateListener;
import com.ss.android.socialbase.downloader.constants.DownloadStatus;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0D0T, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0D0T extends ActionRateListener {
    public final Function0<Unit> LJIIIZ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0D0T(String page, Function0<Unit> fullFill) {
        super(page, "add_2_cart", fullFill);
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(fullFill, "fullFill");
        this.LJIIIZ = fullFill;
    }

    public final void LJIIIIZZ(int i, boolean z) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("use_new_api", z);
        jSONObject.put("scene_type", i);
        ActionRateListener.LIZJ(this, jSONObject, null, false, 6);
    }

    public static void LJIIIZ(C0D0T c0d0t, int i, String str, Integer num, String str2, int i2) {
        String str3;
        String str4 = str;
        if ((i2 & 2) != 0) {
            str4 = null;
        }
        if ((i2 & 4) != 0) {
            num = null;
        }
        if ((i2 & 8) != 0) {
            str2 = null;
        }
        switch (i) {
            case DownloadStatus.INTERCEPT /* -7 */:
                str3 = "SkuInfo为空";
                break;
            case DownloadStatus.FIRST_SUCCESS /* -6 */:
                str3 = "当前选择数量为0";
                break;
            case DownloadStatus.PAUSED_BY_DB_INIT /* -5 */:
                str3 = "加购接口请求失败";
                break;
            case DownloadStatus.CANCELED /* -4 */:
                str3 = "置灰后无法点击";
                break;
            case -3:
                str3 = "法务检查失败";
                break;
            case -2:
                str3 = "缺少必要参数如comboId/promotionId/productId，端上拦截";
                break;
            case -1:
                str3 = "单sku加购common_skus接口请求失败";
                break;
            default:
                str3 = "";
                break;
        }
        ECProcessMonitor eCProcessMonitor = ECProcessMonitor.LIZ;
        String str5 = c0d0t.LIZ;
        String str6 = c0d0t.LIZIZ;
        Integer numValueOf = Integer.valueOf(i);
        if (str4 == null || str4.length() <= 0) {
            str4 = str3;
        }
        JSONObject jSONObject = c0d0t.LJ;
        if (num != null) {
            jSONObject.put("status_code_sku", num.intValue());
        }
        if (str2 != null) {
            jSONObject.put("status_message_sku", str2);
        }
        eCProcessMonitor.getClass();
        ECProcessMonitor.LJIIJJI(c0d0t, str5, str6, numValueOf, str4, jSONObject, null);
        c0d0t.LJIIIZ.invoke();
    }
}
