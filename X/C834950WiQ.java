package X;

import android.graphics.Paint;
import android.view.View;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.widget.FitTextView;
import com.bytedance.android.live.core.widget.HSImageView;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.0WiQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C834950WiQ extends RecyclerView.ViewHolder {
    public RecyclerView a;
    public final View b;
    public final HSImageView c;
    public final HSImageView d;
    public final ImageView e;
    public final FitTextView f;
    public Paint g;
    public final int h;
    public final int i;
    public final int j;

    public C834950WiQ(View view) {
        super(view);
        this.h = C1621630sBy.LIZJ(34.0f);
        this.i = C1621630sBy.LIZJ(2.0f);
        this.j = C1621630sBy.LIZJ(8.0f);
        this.b = view;
        this.c = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.avatar);
        this.d = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bdb);
        this.e = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.kp6);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ffz);
        this.f = (FitTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.e6__res_0x7f0a25a3);
    }
}
