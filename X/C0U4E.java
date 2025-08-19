package X;

import Y.AObjectS309S0100000_18;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0U4E, reason: invalid class name */
/* loaded from: classes11.dex */
public class C0U4E extends RecyclerView.ViewHolder {
    public final TextView a;
    public final ImageView b;
    public final List<ImageView> c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final LinearLayout g;
    public final LinearLayout h;
    public final ImageView i;
    public final Boolean j;

    public C0U4E(View view, Boolean bool) {
        super(view);
        this.j = bool;
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.kij);
        this.a = textView;
        ArrayList arrayList = new ArrayList(3);
        this.c = arrayList;
        arrayList.add(0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.m5m));
        arrayList.add(1, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ne7));
        arrayList.add(2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.kd4));
        if (bool.booleanValue()) {
            ((ImageView) arrayList.get(2)).setImageResource(R.drawable.__res_0x7f08334c);
        }
        this.e = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2fr_res_0x7f0ab8f0);
        this.f = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2fs_res_0x7f0ab8f1);
        this.g = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ktr);
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.kid);
        this.b = imageView;
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.kih);
        this.d = textView2;
        LinearLayout linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.content);
        this.h = linearLayout;
        this.i = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.lkd);
        ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
        textView.setTextSize(16.0f);
        textView2.setTextSize(14.0f);
        C0IED.LIZLLL(linearLayout, layoutParams.width, C427150GiE.LIZ(44.0d));
        C0IED.LIZLLL(imageView, C427150GiE.LIZ(17.0d), C427150GiE.LIZ(17.0d));
        AwemePaasTargetUtilsKt.call(new AObjectS309S0100000_18(this, 39));
    }
}
