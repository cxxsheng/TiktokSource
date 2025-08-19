package X;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.AnimatedImageView;
import com.ss.android.ugc.aweme.share.DefaultShareMultiAppResServiceImp;

/* renamed from: X.15sR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20699215sR {
    public final View LIZ;
    public ImageView LIZIZ;
    public TextView LIZJ;
    public TextView LIZLLL;
    public TextView LJ;
    public AnimatedImageView LJFF;

    public C20699215sR(Activity activity) {
        View viewInflate = LayoutInflater.from(activity).inflate(R.layout.__res_0x7f0d3355, (ViewGroup) null);
        this.LIZ = viewInflate;
        this.LIZIZ = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ll8);
        this.LIZJ = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._2_i_res_0x7f0abdf6);
        this.LIZLLL = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._16k_res_0x7f0ab6df);
        this.LJ = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._1qa_res_0x7f0ab453);
        this.LJFF = (AnimatedImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.k92);
        ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.logo)).setImageResource(DefaultShareMultiAppResServiceImp.LIZ().getQrcodeDrawableRes());
    }
}
