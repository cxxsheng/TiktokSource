package X;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.notification.UrgeDetailActivity;

/* renamed from: X.0kUs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public class C1325830kUs extends RecyclerView.ViewHolder {
    public final TextView a;
    public final TextView b;
    public final TextView c;
    public final /* synthetic */ UrgeDetailActivity d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1325830kUs(UrgeDetailActivity urgeDetailActivity, View view) {
        super(view);
        this.d = urgeDetailActivity;
        this.b = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2j3_res_0x7f0ab99f);
        this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2j1_res_0x7f0ab99d);
        this.a = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.yb6);
        view.setVisibility(8);
    }
}
