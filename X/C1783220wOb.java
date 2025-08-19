package X;

import android.app.Dialog;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* renamed from: X.0wOb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1783220wOb {
    public static final void LIZIZ(C1783230wOc c1783230wOc, String str) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("log_extra", c1783230wOc.LIZ);
        jSONObject.put("value", c1783230wOc.LIZIZ);
        jSONObject.put("tag", "detail_ad");
        jSONObject.put("refer", str);
        jSONObject.put("dynamic_style", 1);
        C21502618yj.LIZIZ("problem", jSONObject);
    }

    public static final void LIZ(Dialog dialog, Function1<? super C1782890wO4, Unit> function1, C1782890wO4 c1782890wO4) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(dialog.getContext(), dialog.getContext().getResources().getString(R.string.__res_0x7f112545), 0));
        dialog.dismiss();
        if (function1 != null) {
            if (c1782890wO4 == null) {
                c1782890wO4 = new C1782890wO4(0);
            }
            function1.invoke(c1782890wO4);
        }
    }
}
