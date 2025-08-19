package X;

import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.ugc.android.editor.core.settings.SettingsKey;
import java.util.HashMap;

/* renamed from: X.0SN5, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SN5 {
    public final /* synthetic */ C0SN4 LIZ;

    public C0SN5(C0SN4 c0sn4) {
        this.LIZ = c0sn4;
    }

    public final void LIZ(Long l, Long l2) {
        View view;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (l != null) {
            C0SN4 c0sn4 = this.LIZ;
            l.longValue();
            TextView textView = c0sn4.f;
            if (textView != null) {
                textView.setText(C568550MBm.LIZJ((int) Math.max(l.longValue(), 0L)));
            }
        }
        if (l2 != null) {
            C0SN4 c0sn42 = this.LIZ;
            long jLongValue = l2.longValue();
            TextView textView2 = c0sn42.h;
            if (textView2 != null) {
                textView2.setText(C568550MBm.LIZJ((int) jLongValue));
            }
        }
        HashMap<String, Object> map = C0SO6.LIZ;
        if (((Boolean) C0SO6.LIZ(SettingsKey.ENABLE_ACCESSIBILITY, Boolean.FALSE)).booleanValue() && l != null && l2 != null && (view = this.LIZ.j) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0i8_res_0x7f0aacd8)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setContentDescription(this.LIZ.a.getString(R.string.__res_0x7f118b5a, C568550MBm.LIZIZ((int) l.longValue()), C568550MBm.LIZIZ((int) l2.longValue())));
        }
    }
}
