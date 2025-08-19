package X;

import com.ss.android.ugc.aweme.im.b2c.manager.EnterpriseModeManager;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yVN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1864300yVN {
    public static void LIZ(String from) {
        String str;
        Intrinsics.checkNotNullParameter(from, "from");
        C1726060uuP.LIZIZ("aweme://webview?hide_bar=1&hide_nav_bar=1&hide_back=1&hide_back_close=1&hide_back_button=1&bounce_disable=1&disable_bounce=1&disable_bounces=1&status_bar_color=white&should_full_screen=1&experimental_adjust_pan=1&experimental_fix_status_bar=1&url=https%3A%2F%2Flf3-csp.bytetos.com%2Fobj%2Fies-csp-resource%2Fies%2Fsummon_wap%2Fsummon_falcon%2Faweme%2Funite%2Fprod%2Findex.html%3Fapp_id%3D10001%26channel%3D1%26entrance%3DIM1128-321%26should_full_screen%3D1%26experimental_adjust_pan%3D1%26experimental_fix_status_bar%3D1", "service_entrance");
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("click_method", from));
        if (EnterpriseModeManager.LIZLLL()) {
            if (EnterpriseModeManager.LIZJ()) {
                str = "企业版";
            } else {
                str = "个人版本";
            }
            mapMutableMapOf.put("status_version", str);
        }
        C1866710yZG.LJFF("im_cs_click", mapMutableMapOf);
    }
}
