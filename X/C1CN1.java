package X;

import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.widget.TextView;
import com.GlobalProxyLancet;

/* renamed from: X.1CN1, reason: invalid class name */
/* loaded from: classes43.dex */
public class C1CN1 extends C1CN0 {
    public void LIZIZ(StaticLayout.Builder builder, TextView textView) {
        Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = TextDirectionHeuristics.FIRSTSTRONG_LTR;
        try {
            objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(C2233461CMz.LIZLLL("getTextDirectionHeuristic"), textView, new Object[0]);
        } catch (Exception unused) {
        }
        builder.setTextDirection((TextDirectionHeuristic) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke);
    }
}
