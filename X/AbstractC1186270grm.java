package X;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.widget.flowlayout.TagFlowLayout;
import java.util.List;

/* renamed from: X.0grm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public abstract class AbstractC1186270grm<T> extends RecyclerView.ViewHolder {
    public TextView a;
    public View b;
    public TagFlowLayout c;
    public View d;
    public View e;
    public List<T> f;

    public abstract void i2(int i, Object obj);

    public void h2() {
        int visibleViewCount = this.c.getVisibleViewCount();
        for (int i = 0; i < visibleViewCount && i < this.f.size(); i++) {
            i2(i, this.f.get(i));
        }
    }

    public AbstractC1186270grm(View view) {
        super(view);
        this.a = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.tv_title);
        this.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.ptl);
        this.c = (TagFlowLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._0fm_res_0x7f0aac46);
        this.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.pu8);
        this.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._4nf_res_0x7f0ac6c6);
    }
}
