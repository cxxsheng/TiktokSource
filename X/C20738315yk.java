package X;

import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.list.widget.ECSmartImageView;

/* renamed from: X.15yk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20738315yk {
    public final View LIZ;
    public final ECSmartImageView LIZIZ;
    public final TextView LIZJ;
    public final SimpleDraweeView LIZLLL;

    public C20738315yk(C20738215yj c20738215yj, View view) {
        ECSmartImageView eCSmartImageView;
        TextView textView;
        this.LIZ = view;
        if (view != null) {
            eCSmartImageView = (ECSmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.l_v_res_0x7f0a5327);
        } else {
            eCSmartImageView = null;
        }
        this.LIZIZ = eCSmartImageView;
        if (view != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.l_a);
        } else {
            textView = null;
        }
        this.LIZJ = textView;
        this.LIZLLL = view != null ? (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.md__res_0x7f0a53d5) : null;
    }
}
