package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TableLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.13fs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20111713fs {
    public final Context LIZ;
    public final ViewGroup LIZIZ;
    public final TableLayout LIZJ;

    public C20111713fs(Context context) {
        this.LIZ = context;
        ViewGroup viewGroup = (ViewGroup) LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d2815, (ViewGroup) null);
        this.LIZIZ = viewGroup;
        this.LIZJ = (TableLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.table);
    }

    public static C20111813ft LIZIZ(View view) {
        C20111813ft c20111813ft = (C20111813ft) view.getTag();
        if (c20111813ft == null) {
            C20111813ft c20111813ft2 = new C20111813ft();
            c20111813ft2.LIZ = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ob2);
            c20111813ft2.LIZIZ = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.value);
            view.setTag(c20111813ft2);
            return c20111813ft2;
        }
        return c20111813ft;
    }

    public final View LIZ(String str, String str2) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.LIZ), R.layout.__res_0x7f0d2817, this.LIZJ, false);
        C20111813ft c20111813ftLIZIZ = LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        TextView textView = c20111813ftLIZIZ.LIZ;
        if (textView != null) {
            textView.setText(str);
        }
        TextView textView2 = c20111813ftLIZIZ.LIZIZ;
        if (textView2 != null) {
            textView2.setText(str2);
        }
        this.LIZJ.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
