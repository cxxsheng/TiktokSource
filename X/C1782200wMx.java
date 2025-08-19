package X;

import android.view.View;
import android.widget.AbsListView;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.0wMx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public class C1782200wMx extends RecyclerView.ViewHolder {
    public final ImageView a;
    public final ImageView b;
    public final View c;
    public final TextView d;
    public final RelativeLayout e;

    public C1782200wMx(C1782170wMu c1782170wMu, View view) {
        super(view);
        this.a = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.axs);
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.aw7);
        this.b = imageView;
        this.c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.axq);
        this.e = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ax__res_0x7f0a0a5f);
        this.d = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ax3);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.itemView, new AbsListView.LayoutParams(-1, c1782170wMu.getItemWidth()));
        imageView.setSelected(false);
    }
}
