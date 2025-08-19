package X;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.1ENV, reason: invalid class name */
/* loaded from: classes46.dex */
public class C1ENV extends RecyclerView.ViewHolder {
    public final C2284441ENb a;
    public final View b;
    public final TextView c;

    public C1ENV(View view, C2284441ENb c2284441ENb) {
        super(view);
        this.a = c2284441ENb;
        this.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.f3a);
        this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.hv4);
    }
}
