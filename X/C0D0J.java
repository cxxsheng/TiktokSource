package X;

import com.bytedance.android.ec.core.monitor.ECProcessMonitor;
import com.bytedance.android.ec.core.monitor.listener.ActionRateListener;
import com.bytedance.android.ec.core.monitor.listener.BuyNowNextPage;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0D0J, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0D0J extends ActionRateListener {
    public final Function0<Unit> LJIIIZ;

    public final void LJIIIIZZ(BuyNowNextPage nextPage) throws JSONException {
        Intrinsics.checkNotNullParameter(nextPage, "nextPage");
        JSONObject jSONObject = this.LJ;
        jSONObject.put("next_page", nextPage.getValue());
        ActionRateListener.LIZJ(this, jSONObject, null, false, 6);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0D0J(String page, Function0<Unit> fullFill) {
        super(page, "buy_now", fullFill);
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(fullFill, "fullFill");
        this.LJIIIZ = fullFill;
    }

    public static void LJIIIZ(C0D0J c0d0j, int i, String str, int i2) {
        String str2;
        String str3 = str;
        if ((i2 & 2) != 0) {
            str3 = null;
        }
        if (i != -4) {
            if (i != -3) {
                if (i != -2) {
                    if (i != -1) {
                        str2 = "";
                    } else {
                        str2 = "请下载抖音正式版体验";
                    }
                } else {
                    str2 = "joinMemberUrl为空";
                }
            } else {
                str2 = "法务检查失败";
            }
        } else {
            str2 = "懂车帝商品必须选择门店才能跳转提单";
        }
        ECProcessMonitor eCProcessMonitor = ECProcessMonitor.LIZ;
        String str4 = c0d0j.LIZ;
        String str5 = c0d0j.LIZIZ;
        Integer numValueOf = Integer.valueOf(i);
        if (str3 == null || str3.length() <= 0) {
            str3 = str2;
        }
        JSONObject jSONObject = c0d0j.LJ;
        jSONObject.put("log_id", (Object) null);
        eCProcessMonitor.getClass();
        ECProcessMonitor.LJIIJJI(c0d0j, str4, str5, numValueOf, str3, jSONObject, null);
        c0d0j.LJIIIZ.invoke();
    }
}
