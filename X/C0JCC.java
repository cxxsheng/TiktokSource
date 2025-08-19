package X;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.tt.miniapp.view.AppbrandSwitch;

/* renamed from: X.0JCC, reason: invalid class name */
/* loaded from: classes4.dex */
public class C0JCC extends RecyclerView.ViewHolder {
    public final TextView a;
    public final AppbrandSwitch b;
    public final View c;

    public C0JCC(View view) {
        super(view);
        this.a = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nra);
        this.b = (AppbrandSwitch) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.np9);
        this.c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.q8c);
    }
}
