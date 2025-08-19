package X;

import com.bytedance.android.ec.core.monitor.ECProcessMonitor;
import com.bytedance.android.ec.core.monitor.ECProcessMonitor$openPdpListener$2$1;
import com.bytedance.android.ec.core.monitor.listener.ActionRateListener;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Cyl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C335480Cyl extends ActionRateListener {
    public static final /* synthetic */ int LJIIJ = 0;
    public final Function0<Unit> LJIIIZ;

    static {
        new Object() { // from class: X.0CQ8
        };
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C335480Cyl(ECProcessMonitor$openPdpListener$2$1 fullFill) {
        super("ec_product_detail", "enter_page", fullFill);
        Intrinsics.checkNotNullParameter(fullFill, "fullFill");
        this.LJIIIZ = fullFill;
    }

    public final void LJIIIIZZ(int i, String str) {
        String str2;
        String str3 = str;
        if (i != -4) {
            if (i != -3) {
                if (i != -2) {
                    if (i != -1) {
                        str2 = "";
                    } else {
                        str2 = "反爬验证码弹窗";
                    }
                } else {
                    str2 = "入参合法性检查失败";
                }
            } else {
                str2 = "商详实例生成/打开失败";
            }
        } else {
            str2 = "用户未登录";
        }
        ECProcessMonitor eCProcessMonitor = ECProcessMonitor.LIZ;
        String str4 = this.LIZ;
        String str5 = this.LJIIIIZZ;
        if (str5 == null) {
            str5 = this.LIZIZ;
        }
        Integer numValueOf = Integer.valueOf(i);
        if (str3 == null || str3.length() <= 0) {
            str3 = str2;
        }
        JSONObject jSONObject = this.LJ;
        eCProcessMonitor.getClass();
        ECProcessMonitor.LJIIJJI(this, str4, str5, numValueOf, str3, jSONObject, null);
        this.LJIIIZ.invoke();
    }
}
